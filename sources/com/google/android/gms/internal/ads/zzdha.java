package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdha implements Runnable {
    public final /* synthetic */ zzdhl zza;
    public final /* synthetic */ zzdjo zzb;

    public /* synthetic */ zzdha(zzdhl zzdhlVar, zzdjo zzdjoVar) {
        this.zza = zzdhlVar;
        this.zzb = zzdjoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzae(this.zzb);
    }
}
