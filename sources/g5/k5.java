package g5;

import android.view.MotionEvent;
import android.view.View;
import com.cv.docscanner.helper.FastScroller;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class k5 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FastScroller f43199a;

    public /* synthetic */ k5(FastScroller fastScroller) {
        this.f43199a = fastScroller;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return FastScroller.b(this.f43199a, view, motionEvent);
    }
}
