package com.ironsource;
/* loaded from: classes4.dex */
public final class d implements xc {

    /* renamed from: a  reason: collision with root package name */
    private final fp f23916a;

    public d(fp folderRootUrl) {
        kotlin.jvm.internal.r.g(folderRootUrl, "folderRootUrl");
        this.f23916a = folderRootUrl;
    }

    @Override // com.ironsource.xc
    public String value() {
        return this.f23916a.a() + "/abTestMap.json";
    }
}
