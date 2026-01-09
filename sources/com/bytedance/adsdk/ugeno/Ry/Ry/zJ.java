package com.bytedance.adsdk.ugeno.Ry.Ry;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.Log;
import android.view.View;
import com.box.androidsdk.content.models.BoxOrder;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ extends Ry {
    private LinearGradient BOt;
    private Paint ISU;
    private View KN;
    private float LbE;
    private PorterDuffXfermode QM;
    private float QlQ;
    private Paint jC;
    private Matrix jOT;
    private String zJ;

    public zJ(com.bytedance.adsdk.ugeno.tU.zJ zJVar, JSONObject jSONObject) {
        super(zJVar, jSONObject);
        this.KN = this.tU.QM();
        Paint paint = new Paint();
        this.ISU = paint;
        paint.setAntiAlias(true);
        this.KN.setLayerType(2, null);
        this.QM = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.jC = new Paint();
        this.jOT = new Matrix();
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.Ry.Ry
    public void Ry(Canvas canvas) {
        char c10;
        try {
            if (this.tU.Fyd() > 0.0f) {
                int Fyd = (int) (this.LbE * this.tU.Fyd());
                int Fyd2 = (int) (this.QlQ * this.tU.Fyd());
                this.ISU.setXfermode(this.QM);
                String str = this.zJ;
                switch (str.hashCode()) {
                    case -1383228885:
                        if (str.equals("bottom")) {
                            c10 = 2;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 115029:
                        if (str.equals("top")) {
                            c10 = 3;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 3317767:
                        if (str.equals("left")) {
                            c10 = 1;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 108511772:
                        if (str.equals("right")) {
                            c10 = 0;
                            break;
                        }
                        c10 = 65535;
                        break;
                    default:
                        c10 = 65535;
                        break;
                }
                if (c10 == 0) {
                    float f10 = Fyd;
                    canvas.drawRect(f10, 0.0f, this.LbE, this.QlQ, this.ISU);
                    this.jOT.setTranslate(f10, this.QlQ);
                    this.BOt.setLocalMatrix(this.jOT);
                    this.jC.setShader(this.BOt);
                    if (this.tU.Fyd() <= 1.0f && this.tU.Fyd() > 0.9f) {
                        this.jC.setAlpha((int) (255.0f - (this.tU.Fyd() * 255.0f)));
                    }
                    canvas.drawRect(0.0f, 0.0f, f10, this.QlQ, this.jC);
                } else if (c10 == 1) {
                    float f11 = Fyd;
                    canvas.drawRect(0.0f, 0.0f, this.LbE - f11, this.QlQ, this.ISU);
                    this.jOT.setTranslate(this.LbE - f11, 0.0f);
                    this.BOt.setLocalMatrix(this.jOT);
                    this.jC.setShader(this.BOt);
                    if (this.tU.Fyd() <= 1.0f && this.tU.Fyd() > 0.9f) {
                        this.jC.setAlpha((int) (255.0f - (this.tU.Fyd() * 255.0f)));
                    }
                    float f12 = this.LbE;
                    canvas.drawRect(f12, this.QlQ, f12 - f11, 0.0f, this.jC);
                } else if (c10 == 2) {
                    float f13 = Fyd2;
                    canvas.drawRect(0.0f, f13, this.LbE, this.QlQ, this.ISU);
                    this.jOT.setTranslate(0.0f, f13);
                    this.BOt.setLocalMatrix(this.jOT);
                    this.jC.setShader(this.BOt);
                    if (this.tU.Fyd() <= 1.0f && this.tU.Fyd() > 0.9f) {
                        this.jC.setAlpha((int) (255.0f - (this.tU.Fyd() * 255.0f)));
                    }
                    canvas.drawRect(0.0f, 0.0f, this.LbE, f13, this.jC);
                } else if (c10 != 3) {
                } else {
                    float f14 = Fyd2;
                    canvas.drawRect(0.0f, 0.0f, this.LbE, this.QlQ - f14, this.ISU);
                    this.jOT.setTranslate(0.0f, this.QlQ - f14);
                    this.BOt.setLocalMatrix(this.jOT);
                    this.jC.setShader(this.BOt);
                    if (this.tU.Fyd() <= 1.0f && this.tU.Fyd() > 0.9f) {
                        this.jC.setAlpha((int) (255.0f - (this.tU.Fyd() * 255.0f)));
                    }
                    float f15 = this.LbE;
                    float f16 = this.QlQ;
                    canvas.drawRect(f15, f16, 0.0f, f16 - f14, this.jC);
                }
            }
        } catch (Throwable th2) {
            Log.e("BaseEffectWrapper", th2.getMessage());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.Ry.Ry
    public void tU() {
        this.zJ = this.Ry.optString(BoxOrder.FIELD_DIRECTION, "left");
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.Ry.Ry
    public List<PropertyValuesHolder> zJ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PropertyValuesHolder.ofFloat("rubIn", 0.0f, 1.0f));
        arrayList.add(PropertyValuesHolder.ofFloat(com.bytedance.adsdk.ugeno.Ry.LbE.ALPHA.tU(), 0.0f, 1.0f));
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.Ry.Ry
    public void Ry(int i10, int i11) {
        this.LbE = i10;
        this.QlQ = i11;
        String str = this.zJ;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1383228885:
                if (str.equals("bottom")) {
                    c10 = 0;
                    break;
                }
                break;
            case 115029:
                if (str.equals("top")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    c10 = 2;
                    break;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.BOt = new LinearGradient(0.0f, -this.QlQ, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                return;
            case 1:
                this.BOt = new LinearGradient(0.0f, this.QlQ, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                return;
            case 2:
                this.BOt = new LinearGradient(this.LbE, 0.0f, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                return;
            case 3:
                this.BOt = new LinearGradient(-this.LbE, 0.0f, 0.0f, this.QlQ, 0, -1, Shader.TileMode.CLAMP);
                return;
            default:
                return;
        }
    }
}
