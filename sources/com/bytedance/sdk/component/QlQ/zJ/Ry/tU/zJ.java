package com.bytedance.sdk.component.QlQ.zJ.Ry.tU;

import com.bytedance.sdk.component.QlQ.vv;
/* loaded from: classes.dex */
public class zJ implements vv {
    private int Ry;
    private int tU;
    private com.bytedance.sdk.component.QlQ.zJ.Ry.zJ<String, byte[]> zJ;

    public zJ(int i10, int i11) {
        this.tU = i10;
        this.Ry = i11;
        this.zJ = new com.bytedance.sdk.component.QlQ.zJ.Ry.zJ<String, byte[]>(i10) { // from class: com.bytedance.sdk.component.QlQ.zJ.Ry.tU.zJ.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.bytedance.sdk.component.QlQ.zJ.Ry.zJ
            /* renamed from: Ry */
            public int tU(String str, byte[] bArr) {
                if (bArr == null) {
                    return 0;
                }
                return bArr.length;
            }
        };
    }

    @Override // com.bytedance.sdk.component.QlQ.Ry
    public boolean tU(String str) {
        return this.zJ.Ry((com.bytedance.sdk.component.QlQ.zJ.Ry.zJ<String, byte[]>) str) != null;
    }

    @Override // com.bytedance.sdk.component.QlQ.Ry
    public boolean Ry(String str, byte[] bArr) {
        if (str == null || bArr == null) {
            return false;
        }
        this.zJ.Ry(str, bArr);
        return true;
    }

    @Override // com.bytedance.sdk.component.QlQ.Ry
    public byte[] Ry(String str) {
        return this.zJ.Ry((com.bytedance.sdk.component.QlQ.zJ.Ry.zJ<String, byte[]>) str);
    }
}
