package com.bytedance.adsdk.ugeno.Ry;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.bytedance.adsdk.ugeno.Ry.Ry.Ry;
import com.bytedance.adsdk.ugeno.Ry.tU;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    private com.bytedance.adsdk.ugeno.Ry.Ry.Ry KN;
    private Context LbE;
    private int QlQ;
    private com.bytedance.adsdk.ugeno.tU.zJ Ry;
    private tU tU;
    private ValueAnimator zJ;

    public Ry(Context context, com.bytedance.adsdk.ugeno.tU.zJ zJVar, tU tUVar) {
        this.Ry = zJVar;
        this.tU = tUVar;
        this.LbE = context;
    }

    public void Ry() {
        ValueAnimator valueAnimator = this.zJ;
        if (valueAnimator == null || this.QlQ == -2) {
            return;
        }
        valueAnimator.start();
    }

    public void tU() {
        ValueAnimator valueAnimator = this.zJ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public ValueAnimator zJ() {
        com.bytedance.adsdk.ugeno.Ry.tU.Ry zJVar;
        tU tUVar = this.tU;
        if (tUVar == null || this.Ry == null) {
            return null;
        }
        Map<String, TreeMap<Float, String>> tU = tUVar.tU();
        ArrayList arrayList = new ArrayList();
        if (tU != null && !tU.isEmpty()) {
            for (Map.Entry<String, TreeMap<Float, String>> entry : tU.entrySet()) {
                if (entry != null) {
                    String key = entry.getKey();
                    String zJ = LbE.Ry(key).zJ();
                    zJ.hashCode();
                    char c10 = 65535;
                    switch (zJ.hashCode()) {
                        case 104431:
                            if (zJ.equals("int")) {
                                c10 = 0;
                                break;
                            }
                            break;
                        case 97526364:
                            if (zJ.equals("float")) {
                                c10 = 1;
                                break;
                            }
                            break;
                        case 106845584:
                            if (zJ.equals("point")) {
                                c10 = 2;
                                break;
                            }
                            break;
                    }
                    switch (c10) {
                        case 0:
                            zJVar = new com.bytedance.adsdk.ugeno.Ry.tU.zJ(this.LbE, this.Ry, key, entry.getValue());
                            break;
                        case 1:
                            zJVar = new com.bytedance.adsdk.ugeno.Ry.tU.tU(this.LbE, this.Ry, key, entry.getValue());
                            break;
                        case 2:
                            zJVar = new com.bytedance.adsdk.ugeno.Ry.tU.LbE(this.LbE, this.Ry, key, entry.getValue());
                            break;
                        default:
                            zJVar = null;
                            break;
                    }
                    if (zJVar != null) {
                        arrayList.addAll(zJVar.QlQ());
                    }
                }
            }
        }
        JSONObject Ry = this.tU.Ry();
        if (Ry != null) {
            com.bytedance.adsdk.ugeno.Ry.Ry.Ry Ry2 = Ry.C0179Ry.Ry(this.Ry, Ry);
            this.KN = Ry2;
            if (Ry2 != null) {
                arrayList.addAll(Ry2.zJ());
            }
        }
        final View QM = this.Ry.QM();
        if (QM == null) {
            return null;
        }
        final tU.Ry ISU = this.tU.ISU();
        if (ISU != null) {
            QM.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.Ry.Ry.1
                @Override // java.lang.Runnable
                public void run() {
                    int width = QM.getWidth();
                    int height = QM.getHeight();
                    QM.setPivotX(zJ.Ry(ISU.Ry, width));
                    QM.setPivotY(zJ.Ry(ISU.tU, height));
                }
            });
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(QM, (PropertyValuesHolder[]) arrayList.toArray(new PropertyValuesHolder[0]));
        this.QlQ = zJ.Ry(this.tU.LbE());
        ofPropertyValuesHolder.setDuration(this.tU.zJ());
        int i10 = this.QlQ;
        if (i10 != -2) {
            ofPropertyValuesHolder.setRepeatCount(i10);
        }
        ofPropertyValuesHolder.setStartDelay(this.tU.KN());
        ofPropertyValuesHolder.setRepeatMode(zJ.Ry(this.tU.QlQ()));
        ofPropertyValuesHolder.setInterpolator(zJ.tU(this.tU.jC()));
        this.zJ = ofPropertyValuesHolder;
        return ofPropertyValuesHolder;
    }

    public void Ry(Canvas canvas) {
        com.bytedance.adsdk.ugeno.Ry.Ry.Ry ry = this.KN;
        if (ry != null) {
            ry.Ry(canvas);
        }
    }

    public void Ry(int i10, int i11) {
        com.bytedance.adsdk.ugeno.Ry.Ry.Ry ry = this.KN;
        if (ry != null) {
            ry.Ry(i10, i11);
        }
    }
}
