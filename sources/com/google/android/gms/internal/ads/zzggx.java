package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzggx {
    public static final /* synthetic */ int zza = 0;
    private static final zzgdi zzb = zzgli.zzd("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", zzgcy.class, zzgsn.SYMMETRIC, zzgtp.zzg());
    private static final zzglx zzc = new zzggv();
    private static final zzgna zzd = zzgna.zzb(new zzggw(), zzghg.class, zzgcy.class);

    public static void zza(boolean z10) {
        if (zzgko.zza(1)) {
            int i10 = zzghq.zza;
            zzghq.zze(zzgmi.zzc());
            zzgly.zzb().zzc(zzc, zzghl.class);
            zzgmf.zza().zzc(zzd);
            zzgkx.zzc().zzd(zzb, true);
            return;
        }
        throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
    }
}
