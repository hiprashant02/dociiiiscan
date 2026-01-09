package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
/* loaded from: classes.dex */
public class jC implements Comparable<jC> {
    private final int ISU;
    private final int KN;
    private final int LbE;
    private String QlQ;
    private final String Ry;
    private final String jC;
    private final String tU;
    private final int zJ;

    public jC(String str, String str2, int i10, int i11, String str3, int i12, int i13, String str4) {
        this.Ry = str;
        this.tU = str2;
        this.zJ = i10;
        this.LbE = i11;
        this.QlQ = str3;
        if (TextUtils.isEmpty(str3)) {
            this.QlQ = "0";
        }
        this.KN = i12;
        this.ISU = i13;
        this.jC = str4;
    }

    public int Ry() {
        return this.KN;
    }

    @Override // java.lang.Comparable
    /* renamed from: Ry */
    public int compareTo(jC jCVar) {
        if (this.KN < jCVar.Ry()) {
            return -1;
        }
        return this.KN == jCVar.Ry() ? 0 : 1;
    }
}
