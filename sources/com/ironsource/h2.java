package com.ironsource;

import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class h2 implements gt<JSONObject>, et<f2> {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, vn> f24623a = new LinkedHashMap();

    @Override // com.ironsource.xe
    /* renamed from: b */
    public JSONObject a(ft mode) {
        String P0;
        kotlin.jvm.internal.r.g(mode, "mode");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, vn> entry : this.f24623a.entrySet()) {
            String key = entry.getKey();
            JSONObject a10 = entry.getValue().a(mode);
            if (a10.length() > 0) {
                P0 = kotlin.text.x.P0(key, "_", null, 2, null);
                jSONObject.put(P0, a10);
            }
        }
        return jSONObject;
    }

    @Override // com.ironsource.et
    public void a(f2 record) {
        kotlin.jvm.internal.r.g(record, "record");
        String d10 = record.d();
        Map<String, vn> map = this.f24623a;
        vn vnVar = map.get(d10);
        if (vnVar == null) {
            vnVar = new vn();
            map.put(d10, vnVar);
        }
        vnVar.a(record.a(new g2()));
    }
}
