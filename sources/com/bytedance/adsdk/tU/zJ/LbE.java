package com.bytedance.adsdk.tU.zJ;

import com.bytedance.adsdk.tU.zJ.tU.pjf;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.List;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class LbE {
    private final String KN;
    private final double LbE;
    private final String QlQ;
    private final List<pjf> Ry;
    private final char tU;
    private final double zJ;

    public LbE(List<pjf> list, char c10, double d10, double d11, String str, String str2) {
        this.Ry = list;
        this.tU = c10;
        this.zJ = d10;
        this.LbE = d11;
        this.QlQ = str;
        this.KN = str2;
    }

    public static int Ry(char c10, String str, String str2) {
        return (((c10 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public int hashCode() {
        return Ry(this.tU, this.KN, this.QlQ);
    }

    public double tU() {
        return this.LbE;
    }

    public List<pjf> Ry() {
        return this.Ry;
    }
}
