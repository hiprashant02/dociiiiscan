package com.vungle.ads.internal.task;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.vungle.ads.internal.util.o;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.r;
/* compiled from: VungleJobRunner.kt */
/* loaded from: classes5.dex */
public final class l implements f {
    private final com.vungle.ads.internal.task.c creator;
    private final Executor executor;
    private long nextCheck;
    private final List<b> pendingJobs;
    private final Runnable pendingRunnable;
    private final j threadPriorityHelper;
    public static final a Companion = new a(null);
    private static final Handler handler = new Handler(Looper.getMainLooper());
    private static final String TAG = l.class.getSimpleName();

    /* compiled from: VungleJobRunner.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VungleJobRunner.kt */
    /* loaded from: classes5.dex */
    public static final class b {
        private d info;
        private final long uptimeMillis;

        public b(long j10, d dVar) {
            this.uptimeMillis = j10;
            this.info = dVar;
        }

        public final d getInfo() {
            return this.info;
        }

        public final long getUptimeMillis() {
            return this.uptimeMillis;
        }

        public final void setInfo(d dVar) {
            this.info = dVar;
        }
    }

    /* compiled from: VungleJobRunner.kt */
    /* loaded from: classes5.dex */
    private static final class c implements Runnable {
        private WeakReference<l> runner;

        public c(WeakReference<l> runner) {
            r.g(runner, "runner");
            this.runner = runner;
        }

        public final WeakReference<l> getRunner() {
            return this.runner;
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = this.runner.get();
            if (lVar != null) {
                lVar.executePendingJobs();
            }
        }

        public final void setRunner(WeakReference<l> weakReference) {
            r.g(weakReference, "<set-?>");
            this.runner = weakReference;
        }
    }

    public l(com.vungle.ads.internal.task.c creator, Executor executor, j jVar) {
        r.g(creator, "creator");
        r.g(executor, "executor");
        this.creator = creator;
        this.executor = executor;
        this.threadPriorityHelper = jVar;
        this.nextCheck = Long.MAX_VALUE;
        this.pendingJobs = new CopyOnWriteArrayList();
        this.pendingRunnable = new c(new WeakReference(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void executePendingJobs() {
        long uptimeMillis = SystemClock.uptimeMillis();
        long j10 = Long.MAX_VALUE;
        for (b bVar : this.pendingJobs) {
            if (uptimeMillis >= bVar.getUptimeMillis()) {
                this.pendingJobs.remove(bVar);
                d info = bVar.getInfo();
                if (info != null) {
                    this.executor.execute(new e(info, this.creator, this, this.threadPriorityHelper));
                }
            } else {
                j10 = Math.min(j10, bVar.getUptimeMillis());
            }
        }
        if (j10 != Long.MAX_VALUE && j10 != this.nextCheck) {
            Handler handler2 = handler;
            handler2.removeCallbacks(this.pendingRunnable);
            handler2.postAtTime(this.pendingRunnable, TAG, j10);
        }
        this.nextCheck = j10;
    }

    @Override // com.vungle.ads.internal.task.f
    public synchronized void cancelPendingJob(String tag) {
        String str;
        r.g(tag, "tag");
        ArrayList arrayList = new ArrayList();
        for (b bVar : this.pendingJobs) {
            d info = bVar.getInfo();
            if (info != null) {
                str = info.getJobTag();
            } else {
                str = null;
            }
            if (r.b(str, tag)) {
                arrayList.add(bVar);
            }
        }
        this.pendingJobs.removeAll(arrayList);
    }

    @Override // com.vungle.ads.internal.task.f
    public synchronized void execute(d jobInfo) {
        String str;
        r.g(jobInfo, "jobInfo");
        d copy = jobInfo.copy();
        if (copy != null) {
            String jobTag = copy.getJobTag();
            long delay = copy.getDelay();
            copy.setDelay(0L);
            if (copy.getUpdateCurrent()) {
                for (b bVar : this.pendingJobs) {
                    d info = bVar.getInfo();
                    if (info != null) {
                        str = info.getJobTag();
                    } else {
                        str = null;
                    }
                    if (r.b(str, jobTag)) {
                        o.a aVar = o.Companion;
                        String TAG2 = TAG;
                        r.f(TAG2, "TAG");
                        aVar.d(TAG2, "replacing pending job with new " + jobTag);
                        this.pendingJobs.remove(bVar);
                    }
                }
            }
            this.pendingJobs.add(new b(SystemClock.uptimeMillis() + delay, copy));
            executePendingJobs();
        }
    }

    public final int getPendingJobSize$vungle_ads_release() {
        return this.pendingJobs.size();
    }
}
