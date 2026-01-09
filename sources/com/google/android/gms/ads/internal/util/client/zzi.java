package com.google.android.gms.ads.internal.util.client;

import android.util.JsonWriter;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzi implements zzk {
    public final /* synthetic */ String zza;

    public /* synthetic */ zzi(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.ads.internal.util.client.zzk
    public final void zza(JsonWriter jsonWriter) {
        int i10 = zzl.zza;
        jsonWriter.name("params").beginObject();
        String str = this.zza;
        if (str != null) {
            jsonWriter.name("error_description").value(str);
        }
        jsonWriter.endObject();
    }
}
