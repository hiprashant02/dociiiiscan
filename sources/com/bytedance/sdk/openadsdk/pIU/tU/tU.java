package com.bytedance.sdk.openadsdk.pIU.tU;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.pIU.tU.QlQ;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public abstract class tU {
    private final int ISU;
    private final QlQ.Ry KN;
    private final AtomicLong LbE;
    private volatile boolean QM = false;
    private final AtomicBoolean QlQ;
    protected WeakReference<View> Ry;
    private final Integer jC;
    protected vv tU;
    protected final AtomicBoolean zJ;

    public tU(Integer num, View view, vv vvVar, int i10, QlQ.Ry ry) {
        this.jC = num;
        this.ISU = i10;
        this.tU = vvVar;
        this.KN = ry;
        Ry(view);
        this.zJ = new AtomicBoolean(false);
        this.LbE = new AtomicLong(-1L);
        this.QlQ = new AtomicBoolean(false);
    }

    public static tU Ry(boolean z10, Integer num, View view, vv vvVar, QlQ.Ry ry) {
        return z10 ? new jC(num, view, vvVar, ry) : new zJ(num, view, vvVar, ry);
    }

    public boolean AC() {
        return this.zJ.get();
    }

    public void BOt() {
        this.QM = true;
        ISU.tU(this);
    }

    public void ISU() {
        if (QM()) {
            return;
        }
        if (!this.zJ.get()) {
            jC();
        } else if (!this.LbE.compareAndSet(-1L, System.currentTimeMillis()) && System.currentTimeMillis() - this.LbE.get() >= this.ISU) {
            LbE();
        }
    }

    public abstract int KN();

    /* JADX INFO: Access modifiers changed from: protected */
    public void LbE() {
        if (this.QlQ.compareAndSet(false, true)) {
            LbE.Ry(this.tU, QlQ(), this.KN);
        }
    }

    public boolean QM() {
        return this.QlQ.get();
    }

    protected Ry QlQ() {
        WeakReference<View> weakReference = this.Ry;
        if (weakReference == null) {
            return new Ry(-1, -1, -1.0f);
        }
        View view = weakReference.get();
        if (view == null) {
            return new Ry(0, 0, 0.0f);
        }
        return new Ry(view.getWidth(), view.getHeight(), view.getAlpha());
    }

    public void jC() {
        this.LbE.set(-1L);
    }

    public Integer jOT() {
        return this.jC;
    }

    public int tU() {
        if (QM()) {
            return 1;
        }
        WeakReference<View> weakReference = this.Ry;
        View view = weakReference != null ? weakReference.get() : null;
        if (view == null || this.QM) {
            return 3;
        }
        if (jOT().equals(view.getTag(33554433))) {
            return jOT().equals(view.getTag(33554433)) && zJ() ? 1 : 2;
        }
        BOt();
        QlQ.tU(jOT());
        return 3;
    }

    protected abstract void tU(int i10);

    public void yN() {
        this.zJ.set(false);
        jC();
    }

    protected abstract boolean zJ();

    public void Ry() {
        if (this.zJ.compareAndSet(false, true)) {
            ISU.Ry(this);
        }
    }

    public void Ry(int i10) {
        if (i10 == 4) {
            Ry();
        } else if (i10 == 8) {
            yN();
        } else if (i10 == 9) {
            LbE();
        } else {
            tU(i10);
        }
    }

    public void Ry(View view) {
        if (view != null) {
            view.setTag(33554433, jOT());
        }
        this.Ry = new WeakReference<>(view);
    }
}
