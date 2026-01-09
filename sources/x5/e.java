package x5;

import android.graphics.Bitmap;
import com.bumptech.glide.load.data.d;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d.a f54638a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f54639b;

    public /* synthetic */ e(d.a aVar, Bitmap bitmap) {
        this.f54638a = aVar;
        this.f54639b = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54638a.f(this.f54639b);
    }
}
