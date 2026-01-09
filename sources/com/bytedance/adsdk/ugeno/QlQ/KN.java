package com.bytedance.adsdk.ugeno.QlQ;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.QlQ.QlQ;
import com.bytedance.adsdk.ugeno.tU.Ry;
/* loaded from: classes.dex */
public class KN extends com.bytedance.adsdk.ugeno.tU.Ry<QlQ> {
    private int LbE;
    private int PH;

    /* renamed from: ib  reason: collision with root package name */
    private int f10614ib;
    private int tU;
    private int zJ;

    /* loaded from: classes.dex */
    public static class Ry extends Ry.C0183Ry {
        public int MSB;
        public float VgX;

        /* renamed from: bi  reason: collision with root package name */
        public float f10615bi;
        public float gM;
        public int iy;
        public int kV;

        /* renamed from: qi  reason: collision with root package name */
        public int f10616qi;
        public int utO;
        public int xD;

        public Ry(com.bytedance.adsdk.ugeno.tU.Ry ry) {
            super(ry);
            this.utO = 1;
            this.VgX = 0.0f;
            this.f10615bi = 0.0f;
            this.iy = -1;
            this.gM = -1.0f;
            this.kV = -1;
            this.f10616qi = -1;
            this.MSB = 16777215;
            this.xD = 16777215;
        }

        private float LbE(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return -1.0f;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private int QlQ(String str) {
            boolean z10;
            str.hashCode();
            switch (str.hashCode()) {
                case -1881872635:
                    if (str.equals("stretch")) {
                        z10 = false;
                        break;
                    }
                    z10 = true;
                    break;
                case -1720785339:
                    if (str.equals("baseline")) {
                        z10 = true;
                        break;
                    }
                    z10 = true;
                    break;
                case -1364013995:
                    if (str.equals("center")) {
                        z10 = true;
                        break;
                    }
                    z10 = true;
                    break;
                case 1384876188:
                    if (str.equals("flex_start")) {
                        z10 = true;
                        break;
                    }
                    z10 = true;
                    break;
                case 1744442261:
                    if (str.equals("flex_end")) {
                        z10 = true;
                        break;
                    }
                    z10 = true;
                    break;
                default:
                    z10 = true;
                    break;
            }
            switch (z10) {
                case false:
                    return 4;
                case true:
                    return 3;
                case true:
                    return 2;
                case true:
                    return 0;
                case true:
                    return 1;
                default:
                    return -1;
            }
        }

        private float tU(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        private float zJ(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.tU.Ry.C0183Ry
        public String toString() {
            return "LayoutParams{mWidth=" + this.Ry + ", mHeight=" + this.tU + ", mMargin=" + this.QlQ + ", mMarginLeft=" + this.KN + ", mMarginRight=" + this.ISU + ", mMarginTop=" + this.jC + ", mMarginBottom=" + this.QM + ", mParams=" + this.qv + ", mOrder=" + this.utO + ", mFlexGrow=" + this.VgX + ", mFlexShrink=" + this.f10615bi + ", mAlignSelf=" + this.iy + ", mFlexBasisPercent=" + this.gM + ", mMinWidth=" + this.kV + ", mMinHeight=" + this.f10616qi + ", mMaxWidth=" + this.MSB + ", mMaxHeight=" + this.xD + "} " + super.toString();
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
                case -1962496832:
                    if (str.equals("flexBasisPercent")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 106006350:
                    if (str.equals("order")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 1031115618:
                    if (str.equals("flexShrink")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 1743739820:
                    if (str.equals("flexGrow")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 1767100401:
                    if (str.equals("alignSelf")) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    this.gM = LbE(str2);
                    return;
                case 1:
                    this.utO = Ry(str2);
                    return;
                case 2:
                    this.f10615bi = zJ(str2);
                    return;
                case 3:
                    this.VgX = tU(str2);
                    return;
                case 4:
                    this.iy = QlQ(str2);
                    return;
                default:
                    return;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.tU.Ry.C0183Ry
        /* renamed from: tU */
        public QlQ.Ry Ry() {
            QlQ.Ry ry = new QlQ.Ry((int) this.Ry, (int) this.tU);
            ((ViewGroup.MarginLayoutParams) ry).leftMargin = (int) this.KN;
            ((ViewGroup.MarginLayoutParams) ry).rightMargin = (int) this.ISU;
            ((ViewGroup.MarginLayoutParams) ry).topMargin = (int) this.jC;
            ((ViewGroup.MarginLayoutParams) ry).bottomMargin = (int) this.QM;
            ry.zJ(this.utO);
            ry.LbE(this.iy);
            ry.Ry(this.VgX);
            ry.tU(this.f10615bi);
            ry.zJ(this.gM);
            return ry;
        }

        private int Ry(String str) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return 1;
            }
        }
    }

    public KN(Context context) {
        super(context);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int BOt(String str) {
        char c10;
        switch (str.hashCode()) {
            case -1881872635:
                if (str.equals("stretch")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case -1720785339:
                if (str.equals("baseline")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case -1364013995:
                if (str.equals("center")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case 1384876188:
                if (str.equals("flex_start")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case 1744442261:
                if (str.equals("flex_end")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        if (c10 == 0) {
            return 0;
        }
        if (c10 == 1) {
            return 1;
        }
        if (c10 == 2) {
            return 2;
        }
        if (c10 != 3) {
            return 4;
        }
        return 3;
    }

    private int QM(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c10 = 0;
                    break;
                }
                break;
            case -932331738:
                if (str.equals("space_around")) {
                    c10 = 1;
                    break;
                }
                break;
            case 1682480591:
                if (str.equals("space_between")) {
                    c10 = 2;
                    break;
                }
                break;
            case 1744442261:
                if (str.equals("flex_end")) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return 2;
            case 1:
                return 4;
            case 2:
                return 3;
            case 3:
                return 1;
            default:
                return 0;
        }
    }

    private int jC(String str) {
        str.hashCode();
        if (!str.equals("wrap")) {
            return 0;
        }
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int jOT(String str) {
        char c10;
        switch (str.hashCode()) {
            case -1881872635:
                if (str.equals("stretch")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            case -1364013995:
                if (str.equals("center")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case -932331738:
                if (str.equals("space_around")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case 1384876188:
                if (str.equals("flex_start")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case 1682480591:
                if (str.equals("space_between")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case 1744442261:
                if (str.equals("flex_end")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        if (c10 == 0) {
            return 0;
        }
        if (c10 == 1) {
            return 1;
        }
        if (c10 == 2) {
            return 2;
        }
        if (c10 == 3) {
            return 4;
        }
        if (c10 != 4) {
            return 5;
        }
        return 3;
    }

    int ISU(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1781065991:
                if (str.equals("column_reverse")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1354837162:
                if (str.equals("column")) {
                    c10 = 1;
                    break;
                }
                break;
            case -207799939:
                if (str.equals("row_reverse")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return 3;
            case 1:
                return 2;
            case 2:
                return 1;
            default:
                return 0;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void Ry(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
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
                this.f10614ib = BOt(str2);
                return;
            case 1:
                this.tU = ISU(str2);
                return;
            case 2:
                this.PH = jOT(str2);
                return;
            case 3:
                this.zJ = jC(str2);
                return;
            case 4:
                this.LbE = QM(str2);
                return;
            default:
                return;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    /* renamed from: nvZ */
    public QlQ LbE() {
        QlQ qlQ = new QlQ(this.QlQ);
        qlQ.Ry(this);
        return qlQ;
    }

    @Override // com.bytedance.adsdk.ugeno.tU.Ry, com.bytedance.adsdk.ugeno.tU.zJ
    public void tU() {
        super.tU();
        ((QlQ) this.jC).setFlexDirection(this.tU);
        ((QlQ) this.jC).setFlexWrap(this.zJ);
        ((QlQ) this.jC).setJustifyContent(this.LbE);
        ((QlQ) this.jC).setAlignItems(this.f10614ib);
        ((QlQ) this.jC).setAlignContent(this.PH);
    }

    @Override // com.bytedance.adsdk.ugeno.tU.Ry
    public Ry.C0183Ry zJ() {
        return new Ry(this);
    }
}
