package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzemg implements zzesv {
    private final Executor zza;
    private final zzbza zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzemg(Executor executor, zzbza zzbzaVar) {
        this.zza = executor;
        this.zzb = zzbzaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 10;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzdd)).booleanValue()) {
            return zzgbs.zzh(new zzemh(null));
        }
        return zzgbs.zzm(this.zzb.zzk(), new zzemf(), this.zza);
    }
}
