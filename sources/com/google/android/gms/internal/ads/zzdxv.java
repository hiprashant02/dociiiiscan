package com.google.android.gms.internal.ads;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdxv implements zzgaz {
    public final /* synthetic */ zzbuy zza;

    public /* synthetic */ zzdxv(zzbuy zzbuyVar) {
        this.zza = zzbuyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        String str = new String(zzfzm.zzb((InputStream) obj), StandardCharsets.UTF_8);
        zzbuy zzbuyVar = this.zza;
        zzbuyVar.zzj = str;
        return zzgbs.zzh(zzbuyVar);
    }
}
