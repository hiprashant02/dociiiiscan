package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcbs implements Runnable {
    public final /* synthetic */ zzcby zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzcbs(zzcby zzcbyVar, String str) {
        this.zza = zzcbyVar;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcby.zzQ(this.zza, this.zzb);
    }
}
