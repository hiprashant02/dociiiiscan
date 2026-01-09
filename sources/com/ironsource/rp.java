package com.ironsource;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class rp implements d2 {

    /* renamed from: a  reason: collision with root package name */
    private final String f26947a;

    public rp(String placementName) {
        kotlin.jvm.internal.r.g(placementName, "placementName");
        this.f26947a = placementName;
    }

    @Override // com.ironsource.d2
    public Map<String, Object> a(b2 b2Var) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", this.f26947a);
        return hashMap;
    }
}
