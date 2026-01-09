package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcuf {
    private final zzfft zza;
    private final VersionInfoParcel zzb;
    private final ApplicationInfo zzc;
    private final String zzd;
    private final List zze;
    private final PackageInfo zzf;
    private final zzhes zzg;
    private final String zzh;
    private final zzesy zzi;
    private final com.google.android.gms.ads.internal.util.zzg zzj;
    private final zzfbp zzk;
    private final int zzl;
    private final zzdao zzm;

    public zzcuf(zzfft zzfftVar, VersionInfoParcel versionInfoParcel, ApplicationInfo applicationInfo, String str, List list, PackageInfo packageInfo, zzhes zzhesVar, com.google.android.gms.ads.internal.util.zzg zzgVar, String str2, zzesy zzesyVar, zzfbp zzfbpVar, zzdao zzdaoVar, int i10) {
        this.zza = zzfftVar;
        this.zzb = versionInfoParcel;
        this.zzc = applicationInfo;
        this.zzd = str;
        this.zze = list;
        this.zzf = packageInfo;
        this.zzg = zzhesVar;
        this.zzh = str2;
        this.zzi = zzesyVar;
        this.zzj = zzgVar;
        this.zzk = zzfbpVar;
        this.zzm = zzdaoVar;
        this.zzl = i10;
    }

    public static /* synthetic */ zzbuy zza(zzcuf zzcufVar, com.google.common.util.concurrent.f fVar, Bundle bundle) {
        boolean z10;
        zzcue zzcueVar = (zzcue) fVar.get();
        Bundle bundle2 = zzcueVar.zza;
        String str = (String) ((com.google.common.util.concurrent.f) zzcufVar.zzg.zzb()).get();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzgX)).booleanValue() && zzcufVar.zzj.zzN()) {
            z10 = true;
        } else {
            z10 = false;
        }
        String str2 = zzcufVar.zzh;
        PackageInfo packageInfo = zzcufVar.zzf;
        List list = zzcufVar.zze;
        return new zzbuy(bundle2, zzcufVar.zzb, zzcufVar.zzc, zzcufVar.zzd, list, packageInfo, str, str2, null, null, z10, zzcufVar.zzk.zza(), bundle, zzcueVar.zzb, zzcufVar.zzl);
    }

    public final com.google.common.util.concurrent.f zzb(Bundle bundle) {
        boolean z10;
        this.zzm.zza();
        zzffn zzffnVar = zzffn.SIGNALS;
        zzcue zzcueVar = new zzcue(new Bundle(), new Bundle());
        if (this.zzl == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        return zzffd.zzc(this.zzi.zza(zzcueVar, bundle, z10), zzffnVar, this.zza).zza();
    }

    public final com.google.common.util.concurrent.f zzc() {
        Bundle bundle = new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcq)).booleanValue()) {
            Bundle bundle2 = this.zzk.zzs;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            bundle.putBoolean("ls", false);
        }
        com.google.common.util.concurrent.f zzb = zzb(bundle);
        return this.zza.zza(zzffn.REQUEST_PARCEL, zzb, (com.google.common.util.concurrent.f) this.zzg.zzb()).zza(new zzcud(this, zzb, bundle)).zza();
    }
}
