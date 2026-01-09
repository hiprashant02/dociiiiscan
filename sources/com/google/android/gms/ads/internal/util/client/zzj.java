package com.google.android.gms.ads.internal.util.client;

import android.util.JsonWriter;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzj implements zzk {
    public final /* synthetic */ int zza;
    public final /* synthetic */ Map zzb;

    public /* synthetic */ zzj(int i10, Map map) {
        this.zza = i10;
        this.zzb = map;
    }

    @Override // com.google.android.gms.ads.internal.util.client.zzk
    public final void zza(JsonWriter jsonWriter) {
        zzl.zzb(this.zza, this.zzb, jsonWriter);
    }
}
