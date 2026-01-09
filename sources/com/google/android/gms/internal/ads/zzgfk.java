package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgfk {
    public static final /* synthetic */ int zza = 0;
    private static final zzgna zzb = zzgna.zzb(new zzgfi(), zzgfh.class, zzgcy.class);
    private static final zzgdi zzc = zzgli.zzd("type.googleapis.com/google.crypto.tink.AesEaxKey", zzgcy.class, zzgsn.SYMMETRIC, zzgrd.zzh());
    private static final zzglx zzd = new zzgfj();

    public static void zza(boolean z10) {
        if (zzgko.zza(1)) {
            int i10 = zzgix.zza;
            zzgix.zze(zzgmi.zzc());
            zzgmf.zza().zzc(zzb);
            zzgme zzb2 = zzgme.zzb();
            HashMap hashMap = new HashMap();
            hashMap.put("AES128_EAX", zzgia.zzc);
            zzgfl zzgflVar = new zzgfl(null);
            zzgflVar.zza(16);
            zzgflVar.zzb(16);
            zzgflVar.zzc(16);
            zzgfm zzgfmVar = zzgfm.zzc;
            zzgflVar.zzd(zzgfmVar);
            hashMap.put("AES128_EAX_RAW", zzgflVar.zze());
            hashMap.put("AES256_EAX", zzgia.zzd);
            zzgfl zzgflVar2 = new zzgfl(null);
            zzgflVar2.zza(16);
            zzgflVar2.zzb(32);
            zzgflVar2.zzc(16);
            zzgflVar2.zzd(zzgfmVar);
            hashMap.put("AES256_EAX_RAW", zzgflVar2.zze());
            zzb2.zzd(Collections.unmodifiableMap(hashMap));
            zzgly.zzb().zzc(zzd, zzgfo.class);
            zzgkx.zzc().zzd(zzc, true);
            return;
        }
        throw new GeneralSecurityException("Registering AES EAX is not supported in FIPS mode");
    }
}
