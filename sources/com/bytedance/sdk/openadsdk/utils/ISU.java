package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class ISU implements AC, Runnable {
    private final Ry ISU;
    private boolean KN;
    private long LbE;
    private long QlQ;
    private boolean jC;
    private final Activity tU;
    private final AtomicBoolean QM = new AtomicBoolean(false);
    private final Handler zJ = new Handler(Looper.getMainLooper());
    private View Ry = LbE();

    /* loaded from: classes.dex */
    public interface Ry {
        View Ry();

        void tU();
    }

    private ISU(Activity activity, int i10, Ry ry) {
        this.ISU = ry;
        this.tU = activity;
        this.LbE = i10;
    }

    private void ISU() {
        ViewParent parent = this.Ry.getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.indexOfChild(this.Ry) != viewGroup.getChildCount() - 1) {
                this.Ry.bringToFront();
            }
        }
    }

    private void KN() {
        Activity activity;
        View childAt;
        if (this.KN || (activity = this.tU) == null || activity.isFinishing() || this.tU.isDestroyed()) {
            return;
        }
        if (this.Ry == null) {
            this.Ry = LbE();
        }
        View view = this.Ry;
        if (view != null) {
            if (tU(view)) {
                Ry(this.Ry);
                View view2 = this.Ry;
                if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() > 0 && (childAt = ((ViewGroup) this.Ry).getChildAt(0)) != null && tU(childAt)) {
                    Ry(childAt);
                }
                Ry ry = this.ISU;
                if (ry != null) {
                    ry.tU();
                }
            }
            ISU();
        }
        this.KN = true;
    }

    private View LbE() {
        Ry ry = this.ISU;
        if (ry != null) {
            return ry.Ry();
        }
        return null;
    }

    private void QlQ() {
        this.jC = false;
        this.QlQ = SystemClock.elapsedRealtime();
        Handler handler = this.zJ;
        if (handler != null) {
            handler.postDelayed(this, this.LbE);
        }
    }

    public static AC Ry(Activity activity, Ry ry) {
        int ib2 = com.bytedance.sdk.openadsdk.core.settings.pjf.vIB().ib();
        if (ib2 < 0) {
            return new AC() { // from class: com.bytedance.sdk.openadsdk.utils.ISU.1
                @Override // com.bytedance.sdk.openadsdk.utils.AC
                public void Ry() {
                }

                @Override // com.bytedance.sdk.openadsdk.utils.AC
                public void Ry(long j10) {
                }

                @Override // com.bytedance.sdk.openadsdk.utils.AC
                public void tU() {
                }

                @Override // com.bytedance.sdk.openadsdk.utils.AC
                public void zJ() {
                }
            };
        }
        return new ISU(activity, Math.min(ib2, 50) * 1000, ry);
    }

    @Override // java.lang.Runnable
    public void run() {
        KN();
    }

    @Override // com.bytedance.sdk.openadsdk.utils.AC
    public void tU() {
        if (this.QlQ <= 0 || this.KN) {
            return;
        }
        if (!this.jC) {
            this.LbE -= SystemClock.elapsedRealtime() - this.QlQ;
        }
        this.jC = true;
        if (this.LbE <= 0) {
            KN();
            return;
        }
        Handler handler = this.zJ;
        if (handler != null) {
            try {
                handler.removeCallbacks(this);
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.tU(th2.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.AC
    public void zJ() {
        if (this.KN) {
            return;
        }
        this.KN = true;
        Handler handler = this.zJ;
        if (handler != null) {
            try {
                handler.removeCallbacks(this);
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.tU(th2.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.AC
    public void Ry(long j10) {
        if (this.QM.compareAndSet(false, true)) {
            if (j10 < 0) {
                j10 = 0;
            }
            this.LbE += j10;
            QlQ();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.AC
    public void Ry() {
        if (this.QlQ == 0 || !this.jC) {
            return;
        }
        QlQ();
    }

    private void Ry(View view) {
        view.setVisibility(0);
        view.setAlpha(1.0f);
    }

    private boolean tU(View view) {
        if (view == null) {
            return true;
        }
        return !view.isShown() || ((double) view.getAlpha()) <= 0.9d;
    }
}
