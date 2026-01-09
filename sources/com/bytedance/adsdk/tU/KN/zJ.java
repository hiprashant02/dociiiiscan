package com.bytedance.adsdk.tU.KN;

import android.view.Choreographer;
import com.bytedance.adsdk.tU.ISU;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.MainThread;
import com.inmobi.commons.core.configs.CrashConfig;
/* loaded from: classes.dex */
public class zJ extends Ry implements Choreographer.FrameCallback {
    private ISU BOt;
    private float tU = 1.0f;
    private boolean zJ = false;
    private long LbE = 0;
    private float QlQ = 0.0f;
    private float KN = 0.0f;
    private int ISU = 0;
    private float jC = -2.14748365E9f;
    private float QM = 2.14748365E9f;
    protected boolean Ry = false;
    private boolean jOT = false;

    private void eJ() {
        if (this.BOt == null) {
            return;
        }
        float f10 = this.KN;
        if (f10 >= this.jC && f10 <= this.QM) {
            return;
        }
        throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.jC), Float.valueOf(this.QM), Float.valueOf(this.KN)));
    }

    private boolean ri() {
        if (BOt() < 0.0f) {
            return true;
        }
        return false;
    }

    private float vv() {
        ISU isu = this.BOt;
        if (isu == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / isu.AC()) / Math.abs(this.tU);
    }

    @MainThread
    public void AC() {
        ACI();
        tU(ri());
    }

    @MainThread
    protected void ACI() {
        LbE(true);
    }

    public float BOt() {
        return this.tU;
    }

    protected void FtF() {
        if (isRunning()) {
            LbE(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public float ISU() {
        return this.KN;
    }

    @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
    public float KN() {
        ISU isu = this.BOt;
        if (isu == null) {
            return 0.0f;
        }
        return (this.KN - isu.KN()) / (this.BOt.ISU() - this.BOt.KN());
    }

    @MainThread
    protected void LbE(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.Ry = false;
        }
    }

    public void QM() {
        zJ(-BOt());
    }

    public void Ry(ISU isu) {
        boolean z10 = this.BOt == null;
        this.BOt = isu;
        if (z10) {
            Ry(Math.max(this.jC, isu.KN()), Math.min(this.QM, isu.ISU()));
        } else {
            Ry((int) isu.KN(), (int) isu.ISU());
        }
        float f10 = this.KN;
        this.KN = 0.0f;
        this.QlQ = 0.0f;
        Ry((int) f10);
        zJ();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        tU();
        ACI();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        float kj2;
        float pjf;
        FtF();
        if (this.BOt != null && isRunning()) {
            com.bytedance.adsdk.tU.QlQ.Ry("LottieValueAnimator#doFrame");
            long j11 = this.LbE;
            long j12 = 0;
            if (j11 != 0) {
                j12 = j10 - j11;
            }
            float vv = ((float) j12) / vv();
            float f10 = this.QlQ;
            if (ri()) {
                vv = -vv;
            }
            float f11 = f10 + vv;
            boolean z10 = !QlQ.zJ(f11, kj(), pjf());
            float f12 = this.QlQ;
            float tU = QlQ.tU(f11, kj(), pjf());
            this.QlQ = tU;
            if (this.jOT) {
                tU = (float) Math.floor(tU);
            }
            this.KN = tU;
            this.LbE = j10;
            if (!this.jOT || this.QlQ != f12) {
                zJ();
            }
            if (z10) {
                if (getRepeatCount() != -1 && this.ISU >= getRepeatCount()) {
                    if (this.tU < 0.0f) {
                        pjf = kj();
                    } else {
                        pjf = pjf();
                    }
                    this.QlQ = pjf;
                    this.KN = pjf;
                    ACI();
                    tU(ri());
                } else {
                    Ry();
                    this.ISU++;
                    if (getRepeatMode() == 2) {
                        this.zJ = !this.zJ;
                        QM();
                    } else {
                        if (ri()) {
                            kj2 = pjf();
                        } else {
                            kj2 = kj();
                        }
                        this.QlQ = kj2;
                        this.KN = kj2;
                    }
                    this.LbE = j10;
                }
            }
            eJ();
            com.bytedance.adsdk.tU.QlQ.tU("LottieValueAnimator#doFrame");
        }
    }

    @MainThread
    public void fzd() {
        this.Ry = true;
        FtF();
        this.LbE = 0L;
        if (ri() && ISU() == kj()) {
            Ry(pjf());
        } else if (!ri() && ISU() == pjf()) {
            Ry(kj());
        }
        QlQ();
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT)
    public float getAnimatedFraction() {
        float kj2;
        float pjf;
        float kj3;
        if (this.BOt == null) {
            return 0.0f;
        }
        if (ri()) {
            kj2 = pjf() - this.KN;
            pjf = pjf();
            kj3 = kj();
        } else {
            kj2 = this.KN - kj();
            pjf = pjf();
            kj3 = kj();
        }
        return kj2 / (pjf - kj3);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(KN());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        ISU isu = this.BOt;
        if (isu == null) {
            return 0L;
        }
        return isu.QlQ();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.Ry;
    }

    public void jC() {
        this.BOt = null;
        this.jC = -2.14748365E9f;
        this.QM = 2.14748365E9f;
    }

    @MainThread
    public void jOT() {
        float kj2;
        this.Ry = true;
        Ry(ri());
        if (ri()) {
            kj2 = pjf();
        } else {
            kj2 = kj();
        }
        Ry((int) kj2);
        this.LbE = 0L;
        this.ISU = 0;
        FtF();
    }

    public float kj() {
        ISU isu = this.BOt;
        if (isu == null) {
            return 0.0f;
        }
        float f10 = this.jC;
        if (f10 == -2.14748365E9f) {
            return isu.KN();
        }
        return f10;
    }

    public float pjf() {
        ISU isu = this.BOt;
        if (isu == null) {
            return 0.0f;
        }
        float f10 = this.QM;
        if (f10 == 2.14748365E9f) {
            return isu.ISU();
        }
        return f10;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 != 2 && this.zJ) {
            this.zJ = false;
            QM();
        }
    }

    public void tU(float f10) {
        Ry(this.jC, f10);
    }

    @MainThread
    public void yN() {
        ACI();
        LbE();
    }

    public void zJ(boolean z10) {
        this.jOT = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.tU.KN.Ry
    public void tU() {
        super.tU();
        tU(ri());
    }

    public void zJ(float f10) {
        this.tU = f10;
    }

    public void Ry(float f10) {
        if (this.QlQ == f10) {
            return;
        }
        float tU = QlQ.tU(f10, kj(), pjf());
        this.QlQ = tU;
        if (this.jOT) {
            tU = (float) Math.floor(tU);
        }
        this.KN = tU;
        this.LbE = 0L;
        zJ();
    }

    public void Ry(int i10) {
        Ry(i10, (int) this.QM);
    }

    public void Ry(float f10, float f11) {
        if (f10 <= f11) {
            ISU isu = this.BOt;
            float KN = isu == null ? -3.4028235E38f : isu.KN();
            ISU isu2 = this.BOt;
            float ISU = isu2 == null ? Float.MAX_VALUE : isu2.ISU();
            float tU = QlQ.tU(f10, KN, ISU);
            float tU2 = QlQ.tU(f11, KN, ISU);
            if (tU == this.jC && tU2 == this.QM) {
                return;
            }
            this.jC = tU;
            this.QM = tU2;
            Ry((int) QlQ.tU(this.KN, tU, tU2));
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f10), Float.valueOf(f11)));
    }
}
