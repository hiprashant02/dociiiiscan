package com.microsoft.identity.common.java.util;

import com.google.gson.Gson;
import com.google.gson.reflect.a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class HeaderSerializationUtil {
    public static HashMap<String, List<String>> fromJson(@NonNull String str) {
        if (str != null) {
            return (HashMap) new Gson().p(str, a.getParameterized(HashMap.class, String.class, a.getParameterized(List.class, String.class).getRawType()).getType());
        }
        throw new NullPointerException("jsonIn is marked non-null but is null");
    }

    public static String toJson(@NonNull Map<String, List<String>> map) {
        if (map != null) {
            return new Gson().x(map);
        }
        throw new NullPointerException("headersIn is marked non-null but is null");
    }
}
