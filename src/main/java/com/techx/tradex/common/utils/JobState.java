package com.techx.tradex.common.utils;

public class JobState {
    private volatile short state = 0;

    public boolean isNotDo() {
        return this.state == 0;
    }

    public boolean isDoing() {
        return this.state == 1;
    }

    public boolean isDone() {
        return this.state == 2;
    }

    public boolean isFailed() {
        return this.state >= 3;
    }

    public boolean isInit() {
        return this.state == 0;
    }

    public short failCount() {
        return (short) (this.state - 3);
    }

    public void doing() {
        this.state = 1;
    }

    public void done() {
        this.state = 2;
    }

    public void fail() {
        if (this.state >= 3) {
            this.state++;
        } else {
            this.state = 3;
        }
    }
}
