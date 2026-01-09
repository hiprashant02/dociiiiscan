package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzdmt;
import com.google.android.gms.internal.ads.zzgaz;
import com.google.common.util.concurrent.f;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzaf implements zzgaz {
    public final /* synthetic */ zzau zza;
    public final /* synthetic */ zzdmt[] zzb;
    public final /* synthetic */ String zzc;

    public /* synthetic */ zzaf(zzau zzauVar, zzdmt[] zzdmtVarArr, String str) {
        this.zza = zzauVar;
        this.zzb = zzdmtVarArr;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final f zza(Object obj) {
        return zzau.zzx(this.zza, this.zzb, this.zzc, (zzdmt) obj);
    }
}
