package com.google.android.gms.ads.query;

import android.content.Context;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.internal.client.zzeh;
import com.google.android.gms.internal.ads.zzbtp;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zza implements Runnable {
    public final /* synthetic */ Context zza;
    public final /* synthetic */ AdFormat zzb;
    public final /* synthetic */ AdRequest zzc;
    public final /* synthetic */ String zzd;
    public final /* synthetic */ QueryInfoGenerationCallback zze;

    public /* synthetic */ zza(Context context, AdFormat adFormat, AdRequest adRequest, String str, QueryInfoGenerationCallback queryInfoGenerationCallback) {
        this.zza = context;
        this.zzb = adFormat;
        this.zzc = adRequest;
        this.zzd = str;
        this.zze = queryInfoGenerationCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzeh zza;
        AdRequest adRequest = this.zzc;
        if (adRequest == null) {
            zza = null;
        } else {
            zza = adRequest.zza();
        }
        QueryInfoGenerationCallback queryInfoGenerationCallback = this.zze;
        String str = this.zzd;
        new zzbtp(this.zza, this.zzb, zza, str).zzb(queryInfoGenerationCallback);
    }
}
