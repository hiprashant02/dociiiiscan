package com.google.android.gms.internal.ads;

import java.util.Deque;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingDeque;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfco {
    private final Deque zza = new LinkedBlockingDeque();
    private final Callable zzb;
    private final zzgcd zzc;

    public zzfco(Callable callable, zzgcd zzgcdVar) {
        this.zzb = callable;
        this.zzc = zzgcdVar;
    }

    public final synchronized com.google.common.util.concurrent.f zza() {
        zzc(1);
        return (com.google.common.util.concurrent.f) this.zza.poll();
    }

    public final synchronized void zzb(com.google.common.util.concurrent.f fVar) {
        this.zza.addFirst(fVar);
    }

    public final synchronized void zzc(int i10) {
        Deque deque = this.zza;
        int size = i10 - deque.size();
        for (int i11 = 0; i11 < size; i11++) {
            deque.add(this.zzc.zzb(this.zzb));
        }
    }
}
