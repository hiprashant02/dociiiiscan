package com.bytedance.sdk.openadsdk.core.tU;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
/* loaded from: classes.dex */
public abstract class QlQ extends Ry {
    public QlQ(Context context, vv vvVar, String str, int i10) {
        super(context, vvVar, str, i10);
    }

    protected abstract void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, int i10, int i11, int i12, boolean z10);

    @Override // com.bytedance.sdk.openadsdk.core.tU.Ry, com.bytedance.sdk.openadsdk.core.tU.tU, com.bytedance.sdk.openadsdk.core.tU.zJ
    public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
        if (Ry(view, z10)) {
            Ry(view, f10, f11, f12, f13, sparseArray, this.iy, this.VgX, this.f10926bi, z10);
        }
        super.Ry(view, f10, f11, f12, f13, sparseArray, z10);
    }
}
