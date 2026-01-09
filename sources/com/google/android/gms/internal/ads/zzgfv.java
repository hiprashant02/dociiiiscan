package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgfv {
    public static final /* synthetic */ int zza = 0;
    private static final zzgna zzb = zzgna.zzb(new zzgfs(), zzgfr.class, zzgcy.class);
    private static final zzgdi zzc = zzgli.zzd("type.googleapis.com/google.crypto.tink.AesGcmKey", zzgcy.class, zzgsn.SYMMETRIC, zzgrm.zzg());
    private static final zzglz zzd = new zzgft();
    private static final zzglx zze = new zzgfu();
    private static final int zzf = 2;

    public static void zza(boolean z10) {
        int i10 = zzf;
        if (zzgko.zza(i10)) {
            int i11 = zzgje.zza;
            zzgje.zze(zzgmi.zzc());
            zzgmf.zza().zzc(zzb);
            zzgme zzb2 = zzgme.zzb();
            HashMap hashMap = new HashMap();
            hashMap.put("AES128_GCM", zzgia.zza);
            zzgfw zzgfwVar = new zzgfw(null);
            zzgfwVar.zza(12);
            zzgfwVar.zzb(16);
            zzgfwVar.zzc(16);
            zzgfx zzgfxVar = zzgfx.zzc;
            zzgfwVar.zzd(zzgfxVar);
            hashMap.put("AES128_GCM_RAW", zzgfwVar.zze());
            hashMap.put("AES256_GCM", zzgia.zzb);
            zzgfw zzgfwVar2 = new zzgfw(null);
            zzgfwVar2.zza(12);
            zzgfwVar2.zzb(32);
            zzgfwVar2.zzc(16);
            zzgfwVar2.zzd(zzgfxVar);
            hashMap.put("AES256_GCM_RAW", zzgfwVar2.zze());
            zzb2.zzd(Collections.unmodifiableMap(hashMap));
            zzgma.zza().zzb(zzd, zzgfz.class);
            zzgly.zzb().zzc(zze, zzgfz.class);
            zzgkx.zzc().zzf(zzc, i10, true);
            return;
        }
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }
}
