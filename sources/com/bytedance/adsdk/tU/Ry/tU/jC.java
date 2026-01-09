package com.bytedance.adsdk.tU.Ry.tU;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class jC {
    private final List<Ry<com.bytedance.adsdk.tU.zJ.tU.fzd, Path>> Ry;
    private final List<Ry<Integer, Integer>> tU;
    private final List<com.bytedance.adsdk.tU.zJ.tU.jC> zJ;

    public jC(List<com.bytedance.adsdk.tU.zJ.tU.jC> list) {
        this.zJ = list;
        this.Ry = new ArrayList(list.size());
        this.tU = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.Ry.add(list.get(i10).tU().Ry());
            this.tU.add(list.get(i10).zJ().Ry());
        }
    }

    public List<com.bytedance.adsdk.tU.zJ.tU.jC> Ry() {
        return this.zJ;
    }

    public List<Ry<com.bytedance.adsdk.tU.zJ.tU.fzd, Path>> tU() {
        return this.Ry;
    }

    public List<Ry<Integer, Integer>> zJ() {
        return this.tU;
    }
}
