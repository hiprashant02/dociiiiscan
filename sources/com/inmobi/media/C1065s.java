package com.inmobi.media;

import android.content.Context;
import android.media.AudioManager;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C1065s;
import com.inmobi.media.InterfaceC0879f5;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
/* renamed from: com.inmobi.media.s  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1065s {

    /* renamed from: b  reason: collision with root package name */
    public static AudioManager f22904b;

    /* renamed from: c  reason: collision with root package name */
    public static C0993n f22905c;

    /* renamed from: f  reason: collision with root package name */
    public static ScheduledFuture f22908f;

    /* renamed from: h  reason: collision with root package name */
    public static C1038q f22910h;

    /* renamed from: a  reason: collision with root package name */
    public static final C1065s f22903a = new C1065s();

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicBoolean f22906d = new AtomicBoolean(false);

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicReference f22907e = new AtomicReference(null);

    /* renamed from: g  reason: collision with root package name */
    public static final Set f22909g = Collections.synchronizedSet(new LinkedHashSet());

    public static void a(final InterfaceC0879f5 interfaceC0879f5, final Ka listener) {
        kotlin.jvm.internal.r.g(listener, "listener");
        ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22707c.getValue()).execute(new Runnable() { // from class: af.s6
            @Override // java.lang.Runnable
            public final void run() {
                C1065s.b(InterfaceC0879f5.this, listener);
            }
        });
    }

    public static final void b(InterfaceC0879f5 interfaceC0879f5, Ka listener) {
        kotlin.jvm.internal.r.g(listener, "$listener");
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("AdAudioTracker", "Adding audio volume change listener. Existing listeners - " + f22909g.size());
        }
        Set<WeakReference> listeners = f22909g;
        kotlin.jvm.internal.r.f(listeners, "listeners");
        for (WeakReference weakReference : listeners) {
            if (weakReference.get() == null) {
                f22909g.remove(weakReference);
            }
        }
        Set set = f22909g;
        boolean isEmpty = set.isEmpty();
        set.add(new WeakReference(listener));
        Float f10 = (Float) f22907e.get();
        Float valueOf = f10 != null ? Float.valueOf(AbstractC1152y2.a(f10.floatValue() * 100.0f)) : null;
        Ya ya2 = listener.f21624a;
        ya2.b("window.mraidview.broadcastEvent('audioVolumeChange', " + valueOf + ");");
        if (!isEmpty) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).c("AdAudioTracker", "Resuming audio volume change listener");
                return;
            }
            return;
        }
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("AdAudioTracker", "Starting audio volume change listener");
        }
        Context d10 = Kb.d();
        if (d10 == null) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("AdAudioTracker", "Context is null. Cannot start audio volume tracking");
            }
            a((Float) null);
            return;
        }
        LinkedHashMap linkedHashMap = K2.f21604a;
        Throwable e10 = xj.p.e(AbstractC1166z2.a(new r(interfaceC0879f5, d10, ((AdConfig) V4.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null)).getMraid3Config().getMuteChangeInterval())));
        if (e10 != null) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("AdAudioTracker", "Error starting audio volume tracking - " + e10.getMessage());
            }
            a((Float) null);
        }
    }

    public static void c(final InterfaceC0879f5 interfaceC0879f5, final Ka listener) {
        kotlin.jvm.internal.r.g(listener, "listener");
        ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22707c.getValue()).execute(new Runnable() { // from class: af.p6
            @Override // java.lang.Runnable
            public final void run() {
                C1065s.d(InterfaceC0879f5.this, listener);
            }
        });
    }

    public static final void d(InterfaceC0879f5 interfaceC0879f5, Ka listener) {
        kotlin.jvm.internal.r.g(listener, "$listener");
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("AdAudioTracker", "Removing audio volume change listener");
        }
        Set<WeakReference> listeners = f22909g;
        kotlin.jvm.internal.r.f(listeners, "listeners");
        for (WeakReference weakReference : listeners) {
            if (kotlin.jvm.internal.r.b(weakReference.get(), listener)) {
                f22909g.remove(weakReference);
            }
        }
        if (f22909g.isEmpty()) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).c("AdAudioTracker", "Stopping audio volume change listener");
            }
            Context d10 = Kb.d();
            if (d10 == null) {
                if (interfaceC0879f5 != null) {
                    ((C0894g5) interfaceC0879f5).b("AdAudioTracker", "Context is null. Cannot stop audio volume tracking");
                }
                a((Float) null);
            } else if (!f22906d.compareAndSet(true, false)) {
                if (interfaceC0879f5 != null) {
                    ((C0894g5) interfaceC0879f5).c("AdAudioTracker", "Audio volume tracking is already stopped");
                }
            } else {
                if (interfaceC0879f5 != null) {
                    ((C0894g5) interfaceC0879f5).c("AdAudioTracker", "Stopping audio volume tracking");
                }
                Throwable e10 = xj.p.e(AbstractC1166z2.a(new C1023p(d10)));
                if (e10 == null || interfaceC0879f5 == null) {
                    return;
                }
                ((C0894g5) interfaceC0879f5).b("AdAudioTracker", "Error cleaning up audio volume tracker - " + e10.getMessage());
            }
        }
    }

    public static final void e() {
        if (f22906d.get() && b()) {
            a(Float.valueOf(0.0f));
        }
    }

    public static void a(long j10) {
        f22908f = ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22707c.getValue()).scheduleWithFixedDelay(new Runnable() { // from class: af.r6
            @Override // java.lang.Runnable
            public final void run() {
                C1065s.e();
            }
        }, 0L, j10, TimeUnit.MILLISECONDS);
    }

    public static void c() {
        if (!E3.f21428a.H()) {
            a((Float) null);
        } else {
            ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22707c.getValue()).execute(new Runnable() { // from class: af.q6
                @Override // java.lang.Runnable
                public final void run() {
                    C1065s.d();
                }
            });
        }
    }

    public final synchronized float a() {
        float f10;
        boolean b10 = b();
        AudioManager audioManager = f22904b;
        int streamVolume = audioManager != null ? audioManager.getStreamVolume(3) : 0;
        AudioManager audioManager2 = f22904b;
        int streamMaxVolume = audioManager2 != null ? audioManager2.getStreamMaxVolume(3) : 0;
        if (!b10 && streamVolume >= 0) {
            if (streamVolume > streamMaxVolume) {
                f10 = 1.0f;
            } else if (streamMaxVolume != 0) {
                f10 = streamVolume / streamMaxVolume;
            }
        }
        f10 = 0.0f;
        return f10;
    }

    public static void a(Float f10) {
        if (kotlin.jvm.internal.r.a((Float) f22907e.getAndSet(f10), f10)) {
            return;
        }
        for (WeakReference weakReference : f22909g) {
            Ka ka2 = (Ka) weakReference.get();
            if (ka2 != null) {
                Float valueOf = f10 != null ? Float.valueOf(AbstractC1152y2.a(f10.floatValue() * 100.0f)) : null;
                Ya ya2 = ka2.f21624a;
                ya2.b("window.mraidview.broadcastEvent('audioVolumeChange', " + valueOf + ");");
            }
        }
    }

    public static final void d() {
        a(Float.valueOf(f22903a.a()));
    }

    public static boolean b() {
        if (E3.f21428a.H()) {
            AudioManager audioManager = f22904b;
            if (audioManager != null && audioManager.isStreamMute(3)) {
                return true;
            }
        } else {
            AudioManager audioManager2 = f22904b;
            if (audioManager2 != null && audioManager2.getStreamVolume(3) == 0) {
                return true;
            }
        }
        return Kb.o();
    }
}
