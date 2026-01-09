package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbif implements zzftl {
    public final /* synthetic */ String zza;

    public /* synthetic */ zzbif(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzftl
    public final Object apply(Object obj) {
        Throwable th2 = (Throwable) obj;
        zzbjj zzbjjVar = zzbji.zza;
        if (((Boolean) zzbeh.zzi.zze()).booleanValue()) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(th2, "prepareClickUrl.attestation2");
        }
        return this.zza;
    }
}
