package t6;

import android.graphics.Bitmap;
import com.cv.lufick.editor.activity.PESEditActivity;
import java.io.File;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class t implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PESEditActivity f52869a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f52870b;

    public /* synthetic */ t(PESEditActivity pESEditActivity, Bitmap bitmap) {
        this.f52869a = pESEditActivity;
        this.f52870b = bitmap;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        File i02;
        i02 = this.f52869a.i0(this.f52870b);
        return i02;
    }
}
