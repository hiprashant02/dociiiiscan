package com.bytedance.sdk.openadsdk.fzd.Ry;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.tU.Ry.fzd;
/* loaded from: classes.dex */
public class KN {
    public static int Ry = -10;
    private int BOt;
    private int ISU;
    private int KN;
    private long LbE;
    private String QM;
    private long QlQ;
    private boolean jC;
    private final int tU;
    private String zJ;

    public KN(int i10) {
        this.tU = i10;
    }

    public static void zJ() {
    }

    public KN LbE(String str) {
        this.QM = str;
        return this;
    }

    public KN Ry(String str) {
        this.zJ = str;
        return this;
    }

    public KN tU(String str) {
        byte[] bytes;
        if (!TextUtils.isEmpty(str) && (bytes = str.getBytes()) != null) {
            this.KN = bytes.length;
        }
        return this;
    }

    public KN Ry(fzd fzdVar) {
        byte[] bArr;
        if (fzdVar != null) {
            if (fzdVar.KN == fzd.Ry.STRING_TYPE && !TextUtils.isEmpty(fzdVar.Ry())) {
                this.KN = fzdVar.Ry().getBytes().length;
            }
            if (fzdVar.KN == fzd.Ry.BYTE_ARRAY_TYPE && (bArr = fzdVar.QlQ) != null) {
                this.KN = bArr.length;
            }
        }
        return this;
    }

    public KN zJ(String str) {
        byte[] bytes;
        if (!TextUtils.isEmpty(str) && (bytes = str.getBytes()) != null) {
            this.ISU = bytes.length;
        }
        return this;
    }

    public void tU() {
        this.QlQ = SystemClock.elapsedRealtime() - this.LbE;
    }

    public void Ry() {
        this.LbE = SystemClock.elapsedRealtime();
    }

    public KN Ry(int i10) {
        this.BOt = i10;
        return this;
    }

    public KN Ry(boolean z10) {
        this.jC = z10;
        return this;
    }
}
