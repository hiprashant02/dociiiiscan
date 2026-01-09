package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class m1 {

    /* renamed from: a  reason: collision with root package name */
    private IronSource.AD_UNIT f25237a;

    /* renamed from: b  reason: collision with root package name */
    private String f25238b;

    /* renamed from: c  reason: collision with root package name */
    private NetworkSettings f25239c;

    /* renamed from: d  reason: collision with root package name */
    private int f25240d;

    /* renamed from: e  reason: collision with root package name */
    private int f25241e;

    /* renamed from: f  reason: collision with root package name */
    private JSONObject f25242f;

    /* renamed from: g  reason: collision with root package name */
    private String f25243g;

    /* renamed from: h  reason: collision with root package name */
    private int f25244h;

    /* renamed from: i  reason: collision with root package name */
    private String f25245i;

    public m1(IronSource.AD_UNIT ad_unit, String str, int i10, JSONObject jSONObject, String str2, int i11, String str3, NetworkSettings networkSettings, int i12) {
        this.f25237a = ad_unit;
        this.f25238b = str;
        this.f25241e = i10;
        this.f25242f = jSONObject;
        this.f25243g = str2;
        this.f25244h = i11;
        this.f25245i = str3;
        this.f25239c = networkSettings;
        this.f25240d = i12;
    }

    public IronSource.AD_UNIT a() {
        return this.f25237a;
    }

    public String b() {
        return this.f25245i;
    }

    public String c() {
        return this.f25243g;
    }

    public int d() {
        return this.f25244h;
    }

    public JSONObject e() {
        return this.f25242f;
    }

    public int f() {
        return this.f25240d;
    }

    public NetworkSettings g() {
        return this.f25239c;
    }

    public int h() {
        return this.f25241e;
    }

    public String i() {
        return this.f25238b;
    }
}
