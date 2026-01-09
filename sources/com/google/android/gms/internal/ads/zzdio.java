package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdio implements Runnable {
    public final /* synthetic */ zzdiq zza;
    public final /* synthetic */ zzdjo zzb;

    public /* synthetic */ zzdio(zzdiq zzdiqVar, zzdjo zzdjoVar) {
        this.zza = zzdiqVar;
        this.zzb = zzdjoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzdiq.zzb(this.zza, this.zzb);
    }
}
