package com.ironsource;

import android.app.Activity;
import com.ironsource.b9;
import com.ironsource.sdk.controller.f;
import com.ironsource.sdk.controller.l;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sh;
import com.ironsource.wm;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class vm implements wm {

    /* renamed from: a */
    private final String f28141a;

    /* renamed from: b */
    private final com.ironsource.sdk.controller.e f28142b;

    /* renamed from: c */
    private final ji f28143c;

    /* renamed from: d */
    private final b3 f28144d;

    /* renamed from: e */
    private final String f28145e;

    /* renamed from: f */
    private wm.a f28146f;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a */
        public static final a f28147a = new a();

        /* renamed from: b */
        public static final String f28148b = "nativeAd.load";

        /* renamed from: c */
        public static final String f28149c = "nativeAd.loadReport";

        /* renamed from: d */
        public static final String f28150d = "nativeAd.register";

        /* renamed from: e */
        public static final String f28151e = "nativeAd.click";

        /* renamed from: f */
        public static final String f28152f = "nativeAd.privacyClick";

        /* renamed from: g */
        public static final String f28153g = "nativeAd.visibilityChanged";

        /* renamed from: h */
        public static final String f28154h = "nativeAd.destroy";

        private a() {
        }
    }

    public vm(String id2, com.ironsource.sdk.controller.e controllerManager, ji imageLoader, b3 adViewManagement) {
        kotlin.jvm.internal.r.g(id2, "id");
        kotlin.jvm.internal.r.g(controllerManager, "controllerManager");
        kotlin.jvm.internal.r.g(imageLoader, "imageLoader");
        kotlin.jvm.internal.r.g(adViewManagement, "adViewManagement");
        this.f28141a = id2;
        this.f28142b = controllerManager;
        this.f28143c = imageLoader;
        this.f28144d = adViewManagement;
        this.f28145e = vm.class.getSimpleName();
        controllerManager.a(id2, c());
    }

    @Override // com.ironsource.wm
    public wm.a a() {
        return this.f28146f;
    }

    @Override // com.ironsource.wm
    public void destroy() {
        this.f28142b.a(new f.c(this.f28141a, a.f28154h, new JSONObject()), (l.a) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ vm(java.lang.String r2, com.ironsource.sdk.controller.e r3, com.ironsource.ji r4, com.ironsource.b3 r5, int r6, kotlin.jvm.internal.j r7) {
        /*
            r1 = this;
            r7 = r6 & 4
            if (r7 == 0) goto Lb
            com.ironsource.ii r4 = new com.ironsource.ii
            r7 = 1
            r0 = 0
            r4.<init>(r0, r7, r0)
        Lb:
            r6 = r6 & 8
            if (r6 == 0) goto L18
            com.ironsource.ch r5 = com.ironsource.ch.a()
            java.lang.String r6 = "getInstance()"
            kotlin.jvm.internal.r.f(r5, r6)
        L18:
            r1.<init>(r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.vm.<init>(java.lang.String, com.ironsource.sdk.controller.e, com.ironsource.ji, com.ironsource.b3, int, kotlin.jvm.internal.j):void");
    }

    private final void a(Activity activity, f.a aVar) {
        if (aVar.d() == null) {
            wm.a a10 = a();
            if (a10 != null) {
                a10.a("failed to load native ad: missing params");
            }
        } else if (aVar.d().optBoolean("success", false)) {
            sh.b a11 = new sh.a(this.f28143c, this.f28144d).a(activity, aVar.d());
            a(a11, a11.a().h());
        } else {
            String reason = aVar.d().optString("reason", "failed to load native ad: unexpected error");
            wm.a a12 = a();
            if (a12 != null) {
                kotlin.jvm.internal.r.f(reason, "reason");
                a12.a(reason);
            }
        }
    }

    private final l.b c() {
        return new n10(this);
    }

    private final JSONObject d() {
        JSONObject put = new JSONObject().put(f.b.f27264g, a.f28151e).put("sdkCallback", b9.g.U);
        kotlin.jvm.internal.r.f(put, "JSONObject()\n        .pu…hods.ON_RECEIVED_MESSAGE)");
        return put;
    }

    @Override // com.ironsource.wm
    public void b() {
        this.f28142b.a(new f.c(this.f28141a, a.f28152f, new JSONObject()), (l.a) null);
    }

    private final void b(f.a aVar) {
        if (aVar.d() == null) {
            Logger.i(this.f28145e, "failed to handle show on native ad: missing params");
        } else if (aVar.d().optBoolean("success", false)) {
            wm.a a10 = a();
            if (a10 != null) {
                a10.a();
            }
        } else {
            String optString = aVar.d().optString("reason", "unexpected error");
            String str = this.f28145e;
            Logger.i(str, "failed to handle show on native ad: " + optString);
        }
    }

    @Override // com.ironsource.wm
    public void a(Activity activity, JSONObject loadParams) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(loadParams, "loadParams");
        this.f28142b.a(activity);
        this.f28142b.a(new f.c(this.f28141a, a.f28148b, loadParams), new o10(this, activity));
    }

    private final void a(pm pmVar) {
        if (pmVar.f() == null) {
            Logger.i(this.f28145e, "failed to handle click on native ad: missing params");
        } else if (pmVar.f().optBoolean("success", false)) {
            wm.a a10 = a();
            if (a10 != null) {
                a10.c();
            }
        } else {
            String optString = pmVar.f().optString("reason", "unexpected error");
            String str = this.f28145e;
            Logger.i(str, "failed to handle click on native ad: " + optString);
        }
    }

    public static final void b(vm this$0, f.a it2) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(it2, "it");
        this$0.b(it2);
    }

    private final void a(f.a aVar) {
        if (aVar.d() == null) {
            Logger.i(this.f28145e, "failed to handle click on native ad: missing params");
        } else if (aVar.d().optBoolean("success", false)) {
            wm.a a10 = a();
            if (a10 != null) {
                a10.c();
            }
        } else {
            String optString = aVar.d().optString("reason", "unexpected error");
            String str = this.f28145e;
            Logger.i(str, "failed to handle click on native ad: " + optString);
        }
    }

    private final void a(sh.b bVar, sh shVar) {
        this.f28142b.a(new f.c(this.f28141a, "nativeAd.loadReport." + this.f28141a, bVar.b()), new r10(this, shVar));
    }

    private final void a(sh shVar, f.a aVar) {
        if (aVar.d() == null) {
            wm.a a10 = a();
            if (a10 != null) {
                a10.a("failed to load native ad: missing report params");
            }
        } else if (aVar.d().optBoolean("success", false)) {
            wm.a a11 = a();
            if (a11 != null) {
                a11.a(shVar);
            }
        } else {
            String reason = aVar.d().optString("reason", "failed to load native ad: unexpected error");
            wm.a a12 = a();
            if (a12 != null) {
                kotlin.jvm.internal.r.f(reason, "reason");
                a12.a(reason);
            }
        }
    }

    @Override // com.ironsource.wm
    public void a(uv viewVisibilityParams) {
        kotlin.jvm.internal.r.g(viewVisibilityParams, "viewVisibilityParams");
        this.f28142b.a(new f.c(this.f28141a, a.f28153g, viewVisibilityParams.g()), new q10(this));
    }

    @Override // com.ironsource.wm
    public void a(vh viewHolder) {
        kotlin.jvm.internal.r.g(viewHolder, "viewHolder");
        JSONObject params = new JSONObject().put("assetViews", viewHolder.t()).put("adViewClickCommand", d());
        String str = this.f28141a;
        kotlin.jvm.internal.r.f(params, "params");
        this.f28142b.a(new f.c(str, a.f28150d, params), (l.a) null);
    }

    public static final void a(vm this$0, Activity activity, f.a it2) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(activity, "$activity");
        kotlin.jvm.internal.r.g(it2, "it");
        this$0.a(activity, it2);
    }

    public static final void a(vm this$0, pm msg) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(msg, "msg");
        if (kotlin.jvm.internal.r.b(msg.e(), a.f28151e)) {
            this$0.a(msg);
        }
    }

    public static final void a(vm this$0, f.a it2) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(it2, "it");
        this$0.a(it2);
    }

    public static final void a(vm this$0, sh adData, f.a it2) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(adData, "$adData");
        kotlin.jvm.internal.r.g(it2, "it");
        this$0.a(adData, it2);
    }

    @Override // com.ironsource.wm
    public void a(wm.a aVar) {
        this.f28146f = aVar;
    }

    @Override // com.ironsource.wm
    public void a(JSONObject clickParams) {
        kotlin.jvm.internal.r.g(clickParams, "clickParams");
        this.f28142b.a(new f.c(this.f28141a, a.f28151e, clickParams), new p10(this));
    }
}
