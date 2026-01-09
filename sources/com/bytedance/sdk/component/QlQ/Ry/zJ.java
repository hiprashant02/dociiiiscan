package com.bytedance.sdk.component.QlQ.Ry;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class zJ {
    private static final TimeUnit Ry = TimeUnit.SECONDS;

    public static ExecutorService Ry() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 2, 30L, Ry, new LinkedBlockingQueue(), new Ry("default"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
