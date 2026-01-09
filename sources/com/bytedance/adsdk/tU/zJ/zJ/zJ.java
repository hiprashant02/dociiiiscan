package com.bytedance.adsdk.tU.zJ.zJ;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.adsdk.tU.BOt;
import com.bytedance.adsdk.tU.ri;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class zJ extends LbE {
    private String AC;
    private final List<String> BOt;
    private final LinearLayout.LayoutParams QM;
    private LinearLayout jC;
    private final List<TextView> jOT;

    public zJ(com.bytedance.adsdk.tU.QM qm2, QlQ qlQ, Context context) {
        super(qm2, qlQ);
        List<BOt.Ry> zJ;
        String str;
        this.QM = new LinearLayout.LayoutParams(-2, -2);
        this.BOt = new ArrayList();
        this.jOT = new ArrayList();
        com.bytedance.adsdk.tU.BOt bOt = ((LbE) this).ISU;
        if (bOt != null && (zJ = bOt.zJ()) != null && zJ.size() > 0) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.jC = linearLayout;
            linearLayout.setOrientation(0);
            tU(zJ.get(0).ISU);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(80);
            this.jC.addView(linearLayout2);
            List<String> AC = AC();
            for (int i10 = 0; i10 < zJ.size(); i10++) {
                BOt.Ry ry = zJ.get(i10);
                TextView textView = new TextView(context);
                if (AC != null && i10 < AC.size()) {
                    str = AC.get(i10);
                } else {
                    str = "";
                }
                Ry(textView, ry, str);
                int i11 = ry.KN;
                if (i11 != 0) {
                    this.QM.bottomMargin = (int) (i11 * com.bytedance.adsdk.tU.KN.KN.Ry());
                    linearLayout2.addView(textView, this.QM);
                } else {
                    linearLayout2.addView(textView);
                }
            }
            float Ry = com.bytedance.adsdk.tU.KN.KN.Ry();
            Ry(this.jC, (int) (((LbE) this).ISU.Ry() * Ry), (int) (((LbE) this).ISU.tU() * Ry));
        }
    }

    private List<String> AC() {
        com.bytedance.adsdk.tU.QM qm2;
        ri qv;
        List<BOt.Ry> zJ;
        if (((LbE) this).ISU == null || (qm2 = this.tU) == null || (qv = qm2.qv()) == null) {
            return null;
        }
        String LbE = ((LbE) this).ISU.LbE();
        if ((!TextUtils.isEmpty(LbE) || !TextUtils.isEmpty(this.AC)) && (zJ = ((LbE) this).ISU.zJ()) != null) {
            String str = this.AC;
            if (TextUtils.isEmpty(str)) {
                str = qv.Ry(LbE);
            }
            if (!TextUtils.isEmpty(str)) {
                int length = str.length();
                this.BOt.clear();
                for (int i10 = 0; i10 < zJ.size(); i10++) {
                    BOt.Ry ry = zJ.get(i10);
                    int i11 = ry.Ry;
                    int i12 = ry.tU;
                    if (i11 < 0) {
                        i11 = Math.max(i11 + length, 0);
                    }
                    if (i12 < 0) {
                        i12 = Math.max(i12 + length, 0);
                    }
                    if (i11 + i12 > length) {
                        this.BOt.add("");
                    } else {
                        if (zJ.size() == 1 && i11 == 0 && i12 == 0) {
                            i12 = length;
                        }
                        this.BOt.add(str.substring(i11, i12 + i11));
                    }
                }
                return this.BOt;
            }
        }
        return null;
    }

    private void Ry(TextView textView, BOt.Ry ry, String str) {
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
        } else {
            textView.setText("");
        }
        if (!TextUtils.isEmpty(ry.zJ)) {
            textView.setTextColor(Color.parseColor(ry.zJ));
        }
        if (!TextUtils.isEmpty(ry.LbE)) {
            textView.setBackgroundColor(Color.parseColor(ry.LbE));
        }
        textView.setGravity(17);
        textView.setTextSize(ry.QlQ);
    }

    private void tU(String str) {
        if (TextUtils.isEmpty(str)) {
            this.jC.setGravity(17);
            return;
        }
        str.hashCode();
        if (str.equals("left")) {
            this.jC.setGravity(3);
        } else if (!str.equals("right")) {
            this.jC.setGravity(17);
        } else {
            this.jC.setGravity(5);
        }
    }

    private void zJ(float f10) {
        List<BOt.Ry> zJ;
        String str;
        com.bytedance.adsdk.tU.BOt bOt = ((LbE) this).ISU;
        if (bOt != null && (zJ = bOt.zJ()) != null && zJ.size() > 0) {
            this.jC.setOrientation(0);
            this.jC.setGravity(17);
            if (this.jC.getChildCount() <= 0) {
                return;
            }
            LinearLayout linearLayout = (LinearLayout) this.jC.getChildAt(0);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(80);
            this.jC.removeAllViews();
            if (linearLayout.getChildCount() != zJ.size()) {
                return;
            }
            List<String> AC = AC();
            this.jOT.clear();
            for (int i10 = 0; i10 < zJ.size(); i10++) {
                BOt.Ry ry = zJ.get(i10);
                TextView textView = (TextView) linearLayout.getChildAt(i10);
                this.jOT.add(textView);
                if (AC != null && i10 < AC.size()) {
                    str = AC.get(i10);
                } else {
                    str = "";
                }
                Ry(textView, ry, str);
            }
            linearLayout.removeAllViews();
            for (int i11 = 0; i11 < zJ.size(); i11++) {
                TextView textView2 = this.jOT.get(i11);
                textView2.setAlpha(f10);
                linearLayout.setAlpha(f10);
                int i12 = zJ.get(i11).KN;
                if (i12 != 0) {
                    this.QM.bottomMargin = (int) (i12 * com.bytedance.adsdk.tU.KN.KN.Ry());
                    linearLayout.addView(textView2, this.QM);
                } else {
                    linearLayout.addView(textView2);
                }
            }
            this.jC.setAlpha(f10);
            this.jC.addView(linearLayout);
            float Ry = com.bytedance.adsdk.tU.KN.KN.Ry();
            Ry(this.jC, (int) (((LbE) this).ISU.Ry() * Ry), (int) (((LbE) this).ISU.tU() * Ry));
        }
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.LbE, com.bytedance.adsdk.tU.zJ.zJ.Ry
    public void tU(Canvas canvas, Matrix matrix, int i10) {
        if (this.jC != null) {
            canvas.save();
            canvas.concat(matrix);
            Ry(i10);
            zJ(KN());
            this.jC.draw(canvas);
            canvas.restore();
            return;
        }
        super.tU(canvas, matrix, i10);
    }

    private static void Ry(View view, int i10, int i11) {
        view.layout(0, 0, i10, i11);
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void Ry(String str) {
        this.AC = str;
    }
}
