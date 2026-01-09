package n4;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.cv.docscanner.SelectableOcrHelper.OCRTouchImageView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GestureDetector f49057a;

    public /* synthetic */ b(GestureDetector gestureDetector) {
        this.f49057a = gestureDetector;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean l02;
        l02 = OCRTouchImageView.l0(this.f49057a, view, motionEvent);
        return l02;
    }
}
