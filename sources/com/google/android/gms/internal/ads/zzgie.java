package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgie {
    private static final zzglx zza = new zzgic();
    private static final zzgna zzb = zzgna.zzb(new zzgid(), zzgib.class, zzgcy.class);

    public static void zza(boolean z10) {
        int i10 = zzgkf.zza;
        zzgkf.zze(zzgmi.zzc());
        zzgme zzb2 = zzgme.zzb();
        HashMap hashMap = new HashMap();
        hashMap.put("XAES_256_GCM_192_BIT_NONCE", zzgia.zzg);
        hashMap.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", zzgia.zzh);
        hashMap.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", zzgia.zzi);
        hashMap.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", zzgia.zzj);
        zzb2.zzd(Collections.unmodifiableMap(hashMap));
        zzgmf.zza().zzc(zzb);
        zzgly.zzb().zzc(zza, zzgig.class);
    }
}
