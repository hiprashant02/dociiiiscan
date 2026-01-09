package com.ironsource;
/* loaded from: classes4.dex */
public final class lv {

    /* renamed from: a  reason: collision with root package name */
    private final q9 f25219a;

    public lv(q9 currentTimeProvider) {
        kotlin.jvm.internal.r.g(currentTimeProvider, "currentTimeProvider");
        this.f25219a = currentTimeProvider;
    }

    public final boolean a(long j10, long j11) {
        long a10 = this.f25219a.a();
        if (j11 > 0 && j10 > 0 && a10 >= j10 && a10 - j10 <= j11) {
            return false;
        }
        return true;
    }
}
