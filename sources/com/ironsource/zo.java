package com.ironsource;
/* loaded from: classes4.dex */
public final class zo {

    /* renamed from: a  reason: collision with root package name */
    private final long f28672a;

    /* renamed from: b  reason: collision with root package name */
    private final m8 f28673b;

    public zo(long j10, m8 unit) {
        kotlin.jvm.internal.r.g(unit, "unit");
        this.f28672a = j10;
        this.f28673b = unit;
    }

    public final long a() {
        return this.f28672a;
    }

    public final m8 b() {
        return this.f28673b;
    }

    public String toString() {
        return "PacingCappingConfig(timeInterval=" + this.f28672a + " unit=" + this.f28673b + ')';
    }

    public /* synthetic */ zo(long j10, m8 m8Var, int i10, kotlin.jvm.internal.j jVar) {
        this(j10, (i10 & 2) != 0 ? m8.Second : m8Var);
    }
}
