package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
class zzfvl implements Iterator {
    final Iterator zza;
    final Collection zzb;
    final /* synthetic */ zzfvm zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfvl(zzfvm zzfvmVar, Iterator it2) {
        this.zzc = zzfvmVar;
        this.zzb = zzfvmVar.zzb;
        this.zza = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zza();
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        zza();
        return this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i10;
        this.zza.remove();
        zzfvm zzfvmVar = this.zzc;
        zzfvp zzfvpVar = zzfvmVar.zze;
        i10 = zzfvpVar.zzb;
        zzfvpVar.zzb = i10 - 1;
        zzfvmVar.zzc();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza() {
        zzfvm zzfvmVar = this.zzc;
        zzfvmVar.zzb();
        if (zzfvmVar.zzb == this.zzb) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfvl(zzfvm zzfvmVar) {
        Iterator it2;
        this.zzc = zzfvmVar;
        Collection collection = zzfvmVar.zzb;
        this.zzb = collection;
        if (collection instanceof List) {
            it2 = ((List) collection).listIterator();
        } else {
            it2 = collection.iterator();
        }
        this.zza = it2;
    }
}
