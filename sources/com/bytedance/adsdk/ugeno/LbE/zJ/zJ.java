package com.bytedance.adsdk.ugeno.LbE.zJ;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.box.androidsdk.content.models.BoxOrder;
import com.bytedance.adsdk.ugeno.ISU.jC;
import com.bytedance.adsdk.ugeno.LbE.ISU;
import java.util.Map;
/* loaded from: classes.dex */
public class zJ extends Ry {
    private String AC;
    private float BOt;
    private float QM;
    private int jOT;

    public zJ(Context context) {
        super(context);
        this.jOT = 0;
        this.AC = "up";
    }

    @Override // com.bytedance.adsdk.ugeno.LbE.zJ.Ry
    public boolean Ry(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        Map<String, String> map = this.QlQ;
        if (map != null) {
            this.AC = TextUtils.isEmpty(map.get(BoxOrder.FIELD_DIRECTION)) ? "all" : this.QlQ.get(BoxOrder.FIELD_DIRECTION);
            this.jOT = com.bytedance.adsdk.ugeno.ISU.zJ.Ry(this.QlQ.get("distance"), 0);
        }
        return Ry(this.tU, (MotionEvent) objArr[0]);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private boolean Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar, MotionEvent motionEvent) {
        char c10;
        ISU isu;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.QM = motionEvent.getX();
            this.BOt = motionEvent.getY();
        } else if (action == 1 || action == 3) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (this.jOT == 0 && (isu = this.Ry) != null) {
                isu.Ry(zJVar, this.KN, this.zJ.tU());
                return true;
            }
            int tU = jC.tU(this.jC, x10 - this.QM);
            int tU2 = jC.tU(this.jC, y10 - this.BOt);
            String str = this.AC;
            switch (str.hashCode()) {
                case 3739:
                    if (str.equals("up")) {
                        c10 = 0;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 96673:
                    if (str.equals("all")) {
                        c10 = 4;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3089570:
                    if (str.equals("down")) {
                        c10 = 1;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3317767:
                    if (str.equals("left")) {
                        c10 = 2;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        c10 = 3;
                        break;
                    }
                    c10 = 65535;
                    break;
                default:
                    c10 = 65535;
                    break;
            }
            if (c10 == 0) {
                tU = -tU2;
            } else if (c10 == 1) {
                tU = tU2;
            } else if (c10 == 2) {
                tU = -tU;
            } else if (c10 != 3) {
                tU = (int) Math.abs(Math.sqrt(Math.pow(tU, 2.0d) + Math.pow(tU2, 2.0d)));
            }
            if (tU < this.jOT) {
                return false;
            }
            ISU isu2 = this.Ry;
            if (isu2 != null) {
                this.QM = 0.0f;
                this.BOt = 0.0f;
                isu2.Ry(zJVar, this.KN, this.zJ.tU());
                return true;
            }
        }
        return true;
    }
}
