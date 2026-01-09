package com.bytedance.sdk.openadsdk.core.tU;

import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import com.bytedance.sdk.openadsdk.utils.fzd;
/* loaded from: classes.dex */
public abstract class ISU extends zJ {
    private final String Ry;
    private final com.bytedance.sdk.openadsdk.core.AC.Ry tU;
    private zJ zJ;

    public ISU(String str, com.bytedance.sdk.openadsdk.core.AC.Ry ry) {
        this(str, ry, null);
    }

    public void Ry(zJ zJVar) {
        this.zJ = zJVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.tU.zJ, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return super.onTouch(view, motionEvent);
    }

    public ISU(String str, com.bytedance.sdk.openadsdk.core.AC.Ry ry, zJ zJVar) {
        this.Ry = str;
        this.tU = ry;
        this.zJ = zJVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.tU.zJ
    public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
        com.bytedance.sdk.openadsdk.core.AC.Ry ry = this.tU;
        if (ry != null) {
            ry.QlQ(this.Ry);
        }
        if (view != null) {
            if (view.getId() == fzd.zJ) {
                view.setTag(570425345, "VAST_TITLE");
            } else if (view.getId() == fzd.ISU) {
                view.setTag(570425345, "VAST_DESCRIPTION");
            } else {
                view.setTag(570425345, this.Ry);
            }
        }
        zJ zJVar = this.zJ;
        if (zJVar != null) {
            zJVar.Gn = this.Gn;
            zJVar.utO = this.utO;
            zJVar.VgX = this.VgX;
            int i10 = this.VgX;
            zJVar.f10926bi = i10;
            zJVar.iy = i10;
            zJVar.Ry(view, f10, f11, f12, f13, sparseArray, z10);
        }
    }
}
