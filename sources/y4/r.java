package y4;

import android.net.Uri;
import com.cv.docscanner.conversion.PDFConversionActivity;
import java.io.File;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class r implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PDFConversionActivity f55059a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f55060b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Uri f55061c;

    public /* synthetic */ r(PDFConversionActivity pDFConversionActivity, String str, Uri uri) {
        this.f55059a = pDFConversionActivity;
        this.f55060b = str;
        this.f55061c = uri;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        File T;
        T = this.f55059a.T(this.f55060b, this.f55061c);
        return T;
    }
}
