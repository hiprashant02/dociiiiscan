package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdta implements Runnable {
    public final /* synthetic */ zzdti zza;
    public final /* synthetic */ zzbzp zzb;

    public /* synthetic */ zzdta(zzdti zzdtiVar, zzbzp zzbzpVar) {
        this.zza = zzdtiVar;
        this.zzb = zzbzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r0.zzi.execute(new zzdtc(this.zza, this.zzb));
    }
}
