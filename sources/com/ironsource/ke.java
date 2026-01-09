package com.ironsource;

import android.content.Context;
import com.ironsource.environment.ContextProvider;
import com.ironsource.ge;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class ke {

    /* renamed from: a  reason: collision with root package name */
    private static final String f25043a = "adunit_data";

    public void a(Context context) {
        he.b().c(context);
    }

    public void a(String str, ge.a aVar) {
        JSONObject optJSONObject;
        try {
            String name = aVar.name();
            he b10 = he.b();
            JSONObject optJSONObject2 = b10.b(ContextProvider.getInstance().getApplicationContext()).optJSONObject(f25043a);
            if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject(name)) == null || optJSONObject.remove(str) == null) {
                return;
            }
            b10.b(f25043a, optJSONObject2.put(name, optJSONObject));
        } catch (JSONException e10) {
            o9.d().a(e10);
        }
    }

    public void a(String str, Object obj) {
        he.b().b(str, obj);
    }

    public void a(String str, Object obj, ge.a aVar) {
        try {
            String name = aVar.name();
            he b10 = he.b();
            JSONObject optJSONObject = b10.b(ContextProvider.getInstance().getApplicationContext()).optJSONObject(f25043a);
            if (optJSONObject == null) {
                b10.b(f25043a, new JSONObject().put(name, new JSONObject().put(str, obj)));
                return;
            }
            JSONObject optJSONObject2 = optJSONObject.optJSONObject(name);
            if (optJSONObject2 == null) {
                b10.b(f25043a, optJSONObject.put(name, new JSONObject().put(str, obj)));
            } else {
                b10.b(f25043a, optJSONObject.put(name, optJSONObject2.put(str, obj)));
            }
        } catch (JSONException e10) {
            o9.d().a(e10);
        }
    }

    public void a(String str, JSONObject jSONObject) {
        he.b().a(str, jSONObject);
    }

    public void a(Map<String, Object> map) {
        he.b().a(map);
    }
}
