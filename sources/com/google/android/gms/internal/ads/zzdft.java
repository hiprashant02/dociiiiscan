package com.google.android.gms.internal.ads;

import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzdft implements zzcqj {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final zzhfn zzd;
    private final zzdib zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdft(Map map, Map map2, Map map3, zzhfn zzhfnVar, zzdib zzdibVar) {
        this.zza = map;
        this.zzb = map2;
        this.zzc = map3;
        this.zzd = zzhfnVar;
        this.zze = zzdibVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcqj
    public final zzecf zza(int i10, String str) {
        zzecf zza;
        zzecf zzecfVar = (zzecf) this.zza.get(str);
        if (zzecfVar != null) {
            return zzecfVar;
        }
        if (i10 != 1) {
            if (i10 != 4) {
                return null;
            }
            zzeeo zzeeoVar = (zzeeo) this.zzc.get(str);
            if (zzeeoVar != null) {
                return new zzecg(zzeeoVar, new zzcql());
            }
            zza = (zzecf) this.zzb.get(str);
            if (zza == null) {
                return null;
            }
        } else if (this.zze.zze() == null || (zza = ((zzcqj) this.zzd.zzb()).zza(i10, str)) == null) {
            return null;
        }
        return new zzecg(zza, new zzcqm());
    }
}
