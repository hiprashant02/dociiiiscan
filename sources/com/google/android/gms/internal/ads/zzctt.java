package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzctt implements zzftl {
    public final /* synthetic */ Context zza;
    public final /* synthetic */ VersionInfoParcel zzb;
    public final /* synthetic */ zzfbp zzc;

    public /* synthetic */ zzctt(Context context, VersionInfoParcel versionInfoParcel, zzfbp zzfbpVar) {
        this.zza = context;
        this.zzb = versionInfoParcel;
        this.zzc = zzfbpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzftl
    public final Object apply(Object obj) {
        zzfau zzfauVar = (zzfau) obj;
        com.google.android.gms.ads.internal.util.zzau zzauVar = new com.google.android.gms.ads.internal.util.zzau(this.zza);
        zzauVar.zzp(zzfauVar.zzB);
        zzauVar.zzq(zzfauVar.zzC.toString());
        zzauVar.zzo(this.zzb.afmaVersion);
        zzauVar.zzn(this.zzc.zzf);
        return zzauVar;
    }
}
