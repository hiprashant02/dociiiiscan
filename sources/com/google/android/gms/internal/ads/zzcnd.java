package com.google.android.gms.internal.ads;

import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzcnd implements Runnable {
    public final /* synthetic */ zzcne zza;
    public final /* synthetic */ JSONObject zzb;

    public /* synthetic */ zzcnd(zzcne zzcneVar, JSONObject jSONObject) {
        this.zza = zzcneVar;
        this.zzb = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcne.zza(this.zza, this.zzb);
    }
}
