package com.inmobi.media;

import java.io.Closeable;
import java.io.InputStream;
/* loaded from: classes4.dex */
public final class K3 implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final InputStream[] f21610a;

    public K3(InputStream[] inputStreamArr) {
        this.f21610a = inputStreamArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        for (InputStream inputStream : this.f21610a) {
            Wc.a(inputStream);
        }
    }
}
