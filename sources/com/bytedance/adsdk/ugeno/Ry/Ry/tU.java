package com.bytedance.adsdk.ugeno.Ry.Ry;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU extends Ry {
    private static final int ISU = Color.parseColor("#7ed321");
    private Paint KN;
    private int LbE;
    private int QlQ;
    private int zJ;

    public tU(com.bytedance.adsdk.ugeno.tU.zJ zJVar, JSONObject jSONObject) {
        super(zJVar, jSONObject);
        Paint paint = new Paint();
        this.KN = paint;
        paint.setAntiAlias(true);
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.Ry.Ry
    public void Ry(Canvas canvas) {
        try {
            if (this.tU.cD() > 0.0f) {
                this.KN.setColor(this.zJ);
                this.KN.setAlpha((int) ((1.0f - this.tU.cD()) * 255.0f));
                ((ViewGroup) this.tU.QM().getParent()).setClipChildren(true);
                int i10 = this.LbE;
                int i11 = this.QlQ;
                canvas.drawCircle(i10, i11, Math.min(i10, i11) * 2 * this.tU.cD(), this.KN);
            }
        } catch (Throwable th2) {
            Log.d("BaseEffectWrapper", "ripple animation error " + th2.getMessage());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.Ry.Ry
    public void tU() {
        this.zJ = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(this.Ry.optString("backgroundColor"), ISU);
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.Ry.Ry
    public List<PropertyValuesHolder> zJ() {
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat(LbE(), 0.0f, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(ofFloat);
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.Ry.Ry
    public void Ry(int i10, int i11) {
        this.LbE = i10 / 2;
        this.QlQ = i11 / 2;
    }
}
