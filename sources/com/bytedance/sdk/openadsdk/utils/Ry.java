package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.View;
import android.view.Window;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.inmobi.commons.core.configs.CrashConfig;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class Ry implements Application.ActivityLifecycleCallbacks {
    public static boolean Ry = false;
    public static long tU;
    public static long zJ;
    private volatile WeakReference<Activity> yN;
    private final AtomicBoolean LbE = new AtomicBoolean(false);
    private final RunnableC0262Ry QlQ = new RunnableC0262Ry();
    private final LbE KN = new LbE();
    private final zJ ISU = new zJ();
    private final tU jC = new tU();
    private int QM = 0;
    private volatile CopyOnWriteArrayList<WeakReference<com.bytedance.sdk.component.adexpress.Ry>> BOt = new CopyOnWriteArrayList<>();
    private HandlerThread jOT = null;
    private Handler AC = null;
    private final LinkedList<Activity> fzd = new LinkedList<>();

    /* loaded from: classes.dex */
    class LbE implements Runnable {
        LbE() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.core.fzd.tU().removeMessages(1001);
            if (com.bytedance.sdk.openadsdk.core.FtF.Ry() == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.BOt.Ry.tU();
        }
    }

    /* loaded from: classes.dex */
    public class QlQ implements Runnable {
        private boolean LbE;
        private long tU;
        private long zJ;

        public QlQ(long j10, long j11, boolean z10) {
            this.tU = j10;
            this.zJ = j11;
            this.LbE = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.LbE) {
                com.bytedance.sdk.openadsdk.fzd.zJ.Ry().Ry(this.tU / 1000, this.zJ / 1000);
            }
            Ry.this.LbE();
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.utils.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class RunnableC0262Ry implements Runnable {
        RunnableC0262Ry() {
        }

        @Override // java.lang.Runnable
        public void run() {
            qi.zJ(new com.bytedance.sdk.component.jC.jC("reportPvFromBackGround") { // from class: com.bytedance.sdk.openadsdk.utils.Ry.Ry.1
                @Override // java.lang.Runnable
                public void run() {
                    ApmHelper.reportPvFromBackGround();
                }
            });
        }
    }

    /* loaded from: classes.dex */
    private static class tU implements Runnable {
        private tU() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.KN.tU.Ry().tU();
            com.bytedance.sdk.openadsdk.LbE.Ry.fzd CD = com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().CD();
            if (CD != null && !CD.Ry() && com.bytedance.sdk.component.utils.kj.jC(com.bytedance.sdk.openadsdk.core.FtF.Ry())) {
                com.bytedance.sdk.openadsdk.LbE.Ry.LbE.Ry(com.bytedance.sdk.openadsdk.core.AC.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry()));
            }
        }
    }

    /* loaded from: classes.dex */
    class zJ implements Runnable {
        zJ() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ApmHelper.isIsInit()) {
                Handler tU = com.bytedance.sdk.openadsdk.core.fzd.tU();
                Message obtain = Message.obtain(tU, Ry.this.QlQ);
                obtain.what = 1001;
                tU.sendMessageDelayed(obtain, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
            }
        }
    }

    public Ry() {
        zJ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void LbE() {
        com.bytedance.sdk.openadsdk.LbE.Ry.Ry.Ry();
    }

    private void zJ() {
        HandlerThread handlerThread = new HandlerThread("lifecycle", 10);
        this.jOT = handlerThread;
        handlerThread.start();
        this.AC = new Handler(this.jOT.getLooper());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.fzd.addFirst(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.BOt != null && this.BOt.size() > 0) {
            Iterator<WeakReference<com.bytedance.sdk.component.adexpress.Ry>> it2 = this.BOt.iterator();
            while (it2.hasNext()) {
                WeakReference<com.bytedance.sdk.component.adexpress.Ry> next = it2.next();
                if (next != null && next.get() != null) {
                    try {
                        next.get().Ry(activity);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (this.yN != null && this.yN.get() == activity) {
            this.yN = null;
        }
        this.fzd.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        int i10 = this.QM - 1;
        this.QM = i10;
        if (i10 < 0) {
            this.QM = 0;
        }
        if (ApmHelper.isIsInit()) {
            Ry(this.ISU);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Ry(this.KN);
        if (!Ry) {
            tU = System.currentTimeMillis();
            Ry = true;
        }
        this.yN = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(final Activity activity) {
        Window window;
        try {
            if (uV.tU() && (window = activity.getWindow()) != null) {
                final View decorView = window.getDecorView();
                decorView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.Ry.1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View view) {
                        decorView.removeOnAttachStateChangeListener(this);
                        if (uV.LbE(activity)) {
                            uV.Ry(true);
                        }
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View view) {
                        decorView.removeOnAttachStateChangeListener(this);
                    }
                });
            }
        } catch (Throwable th2) {
            eJ.Ry("TTAD.ActivityLifecycle", th2);
        }
        this.QM++;
        this.AC.removeCallbacks(this.jC);
        if (this.LbE.get()) {
            Ry(this.jC);
        }
        this.LbE.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (this.QM <= 0) {
            this.LbE.set(true);
        }
        if (Ry()) {
            Ry = false;
            com.bytedance.sdk.openadsdk.core.fzd.tU.set(false);
            zJ = System.currentTimeMillis();
            Ry(this.jC);
        }
        Ry(new QlQ(tU, zJ, Ry()));
    }

    private void Ry(Runnable runnable) {
        if (!this.jOT.isAlive()) {
            zJ();
        }
        this.AC.postDelayed(runnable, 1000L);
    }

    public boolean tU(com.bytedance.sdk.component.adexpress.Ry ry) {
        return this.BOt.remove(new WeakReference(ry));
    }

    public Activity tU() {
        if (this.fzd.isEmpty()) {
            return null;
        }
        return this.fzd.getFirst();
    }

    public void Ry(com.bytedance.sdk.component.adexpress.Ry ry) {
        this.BOt.add(new WeakReference<>(ry));
    }

    public boolean Ry() {
        return this.LbE.get();
    }

    public boolean Ry(boolean z10) {
        Activity activity;
        Window window;
        return (this.yN == null || (activity = this.yN.get()) == null || (window = activity.getWindow()) == null) ? z10 : window.getDecorView().hasWindowFocus();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
