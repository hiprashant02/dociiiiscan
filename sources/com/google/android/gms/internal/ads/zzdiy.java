package com.google.android.gms.internal.ads;

import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdiy implements zzbjj {
    public final /* synthetic */ zzdje zza;

    public /* synthetic */ zzdiy(zzdje zzdjeVar) {
        this.zza = zzdjeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjj
    public final void zza(Object obj, Map map) {
        zzcel zzcelVar = (zzcel) obj;
        this.zza.zzb.zzj("sendMessageToNativeJs", map);
    }
}
