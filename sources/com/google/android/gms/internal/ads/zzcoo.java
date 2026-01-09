package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcoo implements zzhey {
    private final zzcog zza;
    private final zzhfh zzb;
    private final zzhfh zzc;
    private final zzhfh zzd;
    private final zzhfh zze;

    public zzcoo(zzcog zzcogVar, zzhfh zzhfhVar, zzhfh zzhfhVar2, zzhfh zzhfhVar3, zzhfh zzhfhVar4) {
        this.zza = zzcogVar;
        this.zzb = zzhfhVar;
        this.zzc = zzhfhVar2;
        this.zzd = zzhfhVar3;
        this.zze = zzhfhVar4;
    }

    public static zzdcu zza(zzcog zzcogVar, Context context, VersionInfoParcel versionInfoParcel, zzfau zzfauVar, zzfbp zzfbpVar) {
        return new zzdcu(new zzcoe(context, versionInfoParcel, zzfauVar, zzfbpVar), zzbzk.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzhfn, com.google.android.gms.internal.ads.zzhfm
    public final /* bridge */ /* synthetic */ Object zzb() {
        VersionInfoParcel zza = ((zzchg) this.zzc).zza();
        zzfau zza2 = ((zzcqx) this.zzd).zza();
        zzfbp zza3 = ((zzcut) this.zze).zza();
        return zza(this.zza, (Context) this.zzb.zzb(), zza, zza2, zza3);
    }
}
