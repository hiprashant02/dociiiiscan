package com.google.android.gms.internal.ads;

import android.util.Base64;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzetn implements zzgaz {
    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        androidx.privacysandbox.ads.adservices.topics.b bVar = (androidx.privacysandbox.ads.adservices.topics.b) obj;
        if (bVar == null) {
            return zzgbs.zzh(new zzetr("", 1, null));
        }
        zzhbi zzc = zzhbj.zzc();
        for (androidx.privacysandbox.ads.adservices.topics.c cVar : bVar.a()) {
            zzhbg zzc2 = zzhbh.zzc();
            zzc2.zzc(cVar.c());
            zzc2.zza(cVar.a());
            zzc2.zzb(cVar.b());
            zzc.zza((zzhbh) zzc2.zzbr());
        }
        return zzgbs.zzh(new zzetr(Base64.encodeToString(((zzhbj) zzc.zzbr()).zzaV(), 1), 1, null));
    }
}
