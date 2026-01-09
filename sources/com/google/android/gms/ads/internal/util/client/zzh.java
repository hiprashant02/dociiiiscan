package com.google.android.gms.ads.internal.util.client;

import android.util.JsonWriter;
import com.google.android.gms.common.util.Base64Utils;
import com.ironsource.b9;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzh implements zzk {
    public final /* synthetic */ byte[] zza;

    public /* synthetic */ zzh(byte[] bArr) {
        this.zza = bArr;
    }

    @Override // com.google.android.gms.ads.internal.util.client.zzk
    public final void zza(JsonWriter jsonWriter) {
        int i10 = zzl.zza;
        jsonWriter.name("params").beginObject();
        byte[] bArr = this.zza;
        int length = bArr.length;
        String encode = Base64Utils.encode(bArr);
        if (length < 10000) {
            jsonWriter.name(b9.h.E0).value(encode);
        } else {
            String zzg = zzf.zzg(encode);
            if (zzg != null) {
                jsonWriter.name("bodydigest").value(zzg);
            }
        }
        jsonWriter.name("bodylength").value(length);
        jsonWriter.endObject();
    }
}
