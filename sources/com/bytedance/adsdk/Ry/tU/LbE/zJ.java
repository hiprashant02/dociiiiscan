package com.bytedance.adsdk.Ry.tU.LbE;

import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public enum zJ implements QlQ {
    QUESTION(MsalUtils.QUERY_STRING_SYMBOL, 0),
    COLON(":", 0),
    DOUBLE_AMP("&&", 1),
    DOUBLE_BAR("||", 1),
    EQ("==", 2),
    GT(">", 2),
    LT("<", 2),
    LT_EQ("<=", 2),
    GT_EQ(">=", 2),
    NOT_EQ("!=", 2),
    PLUS("+", 3),
    MINUS(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR, 3),
    MULTI("*", 4),
    DIVISION("/", 4),
    MOD("%", 4);
    
    private final String ACI;
    private final int vv;
    private static final Map<String, zJ> pjf = new HashMap(128);
    private static final Set<zJ> FtF = new HashSet();

    static {
        zJ[] values;
        for (zJ zJVar : values()) {
            pjf.put(zJVar.Ry(), zJVar);
            FtF.add(zJVar);
        }
    }

    zJ(String str, int i10) {
        this.ACI = str;
        this.vv = i10;
    }

    public static zJ Ry(String str) {
        return pjf.get(str);
    }

    public int tU() {
        return this.vv;
    }

    public static boolean Ry(QlQ qlQ) {
        return qlQ instanceof zJ;
    }

    public String Ry() {
        return this.ACI;
    }
}
