package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.internal.Preconditions;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes2.dex */
final class i0 implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ n f20183a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ i0(n nVar, h0 h0Var) {
        AtomicReference atomicReference;
        boolean z10;
        this.f20183a = nVar;
        atomicReference = nVar.f20218d;
        if (((Thread) atomicReference.getAndSet(Thread.currentThread())) == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkState(z10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AtomicReference atomicReference;
        atomicReference = this.f20183a.f20218d;
        atomicReference.set(null);
        this.f20183a.d();
    }
}
