package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdtf implements Runnable {
    public final /* synthetic */ zzdtg zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzdtf(zzdtg zzdtgVar, String str) {
        this.zza = zzdtgVar;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzdti.zzo(this.zza.zza, this.zzb);
    }
}
