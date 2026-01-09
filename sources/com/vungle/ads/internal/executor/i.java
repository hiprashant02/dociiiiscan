package com.vungle.ads.internal.executor;

import com.vungle.ads.OutOfMemory;
import com.vungle.ads.internal.util.o;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
/* compiled from: VungleThreadPoolExecutor.kt */
/* loaded from: classes5.dex */
public final class i extends ThreadPoolExecutor {
    public static final a Companion = new a(null);
    private static final String TAG = "VungleThreadPool";
    private final com.vungle.ads.internal.executor.c threadFactory;

    /* compiled from: VungleThreadPoolExecutor.kt */
    /* loaded from: classes5.dex */
    public static final class a {

        /* compiled from: VungleThreadPoolExecutor.kt */
        /* renamed from: com.vungle.ads.internal.executor.i$a$a */
        /* loaded from: classes5.dex */
        public static final class C0469a extends com.vungle.ads.internal.task.h {
            final /* synthetic */ Runnable $command;
            final /* synthetic */ Runnable $fail;

            C0469a(Runnable runnable, Runnable runnable2) {
                this.$command = runnable;
                this.$fail = runnable2;
            }

            @Override // com.vungle.ads.internal.task.h, java.lang.Comparable
            public int compareTo(Object other) {
                r.g(other, "other");
                if (other instanceof com.vungle.ads.internal.task.h) {
                    return r.i(((com.vungle.ads.internal.task.h) other).getPriority(), getPriority());
                }
                return 0;
            }

            @Override // com.vungle.ads.internal.task.h
            public int getPriority() {
                return ((com.vungle.ads.internal.task.h) this.$command).getPriority();
            }

            @Override // java.lang.Runnable
            public void run() {
                i.Companion.wrapRunnableWithFail(this.$command, this.$fail);
            }
        }

        /* compiled from: VungleThreadPoolExecutor.kt */
        /* loaded from: classes5.dex */
        public static final class b implements b {
            final /* synthetic */ Runnable $command;
            final /* synthetic */ Runnable $fail;

            b(Runnable runnable, Runnable runnable2) {
                this.$command = runnable;
                this.$fail = runnable2;
            }

            @Override // java.lang.Comparable
            public int compareTo(Object other) {
                r.g(other, "other");
                Runnable runnable = this.$command;
                if (runnable instanceof com.vungle.ads.internal.task.h) {
                    return ((com.vungle.ads.internal.task.h) runnable).compareTo(other);
                }
                return 0;
            }

            @Override // java.lang.Runnable
            public void run() {
                i.Companion.wrapRunnableWithFail(this.$command, this.$fail);
            }
        }

        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        public final <T> Callable<T> getWrappedCallableWithFallback(Callable<T> callable, jk.a<e0> aVar) {
            return new h(callable, aVar);
        }

        /* renamed from: getWrappedCallableWithFallback$lambda-0 */
        public static final Object m37getWrappedCallableWithFallback$lambda0(Callable command, jk.a failFallback) {
            r.g(command, "$command");
            r.g(failFallback, "$failFallback");
            try {
                return command.call();
            } catch (OutOfMemoryError unused) {
                failFallback.invoke();
                return null;
            }
        }

        public final b getWrappedRunnableWithFail(Runnable runnable, Runnable runnable2) {
            if (runnable instanceof com.vungle.ads.internal.task.h) {
                return new C0469a(runnable, runnable2);
            }
            return new b(runnable, runnable2);
        }

        public final void wrapRunnableWithFail(Runnable runnable, Runnable runnable2) {
            try {
                runnable.run();
            } catch (OutOfMemoryError unused) {
                runnable2.run();
            }
        }
    }

    /* compiled from: VungleThreadPoolExecutor.kt */
    /* loaded from: classes5.dex */
    public interface b extends Comparable<Object>, Runnable {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VungleThreadPoolExecutor.kt */
    /* loaded from: classes5.dex */
    public static final class c extends s implements jk.a<e0> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c() {
            super(0);
            i.this = r1;
        }

        @Override // jk.a
        public /* bridge */ /* synthetic */ e0 invoke() {
            invoke2();
            return e0.f54843a;
        }

        /* renamed from: invoke */
        public final void invoke2() {
            new OutOfMemory("submit callable error in " + i.this.executorName()).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    public i(int i10, int i11, long j10, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, com.vungle.ads.internal.executor.c cVar) {
        super(i10, i11, j10, timeUnit, blockingQueue, cVar);
        this.threadFactory = cVar;
        allowCoreThreadTimeOut(true);
    }

    /* renamed from: execute$lambda-0 */
    public static final void m34execute$lambda0(i this$0) {
        r.g(this$0, "this$0");
        new OutOfMemory("execute error in " + this$0.executorName()).logErrorNoReturnValue$vungle_ads_release();
    }

    public final String executorName() {
        String name;
        com.vungle.ads.internal.executor.c cVar = this.threadFactory;
        if (cVar == null || (name = cVar.getName()) == null) {
            return "VungleThreadPoolExecutor";
        }
        return name;
    }

    /* renamed from: submit$lambda-1 */
    public static final void m35submit$lambda1(i this$0) {
        r.g(this$0, "this$0");
        new OutOfMemory("submit error in " + this$0.executorName()).logErrorNoReturnValue$vungle_ads_release();
    }

    /* renamed from: submit$lambda-2 */
    public static final void m36submit$lambda2(i this$0) {
        r.g(this$0, "this$0");
        new OutOfMemory("submit error with result in " + this$0.executorName()).logErrorNoReturnValue$vungle_ads_release();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable command) {
        r.g(command, "command");
        try {
            super.execute(Companion.getWrappedRunnableWithFail(command, new e(this)));
        } catch (Exception e10) {
            o.Companion.e(TAG, "execute exception", e10);
        } catch (OutOfMemoryError e11) {
            String str = "execute error in " + executorName() + ": " + e11.getLocalizedMessage();
            o.Companion.e(TAG, str, e11);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final com.vungle.ads.internal.executor.c getThreadFactory() {
        return this.threadFactory;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable task) {
        r.g(task, "task");
        try {
            Future<?> submit = super.submit(Companion.getWrappedRunnableWithFail(task, new g(this)));
            r.f(submit, "{\n            super.subm…\n            })\n        }");
            return submit;
        } catch (Exception e10) {
            o.Companion.e(TAG, "submit exception", e10);
            return new com.vungle.ads.internal.executor.b(null);
        } catch (OutOfMemoryError e11) {
            String str = "submit error in " + executorName() + ": " + e11.getLocalizedMessage();
            o.Companion.e(TAG, str, e11);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
            return new com.vungle.ads.internal.executor.b(null);
        }
    }

    public final Future<?> submit$vungle_ads_release(Runnable task, Runnable fail) {
        r.g(task, "task");
        r.g(fail, "fail");
        try {
            Future<?> submit = super.submit(Companion.getWrappedRunnableWithFail(task, fail));
            r.f(submit, "{\n            super.subm…il(task, fail))\n        }");
            return submit;
        } catch (Exception e10) {
            o.Companion.e(TAG, "submit exception with fail", e10);
            fail.run();
            return new com.vungle.ads.internal.executor.b(null);
        } catch (OutOfMemoryError e11) {
            String str = "submit error with fail in " + executorName() + ": " + e11.getLocalizedMessage();
            o.Companion.e(TAG, str, e11);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
            fail.run();
            return new com.vungle.ads.internal.executor.b(null);
        }
    }

    public final void execute(Runnable command, Runnable fail) {
        r.g(command, "command");
        r.g(fail, "fail");
        try {
            super.execute(Companion.getWrappedRunnableWithFail(command, fail));
        } catch (Exception e10) {
            o.Companion.e(TAG, "execute exception with fail", e10);
            fail.run();
        } catch (OutOfMemoryError e11) {
            String str = "execute error with fail in " + executorName() + ": " + e11.getLocalizedMessage();
            o.Companion.e(TAG, str, e11);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
            fail.run();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable task, T t10) {
        r.g(task, "task");
        try {
            Future<T> submit = super.submit(Companion.getWrappedRunnableWithFail(task, new f(this)), t10);
            r.f(submit, "{\n            super.subm…     }, result)\n        }");
            return submit;
        } catch (Exception e10) {
            o.Companion.e(TAG, "submit exception with result", e10);
            return new com.vungle.ads.internal.executor.b(null);
        } catch (OutOfMemoryError e11) {
            String str = "submit error with result in " + executorName() + ": " + e11.getLocalizedMessage();
            o.Companion.e(TAG, str, e11);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
            return new com.vungle.ads.internal.executor.b(null);
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> task) {
        r.g(task, "task");
        try {
            Future<T> submit = super.submit(Companion.getWrappedCallableWithFallback(task, new c()));
            r.f(submit, "override fun <T> submit(…Future<T>\n        }\n    }");
            return submit;
        } catch (Exception e10) {
            o.Companion.e(TAG, "submit exception callable: " + e10);
            return new com.vungle.ads.internal.executor.b(null);
        } catch (OutOfMemoryError e11) {
            String str = "submit error callable in " + executorName() + ": " + e11.getLocalizedMessage();
            o.Companion.e(TAG, str, e11);
            new OutOfMemory(str).logErrorNoReturnValue$vungle_ads_release();
            return new com.vungle.ads.internal.executor.b(null);
        }
    }
}
