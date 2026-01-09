package com.google.android.gms.internal.ads;

import android.os.Bundle;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdnu implements zzcgb {
    public final /* synthetic */ Bundle zza;
    public final /* synthetic */ zzbzp zzb;

    public /* synthetic */ zzdnu(Bundle bundle, zzbzp zzbzpVar) {
        this.zza = bundle;
        this.zzb = zzbzpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcgb
    public final void zza(boolean z10, int i10, String str, String str2) {
        zzbzp zzbzpVar = this.zzb;
        if (z10) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcs)).booleanValue()) {
                this.zza.putLong(zzdqm.RENDERING_WEBVIEW_LOAD_HTML_END.zza(), com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis());
            }
            zzbzpVar.zzc(null);
            return;
        }
        zzbzpVar.zzd(new Exception("Ad Web View failed to load. Error code: " + i10 + ", Description: " + str + ", Failing URL: " + str2));
    }
}
