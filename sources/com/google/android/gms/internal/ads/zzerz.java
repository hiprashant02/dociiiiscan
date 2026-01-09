package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzerz implements zzftl {
    public final /* synthetic */ String zza;

    public /* synthetic */ zzerz(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzftl
    public final Object apply(Object obj) {
        Throwable th2 = (Throwable) obj;
        int i10 = zzesb.zzb;
        int i11 = com.google.android.gms.ads.internal.util.zze.zza;
        String str = this.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzg("Error calling adapter: ".concat(String.valueOf(str)));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zznb)).booleanValue()) {
            com.google.android.gms.ads.internal.zzv.zzp().zzv(th2, "rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str)));
            return null;
        }
        com.google.android.gms.ads.internal.zzv.zzp().zzw(th2, "rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str)));
        return null;
    }
}
