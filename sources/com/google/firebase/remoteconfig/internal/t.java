package com.google.firebase.remoteconfig.internal;

import android.os.Bundle;
import com.box.androidsdk.content.models.BoxGroup;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* compiled from: Personalization.java */
/* loaded from: classes2.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    private final ad.b<bc.a> f19830a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, String> f19831b = Collections.synchronizedMap(new HashMap());

    public t(ad.b<bc.a> bVar) {
        this.f19830a = bVar;
    }

    public void a(String str, g gVar) {
        JSONObject optJSONObject;
        bc.a aVar = this.f19830a.get();
        if (aVar == null) {
            return;
        }
        JSONObject h10 = gVar.h();
        if (h10.length() < 1) {
            return;
        }
        JSONObject f10 = gVar.f();
        if (f10.length() < 1 || (optJSONObject = h10.optJSONObject(str)) == null) {
            return;
        }
        String optString = optJSONObject.optString("choiceId");
        if (optString.isEmpty()) {
            return;
        }
        synchronized (this.f19831b) {
            if (optString.equals(this.f19831b.get(str))) {
                return;
            }
            this.f19831b.put(str, optString);
            Bundle bundle = new Bundle();
            bundle.putString("arm_key", str);
            bundle.putString("arm_value", f10.optString(str));
            bundle.putString("personalization_id", optJSONObject.optString("personalizationId"));
            bundle.putInt("arm_index", optJSONObject.optInt("armIndex", -1));
            bundle.putString(BoxGroup.TYPE, optJSONObject.optString(BoxGroup.TYPE));
            aVar.b("fp", "personalization_assignment", bundle);
            Bundle bundle2 = new Bundle();
            bundle2.putString("_fpid", optString);
            aVar.b("fp", "_fpc", bundle2);
        }
    }
}
