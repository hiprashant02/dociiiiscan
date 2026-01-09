package com.microsoft.identity.common.java.util;

import com.ironsource.b9;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import com.microsoft.identity.common.java.logging.Logger;
import java.lang.Thread;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class ThreadUtils {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.util.ThreadUtils$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements ThreadFactory {
        private final ThreadGroup group;
        private final String poolPrefix;
        private final AtomicLong threadNumber = new AtomicLong(1);
        final /* synthetic */ String val$poolName;
        final /* synthetic */ SecurityManager val$securityManager;

        /* renamed from: com.microsoft.identity.common.java.util.ThreadUtils$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes4.dex */
        class C04491 implements Thread.UncaughtExceptionHandler {
            C04491() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th2) {
                if (thread != null) {
                    if (th2 != null) {
                        if (th2 instanceof ThreadDeath) {
                            Logger.info("ThreadPool[" + AnonymousClass1.this.val$poolName + b9.i.f23668e, null, "Thread Death Exception in thread pool " + AnonymousClass1.this.val$poolName);
                            return;
                        }
                        Logger.error("ThreadPool[" + AnonymousClass1.this.val$poolName + b9.i.f23668e, null, "Uncaught Exception in thread pool " + AnonymousClass1.this.val$poolName, th2);
                        return;
                    }
                    throw new NullPointerException("e is marked non-null but is null");
                }
                throw new NullPointerException("t is marked non-null but is null");
            }
        }

        AnonymousClass1(String str, SecurityManager securityManager) {
            ThreadGroup threadGroup;
            this.val$poolName = str;
            this.val$securityManager = securityManager;
            this.poolPrefix = str + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR;
            if (securityManager == null) {
                threadGroup = Thread.currentThread().getThreadGroup();
            } else {
                threadGroup = securityManager.getThreadGroup();
            }
            this.group = threadGroup;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.group;
            Thread thread = new Thread(threadGroup, runnable, this.poolPrefix + this.threadNumber.getAndIncrement(), 0L);
            thread.setUncaughtExceptionHandler(new C04491());
            return thread;
        }
    }

    private static ThreadFactory getNamedThreadFactory(@NonNull String str, SecurityManager securityManager) {
        if (str != null) {
            return new AnonymousClass1(str, securityManager);
        }
        throw new NullPointerException("poolName is marked non-null but is null");
    }

    public static ExecutorService getNamedThreadPoolExecutor(int i10, int i11, int i12, long j10, @NonNull TimeUnit timeUnit, @NonNull String str) {
        if (timeUnit != null) {
            if (str != null) {
                if (i12 > 0) {
                    return new ThreadPoolExecutor(i10, i11, j10, timeUnit, new ArrayBlockingQueue(i12), getNamedThreadFactory(str, System.getSecurityManager()));
                }
                if (i12 == 0) {
                    return new ThreadPoolExecutor(i10, i11, j10, timeUnit, new SynchronousQueue(), getNamedThreadFactory(str, System.getSecurityManager()));
                }
                return new ThreadPoolExecutor(i10, i11, j10, timeUnit, new LinkedBlockingQueue(), getNamedThreadFactory(str, System.getSecurityManager()));
            }
            throw new NullPointerException("poolName is marked non-null but is null");
        }
        throw new NullPointerException("keepAliveUnit is marked non-null but is null");
    }

    public static void sleepSafely(int i10, @NonNull String str, @NonNull String str2) {
        if (str != null) {
            if (str2 != null) {
                if (i10 > 0) {
                    try {
                        Thread.sleep(i10);
                        return;
                    } catch (InterruptedException unused) {
                        Logger.info(str, str2);
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                return;
            }
            throw new NullPointerException("message is marked non-null but is null");
        }
        throw new NullPointerException("tag is marked non-null but is null");
    }
}
