package io.grpc.okhttp;

import io.grpc.ManagedChannelProvider;
import io.grpc.g0;
/* compiled from: OkHttpChannelProvider.java */
/* loaded from: classes5.dex */
public final class d extends ManagedChannelProvider {
    @Override // io.grpc.ManagedChannelProvider
    public boolean b() {
        return true;
    }

    @Override // io.grpc.ManagedChannelProvider
    public int c() {
        if (g0.a(d.class.getClassLoader())) {
            return 8;
        }
        return 3;
    }

    @Override // io.grpc.ManagedChannelProvider
    /* renamed from: e */
    public OkHttpChannelBuilder a(String str) {
        return OkHttpChannelBuilder.forTarget(str);
    }
}
