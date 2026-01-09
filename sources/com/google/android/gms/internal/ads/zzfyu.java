package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfyu extends zzfyt implements SortedSet {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfyu(SortedSet sortedSet, zzftx zzftxVar) {
        super(sortedSet, zzftxVar);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.zza).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it2 = this.zza.iterator();
        it2.getClass();
        zzftx zzftxVar = this.zzb;
        zzftxVar.getClass();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (zzftxVar.zza(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new zzfyu(((SortedSet) this.zza).headSet(obj), this.zzb);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSet = (SortedSet) this.zza;
        while (true) {
            zzftx zzftxVar = this.zzb;
            Object last = sortedSet.last();
            if (zzftxVar.zza(last)) {
                return last;
            }
            sortedSet = sortedSet.headSet(last);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new zzfyu(((SortedSet) this.zza).subSet(obj, obj2), this.zzb);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new zzfyu(((SortedSet) this.zza).tailSet(obj), this.zzb);
    }
}
