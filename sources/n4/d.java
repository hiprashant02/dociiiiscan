package n4;

import android.view.View;
import com.cv.docscanner.SelectableOcrHelper.OCRTouchImageView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OCRTouchImageView f49059a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f49060b;

    public /* synthetic */ d(OCRTouchImageView oCRTouchImageView, String str) {
        this.f49059a = oCRTouchImageView;
        this.f49060b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f49059a.m0(this.f49060b, view);
    }
}
