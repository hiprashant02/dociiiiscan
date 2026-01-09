package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgly {
    public static final /* synthetic */ int zza = 0;
    private static final zzglx zzb = new zzglw();
    private static final zzgly zzc = zze();
    private final Map zzd = new HashMap();

    public static zzgly zzb() {
        return zzc;
    }

    private final synchronized zzgdh zzd(zzgdv zzgdvVar, Integer num) {
        zzglx zzglxVar;
        zzglxVar = (zzglx) this.zzd.get(zzgdvVar.getClass());
        if (zzglxVar != null) {
        } else {
            String obj = zzgdvVar.toString();
            throw new GeneralSecurityException("Cannot create a new key for parameters " + obj + ": no key creator for this class was registered.");
        }
        return zzglxVar.zza(zzgdvVar, num);
    }

    private static zzgly zze() {
        zzgly zzglyVar = new zzgly();
        try {
            zzglyVar.zzc(zzb, zzgln.class);
            return zzglyVar;
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException("unexpected error.", e10);
        }
    }

    public final zzgdh zza(zzgdv zzgdvVar, Integer num) {
        return zzd(zzgdvVar, num);
    }

    public final synchronized void zzc(zzglx zzglxVar, Class cls) {
        Map map = this.zzd;
        zzglx zzglxVar2 = (zzglx) map.get(cls);
        if (zzglxVar2 != null && !zzglxVar2.equals(zzglxVar)) {
            String obj = cls.toString();
            throw new GeneralSecurityException("Different key creator for parameters class " + obj + " already inserted");
        }
        map.put(cls, zzglxVar);
    }
}
