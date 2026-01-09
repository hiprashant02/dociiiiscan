package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzgfu implements zzglx {
    @Override // com.google.android.gms.internal.ads.zzglx
    public final zzgdh zza(zzgdv zzgdvVar, Integer num) {
        zzgfz zzgfzVar = (zzgfz) zzgdvVar;
        int i10 = zzgfv.zza;
        if (zzgfzVar.zzb() != 24) {
            zzgfp zzgfpVar = new zzgfp(null);
            zzgfpVar.zzc(zzgfzVar);
            zzgfpVar.zza(num);
            zzgfpVar.zzb(zzgvt.zzc(zzgfzVar.zzb()));
            return zzgfpVar.zzd();
        }
        throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
    }
}
