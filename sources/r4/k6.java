package r4;

import android.graphics.Bitmap;
import com.cv.docscanner.activity.SignatureImportActivity;
import java.io.File;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k6 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SignatureImportActivity f51489a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f51490b;

    public /* synthetic */ k6(SignatureImportActivity signatureImportActivity, Bitmap bitmap) {
        this.f51489a = signatureImportActivity;
        this.f51490b = bitmap;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        File U;
        U = this.f51489a.U(this.f51490b);
        return U;
    }
}
