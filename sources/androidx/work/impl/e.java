package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;
/* compiled from: DefaultRunnableScheduler.java */
/* loaded from: classes.dex */
public class e implements androidx.work.t {

    /* renamed from: a  reason: collision with root package name */
    private final Handler f7130a = androidx.core.os.j.a(Looper.getMainLooper());

    @Override // androidx.work.t
    public void a(Runnable runnable) {
        this.f7130a.removeCallbacks(runnable);
    }

    @Override // androidx.work.t
    public void b(long j10, Runnable runnable) {
        this.f7130a.postDelayed(runnable, j10);
    }
}
