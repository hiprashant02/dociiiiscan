package com.google.android.gms.internal.ads;

import android.net.Uri;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzclt implements zzgaz {
    public final /* synthetic */ Uri.Builder zza;

    public /* synthetic */ zzclt(Uri.Builder builder) {
        this.zza = builder;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        zzbbz zzbbzVar = zzbci.zzko;
        Uri.Builder builder = this.zza;
        builder.appendQueryParameter((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar), "12");
        return zzgbs.zzh(builder.toString());
    }
}
