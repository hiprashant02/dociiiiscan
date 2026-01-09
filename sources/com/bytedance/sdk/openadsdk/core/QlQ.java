package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.KN;
/* loaded from: classes.dex */
public class QlQ extends KN {
    private static volatile QlQ Ry;

    private QlQ(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.core.KN
    public /* bridge */ /* synthetic */ KN.zJ Ry() {
        return super.Ry();
    }

    public static QlQ Ry(Context context) {
        if (Ry == null) {
            synchronized (QlQ.class) {
                if (Ry == null) {
                    Ry = new QlQ(context);
                }
            }
        }
        return Ry;
    }
}
