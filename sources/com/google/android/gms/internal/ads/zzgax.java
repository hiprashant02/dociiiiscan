package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgag;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public abstract class zzgax extends zzgag.zzf {
    public static final /* synthetic */ int zza = 0;
    private static final zzgat zzbe;
    private static final zzgcb zzbf = new zzgcb(zzgax.class);
    private volatile int remaining;
    private volatile Set<Throwable> seenExceptions = null;

    static {
        Throwable th2;
        zzgat zzgavVar;
        try {
            zzgavVar = new zzgau(null);
            th2 = null;
        } catch (Throwable th3) {
            th2 = th3;
            zzgavVar = new zzgav(null);
        }
        zzbe = zzgavVar;
        if (th2 != null) {
            zzbf.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgax(int i10) {
        this.remaining = i10;
    }

    abstract void zzE(Set set);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int zzK() {
        return zzbe.zza(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Set zzM() {
        Set<Throwable> set = this.seenExceptions;
        if (set == null) {
            Set newSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
            zzE(newSetFromMap);
            zzbe.zzb(this, null, newSetFromMap);
            Set<Throwable> set2 = this.seenExceptions;
            Objects.requireNonNull(set2);
            return set2;
        }
        return set;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzP() {
        this.seenExceptions = null;
    }
}
