package io.grpc.internal;

import java.io.InputStream;
/* compiled from: StreamListener.java */
/* loaded from: classes5.dex */
public interface d2 {

    /* compiled from: StreamListener.java */
    /* loaded from: classes5.dex */
    public interface a {
        InputStream next();
    }

    void a(a aVar);

    void onReady();
}
