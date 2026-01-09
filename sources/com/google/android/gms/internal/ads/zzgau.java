package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzgau extends zzgat {
    private static final AtomicReferenceFieldUpdater zza;
    private static final AtomicIntegerFieldUpdater zzb;

    static {
        int i10 = zzgax.zza;
        zza = AtomicReferenceFieldUpdater.newUpdater(zzgax.class, Set.class, "seenExceptions");
        zzb = AtomicIntegerFieldUpdater.newUpdater(zzgax.class, "remaining");
    }

    private zzgau() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.ads.zzgat
    public final int zza(zzgax zzgaxVar) {
        return zzb.decrementAndGet(zzgaxVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.ads.zzgat
    public final void zzb(zzgax zzgaxVar, Set set, Set set2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = zza;
        while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, zzgaxVar, null, set2) && atomicReferenceFieldUpdater.get(zzgaxVar) == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzgau(zzgaw zzgawVar) {
        super(null);
    }
}
