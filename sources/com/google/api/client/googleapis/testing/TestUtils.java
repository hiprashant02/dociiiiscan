package com.google.api.client.googleapis.testing;

import com.google.common.base.r;
import com.google.common.collect.n;
import com.ironsource.cc;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public final class TestUtils {
    private static final String UTF_8 = "UTF-8";

    private TestUtils() {
    }

    public static Map<String, String> parseQuery(String str) {
        HashMap hashMap = new HashMap();
        for (String str2 : r.e('&').g(str)) {
            ArrayList g10 = n.g(r.e(cc.T).g(str2));
            if (g10.size() == 2) {
                hashMap.put(URLDecoder.decode((String) g10.get(0), "UTF-8"), URLDecoder.decode((String) g10.get(1), "UTF-8"));
            } else {
                throw new IOException("Invalid Query String");
            }
        }
        return hashMap;
    }
}
