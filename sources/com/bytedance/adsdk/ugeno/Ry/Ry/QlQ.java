package com.bytedance.adsdk.ugeno.Ry.Ry;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.box.androidsdk.content.models.BoxOrder;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QlQ extends Ry {
    private Path AC;
    private Path BOt;
    private String ISU;
    private float KN;
    private float LbE;
    private boolean QM;
    private Paint QlQ;
    private boolean jC;
    private Path jOT;
    private PorterDuffXfermode yN;
    private float zJ;

    public QlQ(com.bytedance.adsdk.ugeno.tU.zJ zJVar, JSONObject jSONObject) {
        super(zJVar, jSONObject);
        this.jC = true;
        this.QM = true;
        Paint paint = new Paint();
        this.QlQ = paint;
        paint.setAntiAlias(true);
        this.tU.QM().setLayerType(2, null);
        this.yN = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.BOt = new Path();
        this.jOT = new Path();
        this.AC = new Path();
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.Ry.Ry
    public void Ry(Canvas canvas) {
        if (this.tU.Jl() > 0.0f) {
            int Jl = (int) (this.zJ * this.tU.Jl());
            int Jl2 = (int) (this.LbE * this.tU.Jl());
            this.QlQ.setXfermode(this.yN);
            String str = this.ISU;
            str.hashCode();
            char c10 = 65535;
            switch (str.hashCode()) {
                case -1383228885:
                    if (str.equals("bottom")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1364013995:
                    if (str.equals("center")) {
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
                case 108511772:
                    if (str.equals("right")) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    canvas.drawRect(0.0f, Jl2, this.zJ, this.LbE, this.QlQ);
                    return;
                case 1:
                    this.BOt.reset();
                    this.jOT.reset();
                    this.AC.reset();
                    this.BOt.addCircle(this.zJ / 2.0f, this.LbE / 2.0f, Jl, Path.Direction.CW);
                    Path path = this.jOT;
                    float f10 = this.zJ;
                    path.addRect(f10 / 2.0f, 0.0f, f10, this.LbE, Path.Direction.CW);
                    this.jOT.op(this.BOt, Path.Op.DIFFERENCE);
                    this.AC.addRect(0.0f, 0.0f, this.zJ / 2.0f, this.LbE, Path.Direction.CW);
                    this.AC.op(this.BOt, Path.Op.DIFFERENCE);
                    canvas.drawPath(this.jOT, this.QlQ);
                    canvas.drawPath(this.AC, this.QlQ);
                    return;
                case 2:
                    canvas.drawRect(0.0f, 0.0f, this.zJ, this.LbE - Jl2, this.QlQ);
                    return;
                case 3:
                    canvas.drawRect(0.0f, 0.0f, this.zJ - Jl, this.LbE, this.QlQ);
                    return;
                case 4:
                    canvas.drawRect(Jl, 0.0f, this.zJ, this.LbE, this.QlQ);
                    return;
                default:
                    return;
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.Ry.Ry
    public void tU() {
        this.KN = (float) this.Ry.optDouble("start", 0.0d);
        this.ISU = this.Ry.optString(BoxOrder.FIELD_DIRECTION, "center");
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.Ry.Ry
    public List<PropertyValuesHolder> zJ() {
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat(LbE(), this.KN, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(ofFloat);
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.Ry.Ry
    public void Ry(int i10, int i11) {
        if (i10 > 0 && this.jC) {
            this.zJ = i10;
            this.jC = false;
        }
        if (i11 <= 0 || !this.QM) {
            return;
        }
        this.LbE = i11;
        this.QM = false;
    }
}
