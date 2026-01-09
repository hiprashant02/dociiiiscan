package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzftl;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzae implements zzftl {
    public final /* synthetic */ zzau zza;
    public final /* synthetic */ List zzb;

    public /* synthetic */ zzae(zzau zzauVar, List list) {
        this.zza = zzauVar;
        this.zzb = list;
    }

    @Override // com.google.android.gms.internal.ads.zzftl
    public final Object apply(Object obj) {
        return zzau.zzC(this.zza, this.zzb, (String) obj);
    }
}
