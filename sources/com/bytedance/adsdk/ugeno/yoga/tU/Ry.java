package com.bytedance.adsdk.ugeno.yoga.tU;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.ISU.zJ;
import com.bytedance.adsdk.ugeno.LbE;
import com.bytedance.adsdk.ugeno.Ry;
import com.bytedance.adsdk.ugeno.tU.Ry;
import com.bytedance.adsdk.ugeno.yoga.AC;
import com.bytedance.adsdk.ugeno.yoga.ISU;
import com.bytedance.adsdk.ugeno.yoga.KN;
import com.bytedance.adsdk.ugeno.yoga.QlQ;
import com.bytedance.adsdk.ugeno.yoga.jC;
import com.bytedance.adsdk.ugeno.yoga.kj;
import com.bytedance.adsdk.ugeno.yoga.pjf;
import com.bytedance.adsdk.ugeno.yoga.tU;
import com.ironsource.b9;
/* loaded from: classes.dex */
public class Ry extends com.bytedance.adsdk.ugeno.tU.Ry<jC> {
    private ISU LbE;
    private tU PH;
    private AC RBl;

    /* renamed from: ib  reason: collision with root package name */
    private tU f10653ib;
    private KN tU;
    private pjf zJ;

    /* renamed from: com.bytedance.adsdk.ugeno.yoga.tU.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0185Ry extends Ry.C0183Ry {
        private boolean Jl;
        private boolean MC;
        public int MSB;
        public float NpP;
        public float VgX;
        private boolean YrO;

        /* renamed from: bi  reason: collision with root package name */
        public float f10654bi;
        private boolean cD;

        /* renamed from: cm  reason: collision with root package name */
        private boolean f10655cm;
        public float gM;
        public int iy;
        public int kV;

        /* renamed from: qi  reason: collision with root package name */
        public int f10656qi;
        public int uV;
        public int utO;

        /* renamed from: wb  reason: collision with root package name */
        private boolean f10657wb;
        public int xD;

        public C0185Ry(com.bytedance.adsdk.ugeno.tU.Ry ry) {
            super(ry);
            this.utO = 1;
            this.VgX = 0.0f;
            this.f10654bi = 1.0f;
            this.iy = tU.AUTO.Ry();
            this.gM = -1.0f;
            this.kV = kj.RELATIVE.Ry();
        }

        @Override // com.bytedance.adsdk.ugeno.tU.Ry.C0183Ry
        /* renamed from: tU */
        public jC.Ry Ry() {
            float f10;
            float f11;
            float f12;
            float f13;
            jC.Ry ry = new jC.Ry((int) this.Ry, (int) this.tU);
            if (this.f10637ri) {
                f10 = this.KN;
            } else {
                f10 = this.QlQ;
            }
            ry.AC((int) f10);
            if (this.eJ) {
                f11 = this.ISU;
            } else {
                f11 = this.QlQ;
            }
            ry.fzd((int) f11);
            if (this.f10636kp) {
                f12 = this.jC;
            } else {
                f12 = this.QlQ;
            }
            ry.jOT((int) f12);
            if (this.pIU) {
                f13 = this.QM;
            } else {
                f13 = this.QlQ;
            }
            ry.yN((int) f13);
            ry.Ry(this.utO);
            ry.QlQ(this.iy);
            ry.tU(this.VgX);
            ry.zJ(this.f10654bi);
            ry.pjf(this.zJ);
            ry.FtF(this.LbE);
            if (this.MC) {
                ry.LbE(this.gM);
            }
            ry.KN(this.kV);
            if (this.f10655cm) {
                ry.ISU(this.f10656qi);
            }
            if (this.f10657wb) {
                ry.QM(this.MSB);
            }
            if (this.cD) {
                ry.jC(this.xD);
            }
            if (this.YrO) {
                ry.BOt(this.uV);
            }
            if (this.Jl && zJ()) {
                float f14 = this.NpP;
                if (f14 > 0.0f) {
                    ry.kj(f14);
                }
            }
            return ry;
        }

        @Override // com.bytedance.adsdk.ugeno.tU.Ry.C0183Ry
        public String toString() {
            return "LayoutParams{mOrder=" + this.utO + ", mFlexGrow=" + this.VgX + ", mFlexShrink=" + this.f10654bi + ", mAlignSelf=" + this.iy + ", mFlexBasis=" + this.gM + ", mPosition=" + this.kV + ", mTop=" + this.f10656qi + ", mBottom=" + this.MSB + ", mLeft=" + this.xD + ", mRight=" + this.uV + '}';
        }

        public boolean zJ() {
            float f10 = this.Ry;
            if (f10 == -1.0f && this.tU == -1.0f) {
                return false;
            }
            if (f10 != -2.0f && this.tU != -2.0f) {
                return false;
            }
            return true;
        }

        @Override // com.bytedance.adsdk.ugeno.tU.Ry.C0183Ry
        public void Ry(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.Ry(context, str, str2);
            str.hashCode();
            char c10 = 65535;
            switch (str.hashCode()) {
                case -1783760955:
                    if (str.equals("flexBasis")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1383228885:
                    if (str.equals("bottom")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 115029:
                    if (str.equals("top")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 3317767:
                    if (str.equals("left")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 106006350:
                    if (str.equals("order")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 108285963:
                    if (str.equals("ratio")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 747804969:
                    if (str.equals(b9.h.L)) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 1031115618:
                    if (str.equals("flexShrink")) {
                        c10 = '\b';
                        break;
                    }
                    break;
                case 1743739820:
                    if (str.equals("flexGrow")) {
                        c10 = '\t';
                        break;
                    }
                    break;
                case 1767100401:
                    if (str.equals("alignSelf")) {
                        c10 = '\n';
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    this.MC = true;
                    this.gM = zJ.Ry(str2, -1.0f);
                    return;
                case 1:
                    this.f10657wb = true;
                    this.MSB = (int) com.bytedance.adsdk.ugeno.ISU.jC.Ry(context, zJ.Ry(str2, 0));
                    return;
                case 2:
                    this.f10655cm = true;
                    this.f10656qi = (int) com.bytedance.adsdk.ugeno.ISU.jC.Ry(context, zJ.Ry(str2, 0));
                    return;
                case 3:
                    this.cD = true;
                    this.xD = (int) com.bytedance.adsdk.ugeno.ISU.jC.Ry(context, zJ.Ry(str2, 0));
                    return;
                case 4:
                    this.utO = zJ.Ry(str2, 1);
                    return;
                case 5:
                    this.Jl = true;
                    this.NpP = zJ.Ry(str2, 0.0f);
                    return;
                case 6:
                    this.YrO = true;
                    this.uV = (int) com.bytedance.adsdk.ugeno.ISU.jC.Ry(context, zJ.Ry(str2, 0));
                    return;
                case 7:
                    this.kV = kj.Ry(str2).Ry();
                    return;
                case '\b':
                    this.f10654bi = zJ.Ry(str2, 1.0f);
                    return;
                case '\t':
                    this.VgX = zJ.Ry(str2, 0.0f);
                    return;
                case '\n':
                    this.iy = tU.Ry(str2).Ry();
                    return;
                default:
                    return;
            }
        }
    }

    public Ry(Context context) {
        super(context);
        this.tU = KN.ROW;
        this.zJ = pjf.NO_WRAP;
        this.LbE = ISU.FLEX_START;
        tU tUVar = tU.STRETCH;
        this.f10653ib = tUVar;
        this.PH = tUVar;
    }

    @Override // com.bytedance.adsdk.ugeno.tU.Ry
    /* renamed from: FQj */
    public C0185Ry zJ() {
        return new C0185Ry(this);
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    protected void jOT() {
        if (this.xD) {
            this.RBl.tU(QlQ.ALL, this.iy);
        }
        if (this.uV) {
            this.RBl.tU(QlQ.LEFT, this.gM);
        }
        if (this.NpP) {
            this.RBl.tU(QlQ.RIGHT, this.kV);
        }
        if (this.MC) {
            this.RBl.tU(QlQ.TOP, this.f10648qi);
        }
        if (this.f10639cm) {
            this.RBl.tU(QlQ.BOTTOM, this.MSB);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    /* renamed from: nvZ */
    public jC LbE() {
        jC jCVar = new jC(this.QlQ);
        jCVar.Ry(this);
        this.RBl = jCVar.getYogaNode();
        return jCVar;
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    protected void qv() {
        ImageView.ScaleType scaleType;
        if (this.Fyd) {
            LbE.Ry().tU().Ry(this.AC, this.cD, new Ry.InterfaceC0178Ry() { // from class: com.bytedance.adsdk.ugeno.yoga.tU.Ry.1
                @Override // com.bytedance.adsdk.ugeno.Ry.InterfaceC0178Ry
                public void Ry(Bitmap bitmap) {
                    final Bitmap Ry;
                    if (bitmap != null && (Ry = com.bytedance.adsdk.ugeno.ISU.jC.Ry(((com.bytedance.adsdk.ugeno.tU.zJ) Ry.this).QlQ, bitmap, (int) ((com.bytedance.adsdk.ugeno.tU.zJ) Ry.this).Jl)) != null) {
                        com.bytedance.adsdk.ugeno.ISU.jC.Ry(new Runnable() { // from class: com.bytedance.adsdk.ugeno.yoga.tU.Ry.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Ry.this.Ry(new BitmapDrawable(Ry));
                            }
                        });
                    }
                }
            });
            return;
        }
        ImageView imageView = new ImageView(this.QlQ);
        LbE.Ry().tU().Ry(this.AC, this.cD, imageView, this.jC.getWidth(), this.jC.getHeight());
        if (this.HVo && (scaleType = this.YrO) != ImageView.ScaleType.FIT_XY) {
            imageView.setScaleType(scaleType);
        } else {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        jC.Ry ry = new jC.Ry(-1, -1);
        ry.KN(kj.ABSOLUTE.Ry());
        T t10 = this.jC;
        if (t10 instanceof jC) {
            ((jC) t10).addView(imageView, 0, ry);
            Ry(imageView);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    protected void Ry(Drawable drawable) {
        ImageView.ScaleType scaleType;
        ImageView imageView = new ImageView(this.QlQ);
        imageView.setImageDrawable(drawable);
        if (this.HVo && (scaleType = this.YrO) != ImageView.ScaleType.FIT_XY) {
            imageView.setScaleType(scaleType);
        } else {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        jC.Ry ry = new jC.Ry(-1, -1);
        ry.KN(kj.ABSOLUTE.Ry());
        T t10 = this.jC;
        if (t10 instanceof jC) {
            ((jC) t10).addView(imageView, 0, ry);
            Ry(imageView);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.Ry, com.bytedance.adsdk.ugeno.tU.zJ
    public void tU() {
        super.tU();
        this.RBl.Ry(this.tU);
        this.RBl.Ry(this.zJ);
        this.RBl.Ry(this.LbE);
        this.RBl.Ry(this.f10653ib);
        this.RBl.zJ(this.PH);
    }

    private void Ry(final ImageView imageView) {
        this.jC.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.yoga.tU.Ry.2
            @Override // java.lang.Runnable
            public void run() {
                AC Ry;
                if (((com.bytedance.adsdk.ugeno.tU.zJ) Ry.this).jC == null || (Ry = ((jC) ((com.bytedance.adsdk.ugeno.tU.zJ) Ry.this).jC).Ry(imageView)) == null) {
                    return;
                }
                Ry.LbE(((com.bytedance.adsdk.ugeno.tU.zJ) Ry.this).jC.getWidth());
                Ry.KN(((com.bytedance.adsdk.ugeno.tU.zJ) Ry.this).jC.getHeight());
                ((com.bytedance.adsdk.ugeno.tU.zJ) Ry.this).jC.requestLayout();
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.tU.Ry
    public void Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar) {
        super.Ry(zJVar);
    }

    @Override // com.bytedance.adsdk.ugeno.tU.Ry
    public void Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar, ViewGroup.LayoutParams layoutParams) {
        if (zJVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.tU.Ry) this).Ry.add(zJVar);
        View QM = zJVar.QM();
        if (QM != null) {
            ((jC) this.jC).addView(QM, layoutParams);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void Ry(String str, String str2) {
        super.Ry(str, str2);
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1063257157:
                if (str.equals("alignItems")) {
                    c10 = 0;
                    break;
                }
                break;
            case -975171706:
                if (str.equals("flexDirection")) {
                    c10 = 1;
                    break;
                }
                break;
            case -752601676:
                if (str.equals("alignContent")) {
                    c10 = 2;
                    break;
                }
                break;
            case 1744216035:
                if (str.equals("flexWrap")) {
                    c10 = 3;
                    break;
                }
                break;
            case 1860657097:
                if (str.equals("justifyContent")) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.f10653ib = tU.Ry(str2);
                return;
            case 1:
                this.tU = KN.Ry(str2);
                return;
            case 2:
                this.PH = tU.Ry(str2);
                return;
            case 3:
                this.zJ = pjf.Ry(str2);
                return;
            case 4:
                this.LbE = ISU.Ry(str2);
                return;
            default:
                return;
        }
    }
}
