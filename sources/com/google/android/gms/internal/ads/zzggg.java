package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzggg {
    public static final /* synthetic */ int zza = 0;
    private static final zzgna zzb = zzgna.zzb(new zzggd(), zzggc.class, zzgcy.class);
    private static final zzglx zzc = new zzgge();
    private static final zzglz zzd = new zzggf();
    private static final zzgdi zze = zzgli.zzd("type.googleapis.com/google.crypto.tink.AesGcmSivKey", zzgcy.class, zzgsn.SYMMETRIC, zzgrs.zzg());

    public static void zza(boolean z10) {
        if (zzgko.zza(1)) {
            int i10 = zzgjj.zza;
            zzgjj.zze(zzgmi.zzc());
            if (zzb()) {
                zzgmf.zza().zzc(zzb);
                zzgme zzb2 = zzgme.zzb();
                HashMap hashMap = new HashMap();
                zzggh zzgghVar = new zzggh(null);
                zzgghVar.zza(16);
                zzggi zzggiVar = zzggi.zza;
                zzgghVar.zzb(zzggiVar);
                hashMap.put("AES128_GCM_SIV", zzgghVar.zzc());
                zzggh zzgghVar2 = new zzggh(null);
                zzgghVar2.zza(16);
                zzggi zzggiVar2 = zzggi.zzc;
                zzgghVar2.zzb(zzggiVar2);
                hashMap.put("AES128_GCM_SIV_RAW", zzgghVar2.zzc());
                zzggh zzgghVar3 = new zzggh(null);
                zzgghVar3.zza(32);
                zzgghVar3.zzb(zzggiVar);
                hashMap.put("AES256_GCM_SIV", zzgghVar3.zzc());
                zzggh zzgghVar4 = new zzggh(null);
                zzgghVar4.zza(32);
                zzgghVar4.zzb(zzggiVar2);
                hashMap.put("AES256_GCM_SIV_RAW", zzgghVar4.zzc());
                zzb2.zzd(Collections.unmodifiableMap(hashMap));
                zzgma.zza().zzb(zzd, zzggk.class);
                zzgly.zzb().zzc(zzc, zzggk.class);
                zzgkx.zzc().zzd(zze, true);
                return;
            }
            return;
        }
        throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
    }

    private static boolean zzb() {
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            return true;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        }
    }
}
