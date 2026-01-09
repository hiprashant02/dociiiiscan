package com.inmobi.media;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.TextView;
/* loaded from: classes4.dex */
public final class P8 extends TextView {
    public P8(Context context) {
        super(context);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        int i14;
        super.onSizeChanged(i10, i11, i12, i13);
        if (getLineHeight() > 0) {
            i14 = i11 / getLineHeight();
        } else {
            i14 = 0;
        }
        if (i14 > 0) {
            setSingleLine(false);
            setLines(i14);
        }
        if (i14 == 1) {
            setSingleLine();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
