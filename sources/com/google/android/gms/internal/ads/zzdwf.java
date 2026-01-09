package com.google.android.gms.internal.ads;

import java.io.InputStream;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdwf implements zzgaz {
    public final /* synthetic */ zzbuy zza;

    public /* synthetic */ zzdwf(zzbuy zzbuyVar) {
        this.zza = zzbuyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        return zzgbs.zzh(new zzdxr((InputStream) obj, this.zza));
    }
}
