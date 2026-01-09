package com.google.android.gms.ads.internal.overlay;

import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzx implements Runnable {
    public final /* synthetic */ zzz zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ Map zzc;

    public /* synthetic */ zzx(zzz zzzVar, String str, Map map) {
        this.zza = zzzVar;
        this.zzb = str;
        this.zzc = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzz.zza(this.zza, this.zzb, this.zzc);
    }
}
