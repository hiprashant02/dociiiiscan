package z5;

import android.net.Uri;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class r0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f55733a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Uri f55734b;

    public /* synthetic */ r0(AtomicReference atomicReference, Uri uri) {
        this.f55733a = atomicReference;
        this.f55734b = uri;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return t0.b(this.f55733a, this.f55734b);
    }
}
