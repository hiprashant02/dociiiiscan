package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.mlkit:common@@18.8.0 */
@KeepForSdk
/* loaded from: classes2.dex */
public class n {

    /* renamed from: b  reason: collision with root package name */
    private boolean f20216b;

    /* renamed from: a  reason: collision with root package name */
    private final Object f20215a = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final Queue f20217c = new ArrayDeque();

    /* renamed from: d  reason: collision with root package name */
    private final AtomicReference f20218d = new AtomicReference();

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        synchronized (this.f20215a) {
            if (this.f20217c.isEmpty()) {
                this.f20216b = false;
                return;
            }
            g0 g0Var = (g0) this.f20217c.remove();
            e(g0Var.f20178a, g0Var.f20179b);
        }
    }

    private final void e(Executor executor, Runnable runnable) {
        try {
            executor.execute(new e0(this, runnable));
        } catch (RejectedExecutionException unused) {
            d();
        }
    }

    @KeepForSdk
    public void a(Executor executor, Runnable runnable) {
        synchronized (this.f20215a) {
            if (this.f20216b) {
                this.f20217c.add(new g0(executor, runnable, null));
                return;
            }
            this.f20216b = true;
            e(executor, runnable);
        }
    }
}
