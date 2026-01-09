package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdkn implements zzgaz {
    public final /* synthetic */ com.google.common.util.concurrent.f zza;

    public /* synthetic */ zzdkn(com.google.common.util.concurrent.f fVar) {
        this.zza = fVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        zzcel zzcelVar = (zzcel) obj;
        if (zzcelVar != null && zzcelVar.zzq() != null) {
            return this.zza;
        }
        throw new zzefy(1, "Retrieve video view in html5 ad response failed.");
    }
}
