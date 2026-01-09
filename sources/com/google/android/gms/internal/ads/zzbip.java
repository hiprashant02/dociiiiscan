package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzbip implements zzbjj {
    @Override // com.google.android.gms.internal.ads.zzbjj
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        JSONObject zzb;
        zzcel zzcelVar = (zzcel) obj;
        zzbfh zzK = zzcelVar.zzK();
        if (zzK != null && (zzb = zzK.zzb()) != null) {
            zzcelVar.zze("nativeClickMetaReady", zzb);
        } else {
            zzcelVar.zze("nativeClickMetaReady", new JSONObject());
        }
    }
}
