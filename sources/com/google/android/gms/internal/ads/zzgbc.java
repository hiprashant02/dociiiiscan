package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
abstract class zzgbc extends zzgas {
    private List zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgbc(zzfwr zzfwrVar, boolean z10) {
        super(zzfwrVar, z10, true);
        List zza;
        if (zzfwrVar.isEmpty()) {
            zza = Collections.emptyList();
        } else {
            zza = zzfxm.zza(zzfwrVar.size());
        }
        for (int i10 = 0; i10 < zzfwrVar.size(); i10++) {
            zza.add(null);
        }
        this.zzb = zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgas
    final void zzF(int i10, Object obj) {
        List list = this.zzb;
        if (list != null) {
            list.set(i10, new zzgbb(obj));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgas
    final void zzG() {
        List list = this.zzb;
        if (list != null) {
            zzc(zzQ(list));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.ads.zzgas
    public final void zzI(int i10) {
        super.zzI(i10);
        this.zzb = null;
    }

    abstract Object zzQ(List list);
}
