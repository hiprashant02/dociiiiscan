package com.bytedance.sdk.openadsdk.jOT.Ry;

import com.bytedance.sdk.component.Ry.FtF;
import com.bytedance.sdk.component.Ry.LbE;
import com.bytedance.sdk.openadsdk.core.iy;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ extends com.bytedance.sdk.component.Ry.LbE<JSONObject, JSONObject> {
    private final WeakReference<iy> Ry;

    public zJ(iy iyVar) {
        this.Ry = new WeakReference<>(iyVar);
    }

    public static void Ry(FtF ftF, final iy iyVar) {
        ftF.Ry("newClickEvent", new LbE.tU() { // from class: com.bytedance.sdk.openadsdk.jOT.Ry.zJ.1
            @Override // com.bytedance.sdk.component.Ry.LbE.tU
            public com.bytedance.sdk.component.Ry.LbE Ry() {
                return new zJ(iy.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.Ry.LbE
    public void Ry(JSONObject jSONObject, com.bytedance.sdk.component.Ry.KN kn2) {
        iy iyVar = this.Ry.get();
        if (iyVar == null) {
            zJ();
        } else {
            iyVar.QlQ(jSONObject);
        }
    }
}
