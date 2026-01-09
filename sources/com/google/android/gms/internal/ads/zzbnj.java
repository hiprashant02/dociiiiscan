package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbnj implements Runnable {
    public final /* synthetic */ zzbnk zza;
    public final /* synthetic */ zzbmh zzb;

    public /* synthetic */ zzbnj(zzbnk zzbnkVar, zzbmh zzbmhVar) {
        this.zza = zzbnkVar;
        this.zzb = zzbmhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbmh zzbmhVar = this.zzb;
        zzbmhVar.zzr("/result", zzbji.zzo);
        zzbmhVar.zzc();
    }
}
