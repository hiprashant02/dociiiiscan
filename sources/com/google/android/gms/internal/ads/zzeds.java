package com.google.android.gms.internal.ads;

import android.net.Uri;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeds implements zzgaz {
    public final /* synthetic */ zzedu zza;
    public final /* synthetic */ Uri zzb;
    public final /* synthetic */ zzfbg zzc;
    public final /* synthetic */ zzfau zzd;
    public final /* synthetic */ zzfax zze;

    public /* synthetic */ zzeds(zzedu zzeduVar, Uri uri, zzfbg zzfbgVar, zzfau zzfauVar, zzfax zzfaxVar) {
        this.zza = zzeduVar;
        this.zzb = uri;
        this.zzc = zzfbgVar;
        this.zzd = zzfauVar;
        this.zze = zzfaxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        return zzedu.zzd(this.zza, this.zzb, this.zzc, this.zzd, this.zze, obj);
    }
}
