package com.google.android.gms.internal.ads;

import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcdp implements Runnable {
    public final /* synthetic */ zzcbg zza;
    public final /* synthetic */ Map zzb;

    public /* synthetic */ zzcdp(zzcbg zzcbgVar, Map map) {
        this.zza = zzcbgVar;
        this.zzb = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = zzcdt.zza;
        this.zza.zzd("onGcacheInfoEvent", this.zzb);
    }
}
