package n4;

import android.webkit.ValueCallback;
import com.cv.docscanner.SelectableOcrHelper.OCRTouchImageView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements ValueCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OCRTouchImageView f49061a;

    public /* synthetic */ e(OCRTouchImageView oCRTouchImageView) {
        this.f49061a = oCRTouchImageView;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        this.f49061a.n0((String) obj);
    }
}
