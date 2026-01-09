package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Set;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzelo implements zzesv {
    private final Set zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzelo(Set set) {
        this.zza = set;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 8;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.zza) {
            arrayList.add(str);
        }
        return zzgbs.zzh(new zzelm(arrayList, null));
    }
}
