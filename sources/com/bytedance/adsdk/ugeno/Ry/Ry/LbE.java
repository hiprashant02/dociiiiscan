package com.bytedance.adsdk.ugeno.Ry.Ry;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.ISU.Ry;
import com.bytedance.adsdk.ugeno.ISU.jC;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class LbE extends Ry {
    private static final float FtF;
    private static final float fzd;

    /* renamed from: kj  reason: collision with root package name */
    private static final float f10620kj;
    private static final float pjf;
    private boolean AC;
    private float ACI;
    private int BOt;
    private int ISU;
    private Ry.C0172Ry KN;
    private Paint LbE;
    private float QM;
    private Path QlQ;
    private int jC;
    private int jOT;
    private Path yN;
    private int zJ;

    static {
        float radians = (float) Math.toRadians(30.0d);
        fzd = radians;
        f10620kj = (float) Math.tan(radians);
        pjf = (float) Math.cos(radians);
        FtF = (float) Math.sin(radians);
    }

    public LbE(com.bytedance.adsdk.ugeno.tU.zJ zJVar, JSONObject jSONObject) {
        super(zJVar, jSONObject);
        this.AC = true;
        Paint paint = new Paint();
        this.LbE = paint;
        paint.setAntiAlias(true);
        this.QlQ = new Path();
        this.QM = this.tU.ri();
        this.yN = new Path();
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.Ry.Ry
    public void Ry(Canvas canvas) {
        LinearGradient linearGradient;
        try {
            if (this.tU.YrO() > 0.0f) {
                int i10 = this.BOt;
                float f10 = f10620kj;
                float YrO = (i10 + (i10 * f10)) * this.tU.YrO();
                this.yN.reset();
                this.yN.moveTo(YrO, 0.0f);
                int i11 = this.jOT;
                float f11 = YrO - (i11 * f10);
                this.yN.lineTo(f11, i11);
                this.yN.lineTo(f11 + this.zJ, this.jOT);
                this.yN.lineTo(this.zJ + YrO, 0.0f);
                this.yN.close();
                float f12 = this.ACI;
                float f13 = pjf * f12;
                float f14 = f12 * FtF;
                if (this.AC && this.KN != null) {
                    linearGradient = new LinearGradient(YrO, 0.0f, YrO + f13, f14, this.KN.tU, (float[]) null, Shader.TileMode.CLAMP);
                } else {
                    float f15 = YrO + f13;
                    int i12 = this.jC;
                    linearGradient = new LinearGradient(YrO, 0.0f, f15, f14, new int[]{i12, this.ISU, i12}, (float[]) null, Shader.TileMode.CLAMP);
                }
                this.LbE.setShader(linearGradient);
                Path path = this.QlQ;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                canvas.drawPath(this.yN, this.LbE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.Ry.Ry
    public void tU() {
        this.zJ = (int) jC.Ry(this.tU.QM().getContext(), this.Ry.optInt("shineWidth", 30));
        String str = "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))";
        String optString = this.Ry.optString("backgroundColor", "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))");
        if (!TextUtils.isEmpty(optString)) {
            str = optString;
        }
        if (str.startsWith("linear")) {
            this.KN = com.bytedance.adsdk.ugeno.ISU.Ry.tU(str);
        } else {
            int Ry = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(str);
            this.ISU = Ry;
            this.jC = com.bytedance.adsdk.ugeno.ISU.Ry.Ry(Ry, 32);
            this.AC = false;
        }
        this.ACI = pjf * this.zJ;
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
        this.BOt = i10;
        this.jOT = i11;
        try {
            RectF rectF = new RectF(0.0f, 0.0f, i10, i11);
            Path path = this.QlQ;
            float f10 = this.QM;
            path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
        } catch (Throwable unused) {
        }
    }
}
