package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview;

import android.content.Context;
import android.util.AttributeSet;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.activity.PESEditActivity;
import q6.f;
/* loaded from: classes2.dex */
public class BaseSurfaceView extends a {
    public BaseSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m();
        l();
    }

    public boolean l() {
        PESEditActivity pESEditActivity = (PESEditActivity) getContext();
        if (!w4.s(f.c(), c.d().getPackageName())) {
            pESEditActivity.f14028c = null;
            pESEditActivity.f14029d = null;
            pESEditActivity.f14032g = null;
            pESEditActivity.f14034i = null;
            return false;
        }
        return true;
    }

    public void m() {
        this.f14164b.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.a, android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        this.f14164b.W(iArr[0], iArr[1], i10, i11);
        this.f14164b.callPreviewDirty();
    }
}
