package com.bytedance.sdk.openadsdk.pIU.tU;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.gM;
/* loaded from: classes.dex */
public class KN {
    public static boolean Ry(View view, int i10) {
        return Ry(view, false, i10);
    }

    public static boolean Ry(View view, boolean z10, int i10) {
        if (view == null) {
            return false;
        }
        return gM.Ry(view, z10 ? 30 : 50, i10);
    }
}
