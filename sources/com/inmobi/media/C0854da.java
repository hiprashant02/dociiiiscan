package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.da  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0854da extends kotlin.jvm.internal.s implements jk.l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0854da() {
        super(1);
        String str = C0884fa.f22458a;
    }

    @Override // jk.l
    public final Object invoke(Object obj) {
        String nipMapJSON;
        C0865e6 c0865e6;
        C0899ga c0899ga = (C0899ga) obj;
        C0884fa.f22461d = 2;
        if (c0899ga == null) {
            C1132wa c1132wa = C0884fa.f22459b;
            if (c1132wa != null) {
                c1132wa.f23091a = null;
                com.android.billingclient.api.a aVar = c1132wa.f23092b;
                if (aVar != null) {
                    aVar.c();
                }
            }
            C0884fa.f22459b = null;
        } else {
            c0899ga.toString();
            JSONObject jSONObject = new JSONObject();
            int i10 = c0899ga.f22498a;
            if (i10 > 0) {
                jSONObject.put("p", i10);
            }
            int i11 = c0899ga.f22499b;
            if (i11 > 0) {
                jSONObject.put("s", i11);
            }
            if (jSONObject.length() == 0) {
                nipMapJSON = null;
            } else {
                nipMapJSON = jSONObject.toString();
            }
            if (nipMapJSON != null) {
                C0884fa.f22458a = nipMapJSON;
                kotlin.jvm.internal.r.g(nipMapJSON, "nipMapJSON");
                kotlin.jvm.internal.r.g(nipMapJSON, "nipMapJSON");
                Context d10 = Kb.d();
                if (d10 != null) {
                    ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                    c0865e6 = AbstractC0850d6.a(d10, "purchase_store");
                } else {
                    c0865e6 = null;
                }
                if (c0865e6 != null) {
                    C0865e6.a(c0865e6, "purchase_pref", nipMapJSON, false, 4, (Object) null);
                }
            }
            C1132wa c1132wa2 = C0884fa.f22459b;
            if (c1132wa2 != null) {
                c1132wa2.f23091a = null;
                com.android.billingclient.api.a aVar2 = c1132wa2.f23092b;
                if (aVar2 != null) {
                    aVar2.c();
                }
            }
            C0884fa.f22459b = null;
        }
        return xj.e0.f54843a;
    }
}
