package com.bytedance.sdk.component.Ry;

import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONObject;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class jC {
    private AC Ry;

    private jC(AC ac2) {
        this.Ry = ac2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static jC Ry(AC ac2) {
        return new jC(ac2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> T Ry(String str, Type type) {
        Ry(str);
        if (!type.equals(JSONObject.class) && (!(type instanceof Class) || !JSONObject.class.isAssignableFrom((Class) type))) {
            return (T) this.Ry.Ry(str, type);
        }
        return (T) new JSONObject(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> String Ry(T t10) {
        String obj;
        if (t10 == null) {
            return "{}";
        }
        if (!(t10 instanceof JSONObject) && !(t10 instanceof JSONArray)) {
            obj = this.Ry.Ry(t10);
        } else {
            obj = t10.toString();
        }
        Ry(obj);
        return obj;
    }

    private static void Ry(String str) {
        if (str.startsWith("{") && str.endsWith("}")) {
            return;
        }
        QM.Ry(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(str)));
    }
}
