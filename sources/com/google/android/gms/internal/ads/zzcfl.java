package com.google.android.gms.internal.ads;

import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcfl implements Runnable {
    public final /* synthetic */ zzcfn zza;
    public final /* synthetic */ Map zzb;

    public /* synthetic */ zzcfl(zzcfn zzcfnVar, Map map) {
        this.zza = zzcfnVar;
        this.zzb = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcfn.zzc(this.zza, this.zzb);
    }
}
