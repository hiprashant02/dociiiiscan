package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzgey implements zzglx {
    @Override // com.google.android.gms.internal.ads.zzglx
    public final zzgdh zza(zzgdv zzgdvVar, Integer num) {
        zzgfe zzgfeVar = (zzgfe) zzgdvVar;
        int i10 = zzgez.zza;
        if (zzgfeVar.zzb() != 16 && zzgfeVar.zzb() != 32) {
            throw new GeneralSecurityException("AES key size must be 16 or 32 bytes");
        }
        zzget zzgetVar = new zzget(null);
        zzgetVar.zzd(zzgfeVar);
        zzgetVar.zzc(num);
        zzgetVar.zza(zzgvt.zzc(zzgfeVar.zzb()));
        zzgetVar.zzb(zzgvt.zzc(zzgfeVar.zzc()));
        return zzgetVar.zze();
    }
}
