package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbde implements Runnable {
    public final /* synthetic */ zzbdh zza;
    public final /* synthetic */ int zzb;

    public /* synthetic */ zzbde(zzbdh zzbdhVar, int i10) {
        this.zza = zzbdhVar;
        this.zzb = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbdh.zzb(this.zza, this.zzb);
    }
}
