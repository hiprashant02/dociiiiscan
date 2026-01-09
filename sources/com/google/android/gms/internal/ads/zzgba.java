package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgba extends zzgbc {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgba(zzfwr zzfwrVar, boolean z10) {
        super(zzfwrVar, z10);
        zzH();
    }

    @Override // com.google.android.gms.internal.ads.zzgbc
    public final /* bridge */ /* synthetic */ Object zzQ(List list) {
        Object obj;
        ArrayList zza = zzfxm.zza(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            zzgbb zzgbbVar = (zzgbb) it2.next();
            if (zzgbbVar != null) {
                obj = zzgbbVar.zza;
            } else {
                obj = null;
            }
            zza.add(obj);
        }
        return Collections.unmodifiableList(zza);
    }
}
