package com.ironsource;
/* loaded from: classes4.dex */
public class r1 implements g5 {

    /* renamed from: a  reason: collision with root package name */
    private final f1 f26916a;

    public r1(f1 adProperties) {
        kotlin.jvm.internal.r.g(adProperties, "adProperties");
        this.f26916a = adProperties;
    }

    @Override // com.ironsource.g5
    public void a(com.ironsource.mediationsdk.i auctionRequestParams) {
        kotlin.jvm.internal.r.g(auctionRequestParams, "auctionRequestParams");
        auctionRequestParams.b(this.f26916a.c());
        auctionRequestParams.a(this.f26916a.a().toString());
        auctionRequestParams.a(Boolean.TRUE);
    }
}
