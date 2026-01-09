package com.google.android.gms.ads.internal.util;

import android.content.Context;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzi implements Runnable {
    public final /* synthetic */ zzj zza;
    public final /* synthetic */ Context zzb;
    public final /* synthetic */ String zzc = "admob";

    public /* synthetic */ zzi(zzj zzjVar, Context context, String str) {
        this.zza = zzjVar;
        this.zzb = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzj.zzQ(this.zza, this.zzb, this.zzc);
    }
}
