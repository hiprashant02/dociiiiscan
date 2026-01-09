package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzceu implements zzgay {
    public final /* synthetic */ Context zza;
    public final /* synthetic */ zzauy zzb;
    public final /* synthetic */ VersionInfoParcel zzc;
    public final /* synthetic */ com.google.android.gms.ads.internal.zza zzd;
    public final /* synthetic */ zzebe zze;
    public final /* synthetic */ zzfbt zzf;
    public final /* synthetic */ zzdre zzg;
    public final /* synthetic */ String zzh;

    public /* synthetic */ zzceu(Context context, zzauy zzauyVar, VersionInfoParcel versionInfoParcel, com.google.android.gms.ads.internal.zza zzaVar, zzebe zzebeVar, zzfbt zzfbtVar, zzdre zzdreVar, String str) {
        this.zza = context;
        this.zzb = zzauyVar;
        this.zzc = versionInfoParcel;
        this.zzd = zzaVar;
        this.zze = zzebeVar;
        this.zzf = zzfbtVar;
        this.zzg = zzdreVar;
        this.zzh = str;
    }

    @Override // com.google.android.gms.internal.ads.zzgay
    public final com.google.common.util.concurrent.f zza() {
        com.google.android.gms.ads.internal.zzv.zzA();
        Context context = this.zza;
        zzebe zzebeVar = this.zze;
        zzcgf zza = zzcgf.zza();
        zzauy zzauyVar = this.zzb;
        zzfbt zzfbtVar = this.zzf;
        com.google.android.gms.ads.internal.zza zzaVar = this.zzd;
        zzcel zza2 = zzcey.zza(context, zza, "", false, false, zzauyVar, null, this.zzc, null, null, zzaVar, zzbbg.zza(), null, null, zzebeVar, zzfbtVar, this.zzg);
        zzbzo zza3 = zzbzo.zza(zza2);
        zza2.zzN().zzC(new zzcev(zza3));
        zza2.loadUrl(this.zzh);
        return zza3;
    }
}
