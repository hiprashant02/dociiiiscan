package com.bytedance.adsdk.ugeno.tU;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.ISU.jC;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class Ry<E extends ViewGroup> extends zJ {
    protected List<zJ<View>> Ry;

    public Ry(Context context) {
        this(context, null);
    }

    public void Ry(zJ zJVar) {
        if (zJVar == null) {
            return;
        }
        this.Ry.add(zJVar);
        View QM = zJVar.QM();
        if (QM != null) {
            ((ViewGroup) this.jC).addView(QM);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void tU() {
        super.tU();
    }

    public C0183Ry zJ() {
        return new C0183Ry(this);
    }

    public Ry(Context context, Ry ry) {
        super(context, ry);
        this.Ry = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public zJ tU(String str) {
        zJ<View> LbE;
        if (TextUtils.isEmpty(str) || !TextUtils.equals(str, this.f10644kj)) {
            for (zJ<View> zJVar : this.Ry) {
                if (zJVar != null && (LbE = zJVar.LbE(str)) != null) {
                    return LbE;
                }
            }
            return null;
        }
        return this;
    }

    public void Ry(zJ zJVar, ViewGroup.LayoutParams layoutParams) {
        if (zJVar == null) {
            return;
        }
        this.Ry.add(zJVar);
        View QM = zJVar.QM();
        if (QM != null) {
            ((ViewGroup) this.jC).addView(QM, layoutParams);
        }
    }

    public List<zJ<View>> Ry() {
        return this.Ry;
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public zJ Ry(String str) {
        zJ<View> zJ;
        if (TextUtils.isEmpty(str) || !TextUtils.equals(str, this.fzd)) {
            for (zJ<View> zJVar : this.Ry) {
                if (zJVar != null && (zJ = zJVar.zJ(str)) != null) {
                    return zJ;
                }
            }
            return null;
        }
        return this;
    }

    /* renamed from: com.bytedance.adsdk.ugeno.tU.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0183Ry {
        protected float AC;
        protected boolean ACI;
        protected float BOt;
        protected boolean FtF;
        protected Ry Gn;
        protected float ISU;
        protected float KN;
        protected float QM;
        protected float QlQ;
        protected boolean eJ;
        protected float fzd;
        protected float jC;
        protected float jOT;

        /* renamed from: kj  reason: collision with root package name */
        protected boolean f10635kj;

        /* renamed from: kp  reason: collision with root package name */
        protected boolean f10636kp;
        protected boolean pIU;
        protected boolean pjf;
        protected ViewGroup.LayoutParams qv;

        /* renamed from: ri  reason: collision with root package name */
        protected boolean f10637ri;
        protected boolean vv;
        protected float yN;
        protected float Ry = -2.0f;
        protected float tU = -2.0f;
        protected float zJ = 0.0f;
        protected float LbE = 0.0f;

        public C0183Ry(Ry ry) {
            this.Gn = ry;
        }

        public void Ry(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            str.hashCode();
            char c10 = 65535;
            switch (str.hashCode()) {
                case -1501175880:
                    if (str.equals("paddingLeft")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1375815020:
                    if (str.equals("minWidth")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -1221029593:
                    if (str.equals("height")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -1081309778:
                    if (str.equals("margin")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case -1044792121:
                    if (str.equals("marginTop")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case -806339567:
                    if (str.equals("padding")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case -289173127:
                    if (str.equals("marginBottom")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case -133587431:
                    if (str.equals("minHeight")) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 90130308:
                    if (str.equals("paddingTop")) {
                        c10 = '\b';
                        break;
                    }
                    break;
                case 113126854:
                    if (str.equals("width")) {
                        c10 = '\t';
                        break;
                    }
                    break;
                case 202355100:
                    if (str.equals("paddingBottom")) {
                        c10 = '\n';
                        break;
                    }
                    break;
                case 713848971:
                    if (str.equals("paddingRight")) {
                        c10 = 11;
                        break;
                    }
                    break;
                case 975087886:
                    if (str.equals("marginRight")) {
                        c10 = '\f';
                        break;
                    }
                    break;
                case 1970934485:
                    if (str.equals("marginLeft")) {
                        c10 = '\r';
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    this.jOT = jC.Ry(context, str2);
                    this.pjf = true;
                    return;
                case 1:
                    this.zJ = jC.Ry(context, str2);
                    return;
                case 2:
                    if (TextUtils.equals(str2, "match_parent")) {
                        Ry ry = this.Gn;
                        if (ry != null && ry.bi() && this.Gn.MSB() == -2 && !this.Gn.wb()) {
                            this.tU = -2.0f;
                            return;
                        } else {
                            this.tU = -1.0f;
                            return;
                        }
                    } else if (TextUtils.equals(str2, "wrap_content")) {
                        this.tU = -2.0f;
                        return;
                    } else {
                        this.tU = jC.Ry(context, str2);
                        return;
                    }
                case 3:
                    this.QlQ = jC.Ry(context, str2);
                    return;
                case 4:
                    this.jC = jC.Ry(context, str2);
                    this.f10636kp = true;
                    return;
                case 5:
                    this.BOt = jC.Ry(context, str2);
                    this.f10635kj = true;
                    return;
                case 6:
                    this.QM = jC.Ry(context, str2);
                    this.pIU = true;
                    return;
                case 7:
                    this.LbE = jC.Ry(context, str2);
                    return;
                case '\b':
                    this.AC = jC.Ry(context, str2);
                    this.ACI = true;
                    return;
                case '\t':
                    if (TextUtils.equals(str2, "match_parent")) {
                        Ry ry2 = this.Gn;
                        if (ry2 != null && ry2.bi() && this.Gn.qi() == -2 && !this.Gn.wb()) {
                            this.Ry = -2.0f;
                            return;
                        } else {
                            this.Ry = -1.0f;
                            return;
                        }
                    } else if (TextUtils.equals(str2, "wrap_content")) {
                        this.Ry = -2.0f;
                        return;
                    } else {
                        this.Ry = jC.Ry(context, str2);
                        return;
                    }
                case '\n':
                    this.fzd = jC.Ry(context, str2);
                    this.vv = true;
                    return;
                case 11:
                    this.yN = jC.Ry(context, str2);
                    this.FtF = true;
                    return;
                case '\f':
                    this.ISU = jC.Ry(context, str2);
                    this.eJ = true;
                    return;
                case '\r':
                    this.KN = jC.Ry(context, str2);
                    this.f10637ri = true;
                    return;
                default:
                    return;
            }
        }

        public String toString() {
            return "LayoutParams{mWidth=" + this.Ry + ", mHeight=" + this.tU + ", mMargin=" + this.QlQ + ", mMarginLeft=" + this.KN + ", mMarginRight=" + this.ISU + ", mMarginTop=" + this.jC + ", mMarginBottom=" + this.QM + ", mParams=" + this.qv + '}';
        }

        public ViewGroup.LayoutParams Ry() {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) this.Ry, (int) this.tU);
            marginLayoutParams.leftMargin = (int) (this.f10637ri ? this.KN : this.QlQ);
            marginLayoutParams.rightMargin = (int) (this.eJ ? this.ISU : this.QlQ);
            marginLayoutParams.topMargin = (int) (this.f10636kp ? this.jC : this.QlQ);
            marginLayoutParams.bottomMargin = (int) (this.pIU ? this.QM : this.QlQ);
            return marginLayoutParams;
        }
    }
}
