package io.grpc.internal;

import java.util.concurrent.TimeUnit;
/* compiled from: TimeProvider.java */
/* loaded from: classes5.dex */
public interface e2 {

    /* renamed from: a  reason: collision with root package name */
    public static final e2 f45706a = new a();

    /* compiled from: TimeProvider.java */
    /* loaded from: classes5.dex */
    class a implements e2 {
        a() {
        }

        @Override // io.grpc.internal.e2
        public long a() {
            return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        }
    }

    long a();
}
