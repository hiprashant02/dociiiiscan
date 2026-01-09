package com.google.android.gms.internal.ads;

import java.util.Iterator;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzfxd extends zzfux {
    final /* synthetic */ Iterator zza;
    final /* synthetic */ zzftx zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfxd(Iterator it2, zzftx zzftxVar) {
        this.zza = it2;
        this.zzb = zzftxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfux
    protected final Object zza() {
        zzftx zzftxVar;
        Object next;
        do {
            Iterator it2 = this.zza;
            if (it2.hasNext()) {
                zzftxVar = this.zzb;
                next = it2.next();
            } else {
                zzb();
                return null;
            }
        } while (!zzftxVar.zza(next));
        return next;
    }
}
