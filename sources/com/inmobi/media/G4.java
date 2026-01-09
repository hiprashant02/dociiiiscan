package com.inmobi.media;

import java.util.Calendar;
import java.util.HashMap;
/* loaded from: classes4.dex */
public abstract class G4 {
    public static HashMap a() {
        String str;
        String str2;
        HashMap hashMap = new HashMap();
        try {
            hashMap.put("mk-version", Lb.a());
            Boolean c10 = Jc.f21599a.c();
            if (c10 != null) {
                if (c10.booleanValue()) {
                    str2 = "1";
                } else {
                    str2 = "0";
                }
                hashMap.put("u-id-adt", str2);
            }
            hashMap.put("ts", String.valueOf(Calendar.getInstance().getTimeInMillis()));
            Calendar calendar = Calendar.getInstance();
            hashMap.put("tz", String.valueOf(calendar.get(16) + calendar.get(15)));
            Pb.f21848a.getClass();
            HashMap hashMap2 = new HashMap();
            if (Pb.f21852e && (str = Pb.f21851d) != null) {
                hashMap2.put("u-s-id", str);
            }
            hashMap.putAll(hashMap2);
        } catch (Exception unused) {
            kotlin.jvm.internal.r.f("G4", "TAG");
        }
        return hashMap;
    }
}
