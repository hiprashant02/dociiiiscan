package com.ironsource;

import java.util.List;
/* loaded from: classes4.dex */
public final class w4 implements x4 {

    /* renamed from: a  reason: collision with root package name */
    private final wi f28206a;

    /* renamed from: b  reason: collision with root package name */
    private final com.ironsource.mediationsdk.d f28207b;

    /* renamed from: c  reason: collision with root package name */
    private final c5 f28208c;

    public w4(wi instanceInfo, com.ironsource.mediationsdk.d auctionDataUtils, c5 c5Var) {
        kotlin.jvm.internal.r.g(instanceInfo, "instanceInfo");
        kotlin.jvm.internal.r.g(auctionDataUtils, "auctionDataUtils");
        this.f28206a = instanceInfo;
        this.f28207b = auctionDataUtils;
        this.f28208c = c5Var;
    }

    @Override // com.ironsource.x4
    public void a(String methodName) {
        List<String> j10;
        kotlin.jvm.internal.r.g(methodName, "methodName");
        c5 c5Var = this.f28208c;
        if (c5Var == null || (j10 = c5Var.b()) == null) {
            j10 = yj.r.j();
        }
        a(j10, methodName);
    }

    @Override // com.ironsource.x4
    public void b(String methodName) {
        List<String> j10;
        kotlin.jvm.internal.r.g(methodName, "methodName");
        c5 c5Var = this.f28208c;
        if (c5Var == null || (j10 = c5Var.c()) == null) {
            j10 = yj.r.j();
        }
        a(j10, methodName);
    }

    @Override // com.ironsource.x4
    public void c(String methodName) {
        List<String> j10;
        kotlin.jvm.internal.r.g(methodName, "methodName");
        c5 c5Var = this.f28208c;
        if (c5Var == null || (j10 = c5Var.a()) == null) {
            j10 = yj.r.j();
        }
        a(j10, methodName);
    }

    private final void a(List<String> list, String str) {
        for (String str2 : list) {
            this.f28207b.a(str, this.f28206a.e(), com.ironsource.mediationsdk.d.b().a(str2, this.f28206a.e(), this.f28206a.f(), this.f28206a.d(), "", "", "", ""));
        }
    }
}
