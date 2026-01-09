package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class mk extends e {

    /* renamed from: i  reason: collision with root package name */
    private final String f26125i = "https://o-sdk.mediation.unity3d.com/mediation?adUnit=2";

    /* renamed from: j  reason: collision with root package name */
    private final String f26126j = "super.dwh.mediation_events";

    /* renamed from: k  reason: collision with root package name */
    private final String f26127k = cc.Q;

    /* renamed from: l  reason: collision with root package name */
    private final String f26128l = "data";

    /* JADX INFO: Access modifiers changed from: package-private */
    public mk(int i10) {
        this.f24051g = i10;
    }

    @Override // com.ironsource.e
    public String a() {
        return "https://o-sdk.mediation.unity3d.com/mediation?adUnit=2";
    }

    @Override // com.ironsource.e
    public String c() {
        return "ironbeast";
    }

    @Override // com.ironsource.e
    public String a(ArrayList<zb> arrayList, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.f24050f = jSONObject;
        try {
            JSONArray jSONArray = new JSONArray();
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<zb> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    JSONObject a10 = a(it2.next());
                    if (a10 != null) {
                        jSONArray.put(a10);
                    }
                }
            }
            jSONObject2.put(cc.Q, "super.dwh.mediation_events");
            jSONObject2.put("data", a(jSONArray));
            return jSONObject2.toString();
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            return "";
        }
    }
}
