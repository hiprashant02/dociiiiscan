package com.bytedance.sdk.component.QlQ.zJ.Ry.tU;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.QlQ.ACI;
/* loaded from: classes.dex */
public class LbE implements ACI {
    private final ACI Ry;
    private final com.bytedance.sdk.component.QlQ.zJ.Ry.tU tU;

    public LbE(ACI aci) {
        this(aci, null);
    }

    public LbE(ACI aci, com.bytedance.sdk.component.QlQ.zJ.Ry.tU tUVar) {
        this.Ry = aci;
        this.tU = tUVar;
    }

    @Override // com.bytedance.sdk.component.QlQ.Ry
    public boolean tU(String str) {
        return this.Ry.tU(str);
    }

    @Override // com.bytedance.sdk.component.QlQ.Ry
    public boolean Ry(String str, Bitmap bitmap) {
        return this.Ry.Ry(str, bitmap);
    }

    @Override // com.bytedance.sdk.component.QlQ.Ry
    public Bitmap Ry(String str) {
        return this.Ry.Ry(str);
    }
}
