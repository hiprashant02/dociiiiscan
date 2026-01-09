package com.bytedance.adsdk.tU.zJ;

import android.graphics.Typeface;
import com.bytedance.component.sdk.annotation.RestrictTo;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class zJ {
    private final float LbE;
    private Typeface QlQ;
    private final String Ry;
    private final String tU;
    private final String zJ;

    public zJ(String str, String str2, String str3, float f10) {
        this.Ry = str;
        this.tU = str2;
        this.zJ = str3;
        this.LbE = f10;
    }

    public Typeface LbE() {
        return this.QlQ;
    }

    public String Ry() {
        return this.Ry;
    }

    public String tU() {
        return this.tU;
    }

    public String zJ() {
        return this.zJ;
    }

    public void Ry(Typeface typeface) {
        this.QlQ = typeface;
    }
}
