package com.google.android.gms.internal.ads;

import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzbjg implements zzbjj {
    @Override // com.google.android.gms.internal.ads.zzbjj
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcel zzcelVar = (zzcel) obj;
        if (map.keySet().contains("start")) {
            zzcelVar.zzN().zzp();
        } else if (map.keySet().contains("stop")) {
            zzcelVar.zzN().zzq();
        } else if (map.keySet().contains("cancel")) {
            zzcelVar.zzN().zzo();
        }
    }
}
