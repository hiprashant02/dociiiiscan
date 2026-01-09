package com.bytedance.sdk.openadsdk.FtF.Ry;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.LbE;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class tU {
    private Map<String, String> KN;
    private Bitmap LbE;
    private List<Object> QlQ;
    int Ry;
    private byte[] tU;
    private Bitmap zJ;

    public tU(byte[] bArr, int i10) {
        this.zJ = null;
        this.LbE = null;
        this.QlQ = null;
        this.KN = null;
        this.tU = bArr;
        this.Ry = i10;
    }

    public boolean LbE() {
        if (this.zJ != null) {
            return true;
        }
        byte[] bArr = this.tU;
        if (bArr != null && bArr.length > 0) {
            return true;
        }
        return false;
    }

    public Bitmap Ry() {
        return this.zJ;
    }

    public Bitmap tU() {
        return this.LbE;
    }

    public byte[] zJ() {
        try {
            if (this.tU == null) {
                this.tU = LbE.Ry(this.zJ);
            }
        } catch (OutOfMemoryError e10) {
            AC.Ry("GifRequestResult", e10.getMessage());
        }
        return this.tU;
    }

    public tU(Bitmap bitmap, Bitmap bitmap2, int i10) {
        this.tU = null;
        this.QlQ = null;
        this.KN = null;
        this.LbE = bitmap2;
        this.zJ = bitmap;
        this.Ry = i10;
    }
}
