package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class xo extends e {

    /* renamed from: i  reason: collision with root package name */
    private final String f28396i = lp.f25210a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public xo(int i10) {
        this.f24051g = i10;
    }

    @Override // com.ironsource.e
    public String a() {
        return lp.f25210a;
    }

    @Override // com.ironsource.e
    public String c() {
        return "outcome";
    }

    @Override // com.ironsource.e
    public String a(ArrayList<zb> arrayList, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.f24050f = jSONObject;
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
        return a(jSONArray);
    }
}
