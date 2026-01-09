package g5;

import android.app.Activity;
import java.util.List;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f42870a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f42871b;

    public /* synthetic */ a0(Activity activity, List list) {
        this.f42870a = activity;
        this.f42871b = list;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return r0.b(this.f42870a, this.f42871b);
    }
}
