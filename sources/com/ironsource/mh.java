package com.ironsource;

import android.util.Log;
import com.ironsource.fr;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class mh {

    /* renamed from: b  reason: collision with root package name */
    private static mh f26117b;

    /* renamed from: a  reason: collision with root package name */
    private kc f26118a;

    private mh() {
    }

    private static mh a() {
        if (f26117b == null) {
            f26117b = new mh();
        }
        return f26117b;
    }

    public static void a(ec ecVar, kh khVar) {
        if (ecVar != null) {
            try {
                a().f26118a = new kc(ecVar, khVar);
            } catch (Exception e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
        }
    }

    public static void a(fr.a aVar) {
        a(aVar, new HashMap());
    }

    public static void a(fr.a aVar, Map<String, Object> map) {
        kc kcVar = a().f26118a;
        if (kcVar == null) {
            Log.d(cc.f23828a, cc.U);
            return;
        }
        if (map != null) {
            map.put("eventid", Integer.valueOf(aVar.f24408b));
        }
        kcVar.a(aVar.f24407a, map);
    }
}
