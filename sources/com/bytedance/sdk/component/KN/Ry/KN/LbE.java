package com.bytedance.sdk.component.KN.Ry.KN;

import android.text.TextUtils;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.Map;
/* loaded from: classes.dex */
public class LbE {
    private String ISU;
    private final String KN;
    private final int QlQ;
    private final String Ry;
    private String jC;
    private boolean jOT;
    private final String tU;
    private final boolean zJ;
    private int LbE = -1;
    private int QM = 0;
    private String BOt = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LbE(String str, String str2, boolean z10, int i10, String str3) {
        this.Ry = str;
        this.tU = str2;
        this.zJ = z10;
        this.QlQ = i10;
        this.KN = str3;
    }

    public boolean BOt() {
        return this.jOT;
    }

    public String ISU() {
        return this.ISU;
    }

    public String KN() {
        return this.KN;
    }

    public int LbE() {
        return this.LbE;
    }

    public String QM() {
        return this.jC;
    }

    public int QlQ() {
        return this.QlQ;
    }

    public String Ry() {
        return this.Ry;
    }

    public int jC() {
        return this.QM;
    }

    public boolean jOT() {
        if (this.LbE == -1) {
            return true;
        }
        return false;
    }

    public String tU() {
        return this.tU;
    }

    public boolean zJ() {
        return this.zJ;
    }

    public void Ry(int i10) {
        this.LbE = i10;
    }

    public void tU(int i10) {
        this.QM = i10;
        if (i10 == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.ISU)) {
            this.ISU = String.valueOf(this.QM);
            return;
        }
        this.ISU += SchemaConstants.SEPARATOR_COMMA + this.QM;
    }

    public void zJ(String str) {
        this.BOt = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(this.jC)) {
            this.jC = String.valueOf(this.BOt);
            return;
        }
        this.jC += SchemaConstants.SEPARATOR_COMMA + this.BOt;
    }

    public void Ry(String str) {
        this.ISU = str;
    }

    public void Ry(boolean z10) {
        this.jOT = z10;
    }

    public Runnable Ry(String str, Map<String, String> map) {
        return Ry.Ry().Ry(this, str, map);
    }

    public void tU(String str) {
        this.jC = str;
    }
}
