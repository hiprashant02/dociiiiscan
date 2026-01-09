package com.bytedance.sdk.component.adexpress.dynamic.LbE;

import android.graphics.Color;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.QlQ.jOT;
import com.ironsource.b9;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ISU {
    private String KN;
    private KN LbE;
    private QlQ QlQ;
    public int Ry;
    public String tU;
    public JSONObject zJ;

    public ISU(QlQ qlQ) {
        this.QlQ = qlQ;
        this.Ry = qlQ.Ry();
        this.tU = qlQ.zJ();
        this.zJ = qlQ.QlQ().FKK();
        this.KN = qlQ.LbE();
        if (com.bytedance.sdk.component.adexpress.LbE.zJ() == 1) {
            this.LbE = qlQ.ISU();
        } else {
            this.LbE = qlQ.QlQ();
        }
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            this.LbE = qlQ.QlQ();
        }
    }

    private boolean Kuk() {
        if ((com.bytedance.sdk.component.adexpress.LbE.tU() && (this.QlQ.tU().contains("logo-union") || this.QlQ.tU().contains("logounion") || this.QlQ.tU().contains("logoad"))) || "logo-union".equals(this.QlQ.tU()) || "logounion".equals(this.QlQ.tU()) || "logoad".equals(this.QlQ.tU())) {
            return true;
        }
        return false;
    }

    private boolean fS() {
        if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
            return false;
        }
        if ((TextUtils.isEmpty(this.tU) || !this.tU.contains("adx:")) && !jOT.tU()) {
            return false;
        }
        return true;
    }

    public String AC() {
        return this.KN;
    }

    public int ACI() {
        return this.LbE.xcC();
    }

    public String BOt() {
        int i10 = this.Ry;
        if (i10 != 2 && i10 != 13) {
            return "";
        }
        return this.tU;
    }

    public int Cn() {
        return this.LbE.Qd();
    }

    public String FBi() {
        return this.LbE.iy();
    }

    public boolean FGr() {
        return this.LbE.kV();
    }

    public String FKK() {
        return this.LbE.kf();
    }

    public int FQj() {
        return this.LbE.il();
    }

    public float FtF() {
        return this.LbE.AC();
    }

    public int Fyd() {
        return this.LbE.vIB();
    }

    public String Gn() {
        return this.LbE.mn();
    }

    public int HVo() {
        return this.LbE.APM();
    }

    public int ISU() {
        return Ry(this.LbE.kp());
    }

    public int Jl() {
        return this.LbE.ISU();
    }

    public String KN() {
        if (this.Ry == 0) {
            if (!TextUtils.isEmpty(this.tU)) {
                return this.tU;
            }
            return this.zJ.optString(com.bytedance.sdk.component.adexpress.LbE.jC.zJ(com.bytedance.sdk.component.adexpress.LbE.Ry()));
        }
        return "";
    }

    public String LM() {
        return this.LbE.Gn();
    }

    public int LbE() {
        return (int) this.LbE.pjf();
    }

    public boolean MC() {
        return this.LbE.XXD();
    }

    public int MSB() {
        return this.LbE.LbE();
    }

    public String NpP() {
        return this.LbE.cm();
    }

    public double OgT() {
        return this.LbE.uV();
    }

    public int QM() {
        int jC = jC();
        if (jC == 4) {
            return 17;
        }
        if (jC == 3) {
            return 8388613;
        }
        return 8388611;
    }

    public float QlQ() {
        return this.LbE.ACI();
    }

    public int Ry() {
        return (int) this.LbE.fzd();
    }

    public boolean SaP() {
        return this.LbE.ib();
    }

    public int Un() {
        return this.LbE.qi();
    }

    public int VgX() {
        String MC = this.LbE.MC();
        if (!"skip-with-time-skip-btn".equals(this.QlQ.tU()) && !"skip".equals(this.QlQ.tU()) && !TextUtils.equals("skip-with-countdowns-skip-btn", this.QlQ.tU())) {
            if (!"skip-with-time-countdown".equals(this.QlQ.tU()) && !"skip-with-time".equals(this.QlQ.tU())) {
                if (this.Ry == 10 && TextUtils.equals(this.LbE.cm(), "click")) {
                    return 5;
                }
                if (Kuk() && fS()) {
                    return 0;
                }
                if (Kuk()) {
                    return 7;
                }
                if ("feedback-dislike".equals(this.QlQ.tU())) {
                    return 3;
                }
                if (!TextUtils.isEmpty(MC) && !MC.equals("none")) {
                    if (!MC.equals("video") && (this.QlQ.Ry() != 7 || !TextUtils.equals(MC, "normal"))) {
                        if (MC.equals("normal")) {
                            return 1;
                        }
                        if (!MC.equals("creative") && !"slide".equals(this.LbE.cm())) {
                            return 0;
                        }
                        return 2;
                    } else if (com.bytedance.sdk.component.adexpress.LbE.tU() && this.QlQ.QlQ() != null && this.QlQ.QlQ().wz()) {
                        return 11;
                    } else {
                        return 4;
                    }
                }
            }
            return 0;
        }
        return 6;
    }

    public String WI() {
        return this.LbE.gM();
    }

    public boolean XXD() {
        return this.LbE.muP();
    }

    public boolean YrO() {
        return this.LbE.bB();
    }

    public int ZRY() {
        return this.LbE.MSB();
    }

    public int akK() {
        return this.LbE.YUj();
    }

    public int bi() {
        return Ry(this.LbE.pIU());
    }

    public String cD() {
        return this.LbE.NpP();
    }

    public int cm() {
        return this.LbE.Cn();
    }

    public String eJ() {
        return this.LbE.qv();
    }

    public boolean fEc() {
        return this.LbE.yN();
    }

    public double fzd() {
        return this.LbE.vv();
    }

    public int gM() {
        return this.LbE.zJ();
    }

    public double iy() {
        return this.LbE.jC();
    }

    public int jC() {
        String eJ = this.LbE.eJ();
        if ("left".equals(eJ)) {
            return 17;
        }
        if ("center".equals(eJ)) {
            return 4;
        }
        if ("right".equals(eJ)) {
            return 3;
        }
        return 2;
    }

    public String jM() {
        return this.LbE.Kk();
    }

    public String jOT() {
        if (this.Ry == 1) {
            return this.tU;
        }
        return "";
    }

    public int kV() {
        return this.LbE.tU();
    }

    public double ka() {
        return this.LbE.xD();
    }

    public float kj() {
        return this.LbE.jOT();
    }

    public boolean kp() {
        return this.LbE.YrO();
    }

    public int nvZ() {
        return this.LbE.np();
    }

    public int pIU() {
        return this.LbE.Jl();
    }

    public String pNK() {
        return this.LbE.PH();
    }

    public int pjf() {
        return Ry(this.LbE.utO());
    }

    public boolean qH() {
        return this.LbE.ib();
    }

    public int qi() {
        return this.LbE.QlQ();
    }

    public String qv() {
        return this.LbE.MC();
    }

    public boolean ri() {
        return this.LbE.AH();
    }

    public String rn() {
        return this.LbE.IYK();
    }

    public int sI() {
        return this.LbE.RBl();
    }

    public int tU() {
        return (int) this.LbE.FtF();
    }

    public String uV() {
        return this.LbE.BOt();
    }

    public long utO() {
        return this.LbE.tI();
    }

    public int vv() {
        return this.LbE.TD();
    }

    public int wJ() {
        return this.LbE.GzA();
    }

    public int wb() {
        return this.LbE.akK();
    }

    public int xD() {
        return this.LbE.QM();
    }

    public double yN() {
        if (this.Ry == 11) {
            try {
                double parseDouble = Double.parseDouble(this.tU);
                if (!com.bytedance.sdk.component.adexpress.LbE.tU()) {
                    return (int) parseDouble;
                }
                return parseDouble;
            } catch (NumberFormatException unused) {
            }
        }
        return -1.0d;
    }

    public int zJ() {
        return (int) this.LbE.kj();
    }

    public static float[] tU(String str) {
        String[] split = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(SchemaConstants.SEPARATOR_COMMA);
        return (split == null || split.length != 4) ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : new float[]{Float.parseFloat(split[0]), Float.parseFloat(split[1]), Float.parseFloat(split[2]), Float.parseFloat(split[3])};
    }

    public void Ry(float f10) {
        this.LbE.Ry(f10);
    }

    public static int Ry(String str) {
        String[] split;
        if (TextUtils.isEmpty(str)) {
            return -16777216;
        }
        if (str.equals(b9.h.T)) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        }
        if (str.charAt(0) == '#' && str.length() == 9) {
            return Color.parseColor(str);
        }
        if (str.startsWith("rgba") && (split = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(SchemaConstants.SEPARATOR_COMMA)) != null) {
            try {
                if (split.length == 4) {
                    return (((int) ((Float.parseFloat(split[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(split[0])) << 16) | (((int) Float.parseFloat(split[1])) << 8) | ((int) Float.parseFloat(split[2])) | 0;
                }
            } catch (NumberFormatException unused) {
                return 0;
            }
        }
        return -16777216;
    }

    public boolean Ry(int i10) {
        QlQ qlQ = this.QlQ;
        if (qlQ == null) {
            return false;
        }
        if (i10 == 1) {
            this.LbE = qlQ.ISU();
        } else {
            this.LbE = qlQ.QlQ();
        }
        return this.LbE != null;
    }
}
