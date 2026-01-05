package com.mastering.concurrency.guarded_suspension.logistic;

public interface BayLogger {
    void log(String event, int[] dockStates, int waitingCount);
}