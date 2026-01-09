package com.vungle.ads.internal.network;
/* compiled from: Call.kt */
/* loaded from: classes5.dex */
public interface a<T> {
    void cancel();

    void enqueue(b<T> bVar);

    e<T> execute();

    boolean isCanceled();
}
