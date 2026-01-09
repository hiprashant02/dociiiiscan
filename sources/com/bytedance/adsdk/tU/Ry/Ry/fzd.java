package com.bytedance.adsdk.tU.Ry.Ry;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.tU.Ry.tU.Ry;
import com.bytedance.adsdk.tU.zJ.tU.BOt;
import com.bytedance.adsdk.tU.zJ.tU.vv;
import java.util.List;
/* loaded from: classes.dex */
public class fzd implements jOT, yN, Ry.InterfaceC0171Ry {
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> AC;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> BOt;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> ISU;
    private final boolean KN;
    private final BOt.Ry LbE;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> QM;
    private final boolean QlQ;
    private final Path Ry = new Path();
    private final tU fzd = new tU();
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<?, PointF> jC;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> jOT;

    /* renamed from: kj  reason: collision with root package name */
    private boolean f10590kj;
    private final String tU;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> yN;
    private final com.bytedance.adsdk.tU.QM zJ;

    /* renamed from: com.bytedance.adsdk.tU.Ry.Ry.fzd$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Ry;

        static {
            int[] iArr = new int[BOt.Ry.values().length];
            Ry = iArr;
            try {
                iArr[BOt.Ry.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Ry[BOt.Ry.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public fzd(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.zJ.zJ.Ry ry, com.bytedance.adsdk.tU.zJ.tU.BOt bOt) {
        this.zJ = qm2;
        this.tU = bOt.Ry();
        BOt.Ry tU = bOt.tU();
        this.LbE = tU;
        this.QlQ = bOt.BOt();
        this.KN = bOt.jOT();
        com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> Ry = bOt.zJ().Ry();
        this.ISU = Ry;
        com.bytedance.adsdk.tU.Ry.tU.Ry<PointF, PointF> Ry2 = bOt.LbE().Ry();
        this.jC = Ry2;
        com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> Ry3 = bOt.QlQ().Ry();
        this.QM = Ry3;
        com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> Ry4 = bOt.ISU().Ry();
        this.jOT = Ry4;
        com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> Ry5 = bOt.QM().Ry();
        this.yN = Ry5;
        BOt.Ry ry2 = BOt.Ry.STAR;
        if (tU == ry2) {
            this.BOt = bOt.KN().Ry();
            this.AC = bOt.jC().Ry();
        } else {
            this.BOt = null;
            this.AC = null;
        }
        ry.Ry(Ry);
        ry.Ry(Ry2);
        ry.Ry(Ry3);
        ry.Ry(Ry4);
        ry.Ry(Ry5);
        if (tU == ry2) {
            ry.Ry(this.BOt);
            ry.Ry(this.AC);
        }
        Ry.Ry(this);
        Ry2.Ry(this);
        Ry3.Ry(this);
        Ry4.Ry(this);
        Ry5.Ry(this);
        if (tU == ry2) {
            this.BOt.Ry(this);
            this.AC.Ry(this);
        }
    }

    private void QlQ() {
        double floatValue;
        int i10;
        double d10;
        double d11;
        double d12;
        int floor = (int) Math.floor(this.ISU.ISU().floatValue());
        com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> ry = this.QM;
        if (ry == null) {
            floatValue = 0.0d;
        } else {
            floatValue = ry.ISU().floatValue();
        }
        double radians = Math.toRadians(floatValue - 90.0d);
        double d13 = floor;
        float floatValue2 = this.yN.ISU().floatValue() / 100.0f;
        float floatValue3 = this.jOT.ISU().floatValue();
        double d14 = floatValue3;
        float cos = (float) (Math.cos(radians) * d14);
        float sin = (float) (Math.sin(radians) * d14);
        this.Ry.moveTo(cos, sin);
        double d15 = (float) (6.283185307179586d / d13);
        double d16 = radians + d15;
        double ceil = Math.ceil(d13);
        int i11 = 0;
        while (i11 < ceil) {
            float cos2 = (float) (Math.cos(d16) * d14);
            double d17 = ceil;
            float sin2 = (float) (d14 * Math.sin(d16));
            if (floatValue2 != 0.0f) {
                d11 = d14;
                i10 = i11;
                d10 = d16;
                double atan2 = (float) (Math.atan2(sin, cos) - 1.5707963267948966d);
                float cos3 = (float) Math.cos(atan2);
                d12 = d15;
                double atan22 = (float) (Math.atan2(sin2, cos2) - 1.5707963267948966d);
                float f10 = floatValue3 * floatValue2 * 0.25f;
                this.Ry.cubicTo(cos - (cos3 * f10), sin - (((float) Math.sin(atan2)) * f10), cos2 + (((float) Math.cos(atan22)) * f10), sin2 + (f10 * ((float) Math.sin(atan22))), cos2, sin2);
            } else {
                i10 = i11;
                d10 = d16;
                d11 = d14;
                d12 = d15;
                this.Ry.lineTo(cos2, sin2);
            }
            d16 = d10 + d12;
            i11 = i10 + 1;
            sin = sin2;
            cos = cos2;
            ceil = d17;
            d14 = d11;
            d15 = d12;
        }
        PointF ISU = this.jC.ISU();
        this.Ry.offset(ISU.x, ISU.y);
        this.Ry.close();
    }

    private void tU() {
        this.f10590kj = false;
        this.zJ.invalidateSelf();
    }

    private void zJ() {
        double floatValue;
        float f10;
        float f11;
        int i10;
        float f12;
        float f13;
        double d10;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        double d11;
        float f19;
        float f20;
        float f21;
        double d12;
        float f22;
        float f23;
        float f24;
        float f25;
        float floatValue2 = this.ISU.ISU().floatValue();
        com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> ry = this.QM;
        if (ry == null) {
            floatValue = 0.0d;
        } else {
            floatValue = ry.ISU().floatValue();
        }
        double radians = Math.toRadians(floatValue - 90.0d);
        double d13 = floatValue2;
        float f26 = (float) (6.283185307179586d / d13);
        if (this.KN) {
            f26 *= -1.0f;
        }
        float f27 = f26 / 2.0f;
        float f28 = floatValue2 - ((int) floatValue2);
        int i11 = (f28 > 0.0f ? 1 : (f28 == 0.0f ? 0 : -1));
        if (i11 != 0) {
            radians += (1.0f - f28) * f27;
        }
        float floatValue3 = this.jOT.ISU().floatValue();
        float floatValue4 = this.BOt.ISU().floatValue();
        com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> ry2 = this.AC;
        if (ry2 != null) {
            f10 = ry2.ISU().floatValue() / 100.0f;
        } else {
            f10 = 0.0f;
        }
        com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> ry3 = this.yN;
        if (ry3 != null) {
            f11 = ry3.ISU().floatValue() / 100.0f;
        } else {
            f11 = 0.0f;
        }
        if (i11 != 0) {
            f15 = ((floatValue3 - floatValue4) * f28) + floatValue4;
            i10 = i11;
            double d14 = f15;
            float cos = (float) (d14 * Math.cos(radians));
            f14 = (float) (d14 * Math.sin(radians));
            this.Ry.moveTo(cos, f14);
            d10 = radians + ((f26 * f28) / 2.0f);
            f12 = cos;
            f13 = f27;
        } else {
            i10 = i11;
            double d15 = floatValue3;
            float cos2 = (float) (Math.cos(radians) * d15);
            float sin = (float) (d15 * Math.sin(radians));
            this.Ry.moveTo(cos2, sin);
            f12 = cos2;
            f13 = f27;
            d10 = radians + f13;
            f14 = sin;
            f15 = 0.0f;
        }
        double ceil = Math.ceil(d13) * 2.0d;
        int i12 = 0;
        float f29 = f13;
        float f30 = f12;
        boolean z10 = false;
        while (true) {
            double d16 = i12;
            if (d16 < ceil) {
                if (z10) {
                    f16 = floatValue3;
                } else {
                    f16 = floatValue4;
                }
                int i13 = (f15 > 0.0f ? 1 : (f15 == 0.0f ? 0 : -1));
                if (i13 != 0 && d16 == ceil - 2.0d) {
                    f17 = f26;
                    f18 = (f26 * f28) / 2.0f;
                } else {
                    f17 = f26;
                    f18 = f29;
                }
                if (i13 != 0 && d16 == ceil - 1.0d) {
                    d11 = d16;
                    f19 = f15;
                } else {
                    d11 = d16;
                    f19 = f15;
                    f15 = f16;
                }
                double d17 = f15;
                double d18 = ceil;
                float cos3 = (float) (d17 * Math.cos(d10));
                float sin2 = (float) (d17 * Math.sin(d10));
                if (f10 == 0.0f && f11 == 0.0f) {
                    this.Ry.lineTo(cos3, sin2);
                    d12 = d10;
                    f20 = f10;
                    f21 = f11;
                } else {
                    f20 = f10;
                    double atan2 = (float) (Math.atan2(f14, f30) - 1.5707963267948966d);
                    float cos4 = (float) Math.cos(atan2);
                    float sin3 = (float) Math.sin(atan2);
                    f21 = f11;
                    d12 = d10;
                    double atan22 = (float) (Math.atan2(sin2, cos3) - 1.5707963267948966d);
                    float cos5 = (float) Math.cos(atan22);
                    float sin4 = (float) Math.sin(atan22);
                    if (z10) {
                        f22 = f20;
                    } else {
                        f22 = f21;
                    }
                    if (z10) {
                        f23 = f21;
                    } else {
                        f23 = f20;
                    }
                    if (z10) {
                        f24 = floatValue4;
                    } else {
                        f24 = floatValue3;
                    }
                    if (z10) {
                        f25 = floatValue3;
                    } else {
                        f25 = floatValue4;
                    }
                    float f31 = f24 * f22 * 0.47829f;
                    float f32 = cos4 * f31;
                    float f33 = f31 * sin3;
                    float f34 = f25 * f23 * 0.47829f;
                    float f35 = cos5 * f34;
                    float f36 = f34 * sin4;
                    if (i10 != 0) {
                        if (i12 == 0) {
                            f32 *= f28;
                            f33 *= f28;
                        } else if (d11 == d18 - 1.0d) {
                            f35 *= f28;
                            f36 *= f28;
                        }
                    }
                    this.Ry.cubicTo(f30 - f32, f14 - f33, cos3 + f35, sin2 + f36, cos3, sin2);
                }
                d10 = d12 + f18;
                z10 = !z10;
                i12++;
                f30 = cos3;
                f14 = sin2;
                f11 = f21;
                f10 = f20;
                f15 = f19;
                f26 = f17;
                ceil = d18;
            } else {
                PointF ISU = this.jC.ISU();
                this.Ry.offset(ISU.x, ISU.y);
                this.Ry.close();
                return;
            }
        }
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.yN
    public Path LbE() {
        if (this.f10590kj) {
            return this.Ry;
        }
        this.Ry.reset();
        if (this.QlQ) {
            this.f10590kj = true;
            return this.Ry;
        }
        int i10 = AnonymousClass1.Ry[this.LbE.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                QlQ();
            }
        } else {
            zJ();
        }
        this.Ry.close();
        this.fzd.Ry(this.Ry);
        this.f10590kj = true;
        return this.Ry;
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.InterfaceC0171Ry
    public void Ry() {
        tU();
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.zJ
    public void Ry(List<zJ> list, List<zJ> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            zJ zJVar = list.get(i10);
            if (zJVar instanceof eJ) {
                eJ eJVar = (eJ) zJVar;
                if (eJVar.tU() == vv.Ry.SIMULTANEOUSLY) {
                    this.fzd.Ry(eJVar);
                    eJVar.Ry(this);
                }
            }
        }
    }
}
