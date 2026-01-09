package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeub implements zzesv {
    private final Executor zza;
    private final String zzb;

    public zzeub(zzbyr zzbyrVar, Executor executor, String str, PackageInfo packageInfo, int i10) {
        this.zza = executor;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 41;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        com.google.common.util.concurrent.f zzh = zzgbs.zzh(this.zzb);
        zzetz zzetzVar = new zzetz();
        Executor executor = this.zza;
        return zzgbs.zzf(zzgbs.zzm(zzh, zzetzVar, executor), Throwable.class, new zzeua(this), executor);
    }
}
