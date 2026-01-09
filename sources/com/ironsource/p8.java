package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class p8 implements tc {

    /* renamed from: a  reason: collision with root package name */
    private final JSONObject f26618a;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f26619a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final boolean f26620b = false;

        private a() {
        }
    }

    public p8(JSONObject jSONObject) {
        this.f26618a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    @Override // com.ironsource.tc
    public boolean c() {
        return this.f26618a.optBoolean("clickCheck", false);
    }
}
