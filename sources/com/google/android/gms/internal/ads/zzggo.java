package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzggo {
    public static final /* synthetic */ int zza = 0;
    private static final zzgna zzb = zzgna.zzb(new zzggm(), zzggl.class, zzgcy.class);
    private static final zzglx zzc = new zzggn();
    private static final zzgdi zzd = zzgli.zzd("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", zzgcy.class, zzgsn.SYMMETRIC, zzgry.zzg());

    public static void zza(boolean z10) {
        if (zzgko.zza(1)) {
            int i10 = zzgjq.zza;
            zzgjq.zze(zzgmi.zzc());
            zzgmf.zza().zzc(zzb);
            zzgly.zzb().zzc(zzc, zzggq.class);
            zzgme zzb2 = zzgme.zzb();
            HashMap hashMap = new HashMap();
            hashMap.put("CHACHA20_POLY1305", zzggq.zzc(zzggp.zza));
            hashMap.put("CHACHA20_POLY1305_RAW", zzggq.zzc(zzggp.zzc));
            zzb2.zzd(Collections.unmodifiableMap(hashMap));
            zzgkx.zzc().zzd(zzd, true);
            return;
        }
        throw new GeneralSecurityException("Registering ChaCha20Poly1305 is not supported in FIPS mode");
    }
}
