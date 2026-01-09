package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdzc {
    private final zzbus zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdzc(zzbus zzbusVar) {
        this.zza = zzbusVar;
    }

    public final void zza() {
        com.google.common.util.concurrent.f zza = this.zza.zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzhM)).booleanValue()) {
            zzbzn.zzb(zza, "persistFlags");
        } else {
            zzbzn.zza(zza, "persistFlags");
        }
    }
}
