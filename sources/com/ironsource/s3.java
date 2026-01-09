package com.ironsource;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.ironsource.b9;
import com.ironsource.fh;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.u3;
import java.util.concurrent.Executors;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class s3 {

    /* renamed from: a  reason: collision with root package name */
    public static final b f26980a = new b(null);

    /* renamed from: b  reason: collision with root package name */
    private static final String f26981b;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f26982a;

        /* renamed from: b  reason: collision with root package name */
        private final fh.e f26983b;

        /* renamed from: c  reason: collision with root package name */
        private final String f26984c;

        /* renamed from: d  reason: collision with root package name */
        private final JSONObject f26985d;

        public a(String name, fh.e productType, String demandSourceName, JSONObject params) {
            kotlin.jvm.internal.r.g(name, "name");
            kotlin.jvm.internal.r.g(productType, "productType");
            kotlin.jvm.internal.r.g(demandSourceName, "demandSourceName");
            kotlin.jvm.internal.r.g(params, "params");
            this.f26982a = name;
            this.f26983b = productType;
            this.f26984c = demandSourceName;
            this.f26985d = params;
        }

        public static /* synthetic */ a a(a aVar, String str, fh.e eVar, String str2, JSONObject jSONObject, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aVar.f26982a;
            }
            if ((i10 & 2) != 0) {
                eVar = aVar.f26983b;
            }
            if ((i10 & 4) != 0) {
                str2 = aVar.f26984c;
            }
            if ((i10 & 8) != 0) {
                jSONObject = aVar.f26985d;
            }
            return aVar.a(str, eVar, str2, jSONObject);
        }

        public final fh.e b() {
            return this.f26983b;
        }

        public final String c() {
            return this.f26984c;
        }

        public final JSONObject d() {
            return this.f26985d;
        }

        public final String e() {
            return this.f26984c;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            a aVar = (a) obj;
            if (!kotlin.jvm.internal.r.b(this.f26982a, aVar.f26982a) || this.f26983b != aVar.f26983b || !kotlin.jvm.internal.r.b(this.f26984c, aVar.f26984c) || !kotlin.jvm.internal.r.b(this.f26985d.toString(), aVar.f26985d.toString())) {
                return false;
            }
            return true;
        }

        public final String f() {
            return this.f26982a;
        }

        public final JSONObject g() {
            return this.f26985d;
        }

        public final fh.e h() {
            return this.f26983b;
        }

        public int hashCode() {
            return super.hashCode();
        }

        public final JSONObject i() {
            JSONObject put = new JSONObject(this.f26985d.toString()).put(b9.h.f23632m, this.f26983b).put("demandSourceName", this.f26984c);
            kotlin.jvm.internal.r.f(put, "JSONObject(params.toStri…eName\", demandSourceName)");
            return put;
        }

        public String toString() {
            return "CallbackResult(name=" + this.f26982a + ", productType=" + this.f26983b + ", demandSourceName=" + this.f26984c + ", params=" + this.f26985d + ')';
        }

        public final a a(String name, fh.e productType, String demandSourceName, JSONObject params) {
            kotlin.jvm.internal.r.g(name, "name");
            kotlin.jvm.internal.r.g(productType, "productType");
            kotlin.jvm.internal.r.g(demandSourceName, "demandSourceName");
            kotlin.jvm.internal.r.g(params, "params");
            return new a(name, productType, demandSourceName, params);
        }

        public final String a() {
            return this.f26982a;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "com.ironsource.sdk.controller.androidSandbox.AndroidSandboxJSHandler$handleAttributionClick$1", f = "AndroidSandboxJSHandler.kt", l = {80}, m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class c extends kotlin.coroutines.jvm.internal.l implements jk.p<sk.g0, bk.e<? super xj.e0>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f26986a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ MeasurementManager f26988c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Uri f26989d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ MotionEvent f26990e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(MeasurementManager measurementManager, Uri uri, MotionEvent motionEvent, bk.e<? super c> eVar) {
            super(2, eVar);
            this.f26988c = measurementManager;
            this.f26989d = uri;
            this.f26990e = motionEvent;
        }

        @Override // jk.p
        /* renamed from: a */
        public final Object invoke(sk.g0 g0Var, bk.e<? super xj.e0> eVar) {
            return ((c) create(g0Var, eVar)).invokeSuspend(xj.e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<xj.e0> create(Object obj, bk.e<?> eVar) {
            return new c(this.f26988c, this.f26989d, this.f26990e, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f26986a;
            if (i10 != 0) {
                if (i10 == 1) {
                    xj.q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                xj.q.b(obj);
                s3 s3Var = s3.this;
                MeasurementManager measurementManager = this.f26988c;
                Uri uri = this.f26989d;
                kotlin.jvm.internal.r.f(uri, "uri");
                MotionEvent motionEvent = this.f26990e;
                this.f26986a = 1;
                if (s3Var.a(measurementManager, uri, motionEvent, this) == f10) {
                    return f10;
                }
            }
            return xj.e0.f54843a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "com.ironsource.sdk.controller.androidSandbox.AndroidSandboxJSHandler$handleAttributionImpression$1", f = "AndroidSandboxJSHandler.kt", l = {60}, m = "invokeSuspend")
    /* loaded from: classes4.dex */
    public static final class d extends kotlin.coroutines.jvm.internal.l implements jk.p<sk.g0, bk.e<? super xj.e0>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f26991a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ MeasurementManager f26993c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Uri f26994d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(MeasurementManager measurementManager, Uri uri, bk.e<? super d> eVar) {
            super(2, eVar);
            this.f26993c = measurementManager;
            this.f26994d = uri;
        }

        @Override // jk.p
        /* renamed from: a */
        public final Object invoke(sk.g0 g0Var, bk.e<? super xj.e0> eVar) {
            return ((d) create(g0Var, eVar)).invokeSuspend(xj.e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<xj.e0> create(Object obj, bk.e<?> eVar) {
            return new d(this.f26993c, this.f26994d, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f26991a;
            if (i10 != 0) {
                if (i10 == 1) {
                    xj.q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                xj.q.b(obj);
                s3 s3Var = s3.this;
                MeasurementManager measurementManager = this.f26993c;
                Uri uri = this.f26994d;
                kotlin.jvm.internal.r.f(uri, "uri");
                this.f26991a = 1;
                if (s3Var.a(measurementManager, uri, null, this) == f10) {
                    return f10;
                }
            }
            return xj.e0.f54843a;
        }
    }

    static {
        String name = b.class.getName();
        kotlin.jvm.internal.r.f(name, "this::class.java.name");
        f26981b = name;
    }

    private final a a(Context context, u3.a aVar) {
        MeasurementManager a10 = k1.a(context);
        if (a10 == null) {
            Logger.i(f26981b, "could not obtain measurement manager");
            return a(aVar, "could not obtain measurement manager");
        }
        try {
            if (aVar instanceof u3.a.b) {
                return a(aVar, a10);
            }
            if (aVar instanceof u3.a.C0420a) {
                return a((u3.a.C0420a) aVar, a10);
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e10) {
            o9.d().a(e10);
            return a(aVar, "failed to handle attribution, message: " + e10.getMessage());
        }
    }

    public final a a(Context context, u3 message) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(message, "message");
        if (message instanceof u3.a) {
            return a(context, (u3.a) message);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final a a(u3.a.C0420a c0420a, MeasurementManager measurementManager) {
        Uri parse = Uri.parse(c0420a.getUrl());
        long uptimeMillis = SystemClock.uptimeMillis();
        sk.h.b(null, new c(measurementManager, parse, MotionEvent.obtain(uptimeMillis, uptimeMillis, c0420a.m(), c0420a.n().c(), c0420a.n().d(), c0420a.o()), null), 1, null);
        return a(c0420a);
    }

    private final a a(u3.a aVar) {
        JSONObject params = new JSONObject().put("params", new JSONObject().put("type", aVar instanceof u3.a.C0420a ? "click" : "impression"));
        String c10 = aVar.c();
        fh.e b10 = aVar.b();
        String d10 = aVar.d();
        kotlin.jvm.internal.r.f(params, "params");
        return new a(c10, b10, d10, params);
    }

    private final a a(u3.a aVar, MeasurementManager measurementManager) {
        sk.h.b(null, new d(measurementManager, Uri.parse(aVar.getUrl()), null), 1, null);
        return a(aVar);
    }

    private final a a(u3 u3Var, String str) {
        JSONObject put = new JSONObject().put("reason", str).put("type", u3Var instanceof u3.a.C0420a ? "click" : "impression");
        String a10 = u3Var.a();
        fh.e b10 = u3Var.b();
        String d10 = u3Var.d();
        JSONObject put2 = new JSONObject().put("params", put);
        kotlin.jvm.internal.r.f(put2, "JSONObject().put(\"params\", payload)");
        return new a(a10, b10, d10, put2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(MeasurementManager measurementManager, Uri uri, MotionEvent motionEvent, bk.e<? super xj.e0> eVar) {
        bk.e c10;
        Object f10;
        Object f11;
        c10 = ck.b.c(eVar);
        bk.k kVar = new bk.k(c10);
        measurementManager.registerSource(uri, motionEvent, Executors.newSingleThreadExecutor(), t3.a(kVar));
        Object a10 = kVar.a();
        f10 = ck.c.f();
        if (a10 == f10) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        f11 = ck.c.f();
        return a10 == f11 ? a10 : xj.e0.f54843a;
    }
}
