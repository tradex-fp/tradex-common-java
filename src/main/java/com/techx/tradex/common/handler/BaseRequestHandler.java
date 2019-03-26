package com.techx.tradex.common.handler;

import com.techx.tradex.common.exceptions.GeneralException;
import com.techx.tradex.common.exceptions.UriNotFoundException;
import com.techx.tradex.common.model.kafka.Message;
import com.techx.tradex.common.model.kafka.MessageTypeEnum;
import com.techx.tradex.common.model.responses.Response;
import com.techx.tradex.common.utils.FutureResult;
import com.techx.tradex.common.utils.LambdaExceptionUtil;
import com.techx.tradex.common.utils.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import rx.Observable;

import java.io.IOException;
import java.util.function.Consumer;
import java.util.function.Supplier;

public abstract class BaseRequestHandler extends KafkaSendOutHandler {
    private static final Logger log = LoggerFactory.getLogger(BaseRequestHandler.class);

    public BaseRequestHandler(
            LambdaExceptionUtil.Consumer_WithExceptions<Pair<String, Message>, IOException> sendOut
            , String commonSendOut
    ) {
        this.sendOut = sendOut;
        this.commonSendOut = commonSendOut;
    }

    // need to override this method
    protected abstract Object handle(Message message);

    public void process(Supplier<Message> messageProvider, Consumer<Exception> logError) {
        try {
            Message message = messageProvider.get();
            Object result = this.handle(message);
            try {
                if (result == null) {
                    this.response(message, getErrorMessage(new UriNotFoundException()));
                    return;
                }
                if (result instanceof Observable) {
                    ((Observable<?>) result).subscribe(
                            data -> this.response(message, new Response<>(data)),
                            err -> this.response(message, this.getErrorMessage(err))
                    );
                } else if (result instanceof FutureResult) {
                    try {
                        this.response(message, new Response<>(((FutureResult<?>) result).getAndWait()));
                    } catch (Exception e) {
                        this.response(message, getErrorMessage(e));
                    }
                }
            } catch (Exception e) {
                log.error("exception while processing message", e);
                this.response(message, getErrorMessage(e));
            }
        } catch (Exception e) {
            try {
                logError.accept(e);
            } catch (Exception ex) {
                log.error("There is an message cannot read as String", e);
            }
        }
    }

    private void response(Message message, Response response) {
        if (message.getResponseDestination() != null) {
            message.setMessageType(MessageTypeEnum.RESPONSE);
            message.setData(response);
            message.setUri(message.getResponseDestination().getUri());
            try {
                this.sendOut.accept(new Pair<>(this.getTopic(message.getResponseDestination().getTopic()), message));
            } catch (Exception e) {
                log.error("error while sending ou response", e);
            }
        }
    }

    private Response getErrorMessage(Throwable e) {
        if (e instanceof GeneralException) {
            if (((GeneralException) e).getSource() != null) {
                log.error("error while processing request", ((GeneralException) e).getSource());
            } else {
                log.error("error while processing request", e);
            }
        }
        return Response.fromException(e);
    }
}
