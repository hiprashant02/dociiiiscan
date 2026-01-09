package com.bytedance.sdk.openadsdk.jOT.Ry;

import com.bytedance.sdk.component.Ry.FtF;
import com.bytedance.sdk.component.Ry.LbE;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.model.vv;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry extends com.bytedance.sdk.component.Ry.LbE<JSONObject, JSONObject> {
    private final WeakReference<iy> Ry;

    public Ry(iy iyVar) {
        this.Ry = new WeakReference<>(iyVar);
    }

    public static void Ry(FtF ftF, final iy iyVar) {
        ftF.Ry("getNetworkData", new LbE.tU() { // from class: com.bytedance.sdk.openadsdk.jOT.Ry.Ry.1
            @Override // com.bytedance.sdk.component.Ry.LbE.tU
            public com.bytedance.sdk.component.Ry.LbE Ry() {
                return new Ry(iy.this);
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
            iyVar.Ry(jSONObject, new com.bytedance.sdk.openadsdk.AC.zJ() { // from class: com.bytedance.sdk.openadsdk.jOT.Ry.Ry.2
                @Override // com.bytedance.sdk.openadsdk.AC.zJ
                public void Ry(boolean z10, List<vv> list) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        if (!z10) {
                            Ry.this.Ry((Ry) jSONObject2);
                            return;
                        }
                        jSONObject2.put("creatives", iy.tU(list));
                        Ry.this.Ry((Ry) jSONObject2);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}
