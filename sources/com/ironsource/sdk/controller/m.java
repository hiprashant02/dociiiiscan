package com.ironsource.sdk.controller;

import com.ironsource.fh;
/* loaded from: classes4.dex */
public interface m {

    /* loaded from: classes4.dex */
    public static final class a implements m {

        /* renamed from: a  reason: collision with root package name */
        private final String f27299a;

        /* renamed from: b  reason: collision with root package name */
        private final String f27300b;

        /* renamed from: c  reason: collision with root package name */
        private final String f27301c;

        /* renamed from: d  reason: collision with root package name */
        private final String f27302d;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(String funToCall) {
            this(funToCall, null, null, null, 14, null);
            kotlin.jvm.internal.r.g(funToCall, "funToCall");
        }

        @Override // com.ironsource.sdk.controller.m
        public String a() {
            boolean z10;
            boolean z11;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SSA_CORE.SDKController.runFunction('" + this.f27299a);
            String str = this.f27300b;
            boolean z12 = false;
            if (str != null && str.length() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                sb2.append("?parameters=" + this.f27300b);
            }
            String str2 = this.f27301c;
            if (str2 != null && str2.length() != 0) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (!z11) {
                sb2.append("','" + this.f27301c);
            }
            String str3 = this.f27302d;
            if (str3 == null || str3.length() == 0) {
                z12 = true;
            }
            if (!z12) {
                sb2.append("','" + this.f27302d);
            }
            sb2.append("');");
            String sb3 = sb2.toString();
            kotlin.jvm.internal.r.f(sb3, "StringBuilder().apply(builderAction).toString()");
            return sb3;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(String funToCall, String str) {
            this(funToCall, str, null, null, 12, null);
            kotlin.jvm.internal.r.g(funToCall, "funToCall");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(String funToCall, String str, String str2) {
            this(funToCall, str, str2, null, 8, null);
            kotlin.jvm.internal.r.g(funToCall, "funToCall");
        }

        public a(String funToCall, String str, String str2, String str3) {
            kotlin.jvm.internal.r.g(funToCall, "funToCall");
            this.f27299a = funToCall;
            this.f27300b = str;
            this.f27301c = str2;
            this.f27302d = str3;
        }

        public /* synthetic */ a(String str, String str2, String str3, String str4, int i10, kotlin.jvm.internal.j jVar) {
            this(str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements m {

        /* renamed from: a  reason: collision with root package name */
        private int f27303a;

        /* renamed from: b  reason: collision with root package name */
        private String f27304b;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(m jsMethod, int i10) {
            this(jsMethod.a(), i10);
            kotlin.jvm.internal.r.g(jsMethod, "jsMethod");
        }

        @Override // com.ironsource.sdk.controller.m
        public String a() {
            String str;
            if (this.f27303a == fh.d.MODE_0.a() || (this.f27303a >= fh.d.MODE_1.a() && this.f27303a <= fh.d.MODE_3.a())) {
                str = "console.log(\"JS exception: \" + JSON.stringify(e));";
            } else {
                str = "empty";
            }
            String str2 = "try{" + this.f27304b + "}catch(e){" + str + "}";
            kotlin.jvm.internal.r.f(str2, "StringBuilder()\n        …}\")\n          .toString()");
            return str2;
        }

        public b(String script, int i10) {
            kotlin.jvm.internal.r.g(script, "script");
            this.f27304b = script;
            this.f27303a = i10;
        }
    }

    String a();
}
