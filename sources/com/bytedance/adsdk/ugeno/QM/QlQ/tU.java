package com.bytedance.adsdk.ugeno.QM.QlQ;

import android.content.Context;
import android.graphics.Color;
import com.bytedance.adsdk.ugeno.tU.zJ;
/* loaded from: classes.dex */
public class tU extends zJ<Ry> {
    private static final int PH = Color.parseColor("#FFC642");
    private static final int RBl = Color.parseColor("#e3e3e4");
    private float LbE;
    private int Ry;

    /* renamed from: ib  reason: collision with root package name */
    private float f10612ib;
    private int tU;
    private float zJ;

    public tU(Context context) {
        super(context);
        this.Ry = PH;
        this.tU = RBl;
        this.zJ = 4.0f;
        this.LbE = 20.0f;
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
        super.tU();
        if (bi()) {
            ((Ry) this.jC).Ry(this.zJ, this.Ry, this.tU, this.LbE, (int) this.f10612ib);
        } else {
            ((Ry) this.jC).Ry(this.zJ, this.Ry, this.tU, this.LbE, 5);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.zJ
    public void Ry(String str, String str2) {
        super.Ry(str, str2);
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1810866385:
                if (str.equals("highLightColor")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1804390815:
                if (str.equals("lowLightColor")) {
                    c10 = 1;
                    break;
                }
                break;
            case 102102:
                if (str.equals("gap")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3530753:
                if (str.equals("size")) {
                    c10 = 3;
                    break;
                }
                break;
            case 109264530:
                if (str.equals("score")) {
                    c10 = 4;
                    break;
                }
                break;
            case 490636047:
                if (str.equals("highlightColor")) {
                    c10 = 5;
                    break;
                }
                break;
            case 497111617:
                if (str.equals("lowlightColor")) {
                    c10 = 6;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 5:
                this.Ry = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(str2);
                return;
            case 1:
            case 6:
                this.tU = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(str2, RBl);
                return;
            case 2:
                this.f10612ib = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 0.0f);
                return;
            case 3:
                this.LbE = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 20.0f);
                return;
            case 4:
                this.zJ = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(str2, 4.0f);
                return;
            default:
                return;
        }
    }
}
