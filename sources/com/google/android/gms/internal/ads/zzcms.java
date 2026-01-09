package com.google.android.gms.internal.ads;

import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcms implements Runnable {
    public final /* synthetic */ JSONObject zza;
    public final /* synthetic */ zzcel zzb;

    public /* synthetic */ zzcms(JSONObject jSONObject, zzcel zzcelVar) {
        this.zza = jSONObject;
        this.zzb = zzcelVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject = this.zza;
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zze("Calling AFMA_updateActiveView(" + jSONObject.toString() + ")");
        this.zzb.zzp("AFMA_updateActiveView", jSONObject);
    }
}
