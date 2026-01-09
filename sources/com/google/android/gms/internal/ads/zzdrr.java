package com.google.android.gms.internal.ads;

import android.util.JsonWriter;
import com.box.androidsdk.content.models.BoxEvent;
import com.google.android.gms.common.util.Clock;
import com.ironsource.da;
import java.io.IOException;
import java.io.StringWriter;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdrr {
    private final Clock zza;

    public zzdrr(Clock clock) {
        this.zza = clock;
    }

    public final void zza(List list, String str, String str2, Object... objArr) {
        String str3;
        if (!((Boolean) zzbek.zza.zze()).booleanValue()) {
            return;
        }
        long currentTimeMillis = this.zza.currentTimeMillis();
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter(stringWriter);
        try {
            jsonWriter.beginObject();
            jsonWriter.name(da.a.f23979d).value(currentTimeMillis);
            jsonWriter.name(BoxEvent.FIELD_SOURCE).value(str);
            jsonWriter.name(BoxEvent.TYPE).value(str2);
            jsonWriter.name("components").beginArray();
            for (Object obj : list) {
                jsonWriter.value(obj.toString());
            }
            jsonWriter.endArray();
            jsonWriter.name("params").beginArray();
            for (Object obj2 : objArr) {
                if (obj2 != null) {
                    str3 = obj2.toString();
                } else {
                    str3 = null;
                }
                jsonWriter.value(str3);
            }
            jsonWriter.endArray();
            jsonWriter.endObject();
            jsonWriter.flush();
            jsonWriter.close();
        } catch (IOException e10) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("unable to log", e10);
        }
        String valueOf = String.valueOf(stringWriter.toString());
        int i11 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("AD-DBG ".concat(valueOf));
    }
}
