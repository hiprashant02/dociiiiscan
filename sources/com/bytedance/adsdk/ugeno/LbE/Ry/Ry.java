package com.bytedance.adsdk.ugeno.LbE.Ry;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class Ry {
    private volatile Map<String, zJ> Ry = new HashMap();

    public zJ Ry(String str) {
        if (this.Ry.containsKey(str) && this.Ry.get(str) != null) {
            return this.Ry.get(str);
        }
        tU tUVar = new tU();
        this.Ry.put(str, tUVar);
        return tUVar;
    }

    public void Ry(String str, zJ zJVar) {
        if (!this.Ry.containsKey(str) || this.Ry.get(str) == null) {
            this.Ry.put(str, zJVar);
        }
    }
}
