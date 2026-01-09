package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class tj {

    /* renamed from: a  reason: collision with root package name */
    private String f27808a;

    /* renamed from: e  reason: collision with root package name */
    private String f27812e;

    /* renamed from: f  reason: collision with root package name */
    private Map<String, String> f27813f;

    /* renamed from: g  reason: collision with root package name */
    private final jo f27814g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f27815h;

    /* renamed from: b  reason: collision with root package name */
    private boolean f27809b = false;

    /* renamed from: c  reason: collision with root package name */
    private boolean f27810c = false;

    /* renamed from: d  reason: collision with root package name */
    private ug f27811d = null;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f27816i = false;

    /* renamed from: j  reason: collision with root package name */
    protected String f27817j = null;

    public tj(String str, jo joVar) {
        this.f27808a = SDKUtils.requireNonEmptyOrNull(str, "Instance name can't be null");
        this.f27814g = (jo) SDKUtils.requireNonNull(joVar, "AdListener name can't be null");
    }

    public sj a() {
        return new sj(b(), this.f27808a, this.f27809b, this.f27810c, this.f27815h, this.f27816i, this.f27817j, this.f27813f, this.f27814g, this.f27811d);
    }

    public tj b(String str) {
        this.f27817j = str;
        return this;
    }

    public tj c() {
        this.f27809b = true;
        return this;
    }

    public tj a(ug ugVar) {
        this.f27811d = ugVar;
        return this;
    }

    public tj b(boolean z10) {
        this.f27816i = z10;
        return this;
    }

    public tj c(boolean z10) {
        this.f27815h = z10;
        return this;
    }

    public tj a(String str) {
        this.f27812e = str;
        return this;
    }

    public String b() {
        String str = this.f27812e;
        if (str != null) {
            return str;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.f27808a);
            jSONObject.put("rewarded", this.f27809b);
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return (this.f27810c || this.f27815h) ? dk.a() : dk.a(jSONObject);
    }

    public tj a(Map<String, String> map) {
        this.f27813f = map;
        return this;
    }

    public tj a(boolean z10) {
        this.f27810c = z10;
        return this;
    }
}
