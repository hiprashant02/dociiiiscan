package r4;

import android.graphics.Bitmap;
import com.cv.docscanner.activity.SignaturePreviewActivity;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d7 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SignaturePreviewActivity f51396a;

    public /* synthetic */ d7(SignaturePreviewActivity signaturePreviewActivity) {
        this.f51396a = signaturePreviewActivity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bitmap s02;
        s02 = this.f51396a.s0();
        return s02;
    }
}
