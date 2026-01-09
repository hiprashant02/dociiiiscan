package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class c3 {

    /* renamed from: a  reason: collision with root package name */
    private NetworkSettings f23786a;

    /* renamed from: b  reason: collision with root package name */
    private JSONObject f23787b;

    /* renamed from: c  reason: collision with root package name */
    private IronSource.AD_UNIT f23788c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f23789d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f23790e;

    /* renamed from: f  reason: collision with root package name */
    private int f23791f;

    /* renamed from: g  reason: collision with root package name */
    private int f23792g;

    public c3(NetworkSettings networkSettings, JSONObject jSONObject, IronSource.AD_UNIT ad_unit) {
        boolean z10;
        this.f23786a = networkSettings;
        this.f23787b = jSONObject;
        int optInt = jSONObject.optInt("instanceType");
        this.f23791f = optInt;
        if (optInt == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f23789d = z10;
        this.f23790e = jSONObject.optBoolean(IronSourceConstants.EARLY_INIT_FIELD);
        this.f23792g = jSONObject.optInt("maxAdsPerSession", 99);
        this.f23788c = ad_unit;
    }

    public String a() {
        return this.f23786a.getAdSourceNameForEvents();
    }

    public IronSource.AD_UNIT b() {
        return this.f23788c;
    }

    public JSONObject c() {
        return this.f23787b;
    }

    public int d() {
        return this.f23791f;
    }

    public int e() {
        return this.f23792g;
    }

    public String f() {
        return this.f23786a.getProviderName();
    }

    public String g() {
        return this.f23786a.getProviderTypeForReflection();
    }

    public NetworkSettings h() {
        return this.f23786a;
    }

    public String i() {
        return this.f23786a.getSubProviderId();
    }

    public boolean j() {
        return this.f23789d;
    }

    public boolean k() {
        return this.f23790e;
    }
}
