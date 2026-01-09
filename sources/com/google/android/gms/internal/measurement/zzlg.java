package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-measurement-base@@21.1.1 */
/* loaded from: classes3.dex */
final class zzlg {
    public static final int zza(int i10, Object obj, Object obj2) {
        zzlf zzlfVar = (zzlf) obj;
        zzle zzleVar = (zzle) obj2;
        if (!zzlfVar.isEmpty()) {
            Iterator it2 = zzlfVar.entrySet().iterator();
            if (!it2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            entry.getKey();
            entry.getValue();
            throw null;
        }
        return 0;
    }

    public static final Object zzb(Object obj, Object obj2) {
        zzlf zzlfVar = (zzlf) obj;
        zzlf zzlfVar2 = (zzlf) obj2;
        if (!zzlfVar2.isEmpty()) {
            if (!zzlfVar.zze()) {
                zzlfVar = zzlfVar.zzb();
            }
            zzlfVar.zzd(zzlfVar2);
        }
        return zzlfVar;
    }
}
