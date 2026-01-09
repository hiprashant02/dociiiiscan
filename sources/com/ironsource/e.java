package com.ironsource;

import android.text.TextUtils;
import com.ironsource.da;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    private final String f24045a = "eventId";

    /* renamed from: b  reason: collision with root package name */
    private final String f24046b = da.a.f23979d;

    /* renamed from: c  reason: collision with root package name */
    private final String f24047c = "InterstitialEvents";

    /* renamed from: d  reason: collision with root package name */
    private final String f24048d = "events";

    /* renamed from: e  reason: collision with root package name */
    private final String f24049e = "events";

    /* renamed from: f  reason: collision with root package name */
    JSONObject f24050f;

    /* renamed from: g  reason: collision with root package name */
    int f24051g;

    /* renamed from: h  reason: collision with root package name */
    private String f24052h;

    private String a(int i10) {
        return i10 != 2 ? "events" : "InterstitialEvents";
    }

    protected abstract String a();

    public abstract String a(ArrayList<zb> arrayList, JSONObject jSONObject);

    /* JADX INFO: Access modifiers changed from: package-private */
    public String b() {
        if (TextUtils.isEmpty(this.f24052h)) {
            return a();
        }
        return this.f24052h;
    }

    public abstract String c();

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a(JSONArray jSONArray) {
        try {
            if (this.f24050f != null) {
                JSONObject jSONObject = new JSONObject(this.f24050f.toString());
                jSONObject.put(da.a.f23979d, IronSourceUtils.getTimestamp());
                jSONObject.put(a(this.f24051g), jSONArray);
                return jSONObject.toString();
            }
        } catch (Exception e10) {
            o9.d().a(e10);
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONObject a(zb zbVar) {
        try {
            String a10 = zbVar.a();
            JSONObject jSONObject = !TextUtils.isEmpty(a10) ? new JSONObject(a10) : new JSONObject();
            jSONObject.put("eventId", zbVar.c());
            jSONObject.put(da.a.f23979d, zbVar.d());
            return jSONObject;
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        this.f24052h = str;
    }
}
