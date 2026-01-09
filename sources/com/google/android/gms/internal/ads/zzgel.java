package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgel {
    public static final /* synthetic */ int zza = 0;
    private static final zzgkw zzb = zzb();

    public static zzgdc zza() {
        if (!zzgkp.zzb()) {
            return zzb;
        }
        throw new GeneralSecurityException("Cannot use non-FIPS-compliant AeadConfigurationV0 in FIPS mode");
    }

    private static zzgkw zzb() {
        try {
            zzgnb zza2 = zzgne.zza();
            zzges.zzd(zza2);
            zza2.zza(zzgna.zzb(new zzgee(), zzgev.class, zzgcy.class));
            zza2.zza(zzgna.zzb(new zzgef(), zzgfr.class, zzgcy.class));
            zza2.zza(zzgna.zzb(new zzgeg(), zzggc.class, zzgcy.class));
            zza2.zza(zzgna.zzb(new zzgeh(), zzgfh.class, zzgcy.class));
            zza2.zza(zzgna.zzb(new zzgei(), zzggl.class, zzgcy.class));
            zza2.zza(zzgna.zzb(new zzgej(), zzgih.class, zzgcy.class));
            zza2.zza(zzgna.zzb(new zzgek(), zzgib.class, zzgcy.class));
            return zzgkw.zzd(zza2.zzc());
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }
}
