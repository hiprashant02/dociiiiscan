package r4;

import android.view.MotionEvent;
import android.view.View;
import com.cv.docscanner.activity.NewBatchEditorActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class o2 implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NewBatchEditorActivity f51535a;

    public /* synthetic */ o2(NewBatchEditorActivity newBatchEditorActivity) {
        this.f51535a = newBatchEditorActivity;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return NewBatchEditorActivity.M(this.f51535a, view, motionEvent);
    }
}
