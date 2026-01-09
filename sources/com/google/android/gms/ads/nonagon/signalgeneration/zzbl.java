package com.google.android.gms.ads.nonagon.signalgeneration;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzbl implements Runnable {
    public final /* synthetic */ zzbm zza;
    public final /* synthetic */ zzbk zzb;

    public /* synthetic */ zzbl(zzbm zzbmVar, zzbk zzbkVar) {
        this.zza = zzbmVar;
        this.zzb = zzbkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbm.zza(this.zza, this.zzb);
    }
}
