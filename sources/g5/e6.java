package g5;

import android.app.Activity;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e6 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f43007a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.helper.k3 f43008b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.c f43009c;

    public /* synthetic */ e6(Activity activity, com.cv.lufick.common.helper.k3 k3Var, com.cv.lufick.common.model.c cVar) {
        this.f43007a = activity;
        this.f43008b = k3Var;
        this.f43009c = cVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return g6.a(this.f43007a, this.f43008b, this.f43009c);
    }
}
