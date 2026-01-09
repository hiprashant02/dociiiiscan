package com.ironsource;

import android.util.Log;
import com.ironsource.j9;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class l9 implements kf {

    /* renamed from: a  reason: collision with root package name */
    private final i9 f25118a;

    /* renamed from: b  reason: collision with root package name */
    private final jk.l<oh, Object> f25119b;

    /* renamed from: c  reason: collision with root package name */
    private final pf f25120c;

    /* renamed from: d  reason: collision with root package name */
    private final q9 f25121d;

    /* renamed from: e  reason: collision with root package name */
    private final String f25122e;

    /* renamed from: f  reason: collision with root package name */
    private oh f25123f;

    /* renamed from: g  reason: collision with root package name */
    private long f25124g;

    /* renamed from: h  reason: collision with root package name */
    private final fp f25125h;

    /* renamed from: i  reason: collision with root package name */
    private String f25126i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public /* synthetic */ class a extends kotlin.jvm.internal.o implements jk.l<xj.p<? extends oh>, xj.e0> {
        a(Object obj) {
            super(1, obj, l9.class, "onHtmlDownloadFinished", "onHtmlDownloadFinished(Ljava/lang/Object;)V", 0);
        }

        public final void a(Object obj) {
            ((l9) this.receiver).b(obj);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ xj.e0 invoke(xj.p<? extends oh> pVar) {
            a(pVar.j());
            return xj.e0.f54843a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public /* synthetic */ class b extends kotlin.jvm.internal.o implements jk.l<xj.p<? extends JSONObject>, xj.e0> {
        b(Object obj) {
            super(1, obj, l9.class, "onAbTestDownloadFinished", "onAbTestDownloadFinished(Ljava/lang/Object;)V", 0);
        }

        public final void a(Object obj) {
            ((l9) this.receiver).a(obj);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ xj.e0 invoke(xj.p<? extends JSONObject> pVar) {
            a(pVar.j());
            return xj.e0.f54843a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l9(i9 config, jk.l<? super oh, ? extends Object> onFinish, pf downloadManager, q9 currentTimeProvider) {
        kotlin.jvm.internal.r.g(config, "config");
        kotlin.jvm.internal.r.g(onFinish, "onFinish");
        kotlin.jvm.internal.r.g(downloadManager, "downloadManager");
        kotlin.jvm.internal.r.g(currentTimeProvider, "currentTimeProvider");
        this.f25118a = config;
        this.f25119b = onFinish;
        this.f25120c = downloadManager;
        this.f25121d = currentTimeProvider;
        this.f25122e = l9.class.getSimpleName();
        this.f25123f = new oh(config.b(), "mobileController_0.html");
        this.f25124g = currentTimeProvider.a();
        this.f25125h = new fp(config.c());
        this.f25126i = "";
    }

    private final k9 a(String str) {
        return new k9(new qv(this.f25125h, str), this.f25118a.b() + "/mobileController_" + str + ".html", this.f25120c, new a(this));
    }

    @Override // com.ironsource.kf
    public oh b() {
        return this.f25123f;
    }

    public final q9 c() {
        return this.f25121d;
    }

    public final jk.l<oh, Object> d() {
        return this.f25119b;
    }

    @Override // com.ironsource.kf
    public void a() {
        this.f25124g = this.f25121d.a();
        d dVar = new d(this.f25125h);
        new c(dVar, this.f25118a.b() + "/temp", this.f25120c, new b(this)).l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Object obj) {
        if (xj.p.h(obj)) {
            oh ohVar = (oh) (xj.p.g(obj) ? null : obj);
            if (!kotlin.jvm.internal.r.b(ohVar != null ? ohVar.getAbsolutePath() : null, this.f25123f.getAbsolutePath())) {
                try {
                    IronSourceStorageUtils.deleteFile(this.f25123f);
                    kotlin.jvm.internal.r.d(ohVar);
                    hk.h.h(ohVar, this.f25123f, true, 0, 4, null);
                } catch (Exception e10) {
                    o9.d().a(e10);
                    Log.e(this.f25122e, "Unable to copy downloaded mobileController.html to cache folder: " + e10.getMessage());
                }
                kotlin.jvm.internal.r.d(ohVar);
                this.f25123f = ohVar;
            }
            new j9.b(this.f25118a.d(), this.f25124g, this.f25121d).a();
        } else {
            new j9.a(this.f25118a.d()).a();
        }
        jk.l<oh, Object> lVar = this.f25119b;
        if (xj.p.g(obj)) {
            obj = null;
        }
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Object obj) {
        k9 a10;
        if (xj.p.g(obj)) {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null || kotlin.jvm.internal.r.b(jSONObject.optString("htmlBuildNumber"), "")) {
            a10 = a("0");
        } else {
            SDKUtils.updateControllerConfig("abTestMap", jSONObject);
            String string = jSONObject.getString("htmlBuildNumber");
            kotlin.jvm.internal.r.f(string, "abTestMapAsJson.getString(\"htmlBuildNumber\")");
            this.f25126i = string;
            a10 = a(string);
            if (a10.h()) {
                oh j10 = a10.j();
                this.f25123f = j10;
                this.f25119b.invoke(j10);
                return;
            }
        }
        a10.l();
    }

    @Override // com.ironsource.kf
    public boolean a(oh file) {
        kotlin.jvm.internal.r.g(file, "file");
        String name = file.getName();
        kotlin.jvm.internal.r.f(name, "file.name");
        return new kotlin.text.h("mobileController(_\\d+)?\\.html").b(name);
    }
}
