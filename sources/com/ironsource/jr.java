package com.ironsource;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
/* loaded from: classes4.dex */
public final class jr extends ScheduledThreadPoolExecutor {

    /* renamed from: a  reason: collision with root package name */
    private final jk.l<Throwable, xj.e0> f24964a;

    /* renamed from: b  reason: collision with root package name */
    private final jk.l<String, xj.e0> f24965b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static final class b extends kotlin.jvm.internal.s implements jk.l<String, xj.e0> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f24967a = new b();

        b() {
            super(1);
        }

        public final void a(String it2) {
            kotlin.jvm.internal.r.g(it2, "it");
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ xj.e0 invoke(String str) {
            a(str);
            return xj.e0.f54843a;
        }
    }

    public jr() {
        this(0, null, null, 7, null);
    }

    private final String a(String str) {
        return jr.class.getName() + " RuntimeException caught: " + str;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th2) {
        jk.l<Throwable, xj.e0> lVar;
        Throwable e10;
        super.afterExecute(runnable, th2);
        if (th2 != null) {
            this.f24965b.invoke(a(th2.toString()));
            this.f24964a.invoke(th2);
        } else if ((runnable instanceof Future) && ((Future) runnable).isDone()) {
            try {
                ((Future) runnable).get();
            } catch (InterruptedException e11) {
                o9.d().a(e11);
                this.f24965b.invoke(a(e11.toString()));
                Thread.currentThread().interrupt();
            } catch (CancellationException e12) {
                e10 = e12;
                o9.d().a(e10);
                this.f24965b.invoke(a(e10.toString()));
                lVar = this.f24964a;
                lVar.invoke(e10);
            } catch (ExecutionException e13) {
                o9.d().a(e13);
                this.f24965b.invoke(a(e13.toString()));
                lVar = this.f24964a;
                e10 = e13.getCause();
                lVar.invoke(e10);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public jr(int i10, jk.l<? super Throwable, xj.e0> report, jk.l<? super String, xj.e0> log) {
        super(i10, new kk());
        kotlin.jvm.internal.r.g(report, "report");
        kotlin.jvm.internal.r.g(log, "log");
        this.f24964a = report;
        this.f24965b = log;
    }

    public /* synthetic */ jr(int i10, jk.l lVar, jk.l lVar2, int i11, kotlin.jvm.internal.j jVar) {
        this((i11 & 1) != 0 ? kr.f25075a : i10, (i11 & 2) != 0 ? a.f24966a : lVar, (i11 & 4) != 0 ? b.f24967a : lVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static final class a extends kotlin.jvm.internal.s implements jk.l<Throwable, xj.e0> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f24966a = new a();

        a() {
            super(1);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ xj.e0 invoke(Throwable th2) {
            a(th2);
            return xj.e0.f54843a;
        }

        public final void a(Throwable th2) {
        }
    }
}
