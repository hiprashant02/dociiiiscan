package com.bytedance.adsdk.tU.Ry.tU;

import android.graphics.Color;
import android.graphics.Paint;
import com.bytedance.adsdk.tU.Ry.tU.Ry;
/* loaded from: classes.dex */
public class zJ implements Ry.InterfaceC0171Ry {
    private boolean ISU = true;
    private final Ry<Float, Float> KN;
    private final Ry<Float, Float> LbE;
    private final Ry<Float, Float> QlQ;
    private final Ry.InterfaceC0171Ry Ry;
    private final Ry<Integer, Integer> tU;
    private final Ry<Float, Float> zJ;

    public zJ(Ry.InterfaceC0171Ry interfaceC0171Ry, com.bytedance.adsdk.tU.zJ.zJ.Ry ry, com.bytedance.adsdk.tU.QlQ.BOt bOt) {
        this.Ry = interfaceC0171Ry;
        Ry<Integer, Integer> Ry = bOt.Ry().Ry();
        this.tU = Ry;
        Ry.Ry(this);
        ry.Ry(Ry);
        Ry<Float, Float> Ry2 = bOt.tU().Ry();
        this.zJ = Ry2;
        Ry2.Ry(this);
        ry.Ry(Ry2);
        Ry<Float, Float> Ry3 = bOt.zJ().Ry();
        this.LbE = Ry3;
        Ry3.Ry(this);
        ry.Ry(Ry3);
        Ry<Float, Float> Ry4 = bOt.LbE().Ry();
        this.QlQ = Ry4;
        Ry4.Ry(this);
        ry.Ry(Ry4);
        Ry<Float, Float> Ry5 = bOt.QlQ().Ry();
        this.KN = Ry5;
        Ry5.Ry(this);
        ry.Ry(Ry5);
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.InterfaceC0171Ry
    public void Ry() {
        this.ISU = true;
        this.Ry.Ry();
    }

    public void Ry(Paint paint) {
        if (this.ISU) {
            this.ISU = false;
            double floatValue = this.LbE.ISU().floatValue() * 0.017453292519943295d;
            float floatValue2 = this.QlQ.ISU().floatValue();
            float sin = ((float) Math.sin(floatValue)) * floatValue2;
            float cos = ((float) Math.cos(floatValue + 3.141592653589793d)) * floatValue2;
            int intValue = this.tU.ISU().intValue();
            paint.setShadowLayer(this.KN.ISU().floatValue(), sin, cos, Color.argb(Math.round(this.zJ.ISU().floatValue()), Color.red(intValue), Color.green(intValue), Color.blue(intValue)));
        }
    }
}
