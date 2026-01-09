package com.bytedance.sdk.openadsdk.activity;
/* loaded from: classes.dex */
public class TTFullScreenExpressVideoActivity extends TTFullScreenVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean ACI() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    @Override // com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity, com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean Ry(long r10, boolean r12) {
        /*
            r9 = this;
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r9.tU
            com.bytedance.sdk.openadsdk.component.reward.view.jC r0 = r0.utO
            if (r0 == 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.view.tU r0 = r0.Ry()
            if (r0 == 0) goto L19
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r9.tU
            com.bytedance.sdk.openadsdk.component.reward.view.jC r0 = r0.utO
            com.bytedance.sdk.openadsdk.component.reward.view.tU r0 = r0.Ry()
            com.bytedance.sdk.openadsdk.LbE.ISU r0 = r0.getAdShowTime()
            goto L1e
        L19:
            com.bytedance.sdk.openadsdk.LbE.ISU r0 = new com.bytedance.sdk.openadsdk.LbE.ISU
            r0.<init>()
        L1e:
            com.bytedance.sdk.openadsdk.component.reward.tU.tU r1 = r9.zJ
            if (r1 == 0) goto L38
            boolean r2 = r1 instanceof com.bytedance.sdk.openadsdk.component.reward.tU.QM
            if (r2 == 0) goto L38
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r2 = r9.tU
            boolean r3 = r2.qH
            if (r3 != 0) goto L38
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r2 = r2.pIU
            com.bytedance.sdk.openadsdk.component.reward.tU.QM r1 = (com.bytedance.sdk.openadsdk.component.reward.tU.QM) r1
            android.widget.FrameLayout r1 = r1.iy()
            r2.Ry(r1, r0)
            goto L45
        L38:
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r1 = r9.tU
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r2 = r1.pIU
            com.bytedance.sdk.openadsdk.component.reward.view.jC r1 = r1.utO
            android.widget.FrameLayout r1 = r1.tU()
            r2.Ry(r1, r0)
        L45:
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r9.tU
            com.bytedance.sdk.openadsdk.component.reward.view.jC r0 = r0.utO
            if (r0 == 0) goto L80
            int r0 = r0.QM()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "dynamic_show_type"
            r7.put(r1, r0)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r9.tU
            com.bytedance.sdk.openadsdk.component.reward.view.jC r0 = r0.utO
            r1 = 0
            org.json.JSONObject r0 = r0.Ry(r1)
            if (r0 == 0) goto L80
            java.util.Iterator r1 = r0.keys()
        L6c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L80
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r0.get(r2)     // Catch: org.json.JSONException -> L6c
            r7.put(r2, r3)     // Catch: org.json.JSONException -> L6c
            goto L6c
        L80:
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r9.tU
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r0 = r0.pIU
            com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity$1 r1 = new com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity$1
            r1.<init>()
            r0.Ry(r1)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r9.tU
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF r3 = r0.pIU
            com.bytedance.sdk.openadsdk.component.reward.tU.tU r8 = r9.zJ
            r4 = r10
            r6 = r12
            boolean r10 = r3.Ry(r4, r6, r7, r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity.Ry(long, boolean):boolean");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void zJ() {
    }
}
