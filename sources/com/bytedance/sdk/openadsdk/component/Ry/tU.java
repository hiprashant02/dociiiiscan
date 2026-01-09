package com.bytedance.sdk.openadsdk.component.Ry;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.ACI.Ry.Ry.ISU;
import com.bytedance.sdk.openadsdk.core.jC.QM;
import com.bytedance.sdk.openadsdk.core.jC.jC;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
/* loaded from: classes.dex */
public class tU {
    public static Ry Ry(vv vvVar, Activity activity, com.bytedance.sdk.openadsdk.component.jC.Ry ry) {
        Ry ry2 = new Ry(activity.getApplicationContext(), vvVar, "open_ad", 4, ry);
        ry2.Ry(activity.findViewById(16908290));
        ry2.tU(activity.findViewById(520093713));
        Ry(activity.getApplicationContext(), vvVar, ry2);
        Ry(ry2, vvVar);
        return ry2;
    }

    public static jC tU(vv vvVar, Activity activity, final com.bytedance.sdk.openadsdk.component.jC.Ry ry, com.bytedance.sdk.openadsdk.component.QM.tU tUVar) {
        jC jCVar = new jC(activity.getApplicationContext(), vvVar, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.Ry.tU.2
            @Override // com.bytedance.sdk.openadsdk.core.tU.Ry, com.bytedance.sdk.openadsdk.core.tU.tU, com.bytedance.sdk.openadsdk.core.tU.zJ
            public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
                HashMap hashMap = new HashMap();
                hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(ry.tU()));
                Ry(hashMap);
                super.Ry(view, f10, f11, f12, f13, sparseArray, z10);
            }
        };
        jCVar.Ry((View) tUVar);
        Ry(activity.getApplicationContext(), vvVar, jCVar);
        Ry(jCVar, vvVar);
        return jCVar;
    }

    public static QM Ry(vv vvVar, Activity activity, final com.bytedance.sdk.openadsdk.component.jC.Ry ry, com.bytedance.sdk.openadsdk.component.QM.tU tUVar) {
        QM qm2 = new QM(activity, vvVar, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.Ry.tU.1
            @Override // com.bytedance.sdk.openadsdk.core.tU.tU, com.bytedance.sdk.openadsdk.core.tU.zJ
            public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
                HashMap hashMap = new HashMap();
                hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(ry.tU()));
                Ry(hashMap);
                super.Ry(view, f10, f11, f12, f13, sparseArray, z10);
            }
        };
        qm2.Ry(tUVar);
        Ry(activity.getApplicationContext(), vvVar, qm2);
        Ry(qm2, vvVar);
        return qm2;
    }

    public static void Ry(com.bytedance.sdk.openadsdk.core.tU.tU tUVar, vv vvVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("click_area", Integer.valueOf(vvVar.fzd()));
        hashMap.put("openad_creative_type", vv.QlQ(vvVar) ? "video_normal_ad" : "image_normal_ad");
        hashMap.put("click_scence", Integer.valueOf(pIU.zJ(vvVar) ? 3 : 1));
        tUVar.Ry(hashMap);
    }

    private static void Ry(Context context, vv vvVar, com.bytedance.sdk.openadsdk.core.tU.tU tUVar) {
        if (vvVar == null || vvVar.HVo() != 4) {
            return;
        }
        tUVar.Ry(ISU.Ry(context, vvVar, "open_ad"));
    }
}
