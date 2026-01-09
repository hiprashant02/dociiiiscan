package r4;

import com.cv.docscanner.activity.ManualUploadHistoryActivity;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class p1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f51544a;

    public /* synthetic */ p1(ArrayList arrayList) {
        this.f51544a = arrayList;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object Y;
        Y = ManualUploadHistoryActivity.Y(this.f51544a);
        return Y;
    }
}
