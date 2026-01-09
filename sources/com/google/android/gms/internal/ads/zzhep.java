package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzhep extends AbstractList {
    private static final zzheq zzc = zzheq.zzb(zzhep.class);
    final List zza;
    final Iterator zzb;

    public zzhep(List list, Iterator it2) {
        this.zza = list;
        this.zzb = it2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        List list = this.zza;
        if (list.size() > i10) {
            return list.get(i10);
        }
        Iterator it2 = this.zzb;
        if (it2.hasNext()) {
            list.add(it2.next());
            return get(i10);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new zzheo(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        zzheq zzheqVar = zzc;
        zzheqVar.zza("potentially expensive size() call");
        zzheqVar.zza("blowup running");
        while (true) {
            Iterator it2 = this.zzb;
            if (it2.hasNext()) {
                this.zza.add(it2.next());
            } else {
                return this.zza.size();
            }
        }
    }
}
