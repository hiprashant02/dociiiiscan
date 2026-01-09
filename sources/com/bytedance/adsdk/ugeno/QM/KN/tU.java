package com.bytedance.adsdk.ugeno.QM.KN;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.ISU.jC;
import com.bytedance.adsdk.ugeno.tU.zJ;
import com.ironsource.b9;
/* loaded from: classes.dex */
public class tU extends zJ<Ry> {
    private float AH;
    @Deprecated
    private float APM;
    private float DL;
    private float Dct;
    private float IYK;
    @Deprecated
    private TextUtils.TruncateAt JjF;
    private float LbE;
    private int OT;
    private int PH;
    private int RBl;
    protected String Ry;
    private int Sp;
    private int TD;
    private boolean XqX;

    /* renamed from: ib  reason: collision with root package name */
    private int f10605ib;

    /* renamed from: kf  reason: collision with root package name */
    private float f10606kf;
    protected int tU;
    private TextUtils.TruncateAt vIB;
    @Deprecated
    private float wz;
    private float xcC;
    protected int zJ;

    public tU(Context context) {
        super(context);
        this.tU = -16777216;
        this.LbE = 12.0f;
        this.PH = Integer.MAX_VALUE;
        this.OT = 2;
        this.zJ = 3;
        this.vIB = TextUtils.TruncateAt.END;
        this.xcC = -1.0f;
        this.AH = 400.0f;
    }

    private int AC(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1026963764:
                if (str.equals("underline")) {
                    c10 = 0;
                    break;
                }
                break;
            case -972521773:
                if (str.equals("strikethrough")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3387192:
                if (str.equals("none")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return 8;
            case 1:
                return 16;
            case 2:
            default:
                return Integer.MAX_VALUE;
        }
    }

    private int BOt(String str) {
        char c10;
        int hashCode = str.hashCode();
        if (hashCode != -1178781136) {
            if (hashCode != -1039745817) {
                if (hashCode == 3029637 && str.equals("bold")) {
                    c10 = 0;
                }
                c10 = 65535;
            } else {
                if (str.equals("normal")) {
                    c10 = 2;
                }
                c10 = 65535;
            }
        } else {
            if (str.equals("italic")) {
                c10 = 1;
            }
            c10 = 65535;
        }
        if (c10 == 0) {
            return 1;
        }
        if (c10 != 1) {
            return 0;
        }
        return 2;
    }

    private TextUtils.TruncateAt QM(String str) {
        if (TextUtils.equals(str, "none")) {
            return null;
        }
        return TextUtils.TruncateAt.END;
    }

    private TextUtils.TruncateAt jC(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c10 = 0;
                    break;
                }
                break;
            case 100571:
                if (str.equals("end")) {
                    c10 = 1;
                    break;
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.JjF = TextUtils.TruncateAt.MIDDLE;
                break;
            case 1:
                this.JjF = TextUtils.TruncateAt.END;
                break;
            case 2:
                this.JjF = TextUtils.TruncateAt.START;
                break;
            default:
                this.JjF = null;
                break;
        }
        return this.JjF;
    }

    private int jOT(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c10 = 0;
                    break;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    c10 = 1;
                    break;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return 17;
            case 1:
                return 3;
            case 2:
                return 5;
            default:
                return 2;
        }
    }

    private void nvZ() {
        float f10 = this.xcC;
        if (f10 <= 3.0f) {
            ((Ry) this.jC).setLineSpacing(0.0f, f10);
        } else if (Build.VERSION.SDK_INT >= 28) {
            int round = Math.round(jC.Ry(this.QlQ, (f10 - (this.LbE * 1.2f)) / 2.0f));
            int paddingTop = ((Ry) this.jC).getPaddingTop() + round;
            int paddingBottom = ((Ry) this.jC).getPaddingBottom() + round;
            T t10 = this.jC;
            ((Ry) t10).setPadding(((Ry) t10).getPaddingLeft(), paddingTop, ((Ry) this.jC).getPaddingRight(), paddingBottom);
            ((Ry) this.jC).setLineHeight(Math.round(jC.Ry(this.QlQ, this.xcC)));
        }
    }

    private void zJ() {
        ((Ry) this.jC).setLineSpacing(0.0f, this.xcC);
    }

    public void ISU(String str) {
        this.Ry = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.equals("null", str)) {
            this.Ry = "";
        }
        ((Ry) this.jC).setText(this.Ry);
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    /* renamed from: Ry */
    public Ry LbE() {
        Ry ry = new Ry(this.QlQ);
        ry.Ry(this);
        return ry;
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void tU() {
        Typeface create;
        super.tU();
        if (TextUtils.equals("null", this.Ry)) {
            this.Ry = "";
        }
        ISU(this.Ry);
        boolean z10 = true;
        ((Ry) this.jC).setTextSize(1, this.LbE);
        ((Ry) this.jC).setTextColor(this.tU);
        ((Ry) this.jC).setLines(this.RBl);
        ((Ry) this.jC).setMaxLines(this.PH);
        ((Ry) this.jC).setGravity(this.OT);
        ((Ry) this.jC).setIncludeFontPadding(false);
        Ry(this.Sp);
        if (bi()) {
            Ry(this.vIB);
        } else {
            Ry(this.JjF);
        }
        if (this.xcC > 0.0f) {
            if (bi()) {
                nvZ();
            } else {
                zJ();
            }
        }
        int i10 = Build.VERSION.SDK_INT;
        ((Ry) this.jC).setBreakStrategy(0);
        if (bi()) {
            if (this.XqX) {
                if (this.DL <= 0.0f) {
                    this.DL = 1.0E-5f;
                }
                ((Ry) this.jC).setShadowLayer(this.DL, this.IYK, this.Dct, this.TD);
            }
        } else {
            ((Ry) this.jC).setShadowLayer(this.DL, this.wz, this.APM, this.TD);
        }
        int i11 = this.f10605ib;
        if (i11 == 1) {
            ((Ry) this.jC).setTypeface(Typeface.DEFAULT, i11);
        } else if (i10 >= 28) {
            Typeface typeface = Typeface.DEFAULT;
            int i12 = (int) this.AH;
            if (i11 != 2) {
                z10 = false;
            }
            create = Typeface.create(typeface, i12, z10);
            ((Ry) this.jC).setTypeface(create);
        } else if (this.AH >= 500.0f) {
            ((Ry) this.jC).setTypeface(Typeface.DEFAULT, 1);
        }
        if (jC.Ry(this.QlQ, this.LbE) > 0.0f) {
            ((Ry) this.jC).setLetterSpacing(this.f10606kf / jC.Ry(this.QlQ, this.LbE));
        }
    }

    public void Ry(int i10) {
        this.Sp = i10;
        if (i10 == Integer.MAX_VALUE) {
            return;
        }
        ((Ry) this.jC).setPaintFlags(i10);
    }

    public void Ry(TextUtils.TruncateAt truncateAt) {
        if (truncateAt == null) {
            return;
        }
        ((Ry) this.jC).setEllipsize(truncateAt);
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
            case -1621067310:
                if (str.equals("shadowRadius")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1589741021:
                if (str.equals("shadowColor")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1230714651:
                if (str.equals("shadowOffsetX")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1230714650:
                if (str.equals("shadowOffsetY")) {
                    c10 = 3;
                    break;
                }
                break;
            case -1065511464:
                if (str.equals("textAlign")) {
                    c10 = 4;
                    break;
                }
                break;
            case -1063571914:
                if (str.equals("textColor")) {
                    c10 = 5;
                    break;
                }
                break;
            case -1048634236:
                if (str.equals("textStyle")) {
                    c10 = 6;
                    break;
                }
                break;
            case -1021145689:
                if (str.equals("shadowBlur")) {
                    c10 = 7;
                    break;
                }
                break;
            case -1003668786:
                if (str.equals("textSize")) {
                    c10 = '\b';
                    break;
                }
                break;
            case -879295043:
                if (str.equals("textDecoration")) {
                    c10 = '\t';
                    break;
                }
                break;
            case -756368940:
                if (str.equals("shadowDx")) {
                    c10 = '\n';
                    break;
                }
                break;
            case -756368939:
                if (str.equals("shadowDy")) {
                    c10 = 11;
                    break;
                }
                break;
            case -734428249:
                if (str.equals("fontWeight")) {
                    c10 = '\f';
                    break;
                }
                break;
            case -515807685:
                if (str.equals("lineHeight")) {
                    c10 = '\r';
                    break;
                }
                break;
            case 3556653:
                if (str.equals(b9.h.K0)) {
                    c10 = 14;
                    break;
                }
                break;
            case 102977279:
                if (str.equals("lines")) {
                    c10 = 15;
                    break;
                }
                break;
            case 188702929:
                if (str.equals("ellipsis")) {
                    c10 = 16;
                    break;
                }
                break;
            case 390232059:
                if (str.equals("maxLines")) {
                    c10 = 17;
                    break;
                }
                break;
            case 1554823821:
                if (str.equals("ellipsize")) {
                    c10 = 18;
                    break;
                }
                break;
            case 2111078717:
                if (str.equals("letterSpacing")) {
                    c10 = 19;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 7:
                this.DL = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case 1:
                this.TD = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(str2);
                this.XqX = true;
                return;
            case 2:
                this.IYK = jC.Ry(this.QlQ, com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f));
                return;
            case 3:
                this.Dct = jC.Ry(this.QlQ, com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f));
                return;
            case 4:
                this.OT = jOT(str2);
                return;
            case 5:
                this.tU = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(str2);
                return;
            case 6:
                this.f10605ib = BOt(str2);
                return;
            case '\b':
                this.LbE = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case '\t':
                this.Sp = AC(str2);
                return;
            case '\n':
                this.wz = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case 11:
                this.APM = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case '\f':
                float Ry = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, -1.0f);
                this.AH = Ry;
                if (Ry < 1.0f || Ry > 1000.0f) {
                    this.AH = 400.0f;
                    return;
                }
                return;
            case '\r':
                this.xcC = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 1.0f);
                return;
            case 14:
                this.Ry = str2;
                return;
            case 15:
                this.RBl = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0);
                return;
            case 16:
                this.vIB = QM(str2);
                return;
            case 17:
                int Ry2 = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, Integer.MAX_VALUE);
                this.PH = Ry2 > 0 ? Ry2 : Integer.MAX_VALUE;
                return;
            case 18:
                this.JjF = jC(str2);
                return;
            case 19:
                this.f10606kf = jC.Ry(this.QlQ, com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f));
                return;
            default:
                return;
        }
    }
}
