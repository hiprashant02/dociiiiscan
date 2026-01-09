package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzggw implements zzgmy {
    @Override // com.google.android.gms.internal.ads.zzgmy
    public final Object zza(zzgdh zzgdhVar) {
        zzghg zzghgVar = (zzghg) zzgdhVar;
        int i10 = zzggx.zza;
        String zzd = zzghgVar.zzd().zzd();
        zzgen zzb = zzghgVar.zzd().zzb();
        zzgcy zzb2 = zzgdt.zza(zzd).zzb();
        int i11 = zzggu.zza;
        try {
            return zzgjy.zzc(new zzggu(zzgst.zzf(zzgeb.zzb(zzb), zzgxf.zza()), zzb2), zzghgVar.zzb());
        } catch (zzgyk e10) {
            throw new GeneralSecurityException(e10);
        }
    }
}
