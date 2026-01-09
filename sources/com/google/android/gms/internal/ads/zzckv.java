package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzckv implements zzgaz {
    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        Throwable th2 = (Throwable) obj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkz)).booleanValue()) {
            com.google.android.gms.ads.internal.zzv.zzp().zzx(th2, "GetTopicsApiWithRecordObservationActionHandlerUnsampled");
        } else {
            com.google.android.gms.ads.internal.zzv.zzp().zzv(th2, "GetTopicsApiWithRecordObservationActionHandler");
        }
        return zzgbs.zzh(new androidx.privacysandbox.ads.adservices.topics.b(zzfww.zzn()));
    }
}
