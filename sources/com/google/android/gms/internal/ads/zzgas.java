package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public abstract class zzgas extends zzgax {
    private static final zzgcb zzb = new zzgcb(zzgas.class);
    private zzfwr zzc;
    private final boolean zzd;
    private final boolean zzi;

    public zzgas(zzfwr zzfwrVar, boolean z10, boolean z11) {
        super(zzfwrVar.size());
        this.zzc = zzfwrVar;
        this.zzd = z10;
        this.zzi = z11;
    }

    private final void zzQ(int i10, Future future) {
        try {
            zzF(i10, zzgcv.zza(future));
        } catch (ExecutionException e10) {
            zzS(e10.getCause());
        } catch (Throwable th2) {
            zzS(th2);
        }
    }

    public final void zzR(zzfwr zzfwrVar) {
        boolean z10;
        int zzK = zzK();
        int i10 = 0;
        if (zzK >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzftw.zzm(z10, "Less than 0 remaining futures");
        if (zzK == 0) {
            if (zzfwrVar != null) {
                zzfzc it2 = zzfwrVar.iterator();
                while (it2.hasNext()) {
                    Future future = (Future) it2.next();
                    if (!future.isCancelled()) {
                        zzQ(i10, future);
                    }
                    i10++;
                }
            }
            zzP();
            zzG();
            zzI(2);
        }
    }

    private final void zzS(Throwable th2) {
        th2.getClass();
        if (this.zzd && !zzd(th2) && zzV(zzM(), th2)) {
            zzT(th2);
        } else if (th2 instanceof Error) {
            zzT(th2);
        }
    }

    private static void zzT(Throwable th2) {
        String str;
        if (true != (th2 instanceof Error)) {
            str = "Got more than one input Future failure. Logging failures after the first";
        } else {
            str = "Input Future failed with Error";
        }
        zzb.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", str, th2);
    }

    public final void zzU(int i10, com.google.common.util.concurrent.f fVar) {
        try {
            if (fVar.isCancelled()) {
                this.zzc = null;
                cancel(false);
            } else {
                zzQ(i10, fVar);
            }
        } finally {
            zzR(null);
        }
    }

    private static boolean zzV(Set set, Throwable th2) {
        while (th2 != null) {
            if (!set.add(th2)) {
                return false;
            }
            th2 = th2.getCause();
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    final void zzE(Set set) {
        set.getClass();
        if (!isCancelled()) {
            Throwable zzi = zzi();
            Objects.requireNonNull(zzi);
            zzV(set, zzi);
        }
    }

    abstract void zzF(int i10, Object obj);

    abstract void zzG();

    public final void zzH() {
        zzfwr zzfwrVar;
        Objects.requireNonNull(this.zzc);
        if (this.zzc.isEmpty()) {
            zzG();
        } else if (this.zzd) {
            zzfzc it2 = this.zzc.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                com.google.common.util.concurrent.f fVar = (com.google.common.util.concurrent.f) it2.next();
                int i11 = i10 + 1;
                if (fVar.isDone()) {
                    zzU(i10, fVar);
                } else {
                    fVar.addListener(new zzgaq(this, i10, fVar), zzgbg.INSTANCE);
                }
                i10 = i11;
            }
        } else {
            zzfwr zzfwrVar2 = this.zzc;
            if (true != this.zzi) {
                zzfwrVar = null;
            } else {
                zzfwrVar = zzfwrVar2;
            }
            zzgar zzgarVar = new zzgar(this, zzfwrVar);
            zzfzc it3 = zzfwrVar2.iterator();
            while (it3.hasNext()) {
                com.google.common.util.concurrent.f fVar2 = (com.google.common.util.concurrent.f) it3.next();
                if (fVar2.isDone()) {
                    zzR(zzfwrVar);
                } else {
                    fVar2.addListener(zzgarVar, zzgbg.INSTANCE);
                }
            }
        }
    }

    public void zzI(int i10) {
        this.zzc = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.ads.zzgag
    public final String zza() {
        zzfwr zzfwrVar = this.zzc;
        if (zzfwrVar != null) {
            return "futures=".concat(zzfwrVar.toString());
        }
        return super.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgag
    protected final void zzb() {
        zzfwr zzfwrVar = this.zzc;
        boolean z10 = true;
        zzI(1);
        boolean isCancelled = isCancelled();
        if (zzfwrVar == null) {
            z10 = false;
        }
        if (z10 & isCancelled) {
            boolean zzo = zzo();
            zzfzc it2 = zzfwrVar.iterator();
            while (it2.hasNext()) {
                ((Future) it2.next()).cancel(zzo);
            }
        }
    }
}
