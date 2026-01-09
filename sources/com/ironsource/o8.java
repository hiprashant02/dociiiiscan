package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class o8 implements tc {

    /* renamed from: a  reason: collision with root package name */
    private final JSONObject f26488a;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f26489a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final boolean f26490b = false;

        /* renamed from: c  reason: collision with root package name */
        public static final String f26491c = "curlError";

        private a() {
        }
    }

    public o8(JSONObject jSONObject) {
        this.f26488a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    @Override // com.ironsource.tc
    public boolean c() {
        return this.f26488a.optBoolean("enabled", false);
    }

    public final boolean d() {
        return this.f26488a.optBoolean("closeActivity", true);
    }

    public final boolean e() {
        return this.f26488a.optBoolean("reportController", true);
    }
}
