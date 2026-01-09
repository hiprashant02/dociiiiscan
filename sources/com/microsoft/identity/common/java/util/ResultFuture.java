package com.microsoft.identity.common.java.util;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class ResultFuture<T> implements Future<T> {
    private final CountDownLatch mCountDownLatch = new CountDownLatch(1);
    private T mResult = null;
    private Exception mException = null;
    private final List<BiConsumer<T, Throwable>> mConsumers = new ArrayList();

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public T get() {
        this.mCountDownLatch.await();
        if (this.mException == null) {
            return this.mResult;
        }
        throw new ExecutionException(this.mException);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        if (this.mCountDownLatch.getCount() == 0) {
            return true;
        }
        return false;
    }

    public synchronized void setException(@NonNull Exception exc) {
        if (exc != null) {
            this.mException = exc;
            this.mCountDownLatch.countDown();
            for (BiConsumer<T, Throwable> biConsumer : this.mConsumers) {
                biConsumer.accept(this.mResult, exc);
            }
        } else {
            throw new NullPointerException("exception is marked non-null but is null");
        }
    }

    public synchronized void setResult(T t10) {
        this.mResult = t10;
        this.mCountDownLatch.countDown();
        for (BiConsumer<T, Throwable> biConsumer : this.mConsumers) {
            biConsumer.accept(t10, this.mException);
        }
        this.mConsumers.clear();
    }

    public synchronized void whenComplete(@NonNull BiConsumer<T, Throwable> biConsumer) {
        if (biConsumer != null) {
            if (isDone()) {
                biConsumer.accept(this.mResult, this.mException);
                return;
            } else {
                this.mConsumers.add(biConsumer);
                return;
            }
        }
        throw new NullPointerException("consumerToAdd is marked non-null but is null");
    }

    @Override // java.util.concurrent.Future
    public T get(long j10, @NonNull TimeUnit timeUnit) {
        if (timeUnit != null) {
            if (this.mCountDownLatch.await(j10, timeUnit)) {
                if (this.mException == null) {
                    return this.mResult;
                }
                throw new ExecutionException(this.mException);
            }
            throw new TimeoutException("Timed out waiting for: " + j10 + timeUnit.name());
        }
        throw new NullPointerException("timeUnit is marked non-null but is null");
    }
}
