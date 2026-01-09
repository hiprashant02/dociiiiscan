package w5;

import com.cv.lufick.advancepdfpreview.activity.PageAdjustmentActivity;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class q implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f54139a;

    public /* synthetic */ q(ArrayList arrayList) {
        this.f54139a = arrayList;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object i02;
        i02 = PageAdjustmentActivity.i0(this.f54139a);
        return i02;
    }
}
