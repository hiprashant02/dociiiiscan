package u4;

import android.graphics.Bitmap;
import java.io.File;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k0 f53377a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f53378b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f53379c;

    public /* synthetic */ i0(k0 k0Var, Bitmap bitmap, String str) {
        this.f53377a = k0Var;
        this.f53378b = bitmap;
        this.f53379c = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        File K;
        K = this.f53377a.K(this.f53378b, this.f53379c);
        return K;
    }
}
