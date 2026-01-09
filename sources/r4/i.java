package r4;

import android.view.MotionEvent;
import android.view.View;
import com.cv.docscanner.activity.AppMainActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppMainActivity f51449a;

    public /* synthetic */ i(AppMainActivity appMainActivity) {
        this.f51449a = appMainActivity;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean g02;
        g02 = this.f51449a.g0(view, motionEvent);
        return g02;
    }
}
