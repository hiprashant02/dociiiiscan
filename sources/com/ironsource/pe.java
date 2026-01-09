package com.ironsource;
/* loaded from: classes4.dex */
public final class pe implements qe {

    /* renamed from: a  reason: collision with root package name */
    private final long f26647a;

    /* renamed from: b  reason: collision with root package name */
    private final te f26648b;

    public pe(long j10, te recoveryStrategy) {
        kotlin.jvm.internal.r.g(recoveryStrategy, "recoveryStrategy");
        this.f26647a = j10;
        this.f26648b = recoveryStrategy;
    }

    @Override // com.ironsource.qe
    public long a() {
        return this.f26647a;
    }

    @Override // com.ironsource.qe
    public te b() {
        return this.f26648b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pe(se feature) {
        this(feature.a(), feature.b());
        kotlin.jvm.internal.r.g(feature, "feature");
    }
}
