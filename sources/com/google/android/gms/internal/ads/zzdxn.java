package com.google.android.gms.internal.ads;

import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdxn implements zzdxp {
    private final Map zza;
    private final zzgcd zzb;
    private final zzcxy zzc;

    public zzdxn(Map map, zzgcd zzgcdVar, zzcxy zzcxyVar) {
        this.zza = map;
        this.zzb = zzgcdVar;
        this.zzc = zzcxyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdxp
    public final com.google.common.util.concurrent.f zzc(zzbuy zzbuyVar) {
        this.zzc.zzdl(zzbuyVar);
        com.google.common.util.concurrent.f zzg = zzgbs.zzg(new zzdvg(3));
        for (String str : ((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzin)).split(SchemaConstants.SEPARATOR_COMMA)) {
            zzhfn zzhfnVar = (zzhfn) this.zza.get(str.trim());
            if (zzhfnVar != null) {
                zzg = zzgbs.zzf(zzg, zzdvg.class, new zzdxl(zzhfnVar, zzbuyVar), this.zzb);
            }
        }
        zzgbs.zzr(zzg, new zzdxm(this), zzbzk.zzg);
        return zzg;
    }
}
