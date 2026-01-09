package com.bytedance.sdk.component.KN.Ry.Ry.Ry;

import android.content.Context;
import com.bytedance.sdk.component.KN.Ry.Ry.Ry.tU;
/* loaded from: classes.dex */
public class Ry extends tU {
    private static volatile Ry Ry;

    private Ry(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.component.KN.Ry.Ry.Ry.tU
    public /* bridge */ /* synthetic */ tU.C0193tU Ry() {
        return super.Ry();
    }

    public static Ry Ry(Context context) {
        if (Ry == null) {
            synchronized (Ry.class) {
                if (Ry == null) {
                    Ry = new Ry(context);
                }
            }
        }
        return Ry;
    }
}
