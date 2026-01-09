package com.google.android.gms.internal.ads;

import android.net.Uri;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcls implements zzgaz {
    public final /* synthetic */ zzclx zza;
    public final /* synthetic */ Uri.Builder zzb;

    public /* synthetic */ zzcls(zzclx zzclxVar, Uri.Builder builder) {
        this.zza = zzclxVar;
        this.zzb = builder;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        return zzclx.zzd(this.zza, this.zzb, (Throwable) obj);
    }
}
