package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.ironsource.b9;
import com.ironsource.o9;
import com.ironsource.sdk.controller.OpenUrlActivity;
import com.ironsource.sdk.controller.k;
import com.ironsource.uo;
import com.ironsource.vo;
/* loaded from: classes4.dex */
public interface p {

    /* loaded from: classes4.dex */
    public static final class a implements p {

        /* renamed from: a  reason: collision with root package name */
        private b f27354a;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(String method, vo openUrlConfigurations) {
            this(method, openUrlConfigurations, new k.b(), new k.a());
            kotlin.jvm.internal.r.g(method, "method");
            kotlin.jvm.internal.r.g(openUrlConfigurations, "openUrlConfigurations");
        }

        @Override // com.ironsource.sdk.controller.p
        public c a(Context context, uo openUrl) {
            boolean z10;
            String message;
            kotlin.jvm.internal.r.g(context, "context");
            kotlin.jvm.internal.r.g(openUrl, "openUrl");
            try {
                return this.f27354a.a(context, openUrl);
            } catch (Exception e10) {
                o9.d().a(e10);
                String message2 = e10.getMessage();
                if (message2 != null && message2.length() != 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    message = "";
                } else {
                    message = e10.getMessage();
                }
                kotlin.jvm.internal.r.d(message);
                return new c.a(message);
            }
        }

        public a(String method, vo openUrlConfigurations, com.ironsource.h activityIntentFactory, com.ironsource.g actionIntentFactory) {
            b aVar;
            kotlin.jvm.internal.r.g(method, "method");
            kotlin.jvm.internal.r.g(openUrlConfigurations, "openUrlConfigurations");
            kotlin.jvm.internal.r.g(activityIntentFactory, "activityIntentFactory");
            kotlin.jvm.internal.r.g(actionIntentFactory, "actionIntentFactory");
            int hashCode = method.hashCode();
            if (hashCode == -1455867212) {
                if (method.equals(b9.h.J)) {
                    aVar = new b.a(openUrlConfigurations, actionIntentFactory);
                }
                aVar = new b.C0415b(method);
            } else if (hashCode != 109770977) {
                if (hashCode == 1224424441 && method.equals(b9.h.K)) {
                    aVar = new b.d(openUrlConfigurations, activityIntentFactory);
                }
                aVar = new b.C0415b(method);
            } else {
                if (method.equals(b9.h.U)) {
                    aVar = new b.c(openUrlConfigurations, activityIntentFactory);
                }
                aVar = new b.C0415b(method);
            }
            this.f27354a = aVar;
        }
    }

    /* loaded from: classes4.dex */
    public interface b {

        /* loaded from: classes4.dex */
        public static final class a implements b {

            /* renamed from: a  reason: collision with root package name */
            private final vo f27355a;

            /* renamed from: b  reason: collision with root package name */
            private final com.ironsource.g f27356b;

            public a(vo configurations, com.ironsource.g intentFactory) {
                kotlin.jvm.internal.r.g(configurations, "configurations");
                kotlin.jvm.internal.r.g(intentFactory, "intentFactory");
                this.f27355a = configurations;
                this.f27356b = intentFactory;
            }

            @Override // com.ironsource.sdk.controller.p.b
            public c a(Context context, uo openUrl) {
                boolean z10;
                kotlin.jvm.internal.r.g(context, "context");
                kotlin.jvm.internal.r.g(openUrl, "openUrl");
                if (TextUtils.isEmpty(openUrl.d())) {
                    return new c.a("url is empty");
                }
                Intent a10 = this.f27356b.a();
                a10.setData(Uri.parse(openUrl.d()));
                String c10 = openUrl.c();
                if (c10 != null && c10.length() != 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    a10 = a10.setPackage(openUrl.c());
                    kotlin.jvm.internal.r.f(a10, "this.setPackage(openUrl.packageName)");
                }
                if (!(context instanceof Activity)) {
                    a10 = a10.addFlags(this.f27355a.c());
                }
                kotlin.jvm.internal.r.f(a10, "intentFactory\n          …ations.flags) else this }");
                context.startActivity(a10);
                return c.b.f27363a;
            }
        }

        /* renamed from: com.ironsource.sdk.controller.p$b$b  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0415b implements b {

            /* renamed from: a  reason: collision with root package name */
            private final String f27357a;

            public C0415b(String method) {
                kotlin.jvm.internal.r.g(method, "method");
                this.f27357a = method;
            }

            @Override // com.ironsource.sdk.controller.p.b
            public c a(Context context, uo openUrl) {
                kotlin.jvm.internal.r.g(context, "context");
                kotlin.jvm.internal.r.g(openUrl, "openUrl");
                return new c.a("method " + this.f27357a + " is unsupported");
            }
        }

        /* loaded from: classes4.dex */
        public static final class c implements b {

            /* renamed from: a  reason: collision with root package name */
            private final vo f27358a;

            /* renamed from: b  reason: collision with root package name */
            private final com.ironsource.h f27359b;

            public c(vo configurations, com.ironsource.h intentFactory) {
                kotlin.jvm.internal.r.g(configurations, "configurations");
                kotlin.jvm.internal.r.g(intentFactory, "intentFactory");
                this.f27358a = configurations;
                this.f27359b = intentFactory;
            }

            @Override // com.ironsource.sdk.controller.p.b
            public c a(Context context, uo openUrl) {
                kotlin.jvm.internal.r.g(context, "context");
                kotlin.jvm.internal.r.g(openUrl, "openUrl");
                context.startActivity(new OpenUrlActivity.e(this.f27359b).a(this.f27358a.c()).a(openUrl.d()).b(true).c(true).a(context));
                return c.b.f27363a;
            }
        }

        /* loaded from: classes4.dex */
        public static final class d implements b {

            /* renamed from: a  reason: collision with root package name */
            private final vo f27360a;

            /* renamed from: b  reason: collision with root package name */
            private final com.ironsource.h f27361b;

            public d(vo configurations, com.ironsource.h intentFactory) {
                kotlin.jvm.internal.r.g(configurations, "configurations");
                kotlin.jvm.internal.r.g(intentFactory, "intentFactory");
                this.f27360a = configurations;
                this.f27361b = intentFactory;
            }

            @Override // com.ironsource.sdk.controller.p.b
            public c a(Context context, uo openUrl) {
                kotlin.jvm.internal.r.g(context, "context");
                kotlin.jvm.internal.r.g(openUrl, "openUrl");
                context.startActivity(new OpenUrlActivity.e(this.f27361b).a(this.f27360a.c()).a(openUrl.d()).a(this.f27360a.d()).b(true).a(context));
                return c.b.f27363a;
            }
        }

        c a(Context context, uo uoVar);
    }

    /* loaded from: classes4.dex */
    public static abstract class c {

        /* loaded from: classes4.dex */
        public static final class a extends c {

            /* renamed from: a  reason: collision with root package name */
            private final String f27362a;

            public a() {
                this(null, 1, null);
            }

            public static /* synthetic */ a a(a aVar, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = aVar.f27362a;
                }
                return aVar.a(str);
            }

            public final String b() {
                return this.f27362a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof a) && kotlin.jvm.internal.r.b(this.f27362a, ((a) obj).f27362a)) {
                    return true;
                }
                return false;
            }

            public int hashCode() {
                return this.f27362a.hashCode();
            }

            public String toString() {
                return "Error(errorMessage=" + this.f27362a + ')';
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String errorMessage) {
                super(null);
                kotlin.jvm.internal.r.g(errorMessage, "errorMessage");
                this.f27362a = errorMessage;
            }

            public final a a(String errorMessage) {
                kotlin.jvm.internal.r.g(errorMessage, "errorMessage");
                return new a(errorMessage);
            }

            public /* synthetic */ a(String str, int i10, kotlin.jvm.internal.j jVar) {
                this((i10 & 1) != 0 ? "" : str);
            }

            public final String a() {
                return this.f27362a;
            }
        }

        /* loaded from: classes4.dex */
        public static final class b extends c {

            /* renamed from: a  reason: collision with root package name */
            public static final b f27363a = new b();

            private b() {
                super(null);
            }
        }

        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    c a(Context context, uo uoVar);
}
