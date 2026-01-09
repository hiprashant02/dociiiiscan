package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdmq implements Callable {
    private final com.google.android.gms.ads.internal.zza zza;
    private final Context zzb;
    private final zzdre zzc;
    private final zzeat zzd;
    private final Executor zze;
    private final zzauy zzf;
    private final VersionInfoParcel zzg;
    private final zzfio zzh;
    private final zzebe zzi;
    private final zzfbt zzj;

    public zzdmq(Context context, Executor executor, zzauy zzauyVar, VersionInfoParcel versionInfoParcel, com.google.android.gms.ads.internal.zza zzaVar, zzcey zzceyVar, zzeat zzeatVar, zzfio zzfioVar, zzdre zzdreVar, zzebe zzebeVar, zzfbt zzfbtVar) {
        this.zzb = context;
        this.zze = executor;
        this.zzf = zzauyVar;
        this.zzg = versionInfoParcel;
        this.zza = zzaVar;
        this.zzd = zzeatVar;
        this.zzh = zzfioVar;
        this.zzc = zzdreVar;
        this.zzi = zzebeVar;
        this.zzj = zzfbtVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ Context zza(zzdmq zzdmqVar) {
        return zzdmqVar.zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ zzauy zzb(zzdmq zzdmqVar) {
        return zzdmqVar.zzf;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ com.google.android.gms.ads.internal.zza zzc(zzdmq zzdmqVar) {
        return zzdmqVar.zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ VersionInfoParcel zzd(zzdmq zzdmqVar) {
        return zzdmqVar.zzg;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ zzdre zze(zzdmq zzdmqVar) {
        return zzdmqVar.zzc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ zzeat zzf(zzdmq zzdmqVar) {
        return zzdmqVar.zzd;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ zzebe zzg(zzdmq zzdmqVar) {
        return zzdmqVar.zzi;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ zzfbt zzh(zzdmq zzdmqVar) {
        return zzdmqVar.zzj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ zzfio zzi(zzdmq zzdmqVar) {
        return zzdmqVar.zzh;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ Executor zzj(zzdmq zzdmqVar) {
        return zzdmqVar.zze;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        zzdmt zzdmtVar = new zzdmt(this);
        zzdmtVar.zzk();
        return zzdmtVar;
    }
}
