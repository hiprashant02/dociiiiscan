package s5;

import com.cv.docscanner.trash.TrashActivity;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrashActivity f52281a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t5.a f52282b;

    public /* synthetic */ g(TrashActivity trashActivity, t5.a aVar) {
        this.f52281a = trashActivity;
        this.f52282b = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object b02;
        b02 = this.f52281a.b0(this.f52282b);
        return b02;
    }
}
