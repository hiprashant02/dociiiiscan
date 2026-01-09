package com.google.firebase.concurrent;

import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import hc.a0;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
/* loaded from: classes2.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* renamed from: a */
    static final hc.t<ScheduledExecutorService> f18470a = new hc.t<>(new r());

    /* renamed from: b */
    static final hc.t<ScheduledExecutorService> f18471b = new hc.t<>(new s());

    /* renamed from: c */
    static final hc.t<ScheduledExecutorService> f18472c = new hc.t<>(new t());

    /* renamed from: d */
    private static final hc.t<ScheduledExecutorService> f18473d = new hc.t<>(new u());

    private static StrictMode.ThreadPolicy i() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int i10 = Build.VERSION.SDK_INT;
        detectNetwork.detectResourceMismatches();
        if (i10 >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return detectNetwork.penaltyLog().build();
    }

    private static ThreadFactory j(String str, int i10) {
        return new b(str, i10, null);
    }

    private static ThreadFactory k(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        return new b(str, i10, threadPolicy);
    }

    public static /* synthetic */ ScheduledExecutorService l(hc.d dVar) {
        return f18470a.get();
    }

    public static /* synthetic */ ScheduledExecutorService m(hc.d dVar) {
        return f18472c.get();
    }

    public static /* synthetic */ ScheduledExecutorService n(hc.d dVar) {
        return f18471b.get();
    }

    public static /* synthetic */ Executor o(hc.d dVar) {
        return UiExecutor.INSTANCE;
    }

    public static /* synthetic */ ScheduledExecutorService p() {
        return u(Executors.newFixedThreadPool(4, k("Firebase Background", 10, i())));
    }

    public static /* synthetic */ ScheduledExecutorService q() {
        return u(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), k("Firebase Lite", 0, t())));
    }

    public static /* synthetic */ ScheduledExecutorService r() {
        return u(Executors.newCachedThreadPool(j("Firebase Blocking", 11)));
    }

    public static /* synthetic */ ScheduledExecutorService s() {
        return Executors.newSingleThreadScheduledExecutor(j("Firebase Scheduler", 0));
    }

    private static StrictMode.ThreadPolicy t() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    private static ScheduledExecutorService u(ExecutorService executorService) {
        return new o(executorService, f18473d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<hc.c<?>> getComponents() {
        return Arrays.asList(hc.c.d(a0.a(cc.a.class, ScheduledExecutorService.class), a0.a(cc.a.class, ExecutorService.class), a0.a(cc.a.class, Executor.class)).f(new v()).d(), hc.c.d(a0.a(cc.b.class, ScheduledExecutorService.class), a0.a(cc.b.class, ExecutorService.class), a0.a(cc.b.class, Executor.class)).f(new w()).d(), hc.c.d(a0.a(cc.c.class, ScheduledExecutorService.class), a0.a(cc.c.class, ExecutorService.class), a0.a(cc.c.class, Executor.class)).f(new x()).d(), hc.c.c(a0.a(cc.d.class, Executor.class)).f(new y()).d());
    }
}
