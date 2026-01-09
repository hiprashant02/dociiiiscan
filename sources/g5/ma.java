package g5;

import android.view.View;
import com.cv.lufick.common.ViewTypeModels.ViewLayout;
/* compiled from: ViewModeChangerWithAnimation.java */
/* loaded from: classes2.dex */
public class ma {

    /* renamed from: a */
    private final View f43250a;

    public ma(View view) {
        this.f43250a = view;
    }

    private void b(float f10, float f11, Runnable runnable) {
        this.f43250a.animate().alpha(f11).scaleX(f10).scaleY(f10).setDuration(250L).withEndAction(runnable).start();
    }

    public /* synthetic */ void d(ViewLayout viewLayout, float f10) {
        com.cv.lufick.common.helper.e0.b(viewLayout, "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        this.f43250a.setScaleX(f10);
        this.f43250a.setScaleY(f10);
        b(1.0f, 1.0f, null);
    }

    public void c(ViewLayout viewLayout, boolean z10) {
        float f10;
        float f11 = 0.2f;
        if (z10) {
            f10 = 1.4f;
        } else {
            f10 = 0.2f;
        }
        if (!z10) {
            f11 = 1.5f;
        }
        b(f10, 0.0f, new la(this, viewLayout, f11));
    }
}
