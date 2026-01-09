package com.ironsource;

import com.ironsource.sdk.utils.IronSourceStorageUtils;
import org.json.JSONObject;
import xj.p;
/* loaded from: classes4.dex */
public final class c implements hb<JSONObject> {

    /* renamed from: a  reason: collision with root package name */
    private final xc f23771a;

    /* renamed from: b  reason: collision with root package name */
    private final String f23772b;

    /* renamed from: c  reason: collision with root package name */
    private final pf f23773c;

    /* renamed from: d  reason: collision with root package name */
    private final jk.l<xj.p<? extends JSONObject>, xj.e0> f23774d;

    /* renamed from: e  reason: collision with root package name */
    private oh f23775e;

    /* JADX WARN: Multi-variable type inference failed */
    public c(xc fileUrl, String destinationPath, pf downloadManager, jk.l<? super xj.p<? extends JSONObject>, xj.e0> onFinish) {
        kotlin.jvm.internal.r.g(fileUrl, "fileUrl");
        kotlin.jvm.internal.r.g(destinationPath, "destinationPath");
        kotlin.jvm.internal.r.g(downloadManager, "downloadManager");
        kotlin.jvm.internal.r.g(onFinish, "onFinish");
        this.f23771a = fileUrl;
        this.f23772b = destinationPath;
        this.f23773c = downloadManager;
        this.f23774d = onFinish;
        this.f23775e = new oh(b(), b9.f23483h);
    }

    @Override // com.ironsource.qo
    public void a(oh file) {
        kotlin.jvm.internal.r.g(file, "file");
        if (kotlin.jvm.internal.r.b(file.getName(), b9.f23483h)) {
            try {
                i().invoke(xj.p.a(xj.p.b(c(file))));
            } catch (Exception e10) {
                o9.d().a(e10);
                jk.l<xj.p<? extends JSONObject>, xj.e0> i10 = i();
                p.a aVar = xj.p.f54856b;
                i10.invoke(xj.p.a(xj.p.b(xj.q.a(e10))));
            }
        }
    }

    @Override // com.ironsource.hb
    public String b() {
        return this.f23772b;
    }

    @Override // com.ironsource.hb
    public xc c() {
        return this.f23771a;
    }

    @Override // com.ironsource.hb
    public jk.l<xj.p<? extends JSONObject>, xj.e0> i() {
        return this.f23774d;
    }

    @Override // com.ironsource.hb
    public oh j() {
        return this.f23775e;
    }

    @Override // com.ironsource.hb
    public pf k() {
        return this.f23773c;
    }

    private final JSONObject c(oh ohVar) {
        return new JSONObject(IronSourceStorageUtils.readFile(ohVar));
    }

    @Override // com.ironsource.qo
    public void a(oh ohVar, gh error) {
        kotlin.jvm.internal.r.g(error, "error");
        jk.l<xj.p<? extends JSONObject>, xj.e0> i10 = i();
        p.a aVar = xj.p.f54856b;
        i10.invoke(xj.p.a(xj.p.b(xj.q.a(new Exception("Unable to download abTestMap.json: " + error.b())))));
    }

    @Override // com.ironsource.hb
    public void b(oh ohVar) {
        kotlin.jvm.internal.r.g(ohVar, "<set-?>");
        this.f23775e = ohVar;
    }
}
