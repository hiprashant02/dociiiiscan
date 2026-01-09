package com.bytedance.adsdk.tU;

import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.Map;
/* loaded from: classes.dex */
public class ri {
    private final Map<String, String> Ry;
    private boolean tU;

    public String Ry(String str) {
        return str;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final String tU(String str, String str2) {
        if (this.tU && this.Ry.containsKey(str2)) {
            return this.Ry.get(str2);
        }
        String Ry = Ry(str, str2);
        if (this.tU) {
            this.Ry.put(str2, Ry);
        }
        return Ry;
    }

    public String Ry(String str, String str2) {
        return Ry(str2);
    }
}
