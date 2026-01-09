package io.grpc.internal;

import io.grpc.Context;
/* compiled from: ContextRunnable.java */
/* loaded from: classes5.dex */
abstract class w implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final Context f46149a;

    /* JADX INFO: Access modifiers changed from: protected */
    public w(Context context) {
        this.f46149a = context;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        Context b10 = this.f46149a.b();
        try {
            a();
        } finally {
            this.f46149a.f(b10);
        }
    }
}
