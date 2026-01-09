package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzggt {
    public static final /* synthetic */ int zza = 0;
    private static final zzgna zzb = zzgna.zzb(new zzggr(), zzggy.class, zzgcy.class);
    private static final zzgdi zzc = zzgli.zzd("type.googleapis.com/google.crypto.tink.KmsAeadKey", zzgcy.class, zzgsn.REMOTE, zzgtj.zzg());
    private static final zzglx zzd = new zzggs();

    public static void zza(boolean z10) {
        if (zzgko.zza(1)) {
            int i10 = zzghf.zza;
            zzghf.zze(zzgmi.zzc());
            zzgmf.zza().zzc(zzb);
            zzgly.zzb().zzc(zzd, zzgha.class);
            zzgkx.zzc().zzd(zzc, true);
            return;
        }
        throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
    }
}
