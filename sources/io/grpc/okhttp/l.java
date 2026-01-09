package io.grpc.okhttp;

import io.grpc.internal.i2;
import io.grpc.internal.j2;
/* compiled from: OkHttpWritableBufferAllocator.java */
/* loaded from: classes5.dex */
class l implements j2 {
    @Override // io.grpc.internal.j2
    public i2 a(int i10) {
        return new k(new okio.e(), Math.min(1048576, Math.max(4096, i10)));
    }
}
