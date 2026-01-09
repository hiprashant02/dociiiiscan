package com.bytedance.sdk.component.QlQ.Ry;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class Ry implements ThreadFactory {
    private final ThreadGroup Ry;
    private final AtomicInteger tU = new AtomicInteger(1);

    public Ry(String str) {
        this.Ry = new ThreadGroup("tt_img_".concat(String.valueOf(str)));
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        ThreadGroup threadGroup = this.Ry;
        Thread thread = new Thread(threadGroup, runnable, "tt_img_" + this.tU.getAndIncrement());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        return thread;
    }
}
