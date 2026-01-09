package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzgfj implements zzglx {
    @Override // com.google.android.gms.internal.ads.zzglx
    public final zzgdh zza(zzgdv zzgdvVar, Integer num) {
        zzgfo zzgfoVar = (zzgfo) zzgdvVar;
        int i10 = zzgfk.zza;
        if (zzgfoVar.zzc() != 24) {
            zzgff zzgffVar = new zzgff(null);
            zzgffVar.zzc(zzgfoVar);
            zzgffVar.zza(num);
            zzgffVar.zzb(zzgvt.zzc(zzgfoVar.zzc()));
            return zzgffVar.zzd();
        }
        throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
    }
}
