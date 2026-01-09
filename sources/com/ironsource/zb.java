package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.q9;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class zb {

    /* renamed from: e  reason: collision with root package name */
    static final String f28630e = "euid";

    /* renamed from: f  reason: collision with root package name */
    static final String f28631f = "esat";

    /* renamed from: g  reason: collision with root package name */
    static final String f28632g = "esfr";

    /* renamed from: h  reason: collision with root package name */
    static final int f28633h = 1;

    /* renamed from: a  reason: collision with root package name */
    private int f28634a;

    /* renamed from: b  reason: collision with root package name */
    private long f28635b;

    /* renamed from: c  reason: collision with root package name */
    private int f28636c;

    /* renamed from: d  reason: collision with root package name */
    private final JSONObject f28637d;

    public zb(int i10, long j10, String str) {
        this(i10, j10, new JSONObject(str));
    }

    public String a() {
        return this.f28637d.toString();
    }

    public JSONObject b() {
        return this.f28637d;
    }

    public int c() {
        return this.f28634a;
    }

    public long d() {
        return this.f28635b;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        zb zbVar = (zb) obj;
        if (this.f28634a != zbVar.f28634a || this.f28635b != zbVar.f28635b || this.f28636c != zbVar.f28636c || !yk.a(this.f28637d, zbVar.f28637d)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f28634a) * 31) + Long.hashCode(this.f28635b)) * 31) + this.f28637d.toString().hashCode()) * 31) + this.f28636c;
    }

    public String toString() {
        return ("{\"eventId\":" + c() + ",\"timestamp\":" + d() + SchemaConstants.SEPARATOR_COMMA + a().substring(1) + "}").replace(SchemaConstants.SEPARATOR_COMMA, "\n");
    }

    public zb(int i10, long j10, JSONObject jSONObject) {
        this.f28636c = 1;
        this.f28634a = i10;
        this.f28635b = j10;
        jSONObject = jSONObject == null ? new JSONObject() : jSONObject;
        this.f28637d = jSONObject;
        if (!jSONObject.has(f28630e)) {
            a(f28630e, UUID.randomUUID().toString());
        }
        if (jSONObject.has(f28631f)) {
            this.f28636c = jSONObject.optInt(f28631f, 1);
        } else {
            a(f28631f, Integer.valueOf(this.f28636c));
        }
    }

    public void a(int i10) {
        this.f28634a = i10;
    }

    public zb(int i10, JSONObject jSONObject) {
        this(i10, new q9.a().a(), jSONObject);
    }

    public void a(String str) {
        a(f28632g, str);
        int i10 = this.f28636c + 1;
        this.f28636c = i10;
        a(f28631f, Integer.valueOf(i10));
    }

    public void a(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        try {
            this.f28637d.put(str, obj);
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }
}
