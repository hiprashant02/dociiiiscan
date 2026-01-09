package com.bytedance.sdk.component.ISU;

import com.bytedance.sdk.component.tU.Ry.BOt;
import java.io.File;
import java.util.Map;
/* loaded from: classes.dex */
public class tU {
    BOt ISU;
    final long KN;
    final String LbE;
    private final boolean QM;
    final long QlQ;
    final int Ry;
    final String tU;
    final Map<String, String> zJ;
    private File jC = null;
    private byte[] BOt = null;

    public tU(boolean z10, int i10, String str, Map<String, String> map, String str2, long j10, long j11) {
        this.QM = z10;
        this.Ry = i10;
        this.tU = str;
        this.zJ = map;
        this.LbE = str2;
        this.QlQ = j10;
        this.KN = j11;
    }

    public BOt ISU() {
        return this.ISU;
    }

    public boolean KN() {
        return this.QM;
    }

    public String LbE() {
        return this.LbE;
    }

    public File QlQ() {
        return this.jC;
    }

    public int Ry() {
        return this.Ry;
    }

    public String tU() {
        return this.tU;
    }

    public Map<String, String> zJ() {
        return this.zJ;
    }

    public void Ry(File file) {
        this.jC = file;
    }

    public void Ry(byte[] bArr) {
        this.BOt = bArr;
    }

    public void Ry(BOt bOt) {
        this.ISU = bOt;
    }
}
