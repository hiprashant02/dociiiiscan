package com.bytedance.adsdk.tU.ISU;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.bytedance.adsdk.tU.ISU;
import com.bytedance.component.sdk.annotation.FloatRange;
/* loaded from: classes.dex */
public class Ry<T> {
    private float AC;
    private final ISU BOt;
    public Float ISU;
    public final float KN;
    public final Interpolator LbE;
    public PointF QM;
    public final Interpolator QlQ;
    public final T Ry;
    private int fzd;
    public PointF jC;
    private float jOT;

    /* renamed from: kj  reason: collision with root package name */
    private float f10577kj;
    private float pjf;
    public T tU;
    private int yN;
    public final Interpolator zJ;

    public Ry(ISU isu, T t10, T t11, Interpolator interpolator, float f10, Float f11) {
        this.jOT = -3987645.8f;
        this.AC = -3987645.8f;
        this.yN = 784923401;
        this.fzd = 784923401;
        this.f10577kj = Float.MIN_VALUE;
        this.pjf = Float.MIN_VALUE;
        this.jC = null;
        this.QM = null;
        this.BOt = isu;
        this.Ry = t10;
        this.tU = t11;
        this.zJ = interpolator;
        this.LbE = null;
        this.QlQ = null;
        this.KN = f10;
        this.ISU = f11;
    }

    public float ISU() {
        if (this.AC == -3987645.8f) {
            this.AC = ((Float) this.tU).floatValue();
        }
        return this.AC;
    }

    public float KN() {
        if (this.jOT == -3987645.8f) {
            this.jOT = ((Float) this.Ry).floatValue();
        }
        return this.jOT;
    }

    public float LbE() {
        if (this.BOt == null) {
            return 1.0f;
        }
        if (this.pjf == Float.MIN_VALUE) {
            if (this.ISU == null) {
                this.pjf = 1.0f;
            } else {
                this.pjf = zJ() + ((this.ISU.floatValue() - this.KN) / this.BOt.FtF());
            }
        }
        return this.pjf;
    }

    public int QM() {
        if (this.fzd == 784923401) {
            this.fzd = ((Integer) this.tU).intValue();
        }
        return this.fzd;
    }

    public boolean QlQ() {
        if (this.zJ == null && this.LbE == null && this.QlQ == null) {
            return true;
        }
        return false;
    }

    public Ry<T> Ry(T t10, T t11) {
        return new Ry<>(t10, t11);
    }

    public int jC() {
        if (this.yN == 784923401) {
            this.yN = ((Integer) this.Ry).intValue();
        }
        return this.yN;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.Ry + ", endValue=" + this.tU + ", startFrame=" + this.KN + ", endFrame=" + this.ISU + ", interpolator=" + this.zJ + '}';
    }

    public float zJ() {
        ISU isu = this.BOt;
        if (isu == null) {
            return 0.0f;
        }
        if (this.f10577kj == Float.MIN_VALUE) {
            this.f10577kj = (this.KN - isu.KN()) / this.BOt.FtF();
        }
        return this.f10577kj;
    }

    public boolean Ry(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        return f10 >= zJ() && f10 < LbE();
    }

    public Ry(ISU isu, T t10, T t11, Interpolator interpolator, Interpolator interpolator2, float f10, Float f11) {
        this.jOT = -3987645.8f;
        this.AC = -3987645.8f;
        this.yN = 784923401;
        this.fzd = 784923401;
        this.f10577kj = Float.MIN_VALUE;
        this.pjf = Float.MIN_VALUE;
        this.jC = null;
        this.QM = null;
        this.BOt = isu;
        this.Ry = t10;
        this.tU = t11;
        this.zJ = null;
        this.LbE = interpolator;
        this.QlQ = interpolator2;
        this.KN = f10;
        this.ISU = f11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Ry(ISU isu, T t10, T t11, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f10, Float f11) {
        this.jOT = -3987645.8f;
        this.AC = -3987645.8f;
        this.yN = 784923401;
        this.fzd = 784923401;
        this.f10577kj = Float.MIN_VALUE;
        this.pjf = Float.MIN_VALUE;
        this.jC = null;
        this.QM = null;
        this.BOt = isu;
        this.Ry = t10;
        this.tU = t11;
        this.zJ = interpolator;
        this.LbE = interpolator2;
        this.QlQ = interpolator3;
        this.KN = f10;
        this.ISU = f11;
    }

    public Ry(T t10) {
        this.jOT = -3987645.8f;
        this.AC = -3987645.8f;
        this.yN = 784923401;
        this.fzd = 784923401;
        this.f10577kj = Float.MIN_VALUE;
        this.pjf = Float.MIN_VALUE;
        this.jC = null;
        this.QM = null;
        this.BOt = null;
        this.Ry = t10;
        this.tU = t10;
        this.zJ = null;
        this.LbE = null;
        this.QlQ = null;
        this.KN = Float.MIN_VALUE;
        this.ISU = Float.valueOf(Float.MAX_VALUE);
    }

    private Ry(T t10, T t11) {
        this.jOT = -3987645.8f;
        this.AC = -3987645.8f;
        this.yN = 784923401;
        this.fzd = 784923401;
        this.f10577kj = Float.MIN_VALUE;
        this.pjf = Float.MIN_VALUE;
        this.jC = null;
        this.QM = null;
        this.BOt = null;
        this.Ry = t10;
        this.tU = t11;
        this.zJ = null;
        this.LbE = null;
        this.QlQ = null;
        this.KN = Float.MIN_VALUE;
        this.ISU = Float.valueOf(Float.MAX_VALUE);
    }
}
