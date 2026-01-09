package com.inmobi.media;

import java.util.Iterator;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class Bc extends kotlin.jvm.internal.s implements jk.p {

    /* renamed from: a  reason: collision with root package name */
    public static final Bc f21336a = new Bc();

    public Bc() {
        super(2);
    }

    @Override // jk.p
    public final Object invoke(Object obj, Object obj2) {
        JSONObject param = (JSONObject) obj;
        int intValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.r.g(param, "param");
        Iterator<String> keys = param.keys();
        kotlin.jvm.internal.r.f(keys, "keys(...)");
        boolean z10 = true;
        while (keys.hasNext()) {
            if (param.getInt(keys.next()) < intValue) {
                z10 = false;
            }
        }
        return Boolean.valueOf(z10);
    }
}
