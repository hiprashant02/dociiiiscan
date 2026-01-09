package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgag;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public abstract class zzgah<V> extends zzgcw implements com.google.common.util.concurrent.f<V> {
    private static final zza zza;
    static final Object zze = new Object();
    static final zzgcb zzf = new zzgcb(zzgag.class);
    static final boolean zzg;
    public static final /* synthetic */ int zzh = 0;
    private volatile zzgag.zzd listeners;
    private volatile Object value;
    private volatile zze waiters;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
    /* loaded from: classes3.dex */
    public abstract class zza {
        /* synthetic */ zza(zzgal zzgalVar) {
        }

        abstract zzgag.zzd zza(zzgah zzgahVar, zzgag.zzd zzdVar);

        abstract zze zzb(zzgah zzgahVar, zze zzeVar);

        abstract void zzc(zze zzeVar, zze zzeVar2);

        abstract void zzd(zze zzeVar, Thread thread);

        abstract boolean zze(zzgah zzgahVar, zzgag.zzd zzdVar, zzgag.zzd zzdVar2);

        abstract boolean zzf(zzgah zzgahVar, Object obj, Object obj2);

        abstract boolean zzg(zzgah zzgahVar, zze zzeVar, zze zzeVar2);
    }

    /* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
    /* loaded from: classes3.dex */
    final class zzb extends zza {
        private static final AtomicReferenceFieldUpdater<zze, Thread> zza = AtomicReferenceFieldUpdater.newUpdater(zze.class, Thread.class, "thread");
        private static final AtomicReferenceFieldUpdater<zze, zze> zzb = AtomicReferenceFieldUpdater.newUpdater(zze.class, zze.class, "next");
        private static final AtomicReferenceFieldUpdater<? super zzgah<?>, zze> zzc;
        private static final AtomicReferenceFieldUpdater<? super zzgah<?>, zzgag.zzd> zzd;
        private static final AtomicReferenceFieldUpdater<? super zzgah<?>, Object> zze;

        static {
            int i10 = zzgah.zzh;
            zzc = AtomicReferenceFieldUpdater.newUpdater(zzgah.class, zze.class, "waiters");
            zzd = AtomicReferenceFieldUpdater.newUpdater(zzgah.class, zzgag.zzd.class, "listeners");
            zze = AtomicReferenceFieldUpdater.newUpdater(zzgah.class, Object.class, "value");
        }

        private zzb() {
            throw null;
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final zzgag.zzd zza(zzgah zzgahVar, zzgag.zzd zzdVar) {
            return zzd.getAndSet(zzgahVar, zzdVar);
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final zze zzb(zzgah zzgahVar, zze zzeVar) {
            return zzc.getAndSet(zzgahVar, zzeVar);
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final void zzc(zze zzeVar, zze zzeVar2) {
            zzb.lazySet(zzeVar, zzeVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final void zzd(zze zzeVar, Thread thread) {
            zza.lazySet(zzeVar, thread);
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final boolean zze(zzgah zzgahVar, zzgag.zzd zzdVar, zzgag.zzd zzdVar2) {
            return zzgai.zza(zzd, zzgahVar, zzdVar, zzdVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final boolean zzf(zzgah zzgahVar, Object obj, Object obj2) {
            return zzgai.zza(zze, zzgahVar, obj, obj2);
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final boolean zzg(zzgah zzgahVar, zze zzeVar, zze zzeVar2) {
            return zzgai.zza(zzc, zzgahVar, zzeVar, zzeVar2);
        }

        /* synthetic */ zzb(zzgal zzgalVar) {
            super(null);
        }
    }

    /* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
    /* loaded from: classes3.dex */
    final class zzc extends zza {
        private zzc() {
            throw null;
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final zzgag.zzd zza(zzgah zzgahVar, zzgag.zzd zzdVar) {
            zzgag.zzd zzdVar2;
            synchronized (zzgahVar) {
                zzdVar2 = zzgahVar.listeners;
                if (zzdVar2 != zzdVar) {
                    zzgahVar.listeners = zzdVar;
                }
            }
            return zzdVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final zze zzb(zzgah zzgahVar, zze zzeVar) {
            zze zzeVar2;
            synchronized (zzgahVar) {
                zzeVar2 = zzgahVar.waiters;
                if (zzeVar2 != zzeVar) {
                    zzgahVar.waiters = zzeVar;
                }
            }
            return zzeVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final void zzc(zze zzeVar, zze zzeVar2) {
            zzeVar.next = zzeVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final void zzd(zze zzeVar, Thread thread) {
            zzeVar.thread = thread;
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final boolean zze(zzgah zzgahVar, zzgag.zzd zzdVar, zzgag.zzd zzdVar2) {
            synchronized (zzgahVar) {
                if (zzgahVar.listeners == zzdVar) {
                    zzgahVar.listeners = zzdVar2;
                    return true;
                }
                return false;
            }
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final boolean zzf(zzgah zzgahVar, Object obj, Object obj2) {
            synchronized (zzgahVar) {
                if (zzgahVar.value == obj) {
                    zzgahVar.value = obj2;
                    return true;
                }
                return false;
            }
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final boolean zzg(zzgah zzgahVar, zze zzeVar, zze zzeVar2) {
            synchronized (zzgahVar) {
                if (zzgahVar.waiters == zzeVar) {
                    zzgahVar.waiters = zzeVar2;
                    return true;
                }
                return false;
            }
        }

        /* synthetic */ zzc(zzgal zzgalVar) {
            super(null);
        }
    }

    /* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
    /* loaded from: classes3.dex */
    final class zzd extends zza {
        static final Unsafe zza;
        static final long zzb;
        static final long zzc;
        static final long zzd;
        static final long zze;
        static final long zzf;
        public static final /* synthetic */ int zzg = 0;

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e10) {
                    throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new zzgak());
            }
            try {
                zzc = unsafe.objectFieldOffset(zzgah.class.getDeclaredField("waiters"));
                zzb = unsafe.objectFieldOffset(zzgah.class.getDeclaredField("listeners"));
                zzd = unsafe.objectFieldOffset(zzgah.class.getDeclaredField("value"));
                zze = unsafe.objectFieldOffset(zze.class.getDeclaredField("thread"));
                zzf = unsafe.objectFieldOffset(zze.class.getDeclaredField("next"));
                zza = unsafe;
            } catch (NoSuchFieldException e11) {
                throw new RuntimeException(e11);
            }
        }

        private zzd() {
            throw null;
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final zzgag.zzd zza(zzgah zzgahVar, zzgag.zzd zzdVar) {
            zzgag.zzd zzdVar2;
            do {
                zzdVar2 = zzgahVar.listeners;
                if (zzdVar == zzdVar2) {
                    break;
                }
            } while (!zze(zzgahVar, zzdVar2, zzdVar));
            return zzdVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final zze zzb(zzgah zzgahVar, zze zzeVar) {
            zze zzeVar2;
            do {
                zzeVar2 = zzgahVar.waiters;
                if (zzeVar == zzeVar2) {
                    break;
                }
            } while (!zzg(zzgahVar, zzeVar2, zzeVar));
            return zzeVar2;
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final void zzc(zze zzeVar, zze zzeVar2) {
            zza.putObject(zzeVar, zzf, zzeVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final void zzd(zze zzeVar, Thread thread) {
            zza.putObject(zzeVar, zze, thread);
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final boolean zze(zzgah zzgahVar, zzgag.zzd zzdVar, zzgag.zzd zzdVar2) {
            return zzgaj.zza(zza, zzgahVar, zzb, zzdVar, zzdVar2);
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final boolean zzf(zzgah zzgahVar, Object obj, Object obj2) {
            return zzgaj.zza(zza, zzgahVar, zzd, obj, obj2);
        }

        @Override // com.google.android.gms.internal.ads.zzgah.zza
        final boolean zzg(zzgah zzgahVar, zze zzeVar, zze zzeVar2) {
            return zzgaj.zza(zza, zzgahVar, zzc, zzeVar, zzeVar2);
        }

        /* synthetic */ zzd(zzgal zzgalVar) {
            super(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
    /* loaded from: classes3.dex */
    public final class zze {
        static final zze zza = new zze(false);
        volatile zze next;
        volatile Thread thread;

        zze() {
            zzgah.zzA(this, Thread.currentThread());
        }

        zze(boolean z10) {
        }
    }

    static {
        boolean z10;
        Throwable th2;
        Throwable th3;
        zza zzcVar;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", TelemetryEventStrings.Value.FALSE));
        } catch (SecurityException unused) {
            z10 = false;
        }
        zzg = z10;
        try {
            zzcVar = new zzd(null);
            th2 = null;
            th3 = null;
        } catch (Error | Exception e10) {
            try {
                th3 = null;
                th2 = e10;
                zzcVar = new zzb(null);
            } catch (Error | Exception e11) {
                th2 = e10;
                th3 = e11;
                zzcVar = new zzc(null);
            }
        }
        zza = zzcVar;
        if (th3 != null) {
            zzgcb zzgcbVar = zzf;
            Logger zza2 = zzgcbVar.zza();
            Level level = Level.SEVERE;
            zza2.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            zzgcbVar.zza().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th3);
        }
    }

    static /* synthetic */ void zzA(zze zzeVar, Thread thread) {
        zza.zzd(zzeVar, thread);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzD(zzgah zzgahVar, Object obj, Object obj2) {
        return zza.zzf(zzgahVar, obj, obj2);
    }

    private final void zza(zze zzeVar) {
        zzeVar.thread = null;
        while (true) {
            zze zzeVar2 = this.waiters;
            if (zzeVar2 != zze.zza) {
                zze zzeVar3 = null;
                while (zzeVar2 != null) {
                    zze zzeVar4 = zzeVar2.next;
                    if (zzeVar2.thread != null) {
                        zzeVar3 = zzeVar2;
                    } else if (zzeVar3 != null) {
                        zzeVar3.next = zzeVar4;
                        if (zzeVar3.thread == null) {
                            break;
                        }
                    } else if (!zza.zzg(this, zzeVar2, zzeVar4)) {
                        break;
                    }
                    zzeVar2 = zzeVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract /* synthetic */ void addListener(Runnable runnable, Executor executor);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzB() {
        for (zze zzb2 = zza.zzb(this, zze.zza); zzb2 != null; zzb2 = zzb2.next) {
            Thread thread = zzb2.thread;
            if (thread != null) {
                zzb2.thread = null;
                LockSupport.unpark(thread);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zzC(zzgag.zzd zzdVar, zzgag.zzd zzdVar2) {
        return zza.zze(this, zzdVar, zzdVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzgag.zzd zzq(zzgag.zzd zzdVar) {
        return zza.zza(this, zzdVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzgag.zzd zzr() {
        return this.listeners;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object zzu() {
        boolean z10;
        Object obj;
        boolean z11;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if (obj2 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 & zzgag.zzm(obj2)) {
                return zzgag.zzh(obj2);
            }
            zze zzeVar = this.waiters;
            if (zzeVar != zze.zza) {
                zze zzeVar2 = new zze();
                do {
                    zza zzaVar = zza;
                    zzaVar.zzc(zzeVar2, zzeVar);
                    if (zzaVar.zzg(this, zzeVar, zzeVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                                if (obj != null) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                            } else {
                                zza(zzeVar2);
                                throw new InterruptedException();
                            }
                        } while (!(z11 & zzgag.zzm(obj)));
                        return zzgag.zzh(obj);
                    }
                    zzeVar = this.waiters;
                } while (zzeVar != zze.zza);
                Object obj3 = this.value;
                Objects.requireNonNull(obj3);
                return zzgag.zzh(obj3);
            }
            Object obj32 = this.value;
            Objects.requireNonNull(obj32);
            return zzgag.zzh(obj32);
        }
        throw new InterruptedException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object zzv(long j10, TimeUnit timeUnit) {
        boolean z10;
        long j11;
        boolean z11;
        boolean z12;
        long nanos = timeUnit.toNanos(j10);
        if (!Thread.interrupted()) {
            Object obj = this.value;
            boolean z13 = true;
            if (obj != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 & zzgag.zzm(obj)) {
                return zzgag.zzh(obj);
            }
            if (nanos > 0) {
                j11 = System.nanoTime() + nanos;
            } else {
                j11 = 0;
            }
            if (nanos >= 1000) {
                zze zzeVar = this.waiters;
                if (zzeVar != zze.zza) {
                    zze zzeVar2 = new zze();
                    do {
                        zza zzaVar = zza;
                        zzaVar.zzc(zzeVar2, zzeVar);
                        if (zzaVar.zzg(this, zzeVar, zzeVar2)) {
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.value;
                                    if (obj2 != null) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12 & zzgag.zzm(obj2)) {
                                        return zzgag.zzh(obj2);
                                    }
                                    nanos = j11 - System.nanoTime();
                                } else {
                                    zza(zzeVar2);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            zza(zzeVar2);
                        } else {
                            zzeVar = this.waiters;
                        }
                    } while (zzeVar != zze.zza);
                    Object obj3 = this.value;
                    Objects.requireNonNull(obj3);
                    return zzgag.zzh(obj3);
                }
                Object obj32 = this.value;
                Objects.requireNonNull(obj32);
                return zzgag.zzh(obj32);
            }
            while (nanos > 0) {
                Object obj4 = this.value;
                if (obj4 != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11 & zzgag.zzm(obj4)) {
                    return zzgag.zzh(obj4);
                }
                if (!Thread.interrupted()) {
                    nanos = j11 - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String obj5 = toString();
            String obj6 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj6.toLowerCase(locale);
            String str = "Waited " + j10 + TokenAuthenticationScheme.SCHEME_DELIMITER + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String concat = str.concat(" (plus ");
                long j12 = -nanos;
                long convert = timeUnit.convert(j12, TimeUnit.NANOSECONDS);
                long nanos2 = j12 - timeUnit.toNanos(convert);
                int i10 = (convert > 0L ? 1 : (convert == 0L ? 0 : -1));
                if (i10 != 0 && nanos2 <= 1000) {
                    z13 = false;
                }
                if (i10 > 0) {
                    String str2 = concat + convert + TokenAuthenticationScheme.SCHEME_DELIMITER + lowerCase;
                    if (z13) {
                        str2 = str2.concat(SchemaConstants.SEPARATOR_COMMA);
                    }
                    concat = str2.concat(TokenAuthenticationScheme.SCHEME_DELIMITER);
                }
                if (z13) {
                    concat = concat + nanos2 + " nanoseconds ";
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(str + " for " + obj5);
        }
        throw new InterruptedException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object zzw() {
        return this.value;
    }
}
