package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public interface v0 {

    /* loaded from: classes4.dex */
    public static final class a implements v0 {

        /* renamed from: a  reason: collision with root package name */
        private final JSONObject f28015a;

        public a(JSONObject applicationConfig) {
            kotlin.jvm.internal.r.g(applicationConfig, "applicationConfig");
            this.f28015a = applicationConfig;
        }

        @Override // com.ironsource.v0
        public JSONObject a() {
            JSONObject optJSONObject = this.f28015a.optJSONObject("controllerConfig");
            if (optJSONObject == null) {
                return new JSONObject();
            }
            return optJSONObject;
        }

        @Override // com.ironsource.v0
        public int b() {
            int optInt = this.f28015a.optInt("debugMode", 0);
            if (this.f28015a.optBoolean(b.f28020e, false)) {
                return 3;
            }
            return optInt;
        }

        @Override // com.ironsource.v0
        public String c() {
            String optString = this.f28015a.optString("controllerUrl");
            if (optString == null) {
                return "";
            }
            return optString;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final b f28016a = new b();

        /* renamed from: b  reason: collision with root package name */
        public static final String f28017b = "controllerUrl";

        /* renamed from: c  reason: collision with root package name */
        public static final String f28018c = "controllerConfig";

        /* renamed from: d  reason: collision with root package name */
        public static final String f28019d = "debugMode";

        /* renamed from: e  reason: collision with root package name */
        public static final String f28020e = "adptDebugMode";

        private b() {
        }
    }

    JSONObject a();

    int b();

    String c();
}
