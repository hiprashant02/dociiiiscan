package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbbn;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdpd implements zzhey {
    private final zzhfh zza;
    private final zzhfh zzb;
    private final zzhfh zzc;
    private final zzhfh zzd;
    private final zzhfh zze;

    public zzdpd(zzhfh zzhfhVar, zzhfh zzhfhVar2, zzhfh zzhfhVar3, zzhfh zzhfhVar4, zzhfh zzhfhVar5) {
        this.zza = zzhfhVar;
        this.zzb = zzhfhVar2;
        this.zzc = zzhfhVar3;
        this.zzd = zzhfhVar4;
        this.zze = zzhfhVar5;
    }

    @Override // com.google.android.gms.internal.ads.zzhfn, com.google.android.gms.internal.ads.zzhfm
    public final /* bridge */ /* synthetic */ Object zzb() {
        int i10;
        Context zza = ((zzcgs) this.zza).zza();
        String zzb = ((zzdwb) this.zzb).zzb();
        VersionInfoParcel zza2 = ((zzchg) this.zzc).zza();
        zzbbn.zza.EnumC0321zza enumC0321zza = (zzbbn.zza.EnumC0321zza) this.zzd.zzb();
        String str = (String) this.zze.zzb();
        zzbbg zzbbgVar = new zzbbg(new zzbbm(zza));
        zzbbn.zzar.zza zzd = zzbbn.zzar.zzd();
        zzd.zzg(zza2.buddyApkVersion);
        zzd.zzi(zza2.clientJarVersion);
        if (true != zza2.isClientJar) {
            i10 = 2;
        } else {
            i10 = 0;
        }
        zzd.zzh(i10);
        zzbbgVar.zzb(new zzdpc(enumC0321zza, zzb, zzd.zzbr(), str));
        return zzbbgVar;
    }
}
