package s5;

import com.cv.docscanner.trash.TrashActivity;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrashActivity f52278a;

    public /* synthetic */ d(TrashActivity trashActivity) {
        this.f52278a = trashActivity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object Z;
        Z = this.f52278a.Z();
        return Z;
    }
}
