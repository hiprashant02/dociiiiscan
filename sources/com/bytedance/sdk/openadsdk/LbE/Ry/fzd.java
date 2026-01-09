package com.bytedance.sdk.openadsdk.LbE.Ry;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class fzd {
    public static fzd Ry = new fzd();
    private volatile boolean LbE;
    private Ry tU;
    private final Map<String, Ry> zJ = new HashMap();

    /* loaded from: classes.dex */
    public static class Ry {
        private final int Ry;
        private final int tU;

        public Ry(int i10, int i11) {
            this.Ry = (i10 < 0 || i10 > 5) ? 3 : 3;
            this.tU = i11 < 10 ? 30 : i11;
        }

        public int Ry() {
            return this.Ry;
        }

        public int tU() {
            return this.tU;
        }
    }

    private int tU() {
        Ry ry = this.tU;
        if (ry != null) {
            return ry.Ry();
        }
        return 3;
    }

    private int zJ() {
        Ry ry = this.tU;
        if (ry != null) {
            return ry.tU();
        }
        return 30;
    }

    public void Ry(Ry ry) {
        this.tU = ry;
    }

    public void Ry(String str, Ry ry) {
        if (TextUtils.isEmpty(str) || ry == null) {
            return;
        }
        this.zJ.put(str, ry);
    }

    public int tU(String str) {
        Ry ry = this.zJ.get(str);
        if (ry == null) {
            return zJ();
        }
        return ry.tU();
    }

    public int Ry(String str) {
        if (Ry()) {
            Ry ry = this.zJ.get(str);
            if (ry == null) {
                return tU();
            }
            return ry.Ry();
        }
        return 4;
    }

    public boolean Ry() {
        return this.LbE;
    }

    public void Ry(boolean z10) {
        this.LbE = z10;
    }
}
