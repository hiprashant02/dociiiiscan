package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdkp implements zzgaz {
    public final /* synthetic */ com.google.common.util.concurrent.f zza;

    public /* synthetic */ zzdkp(com.google.common.util.concurrent.f fVar) {
        this.zza = fVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        if (((zzcel) obj) != null) {
            return this.zza;
        }
        throw new zzefy(1, "Retrieve Web View from image ad response failed.");
    }
}
