package com.ironsource;

import java.util.Map;
/* loaded from: classes4.dex */
public interface ca {
    static /* synthetic */ String a(ca caVar, String str, String str2, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            return caVar.getString(str, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getString");
    }

    void a(String str);

    void a(String str, String str2);

    Map<String, ?> allData();

    String getString(String str, String str2);
}
