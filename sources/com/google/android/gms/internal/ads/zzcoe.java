package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcoe implements zzcwq {
    public final /* synthetic */ Context zza;
    public final /* synthetic */ VersionInfoParcel zzb;
    public final /* synthetic */ zzfau zzc;
    public final /* synthetic */ zzfbp zzd;

    public /* synthetic */ zzcoe(Context context, VersionInfoParcel versionInfoParcel, zzfau zzfauVar, zzfbp zzfbpVar) {
        this.zza = context;
        this.zzb = versionInfoParcel;
        this.zzc = zzfauVar;
        this.zzd = zzfbpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcwq
    public final void zzt() {
        com.google.android.gms.ads.internal.util.zzay zzt = com.google.android.gms.ads.internal.zzv.zzt();
        Context context = this.zza;
        zzfbp zzfbpVar = this.zzd;
        zzt.zzn(context, this.zzb.afmaVersion, this.zzc.zzC.toString(), zzfbpVar.zzf);
    }
}
