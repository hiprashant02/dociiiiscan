package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.d;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k;
import java.util.Iterator;
import n7.a;
import org.greenrobot.eventbus.ThreadMode;
import to.l;
import u6.y;
/* loaded from: classes2.dex */
public class EditorMainToolbarLayout extends d {
    public EditorMainToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public void d(k kVar) {
        Iterator<a> it2 = kVar.g().iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!next.D()) {
                next.m(this, getStateHandler());
            }
        }
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onToolStackChanged(y yVar) {
        d(yVar.f53439a);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View childAt = getChildAt(getChildCount() - 1);
        if (childAt != null && childAt.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public EditorMainToolbarLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
