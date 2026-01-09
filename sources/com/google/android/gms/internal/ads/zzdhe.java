package com.google.android.gms.internal.ads;

import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdhe implements Runnable {
    public final /* synthetic */ zzcel zza;
    public final /* synthetic */ JSONObject zzb;

    public /* synthetic */ zzdhe(zzcel zzcelVar, JSONObject jSONObject) {
        this.zza = zzcelVar;
        this.zzb = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = zzdhl.zzc;
        this.zza.zze("onVideoEvent", this.zzb);
    }
}
