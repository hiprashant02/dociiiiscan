package r4;

import com.cv.docscanner.activity.ImageActivity;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageActivity f51363a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.db.a f51364b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f51365c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f51366d;

    public /* synthetic */ c0(ImageActivity imageActivity, com.cv.lufick.common.db.a aVar, AtomicBoolean atomicBoolean, AtomicReference atomicReference) {
        this.f51363a = imageActivity;
        this.f51364b = aVar;
        this.f51365c = atomicBoolean;
        this.f51366d = atomicReference;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        List n02;
        n02 = this.f51363a.n0(this.f51364b, this.f51365c, this.f51366d);
        return n02;
    }
}
