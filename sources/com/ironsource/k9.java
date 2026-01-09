package com.ironsource;

import xj.p;
/* loaded from: classes4.dex */
public final class k9 implements hb<oh> {

    /* renamed from: a  reason: collision with root package name */
    private final xc f25027a;

    /* renamed from: b  reason: collision with root package name */
    private final String f25028b;

    /* renamed from: c  reason: collision with root package name */
    private final pf f25029c;

    /* renamed from: d  reason: collision with root package name */
    private final jk.l<xj.p<? extends oh>, xj.e0> f25030d;

    /* renamed from: e  reason: collision with root package name */
    private oh f25031e;

    /* JADX WARN: Multi-variable type inference failed */
    public k9(xc fileUrl, String destinationPath, pf downloadManager, jk.l<? super xj.p<? extends oh>, xj.e0> onFinish) {
        kotlin.jvm.internal.r.g(fileUrl, "fileUrl");
        kotlin.jvm.internal.r.g(destinationPath, "destinationPath");
        kotlin.jvm.internal.r.g(downloadManager, "downloadManager");
        kotlin.jvm.internal.r.g(onFinish, "onFinish");
        this.f25027a = fileUrl;
        this.f25028b = destinationPath;
        this.f25029c = downloadManager;
        this.f25030d = onFinish;
        this.f25031e = new oh(b());
    }

    @Override // com.ironsource.qo
    public void a(oh file) {
        kotlin.jvm.internal.r.g(file, "file");
        i().invoke(xj.p.a(xj.p.b(file)));
    }

    @Override // com.ironsource.hb
    public String b() {
        return this.f25028b;
    }

    @Override // com.ironsource.hb
    public xc c() {
        return this.f25027a;
    }

    @Override // com.ironsource.hb
    public jk.l<xj.p<? extends oh>, xj.e0> i() {
        return this.f25030d;
    }

    @Override // com.ironsource.hb
    public oh j() {
        return this.f25031e;
    }

    @Override // com.ironsource.hb
    public pf k() {
        return this.f25029c;
    }

    @Override // com.ironsource.qo
    public void a(oh ohVar, gh error) {
        kotlin.jvm.internal.r.g(error, "error");
        jk.l<xj.p<? extends oh>, xj.e0> i10 = i();
        p.a aVar = xj.p.f54856b;
        i10.invoke(xj.p.a(xj.p.b(xj.q.a(new Exception("Unable to download mobileController.html: " + error.b())))));
    }

    @Override // com.ironsource.hb
    public void b(oh ohVar) {
        kotlin.jvm.internal.r.g(ohVar, "<set-?>");
        this.f25031e = ohVar;
    }
}
