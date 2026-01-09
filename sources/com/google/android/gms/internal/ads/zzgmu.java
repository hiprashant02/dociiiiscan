package com.google.android.gms.internal.ads;

import java.util.Iterator;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzgmu implements Iterator {
    private final Iterator zza;
    private final Iterator zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzgmu(Iterator it2, Iterator it3, zzgmv zzgmvVar) {
        this.zza = it2;
        this.zzb = it3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.zza.hasNext() && !this.zzb.hasNext()) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it2 = this.zza;
        if (it2.hasNext()) {
            return it2.next();
        }
        return this.zzb.next();
    }
}
