package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzder implements zzhey {
    private final zzhfh zza;

    public zzder(zzdee zzdeeVar, zzhfh zzhfhVar) {
        this.zza = zzhfhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhfn, com.google.android.gms.internal.ads.zzhfm
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set singleton = Collections.singleton(new zzdcu((zzctx) this.zza.zzb(), zzbzk.zzg));
        zzhfg.zzb(singleton);
        return singleton;
    }
}
