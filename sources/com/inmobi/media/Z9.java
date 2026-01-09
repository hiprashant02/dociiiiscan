package com.inmobi.media;

import android.content.Context;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class Z9 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public static final Z9 f22209a = new Z9();

    public Z9() {
        super(0);
    }

    @Override // jk.a
    public final Object invoke() {
        C0809aa.f22238a.getClass();
        Context d10 = Kb.d();
        JSONObject jSONObject = null;
        if (d10 != null) {
            if (C0809aa.f22240c == null) {
                C0809aa.f22240c = new U9(d10, "pub_signals_store");
            }
            U9 u92 = C0809aa.f22240c;
            if (u92 == null) {
                kotlin.jvm.internal.r.x("prefDao");
                u92 = null;
            }
            String a10 = u92.a("saved_signals");
            if (a10 != null) {
                jSONObject = new JSONObject(a10);
            }
        }
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }
}
