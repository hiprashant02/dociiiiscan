package com.ironsource;
/* loaded from: classes4.dex */
public interface vu {
    static /* synthetic */ void a(vu vuVar, Runnable runnable, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postReleaseTask");
        }
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        vuVar.a(runnable, j10);
    }

    void a(Runnable runnable);

    void a(Runnable runnable, long j10);
}
