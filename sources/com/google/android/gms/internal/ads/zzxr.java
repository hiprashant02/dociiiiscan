package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzxr implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        List list = (List) obj;
        List list2 = (List) obj2;
        return zzfwl.zzj().zzc((zzyl) Collections.max(list, new zzyj()), (zzyl) Collections.max(list2, new zzyj()), new zzyj()).zzb(list.size(), list2.size()).zzc((zzyl) Collections.max(list, new zzyk()), (zzyl) Collections.max(list2, new zzyk()), new zzyk()).zza();
    }
}
