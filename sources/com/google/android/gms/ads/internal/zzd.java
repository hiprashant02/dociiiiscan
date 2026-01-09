package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzdre;
import com.google.android.gms.internal.ads.zzfgc;
import com.google.android.gms.internal.ads.zzfgq;
import com.google.android.gms.internal.ads.zzgaz;
import com.google.common.util.concurrent.f;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzd implements zzgaz {
    public final /* synthetic */ zzf zza;
    public final /* synthetic */ Long zzb;
    public final /* synthetic */ zzdre zzc;
    public final /* synthetic */ zzfgc zzd;
    public final /* synthetic */ zzfgq zze;

    public /* synthetic */ zzd(zzf zzfVar, Long l10, zzdre zzdreVar, zzfgc zzfgcVar, zzfgq zzfgqVar) {
        this.zza = zzfVar;
        this.zzb = l10;
        this.zzc = zzdreVar;
        this.zzd = zzfgcVar;
        this.zze = zzfgqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final f zza(Object obj) {
        return zzf.zza(this.zza, this.zzb, this.zzc, this.zzd, this.zze, (JSONObject) obj);
    }
}
