package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzglw implements zzglx {
    @Override // com.google.android.gms.internal.ads.zzglx
    public final zzgdh zza(zzgdv zzgdvVar, Integer num) {
        int i10 = zzgly.zza;
        zzgst zzc = ((zzgln) zzgdvVar).zzb().zzc();
        zzgdi zzb = zzgkx.zzc().zzb(zzc.zzi());
        if (zzgkx.zzc().zze(zzc.zzi())) {
            zzgsp zza = zzb.zza(zzc.zzh());
            return new zzglm(zzgnl.zza(zza.zzg(), zza.zzf(), zza.zzb(), zzc.zzg(), num), zzgdg.zza());
        }
        throw new GeneralSecurityException("Creating new keys is not allowed.");
    }
}
