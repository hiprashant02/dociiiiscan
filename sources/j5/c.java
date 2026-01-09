package j5;

import android.graphics.Bitmap;
import com.cv.docscanner.newocr.OcrActivity;
import com.cv.lufick.common.model.w;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bitmap f46930a;

    public /* synthetic */ c(Bitmap bitmap) {
        this.f46930a = bitmap;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        w V;
        V = OcrActivity.V(this.f46930a);
        return V;
    }
}
