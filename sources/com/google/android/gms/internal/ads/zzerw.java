package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzerw implements Callable {
    public final /* synthetic */ List zza;
    public final /* synthetic */ Bundle zzb;

    public /* synthetic */ zzerw(List list, Bundle bundle) {
        this.zza = list;
        this.zzb = bundle;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = zzesb.zzb;
        JSONArray jSONArray = new JSONArray();
        for (com.google.common.util.concurrent.f fVar : this.zza) {
            if (((JSONObject) fVar.get()) != null) {
                jSONArray.put(fVar.get());
            }
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return new zzesc(jSONArray.toString(), this.zzb);
    }
}
