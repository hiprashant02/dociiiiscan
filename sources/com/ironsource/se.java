package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class se implements oe {

    /* renamed from: a  reason: collision with root package name */
    private final JSONObject f27572a;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: b  reason: collision with root package name */
        public static final boolean f27574b = false;

        /* renamed from: d  reason: collision with root package name */
        public static final int f27576d = 24;

        /* renamed from: a  reason: collision with root package name */
        public static final a f27573a = new a();

        /* renamed from: c  reason: collision with root package name */
        private static final int f27575c = te.SendEvent.b();

        private a() {
        }

        public final int a() {
            return f27575c;
        }
    }

    public se(JSONObject jSONObject) {
        this.f27572a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    @Override // com.ironsource.oe
    public long a() {
        return this.f27572a.optInt(f4.f24321f, 24) * 1000;
    }

    @Override // com.ironsource.oe
    public te b() {
        return te.f27765b.a(this.f27572a.optInt("strategy", a.f27573a.a()));
    }

    @Override // com.ironsource.tc
    public boolean c() {
        return this.f27572a.optBoolean(com.ironsource.mediationsdk.metadata.a.f25795j, false);
    }
}
