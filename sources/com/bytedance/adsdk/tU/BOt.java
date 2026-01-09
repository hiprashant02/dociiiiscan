package com.bytedance.adsdk.tU;

import android.graphics.Bitmap;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.List;
import org.json.JSONArray;
/* loaded from: classes.dex */
public class BOt {
    private final JSONArray BOt;
    private final List<Ry> ISU;
    private final String KN;
    private final String LbE;
    private final int[][] QM;
    private final String QlQ;
    private final int Ry;
    private final String jC;
    private Bitmap jOT;
    private final int tU;
    private final String zJ;

    /* loaded from: classes.dex */
    public static class Ry {
        public String ISU;
        public int KN;
        public String LbE;
        public int QlQ;
        public int Ry;
        public int tU;
        public String zJ;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public BOt(int i10, int i11, String str, String str2, String str3, String str4, List<Ry> list, String str5, int[][] iArr, JSONArray jSONArray) {
        this.Ry = i10;
        this.tU = i11;
        this.zJ = str;
        this.LbE = str2;
        this.QlQ = str3;
        this.KN = str4;
        this.ISU = list;
        this.jC = str5;
        this.QM = iArr;
        this.BOt = jSONArray;
    }

    public String BOt() {
        return this.QlQ;
    }

    public JSONArray ISU() {
        return this.BOt;
    }

    public int[][] KN() {
        return this.QM;
    }

    public String LbE() {
        return this.KN;
    }

    public String QM() {
        return this.LbE;
    }

    public String QlQ() {
        return this.jC;
    }

    public int Ry() {
        return this.Ry;
    }

    public String jC() {
        return this.zJ;
    }

    public Bitmap jOT() {
        return this.jOT;
    }

    public int tU() {
        return this.tU;
    }

    public List<Ry> zJ() {
        return this.ISU;
    }

    public void Ry(Bitmap bitmap) {
        this.jOT = bitmap;
    }
}
