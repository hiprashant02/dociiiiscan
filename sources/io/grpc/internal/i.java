package io.grpc.internal;

import java.util.concurrent.atomic.AtomicLong;
/* compiled from: AtomicLongCounter.java */
/* loaded from: classes5.dex */
final class i implements z0 {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicLong f45782a = new AtomicLong();

    @Override // io.grpc.internal.z0
    public void add(long j10) {
        this.f45782a.getAndAdd(j10);
    }
}
