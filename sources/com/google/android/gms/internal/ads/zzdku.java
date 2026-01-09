package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdku implements zzcgb {
    public final /* synthetic */ zzbzo zza;

    public /* synthetic */ zzdku(zzbzo zzbzoVar) {
        this.zza = zzbzoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcgb
    public final void zza(boolean z10, int i10, String str, String str2) {
        zzbzo zzbzoVar = this.zza;
        if (z10) {
            zzbzoVar.zzb();
            return;
        }
        zzbzoVar.zzd(new zzefy(1, "Image Web View failed to load. Error code: " + i10 + ", Description: " + str + ", Failing URL: " + str2));
    }
}
