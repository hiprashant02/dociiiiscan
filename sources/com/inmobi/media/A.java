package com.inmobi.media;

import android.os.Looper;
import android.util.SparseArray;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.A;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes4.dex */
public final class A {

    /* renamed from: a  reason: collision with root package name */
    public static final A f21288a = new A();

    /* renamed from: b  reason: collision with root package name */
    public static final SparseArray f21289b;

    /* renamed from: c  reason: collision with root package name */
    public static final ThreadPoolExecutor f21290c;

    static {
        String simpleName = A.class.getSimpleName();
        f21289b = new SparseArray();
        LinkedHashMap linkedHashMap = K2.f21604a;
        AdConfig adConfig = (AdConfig) V4.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(adConfig.getMaxPoolSize(), adConfig.getMaxPoolSize(), 5L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC1029p5(simpleName.concat("-AD")));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f21290c = threadPoolExecutor;
    }

    public static void a(final int i10, final E1 task) {
        kotlin.jvm.internal.r.g(task, "task");
        if (kotlin.jvm.internal.r.b(Looper.myLooper(), Looper.getMainLooper())) {
            c(i10, task);
            return;
        }
        P6 p62 = (P6) AbstractC0983m4.f22708d.getValue();
        Runnable runnable = new Runnable() { // from class: af.a
            @Override // java.lang.Runnable
            public final void run() {
                A.b(i10, task);
            }
        };
        p62.getClass();
        kotlin.jvm.internal.r.g(runnable, "runnable");
        p62.f21825a.post(runnable);
    }

    public static final void b(int i10, E1 task) {
        kotlin.jvm.internal.r.g(task, "$task");
        c(i10, task);
    }

    public static void c(int i10, E1 e12) {
        try {
            SparseArray sparseArray = f21289b;
            Queue queue = (Queue) sparseArray.get(i10);
            if (queue == null) {
                queue = new LinkedList();
                sparseArray.put(i10, queue);
            }
            queue.add(e12);
            E1 e13 = (E1) queue.peek();
            if (queue.size() == 1 && e13 != null) {
                try {
                    f21290c.execute(e13);
                } catch (OutOfMemoryError unused) {
                    e13.c();
                }
            }
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }
}
