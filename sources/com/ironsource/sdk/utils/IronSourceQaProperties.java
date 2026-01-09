package com.ironsource.sdk.utils;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class IronSourceQaProperties {

    /* renamed from: a  reason: collision with root package name */
    private static IronSourceQaProperties f27557a;

    /* renamed from: b  reason: collision with root package name */
    private static Map<String, String> f27558b = new HashMap();

    private IronSourceQaProperties() {
    }

    public static IronSourceQaProperties getInstance() {
        if (f27557a == null) {
            f27557a = new IronSourceQaProperties();
        }
        return f27557a;
    }

    public static boolean isInitialized() {
        if (f27557a != null) {
            return true;
        }
        return false;
    }

    public Map<String, String> getParameters() {
        return f27558b;
    }

    public void setQaParameter(String str, String str2) {
        if (str != null && str2 != null) {
            f27558b.put(str, str2);
        }
    }
}
