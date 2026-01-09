package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzekm implements Runnable {
    public final /* synthetic */ zzekn zza;
    public final /* synthetic */ com.google.android.gms.ads.internal.client.zze zzb;

    public /* synthetic */ zzekm(zzekn zzeknVar, com.google.android.gms.ads.internal.client.zze zzeVar) {
        this.zza = zzeknVar;
        this.zzb = zzeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzeke zzekeVar;
        zzekeVar = this.zza.zze.zzd;
        zzekeVar.zza().zzdz(this.zzb);
    }
}
