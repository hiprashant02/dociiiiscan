package com.bytedance.sdk.component.adexpress.dynamic.Ry;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.LbE;
import com.bytedance.sdk.component.adexpress.dynamic.LbE.jC;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AC;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ACI;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.BOt;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.FtF;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Gn;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ISU;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KN;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QM;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.VgX;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bi;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eJ;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.fzd;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.gM;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.iy;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jOT;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.kV;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.kj;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.kp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.pIU;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.pjf;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.qi;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.qv;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ri;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.utO;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.zJ;
import com.bytedance.sdk.component.adexpress.tU.yN;
/* loaded from: classes.dex */
public class tU {
    public static QlQ Ry(Context context, DynamicRootView dynamicRootView, jC jCVar) {
        yN renderRequest;
        if (context == null || dynamicRootView == null || jCVar == null || jCVar.BOt() == null) {
            return null;
        }
        switch (jCVar.BOt().Ry()) {
            case -1:
                return new gM(context, dynamicRootView, jCVar);
            case 0:
                return new Gn(context, dynamicRootView, jCVar);
            case 1:
                return new jOT(context, dynamicRootView, jCVar);
            case 2:
                return new ISU(context, dynamicRootView, jCVar);
            case 3:
                return new QM(context, dynamicRootView, jCVar);
            case 4:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.yN(context, dynamicRootView, jCVar);
            case 5:
                return new fzd(context, dynamicRootView, jCVar);
            case 6:
            case 9:
            case 17:
                return new KN(context, dynamicRootView, jCVar);
            case 7:
                return new qi(context, dynamicRootView, jCVar);
            case 8:
                return new ACI(context, dynamicRootView, jCVar);
            case 10:
                return new pjf(context, dynamicRootView, jCVar);
            case 11:
                return new qv(context, dynamicRootView, jCVar);
            case 12:
                return new BOt(context, dynamicRootView, jCVar);
            case 13:
                return new utO(context, dynamicRootView, jCVar);
            case 14:
                return new VgX(context, dynamicRootView, jCVar);
            case 15:
                if (LbE.tU()) {
                    return new bi(context, dynamicRootView, jCVar);
                }
                return new iy(context, dynamicRootView, jCVar);
            case 16:
                return new jOT(context, dynamicRootView, jCVar);
            case 18:
                return new pIU(context, dynamicRootView, jCVar);
            case 19:
                return new kp(context, dynamicRootView, jCVar);
            case 20:
                return new ri(context, dynamicRootView, jCVar);
            case 21:
                return new eJ(context, dynamicRootView, jCVar);
            case 22:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jC(context, dynamicRootView, jCVar);
            case 23:
                return new FtF(context, dynamicRootView, jCVar);
            case 24:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.LbE(context, dynamicRootView, jCVar);
            case 25:
                return new AC(context, dynamicRootView, jCVar);
            case 26:
                if ("vertical".equals(jCVar.BOt().QlQ().Cps())) {
                    return new kV(context, dynamicRootView, jCVar);
                }
                return new zJ(context, dynamicRootView, jCVar);
            case 27:
                return new iy(context, dynamicRootView, jCVar);
            case 28:
                if (!LbE.tU() || (renderRequest = dynamicRootView.getRenderRequest()) == null) {
                    return null;
                }
                return new kj(context, dynamicRootView, jCVar, renderRequest.qv());
            default:
                return null;
        }
    }
}
