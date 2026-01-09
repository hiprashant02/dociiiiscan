package y4;

import android.app.Activity;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class l implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f55050a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f55051b;

    public /* synthetic */ l(ArrayList arrayList, Activity activity) {
        this.f55050a = arrayList;
        this.f55051b = activity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return n.b(this.f55050a, this.f55051b);
    }
}
