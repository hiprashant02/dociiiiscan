package com.bytedance.sdk.openadsdk.core.KN.Ry;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.adexpress.tU.jOT;
import com.bytedance.sdk.openadsdk.core.model.fzd;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import com.bytedance.sdk.openadsdk.utils.uV;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class Ry extends zJ implements com.bytedance.sdk.component.adexpress.dynamic.KN.Ry {
    protected WeakReference<View> Ry;
    protected WeakReference<View> tU;
    private jOT zJ;

    @Override // com.bytedance.sdk.component.adexpress.dynamic.KN.Ry
    public void Ry(jOT jot) {
        this.zJ = jot;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.KN.Ry
    public void tU(View view) {
        this.tU = new WeakReference<>(view);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.KN.Ry
    public void Ry(View view) {
        this.Ry = new WeakReference<>(view);
    }

    @Override // com.bytedance.sdk.openadsdk.core.tU.zJ
    public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
        Ry(view, ((Integer) view.getTag()).intValue(), f10, f11, f12, f13, sparseArray);
    }

    private void Ry(View view, int i10, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray) {
        if (this.zJ != null) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            WeakReference<View> weakReference = this.tU;
            if (weakReference != null) {
                int[] Ry = uV.Ry(weakReference.get());
                if (Ry != null) {
                    iArr = Ry;
                }
                int[] zJ = uV.zJ(this.tU.get());
                if (zJ != null) {
                    iArr2 = zJ;
                }
            }
            String str = "";
            try {
                int i11 = com.bytedance.sdk.component.adexpress.dynamic.Ry.eJ;
                if (view.getTag(i11) != null) {
                    str = String.valueOf(view.getTag(i11));
                }
            } catch (Exception unused) {
            }
            this.zJ.Ry(view, i10, new fzd.Ry().LbE(f10).zJ(f11).tU(f12).Ry(f13).tU(this.Gn).Ry(this.utO).zJ(iArr[0]).LbE(iArr[1]).QlQ(iArr2[0]).KN(iArr2[1]).Ry(sparseArray).Ry(this.kV).Ry(str).Ry());
        }
    }
}
