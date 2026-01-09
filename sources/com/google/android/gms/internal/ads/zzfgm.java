package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.regex.Pattern;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfgm {
    public static void zza(com.google.common.util.concurrent.f fVar, zzfgn zzfgnVar, zzfgc zzfgcVar) {
        zzg(fVar, zzfgnVar, zzfgcVar, false);
    }

    public static void zzb(com.google.common.util.concurrent.f fVar, zzfgn zzfgnVar, zzfgc zzfgcVar) {
        zzg(fVar, zzfgnVar, zzfgcVar, true);
    }

    public static void zzc(com.google.common.util.concurrent.f fVar, zzfgn zzfgnVar, zzfgc zzfgcVar) {
        if (!((Boolean) zzbeb.zzc.zze()).booleanValue()) {
            return;
        }
        zzgbs.zzr(zzgbj.zzE(fVar), new zzfgl(zzfgnVar, zzfgcVar), zzbzk.zzg);
    }

    public static void zzd(com.google.common.util.concurrent.f fVar, zzfgc zzfgcVar) {
        if (!((Boolean) zzbeb.zzc.zze()).booleanValue()) {
            return;
        }
        zzgbs.zzr(zzgbj.zzE(fVar), new zzfgj(zzfgcVar), zzbzk.zzg);
    }

    public static boolean zze(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zziS), str);
    }

    public static int zzf(zzfbp zzfbpVar) {
        int zzg = com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzg(zzfbpVar) - 1;
        if (zzg != 0 && zzg != 1) {
            return 23;
        }
        return 7;
    }

    private static void zzg(com.google.common.util.concurrent.f fVar, zzfgn zzfgnVar, zzfgc zzfgcVar, boolean z10) {
        if (!((Boolean) zzbeb.zzc.zze()).booleanValue()) {
            return;
        }
        zzgbs.zzr(zzgbj.zzE(fVar), new zzfgk(zzfgnVar, zzfgcVar, z10), zzbzk.zzg);
    }
}
