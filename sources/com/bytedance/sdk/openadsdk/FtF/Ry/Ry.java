package com.bytedance.sdk.openadsdk.FtF.Ry;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.QlQ.jC;
import com.bytedance.sdk.component.QlQ.jOT;
import com.bytedance.sdk.component.QlQ.pjf;
import com.bytedance.sdk.openadsdk.QM.LbE;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.uV;
import java.util.Map;
/* loaded from: classes.dex */
public class Ry {

    /* renamed from: com.bytedance.sdk.openadsdk.FtF.Ry.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0215Ry {
        void Ry(int i10, String str, Throwable th2);

        void Ry(String str, tU tUVar);
    }

    public void Ry(com.bytedance.sdk.openadsdk.FtF.Ry ry, final InterfaceC0215Ry interfaceC0215Ry, int i10, int i11, ImageView.ScaleType scaleType, String str, final int i12, vv vvVar) {
        LbE.Ry(ry.Ry).Ry(ry.tU).Ry(i10).tU(i11).QlQ(uV.LbE(FtF.Ry())).LbE(uV.zJ(FtF.Ry())).tU(str).Ry(Bitmap.Config.RGB_565).Ry(scaleType).Ry(!TextUtils.isEmpty(str)).Ry(new jC() { // from class: com.bytedance.sdk.openadsdk.FtF.Ry.Ry.2
            @Override // com.bytedance.sdk.component.QlQ.jC
            public Bitmap Ry(Bitmap bitmap) {
                if (i12 <= 0) {
                    return bitmap;
                }
                return com.bytedance.sdk.component.adexpress.LbE.Ry.Ry(FtF.Ry(), bitmap, i12);
            }
        }).Ry(new com.bytedance.sdk.openadsdk.QM.tU(vvVar, ry.Ry, new pjf() { // from class: com.bytedance.sdk.openadsdk.FtF.Ry.Ry.1
            @Override // com.bytedance.sdk.component.QlQ.pjf
            public void Ry(jOT jot) {
                Ry.this.Ry(jot, interfaceC0215Ry);
            }

            @Override // com.bytedance.sdk.component.QlQ.pjf
            public void Ry(int i13, String str2, Throwable th2) {
                Ry.this.Ry(i13, str2, th2, interfaceC0215Ry);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Ry(jOT jot, InterfaceC0215Ry interfaceC0215Ry) {
        if (interfaceC0215Ry != null) {
            Object tU = jot.tU();
            int Ry = Ry(jot);
            if (tU instanceof byte[]) {
                interfaceC0215Ry.Ry(jot.Ry(), new tU((byte[]) tU, Ry));
                return;
            }
            if (tU instanceof Bitmap) {
                interfaceC0215Ry.Ry(jot.Ry(), new tU((Bitmap) tU, jot.zJ() instanceof Bitmap ? (Bitmap) jot.zJ() : null, Ry));
            } else {
                interfaceC0215Ry.Ry(0, "not bitmap or gif result!", null);
            }
        }
    }

    private int Ry(jOT jot) {
        String str;
        Map<String, String> LbE = jot.LbE();
        if (LbE == null || (str = LbE.get("image_size")) == null || !(str instanceof Integer)) {
            return 0;
        }
        return ((Integer) str).intValue();
    }

    protected void Ry(int i10, String str, Throwable th2, InterfaceC0215Ry interfaceC0215Ry) {
        if (interfaceC0215Ry != null) {
            interfaceC0215Ry.Ry(i10, str, th2);
        }
    }
}
