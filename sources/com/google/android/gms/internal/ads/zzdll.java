package com.google.android.gms.internal.ads;

import com.ironsource.vg;
import java.util.HashMap;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdll implements zzayh {
    public final /* synthetic */ zzcel zza;

    public /* synthetic */ zzdll(zzcel zzcelVar) {
        this.zza = zzcelVar;
    }

    @Override // com.google.android.gms.internal.ads.zzayh
    public final void zzdn(zzayg zzaygVar) {
        String str;
        HashMap hashMap = new HashMap();
        if (true != zzaygVar.zzj) {
            str = "0";
        } else {
            str = "1";
        }
        hashMap.put(vg.f28086k, str);
        this.zza.zzd("onAdVisibilityChanged", hashMap);
    }
}
