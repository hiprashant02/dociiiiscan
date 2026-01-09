package com.bytedance.sdk.component.QlQ.zJ.Ry.tU;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.QlQ.ACI;
/* loaded from: classes.dex */
public class tU implements ACI {
    private int Ry;
    private int tU;
    private com.bytedance.sdk.component.QlQ.zJ.Ry.zJ<String, Bitmap> zJ;

    public tU(int i10, int i11) {
        this.tU = i10;
        this.Ry = i11;
        this.zJ = new com.bytedance.sdk.component.QlQ.zJ.Ry.zJ<String, Bitmap>(i10) { // from class: com.bytedance.sdk.component.QlQ.zJ.Ry.tU.tU.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.bytedance.sdk.component.QlQ.zJ.Ry.zJ
            /* renamed from: Ry */
            public int tU(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return tU.Ry(bitmap);
            }
        };
    }

    @Override // com.bytedance.sdk.component.QlQ.Ry
    public boolean tU(String str) {
        return this.zJ.Ry((com.bytedance.sdk.component.QlQ.zJ.Ry.zJ<String, Bitmap>) str) != null;
    }

    @Override // com.bytedance.sdk.component.QlQ.Ry
    public boolean Ry(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return false;
        }
        this.zJ.Ry(str, bitmap);
        return true;
    }

    @Override // com.bytedance.sdk.component.QlQ.Ry
    public Bitmap Ry(String str) {
        return this.zJ.Ry((com.bytedance.sdk.component.QlQ.zJ.Ry.zJ<String, Bitmap>) str);
    }

    public static int Ry(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
