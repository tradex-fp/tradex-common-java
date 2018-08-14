package com.techx.tradex.common.utils;

import com.techx.tradex.common.exceptions.GeneralException;
import rx.Observable;
import rx.Observer;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;

public class RxUtils {
    public static <T> void onNext(Observer<T> subject, T data) {
        subject.onNext(data);
        subject.onCompleted();
    }

    public static <T> void onErrorTransform(Observer<T> subject, Throwable throwable) {
        if (throwable instanceof GeneralException) {
            onError(subject, throwable);
        } else {
            onError(subject, new GeneralException().source(throwable));
        }
    }

    public static <T> void onError(Observer<T> subject, Throwable throwable) {
        subject.onError(throwable);
        subject.onCompleted();
    }

    public static <T> void handleFuture(CompletableFuture<T> future, Observer<T> subject) {
        future.handleAsync((data, err) -> {
            if (err != null) {
                onError(subject, err);
                return null;
            }
            onNext(subject, data);
            return data;
        });
    }

    public static <T, F> void handleFuture(
            CompletableFuture<F> future
            , Observer<T> observer
            , Consumer<F> func
            , Consumer<Throwable> errorHandler
    ) {
        future.handleAsync((data, err) -> {
            if (err != null) {
                errorHandler.accept(err);
                return null;
            }
            func.accept(data);
            return data;
        });
    }

    public static <T, F> void handleFutureError(
            CompletableFuture<F> future
            , Observer<T> observer
            , Consumer<F> func
    ) {
        future.handleAsync((data, err) -> {
            if (err != null) {
                onError(observer, err);
                return null;
            }
            func.accept(data);
            return data;
        });
    }

    public static <T> void transform(Observable<T> from, Observer<T> to) {
        from.subscribe(
                to::onNext,
                to::onError,
                to::onCompleted
        );
    }

    public static <T, V> void transform(Observable<T> from, Observer<V> to, Function<T, V> transform) {
        from.subscribe(
                t -> to.onNext(transform.apply(t)),
                to::onError,
                to::onCompleted
        );
    }
}
