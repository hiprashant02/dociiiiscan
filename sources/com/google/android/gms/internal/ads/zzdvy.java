package com.google.android.gms.internal.ads;

import android.content.Context;
import android.webkit.CookieManager;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdvy implements zzhey {
    private final zzhfh zza;
    private final zzhfh zzb;

    public zzdvy(zzhfh zzhfhVar, zzhfh zzhfhVar2) {
        this.zza = zzhfhVar;
        this.zzb = zzhfhVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzhfn, com.google.android.gms.internal.ads.zzhfm
    public final /* synthetic */ Object zzb() {
        CookieManager zza = com.google.android.gms.ads.internal.zzv.zzr().zza((Context) this.zzb.zzb());
        zzffn zzffnVar = zzffn.WEBVIEW_COOKIE;
        return zzffd.zza(new zzdvs(zza), zzffnVar, (zzfft) this.zza.zzb()).zzi(1L, TimeUnit.SECONDS).zzc(Exception.class, new zzffe(new zzdvt())).zza();
    }
}
