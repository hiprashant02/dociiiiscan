package g5;

import android.view.MotionEvent;
import android.view.View;
import com.cv.docscanner.helper.FastScroller;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class l5 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FastScroller f43223a;

    public /* synthetic */ l5(FastScroller fastScroller) {
        this.f43223a = fastScroller;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean n10;
        n10 = this.f43223a.n(view, motionEvent);
        return n10;
    }
}
