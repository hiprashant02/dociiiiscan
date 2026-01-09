package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfxg {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object zza(Iterator it2) {
        if (it2.hasNext()) {
            Object next = it2.next();
            it2.remove();
            return next;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzb(Iterator it2) {
        while (it2.hasNext()) {
            it2.next();
            it2.remove();
        }
    }

    public static boolean zzc(Collection collection, Iterator it2) {
        boolean z10 = false;
        while (it2.hasNext()) {
            z10 |= collection.add(it2.next());
        }
        return z10;
    }
}
