package com.ironsource;
/* loaded from: classes4.dex */
public final class qv implements xc {

    /* renamed from: a  reason: collision with root package name */
    private final fp f26899a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26900b;

    public qv(fp folderRootUrl, String version) {
        kotlin.jvm.internal.r.g(folderRootUrl, "folderRootUrl");
        kotlin.jvm.internal.r.g(version, "version");
        this.f26899a = folderRootUrl;
        this.f26900b = version;
    }

    public final String a() {
        return this.f26900b;
    }

    @Override // com.ironsource.xc
    public String value() {
        return this.f26899a.a() + "/versions/" + this.f26900b + "/mobileController.html";
    }
}
