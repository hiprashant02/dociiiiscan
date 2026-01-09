package com.bytedance.adsdk.tU.LbE;

import com.bytedance.component.sdk.annotation.RestrictTo;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public enum zJ {
    JSON(".json"),
    ZIP(".zip");
    
    public final String zJ;

    zJ(String str) {
        this.zJ = str;
    }

    public String Ry() {
        return ".temp" + this.zJ;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.zJ;
    }
}
