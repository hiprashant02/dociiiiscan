package com.bytedance.sdk.component.jC.zJ;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class LbE implements ThreadFactory {
    protected final ThreadGroup Ry;
    protected final String tU;
    private final AtomicInteger zJ = new AtomicInteger(1);

    public LbE(String str) {
        this.Ry = new ThreadGroup("pag_g_".concat(String.valueOf(str)));
        this.tU = Ry(str);
    }

    protected Thread Ry(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        ThreadGroup threadGroup = this.Ry;
        Thread Ry = Ry(threadGroup, runnable, this.tU + "_" + this.zJ.getAndIncrement());
        if (Ry.isDaemon()) {
            Ry.setDaemon(false);
        }
        return Ry;
    }

    public static String Ry(String str) {
        return "pag_".concat(String.valueOf(str));
    }
}
