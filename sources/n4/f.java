package n4;

import android.webkit.ValueCallback;
import com.cv.docscanner.SelectableOcrHelper.OCRTouchImageView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements ValueCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OCRTouchImageView f49062a;

    public /* synthetic */ f(OCRTouchImageView oCRTouchImageView) {
        this.f49062a = oCRTouchImageView;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        this.f49062a.k0((String) obj);
    }
}
