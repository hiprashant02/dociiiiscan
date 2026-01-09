package com.ironsource;

import com.ironsource.ms;
/* loaded from: classes4.dex */
public class lr {

    /* renamed from: a  reason: collision with root package name */
    private final tr f25215a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public lr(lr sdkConfig) {
        this(sdkConfig.f25215a);
        kotlin.jvm.internal.r.g(sdkConfig, "sdkConfig");
    }

    public final k4 a() {
        return this.f25215a.a().b().c();
    }

    public final d4 b() {
        return this.f25215a.a().b().b();
    }

    public final mc c() {
        return this.f25215a.b();
    }

    public final ms d() {
        return this.f25215a.c();
    }

    public final hm e() {
        return this.f25215a.a().b().e();
    }

    public final ms.a f() {
        ms.a h10 = this.f25215a.c().h();
        kotlin.jvm.internal.r.f(h10, "sdkInitResponse.fullResponse.origin");
        return h10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final tr g() {
        return this.f25215a;
    }

    public lr(tr sdkInitResponse) {
        kotlin.jvm.internal.r.g(sdkInitResponse, "sdkInitResponse");
        this.f25215a = sdkInitResponse;
    }
}
