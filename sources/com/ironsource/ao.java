package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.mediation.LevelPlay;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class ao {

    /* renamed from: a  reason: collision with root package name */
    private final String f23326a;

    /* renamed from: b  reason: collision with root package name */
    private final String f23327b;

    /* renamed from: c  reason: collision with root package name */
    private final String f23328c;

    /* renamed from: d  reason: collision with root package name */
    private final String f23329d;

    /* renamed from: e  reason: collision with root package name */
    private final String f23330e;

    /* renamed from: f  reason: collision with root package name */
    private final JSONObject f23331f;

    /* renamed from: g  reason: collision with root package name */
    private final Map<String, JSONObject> f23332g;

    /* renamed from: h  reason: collision with root package name */
    private final String f23333h;

    /* renamed from: i  reason: collision with root package name */
    private final String f23334i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f23335j;

    /* renamed from: k  reason: collision with root package name */
    private ao f23336k;

    /* renamed from: l  reason: collision with root package name */
    private final xj.j f23337l;

    /* loaded from: classes4.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<NetworkSettings> {
        a() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final NetworkSettings invoke() {
            JSONObject jSONObject;
            JSONObject jSONObject2;
            JSONObject jSONObject3;
            JSONObject jSONObject4;
            String j10 = ao.this.j();
            String l10 = ao.this.l();
            String h10 = ao.this.h();
            String k10 = ao.this.k();
            JSONObject c10 = ao.this.c();
            ao aoVar = ao.this.f23336k;
            JSONObject jSONObject5 = null;
            if (aoVar != null) {
                jSONObject = aoVar.c();
            } else {
                jSONObject = null;
            }
            JSONObject mergeJsons = IronSourceUtils.mergeJsons(c10, jSONObject);
            JSONObject m10 = ao.this.m();
            ao aoVar2 = ao.this.f23336k;
            if (aoVar2 != null) {
                jSONObject2 = aoVar2.m();
            } else {
                jSONObject2 = null;
            }
            JSONObject mergeJsons2 = IronSourceUtils.mergeJsons(m10, jSONObject2);
            JSONObject e10 = ao.this.e();
            ao aoVar3 = ao.this.f23336k;
            if (aoVar3 != null) {
                jSONObject3 = aoVar3.e();
            } else {
                jSONObject3 = null;
            }
            JSONObject mergeJsons3 = IronSourceUtils.mergeJsons(e10, jSONObject3);
            JSONObject d10 = ao.this.d();
            ao aoVar4 = ao.this.f23336k;
            if (aoVar4 != null) {
                jSONObject4 = aoVar4.d();
            } else {
                jSONObject4 = null;
            }
            JSONObject mergeJsons4 = IronSourceUtils.mergeJsons(d10, jSONObject4);
            JSONObject g10 = ao.this.g();
            ao aoVar5 = ao.this.f23336k;
            if (aoVar5 != null) {
                jSONObject5 = aoVar5.g();
            }
            NetworkSettings networkSettings = new NetworkSettings(j10, l10, h10, k10, mergeJsons, mergeJsons2, mergeJsons3, mergeJsons4, IronSourceUtils.mergeJsons(g10, jSONObject5));
            networkSettings.setIsMultipleInstances(ao.this.o());
            networkSettings.setSubProviderId(ao.this.n());
            networkSettings.setAdSourceNameForEvents(ao.this.b());
            return networkSettings;
        }
    }

    public ao(String providerName, JSONObject networkSettings) {
        String str;
        int t10;
        int d10;
        int b10;
        xj.j a10;
        JSONObject jSONObject;
        kotlin.jvm.internal.r.g(providerName, "providerName");
        kotlin.jvm.internal.r.g(networkSettings, "networkSettings");
        this.f23326a = providerName;
        this.f23327b = providerName;
        String optString = networkSettings.optString(bo.f23751d, providerName);
        kotlin.jvm.internal.r.f(optString, "networkSettings.optStrin…,\n          providerName)");
        this.f23328c = optString;
        String optString2 = networkSettings.optString(bo.f23752e, optString);
        kotlin.jvm.internal.r.f(optString2, "networkSettings.optStrin…roviderTypeForReflection)");
        this.f23329d = optString2;
        Object opt = networkSettings.opt(bo.f23753f);
        if (opt instanceof String) {
            str = (String) opt;
        } else {
            str = null;
        }
        this.f23330e = str;
        this.f23331f = networkSettings.optJSONObject("application");
        LevelPlay.AdFormat[] values = LevelPlay.AdFormat.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (LevelPlay.AdFormat adFormat : values) {
            arrayList.add(wt.a(adFormat));
        }
        t10 = yj.s.t(arrayList, 10);
        d10 = yj.l0.d(t10);
        b10 = ok.g.b(d10, 16);
        LinkedHashMap linkedHashMap = new LinkedHashMap(b10);
        for (Object obj : arrayList) {
            String str2 = (String) obj;
            JSONObject optJSONObject = networkSettings.optJSONObject("adFormats");
            if (optJSONObject != null) {
                jSONObject = optJSONObject.optJSONObject(str2);
            } else {
                jSONObject = null;
            }
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            linkedHashMap.put(obj, jSONObject);
        }
        this.f23332g = linkedHashMap;
        String optString3 = networkSettings.optString("spId", "0");
        kotlin.jvm.internal.r.f(optString3, "networkSettings.optStrin…B_PROVIDER_ID_FIELD, \"0\")");
        this.f23333h = optString3;
        String optString4 = networkSettings.optString(bo.f23748a);
        kotlin.jvm.internal.r.f(optString4, "networkSettings.optString(AD_SOURCE_NAME_FIELD)");
        this.f23334i = optString4;
        this.f23335j = networkSettings.optBoolean(bo.f23750c, false);
        a10 = xj.l.a(new a());
        this.f23337l = a10;
    }

    public final String b() {
        return this.f23334i;
    }

    public final JSONObject c() {
        return this.f23331f;
    }

    public final JSONObject d() {
        JSONObject mergeJsons = IronSourceUtils.mergeJsons(this.f23332g.get("banner"), this.f23331f);
        kotlin.jvm.internal.r.f(mergeJsons, "mergeJsons(\n            …EY], applicationSettings)");
        return mergeJsons;
    }

    public final JSONObject e() {
        JSONObject mergeJsons = IronSourceUtils.mergeJsons(this.f23332g.get("interstitial"), this.f23331f);
        kotlin.jvm.internal.r.f(mergeJsons, "mergeJsons(\n            …EY], applicationSettings)");
        return mergeJsons;
    }

    public final NetworkSettings f() {
        return (NetworkSettings) this.f23337l.getValue();
    }

    public final JSONObject g() {
        JSONObject mergeJsons = IronSourceUtils.mergeJsons(this.f23332g.get("nativeAd"), this.f23331f);
        kotlin.jvm.internal.r.f(mergeJsons, "mergeJsons(\n            …EY], applicationSettings)");
        return mergeJsons;
    }

    public final String h() {
        return this.f23329d;
    }

    public final String i() {
        return this.f23327b;
    }

    public final String j() {
        return this.f23326a;
    }

    public final String k() {
        return this.f23330e;
    }

    public final String l() {
        return this.f23328c;
    }

    public final JSONObject m() {
        JSONObject mergeJsons = IronSourceUtils.mergeJsons(this.f23332g.get("rewarded"), this.f23331f);
        kotlin.jvm.internal.r.f(mergeJsons, "mergeJsons(\n            …     applicationSettings)");
        return mergeJsons;
    }

    public final String n() {
        return this.f23333h;
    }

    public final boolean o() {
        return this.f23335j;
    }

    public final Map<String, JSONObject> a() {
        return this.f23332g;
    }

    public final void b(ao aoVar) {
        this.f23336k = aoVar;
    }
}
