package io.grpc.internal;

import java.io.InputStream;
/* compiled from: Framer.java */
/* loaded from: classes5.dex */
public interface n0 {
    n0 a(io.grpc.m mVar);

    void b(InputStream inputStream);

    void close();

    void d(int i10);

    void flush();

    boolean isClosed();
}
