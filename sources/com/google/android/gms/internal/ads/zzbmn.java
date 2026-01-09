package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbmn implements Runnable {
    public final /* synthetic */ zzbmp zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzbmn(zzbmp zzbmpVar, String str) {
        this.zza = zzbmpVar;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza.loadData(this.zzb, "text/html", "UTF-8");
    }
}
