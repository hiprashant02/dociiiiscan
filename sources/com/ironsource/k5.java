package com.ironsource;

import org.json.JSONObject;
import xj.p;
/* loaded from: classes4.dex */
public final class k5 implements l5 {

    /* renamed from: a  reason: collision with root package name */
    private final String f25017a;

    /* renamed from: b  reason: collision with root package name */
    private final zp f25018b;

    public k5(String encryptedAuctionResponse, zp providerName) {
        kotlin.jvm.internal.r.g(encryptedAuctionResponse, "encryptedAuctionResponse");
        kotlin.jvm.internal.r.g(providerName, "providerName");
        this.f25017a = encryptedAuctionResponse;
        this.f25018b = providerName;
    }

    @Override // com.ironsource.l5
    public Object a() {
        Object b10;
        String c10 = mb.b().c();
        kotlin.jvm.internal.r.f(c10, "getInstance().mediationKey");
        vk vkVar = new vk(new ga(this.f25017a, c10));
        try {
            p.a aVar = xj.p.f54856b;
            b10 = xj.p.b(vkVar.a());
        } catch (Throwable th2) {
            p.a aVar2 = xj.p.f54856b;
            b10 = xj.p.b(xj.q.a(th2));
        }
        Throwable e10 = xj.p.e(b10);
        if (e10 == null) {
            return i5.f24757h.a((JSONObject) b10, this.f25018b.value());
        }
        o9.d().a(e10);
        if (e10 instanceof IllegalArgumentException) {
            return xj.p.b(xj.q.a(new rg(wb.f28234a.d())));
        }
        return xj.p.b(xj.q.a(new rg(wb.f28234a.h())));
    }
}
