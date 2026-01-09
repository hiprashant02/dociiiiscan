package com.google.android.gms.ads.internal.util.client;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzc implements zze {
    public final /* synthetic */ zzf zza;

    public /* synthetic */ zzc(zzf zzfVar) {
        this.zza = zzfVar;
    }

    @Override // com.google.android.gms.ads.internal.util.client.zze
    public final zzt zza(String str) {
        new zzd(this.zza, str).start();
        return zzt.SUCCESS;
    }
}
