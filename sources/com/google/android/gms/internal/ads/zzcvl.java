package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcvl implements zzdas {
    public final /* synthetic */ zzdfl zza;

    @Override // com.google.android.gms.internal.ads.zzdas
    public final void zza(Object obj) {
        zzcvs zzcvsVar = (zzcvs) obj;
        String message = this.zza.getMessage();
        if (message == null) {
            message = "Internal show error.";
        }
        zzcvsVar.zzr(zzfcq.zzd(12, message, null));
    }
}
