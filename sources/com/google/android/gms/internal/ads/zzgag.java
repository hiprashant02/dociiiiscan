package com.google.android.gms.internal.ads;

import com.ironsource.b9;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public abstract class zzgag<V> extends zzgah<V> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
    /* loaded from: classes3.dex */
    public final class zza {
        static final zza zza;
        static final zza zzb;
        final boolean zzc;
        final Throwable zzd;

        static {
            if (zzgah.zzg) {
                zzb = null;
                zza = null;
                return;
            }
            zzb = new zza(false, null);
            zza = new zza(true, null);
        }

        zza(boolean z10, Throwable th2) {
            this.zzc = z10;
            this.zzd = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
    /* loaded from: classes3.dex */
    public final class zzb<V> implements Runnable {
        final zzgag<V> zza;
        final com.google.common.util.concurrent.f<? extends V> zzb;

        zzb(zzgag zzgagVar, com.google.common.util.concurrent.f fVar) {
            this.zza = zzgagVar;
            this.zzb = fVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.zza.zzw() == this) {
                if (zzgah.zzD(this.zza, this, zzgag.zze(this.zzb))) {
                    zzgag.zzF(this.zza, false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
    /* loaded from: classes3.dex */
    public final class zzd {
        static final zzd zza = new zzd();
        zzd next;
        final Runnable zzb;
        final Executor zzc;

        zzd() {
            this.zzb = null;
            this.zzc = null;
        }

        zzd(Runnable runnable, Executor executor) {
            this.zzb = runnable;
            this.zzc = executor;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
    /* loaded from: classes3.dex */
    public interface zze<V> extends com.google.common.util.concurrent.f<V> {
        @Override // com.google.common.util.concurrent.f
        /* synthetic */ void addListener(Runnable runnable, Executor executor);
    }

    /* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
    /* loaded from: classes3.dex */
    abstract class zzf<V> extends zzgag<V> implements zze<V> {
    }

    private final void zzE(StringBuilder sb2) {
        try {
            Object zzf2 = zzf(this);
            sb2.append("SUCCESS, result=[");
            if (zzf2 == null) {
                sb2.append("null");
            } else if (zzf2 == this) {
                sb2.append("this future");
            } else {
                sb2.append(zzf2.getClass().getName());
                sb2.append("@");
                sb2.append(Integer.toHexString(System.identityHashCode(zzf2)));
            }
            sb2.append(b9.i.f23668e);
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (ExecutionException e10) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e10.getCause());
            sb2.append(b9.i.f23668e);
        } catch (Exception e11) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e11.getClass());
            sb2.append(" thrown from get()]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzF(zzgag zzgagVar, boolean z10) {
        zzd zzdVar = null;
        while (true) {
            zzgagVar.zzB();
            if (z10) {
                zzgagVar.zzk();
            }
            zzgagVar.zzb();
            zzd zzdVar2 = zzdVar;
            zzd zzq = zzgagVar.zzq(zzd.zza);
            zzd zzdVar3 = zzdVar2;
            while (zzq != null) {
                zzd zzdVar4 = zzq.next;
                zzq.next = zzdVar3;
                zzdVar3 = zzq;
                zzq = zzdVar4;
            }
            while (zzdVar3 != null) {
                zzdVar = zzdVar3.next;
                Runnable runnable = zzdVar3.zzb;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof zzb) {
                    zzb zzbVar = (zzb) runnable2;
                    zzgagVar = zzbVar.zza;
                    if (zzgagVar.zzw() == zzbVar && zzgah.zzD(zzgagVar, zzbVar, zze(zzbVar.zzb))) {
                        break;
                    }
                } else {
                    Executor executor = zzdVar3.zzc;
                    Objects.requireNonNull(executor);
                    zzG(runnable2, executor);
                }
                zzdVar3 = zzdVar;
            }
            return;
            z10 = false;
        }
    }

    private static void zzG(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            Logger zza2 = zzgah.zzf.zza();
            Level level = Level.SEVERE;
            String valueOf = String.valueOf(runnable);
            String valueOf2 = String.valueOf(executor);
            zza2.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + valueOf + " with executor " + valueOf2, (Throwable) e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object zze(com.google.common.util.concurrent.f fVar) {
        Throwable zzi;
        if (fVar instanceof zze) {
            Object zzw = ((zzgag) fVar).zzw();
            if (zzw instanceof zza) {
                zza zzaVar = (zza) zzw;
                if (zzaVar.zzc) {
                    Throwable th2 = zzaVar.zzd;
                    zzw = th2 != null ? new zza(false, th2) : zza.zzb;
                }
            }
            Objects.requireNonNull(zzw);
            return zzw;
        } else if ((fVar instanceof zzgcw) && (zzi = ((zzgcw) fVar).zzi()) != null) {
            return new zzc(zzi);
        } else {
            boolean isCancelled = fVar.isCancelled();
            if ((!zzgah.zzg) & isCancelled) {
                zza zzaVar2 = zza.zzb;
                Objects.requireNonNull(zzaVar2);
                return zzaVar2;
            }
            try {
                Object zzf2 = zzf(fVar);
                if (isCancelled) {
                    String valueOf = String.valueOf(fVar);
                    return new zza(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + valueOf));
                } else if (zzf2 == null) {
                    return zzgah.zze;
                } else {
                    return zzf2;
                }
            } catch (Error e10) {
                e = e10;
                return new zzc(e);
            } catch (CancellationException e11) {
                if (!isCancelled) {
                    return new zzc(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(fVar)), e11));
                }
                return new zza(false, e11);
            } catch (ExecutionException e12) {
                if (isCancelled) {
                    return new zza(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(fVar)), e12));
                }
                return new zzc(e12.getCause());
            } catch (Exception e13) {
                e = e13;
                return new zzc(e);
            }
        }
    }

    private static Object zzf(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object zzh(Object obj) {
        if (!(obj instanceof zza)) {
            if (!(obj instanceof zzc)) {
                if (obj == zzgah.zze) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((zzc) obj).zzb);
        }
        Throwable th2 = ((zza) obj).zzd;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(th2);
        throw cancellationException;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzm(Object obj) {
        if (!(obj instanceof zzb)) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgah, com.google.common.util.concurrent.f
    public void addListener(Runnable runnable, Executor executor) {
        zzd zzr;
        zzftw.zzc(runnable, "Runnable was null.");
        zzftw.zzc(executor, "Executor was null.");
        if (!isDone() && (zzr = zzr()) != zzd.zza) {
            zzd zzdVar = new zzd(runnable, executor);
            do {
                zzdVar.next = zzr;
                if (zzC(zzr, zzdVar)) {
                    return;
                }
                zzr = zzr();
            } while (zzr != zzd.zza);
            zzG(runnable, executor);
        }
        zzG(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        boolean z11;
        zza zzaVar;
        boolean z12;
        Object zzw = zzw();
        boolean z13 = zzw instanceof zzb;
        if (zzw == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!(z13 | z11)) {
            return false;
        }
        if (zzgah.zzg) {
            zzaVar = new zza(z10, new CancellationException("Future.cancel() was called."));
        } else {
            if (z10) {
                zzaVar = zza.zza;
            } else {
                zzaVar = zza.zzb;
            }
            Objects.requireNonNull(zzaVar);
        }
        zzgag<V> zzgagVar = this;
        boolean z14 = false;
        while (true) {
            if (zzgah.zzD(zzgagVar, zzw, zzaVar)) {
                zzF(zzgagVar, z10);
                if (!(zzw instanceof zzb)) {
                    break;
                }
                com.google.common.util.concurrent.f<? extends V> fVar = ((zzb) zzw).zzb;
                if (fVar instanceof zze) {
                    zzgagVar = (zzgag) fVar;
                    zzw = zzgagVar.zzw();
                    if (zzw == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z12 && !(zzw instanceof zzb)) {
                        break;
                    }
                    z14 = true;
                } else {
                    fVar.cancel(z10);
                    break;
                }
            } else {
                zzw = zzgagVar.zzw();
                if (zzm(zzw)) {
                    return z14;
                }
            }
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return zzu();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return zzw() instanceof zza;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        boolean z10;
        Object zzw = zzw();
        boolean zzm = zzm(zzw);
        if (zzw != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        return z10 & zzm;
    }

    public String toString() {
        String concat;
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            zzE(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object zzw = zzw();
            if (zzw instanceof zzb) {
                sb2.append(", setFuture=[");
                com.google.common.util.concurrent.f<? extends V> fVar = ((zzb) zzw).zzb;
                try {
                    if (fVar == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(fVar);
                    }
                } catch (Throwable th2) {
                    zzgcl.zzb(th2);
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(th2.getClass());
                }
                sb2.append(b9.i.f23668e);
            } else {
                try {
                    concat = zzfun.zza(zza());
                } catch (Throwable th3) {
                    zzgcl.zzb(th3);
                    concat = "Exception thrown from implementation: ".concat(String.valueOf(th3.getClass()));
                }
                if (concat != null) {
                    sb2.append(", info=[");
                    sb2.append(concat);
                    sb2.append(b9.i.f23668e);
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                zzE(sb2);
            }
        }
        sb2.append(b9.i.f23668e);
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String zza() {
        if (this instanceof ScheduledFuture) {
            long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
            return "remaining delay=[" + delay + " ms]";
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean zzc(Object obj) {
        if (obj == null) {
            obj = zzgah.zze;
        }
        if (!zzgah.zzD(this, null, obj)) {
            return false;
        }
        zzF(this, false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean zzd(Throwable th2) {
        th2.getClass();
        if (!zzgah.zzD(this, null, new zzc(th2))) {
            return false;
        }
        zzF(this, false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.ads.zzgcw
    public final Throwable zzi() {
        if (this instanceof zze) {
            Object zzw = zzw();
            if (zzw instanceof zzc) {
                return ((zzc) zzw).zzb;
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzl(Future future) {
        boolean z10;
        if (future != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 & isCancelled()) {
            future.cancel(zzo());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean zzn(com.google.common.util.concurrent.f fVar) {
        zzc zzcVar;
        fVar.getClass();
        Object zzw = zzw();
        if (zzw == null) {
            if (fVar.isDone()) {
                if (!zzgah.zzD(this, null, zze(fVar))) {
                    return false;
                }
                zzF(this, false);
                return true;
            }
            zzb zzbVar = new zzb(this, fVar);
            if (zzgah.zzD(this, null, zzbVar)) {
                try {
                    fVar.addListener(zzbVar, zzgbg.INSTANCE);
                } catch (Throwable th2) {
                    try {
                        zzcVar = new zzc(th2);
                    } catch (Error | Exception unused) {
                        zzcVar = zzc.zza;
                    }
                    zzgah.zzD(this, zzbVar, zzcVar);
                }
                return true;
            }
            zzw = zzw();
        }
        if (zzw instanceof zza) {
            fVar.cancel(((zza) zzw).zzc);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean zzo() {
        Object zzw = zzw();
        if ((zzw instanceof zza) && ((zza) zzw).zzc) {
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return zzv(j10, timeUnit);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
    /* loaded from: classes3.dex */
    public final class zzc {
        static final zzc zza = new zzc(new AnonymousClass1("Failure occurred while trying to finish a future."));
        final Throwable zzb;

        zzc(Throwable th2) {
            th2.getClass();
            this.zzb = th2;
        }

        /* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
        /* renamed from: com.google.android.gms.internal.ads.zzgag$zzc$1  reason: invalid class name */
        /* loaded from: classes3.dex */
        class AnonymousClass1 extends Throwable {
            AnonymousClass1(String str) {
                super("Failure occurred while trying to finish a future.");
            }

            @Override // java.lang.Throwable
            public final Throwable fillInStackTrace() {
                return this;
            }
        }
    }

    protected void zzb() {
    }

    protected void zzk() {
    }
}
