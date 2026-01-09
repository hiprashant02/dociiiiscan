package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.TrafficStats;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcew implements zzfuo {
    public final /* synthetic */ Context zza;
    public final /* synthetic */ zzcgf zzb;
    public final /* synthetic */ String zzc;
    public final /* synthetic */ boolean zzd;
    public final /* synthetic */ boolean zze;
    public final /* synthetic */ zzauy zzf;
    public final /* synthetic */ zzbdp zzg;
    public final /* synthetic */ VersionInfoParcel zzh;
    public final /* synthetic */ com.google.android.gms.ads.internal.zzn zzi;
    public final /* synthetic */ com.google.android.gms.ads.internal.zza zzj;
    public final /* synthetic */ zzbbg zzk;
    public final /* synthetic */ zzfau zzl;
    public final /* synthetic */ zzfax zzm;
    public final /* synthetic */ zzfbt zzn;
    public final /* synthetic */ zzdre zzo;
    public final /* synthetic */ zzebe zzp;

    public /* synthetic */ zzcew(Context context, zzcgf zzcgfVar, String str, boolean z10, boolean z11, zzauy zzauyVar, zzbdp zzbdpVar, VersionInfoParcel versionInfoParcel, zzbcx zzbcxVar, com.google.android.gms.ads.internal.zzn zznVar, com.google.android.gms.ads.internal.zza zzaVar, zzbbg zzbbgVar, zzfau zzfauVar, zzfax zzfaxVar, zzfbt zzfbtVar, zzdre zzdreVar, zzebe zzebeVar) {
        this.zza = context;
        this.zzb = zzcgfVar;
        this.zzc = str;
        this.zzd = z10;
        this.zze = z11;
        this.zzf = zzauyVar;
        this.zzg = zzbdpVar;
        this.zzh = versionInfoParcel;
        this.zzi = zznVar;
        this.zzj = zzaVar;
        this.zzk = zzbbgVar;
        this.zzl = zzfauVar;
        this.zzm = zzfaxVar;
        this.zzn = zzfbtVar;
        this.zzo = zzdreVar;
        this.zzp = zzebeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfuo
    public final Object zza() {
        zzcgf zzcgfVar = this.zzb;
        String str = this.zzc;
        boolean z10 = this.zzd;
        zzbbg zzbbgVar = this.zzk;
        boolean z11 = this.zze;
        zzauy zzauyVar = this.zzf;
        zzfau zzfauVar = this.zzl;
        zzbdp zzbdpVar = this.zzg;
        com.google.android.gms.ads.internal.zzn zznVar = this.zzi;
        zzfax zzfaxVar = this.zzm;
        Context context = this.zza;
        VersionInfoParcel versionInfoParcel = this.zzh;
        com.google.android.gms.ads.internal.zza zzaVar = this.zzj;
        zzfbt zzfbtVar = this.zzn;
        zzdre zzdreVar = this.zzo;
        zzebe zzebeVar = this.zzp;
        try {
            TrafficStats.setThreadStatsTag(264);
            int i10 = zzcfk.zza;
            zzcfd zzcfdVar = new zzcfd(new zzcfk(new zzcge(context), zzcgfVar, str, z10, z11, zzauyVar, zzbdpVar, versionInfoParcel, null, zznVar, zzaVar, zzbbgVar, zzfauVar, zzfaxVar, zzfbtVar), zzdreVar);
            zzcfdVar.setWebViewClient(com.google.android.gms.ads.internal.zzv.zzr().zzc(zzcfdVar, zzbbgVar, z11, zzebeVar));
            zzcfdVar.setWebChromeClient(new zzcek(zzcfdVar));
            return zzcfdVar;
        } finally {
            TrafficStats.clearThreadStatsTag();
        }
    }
}
