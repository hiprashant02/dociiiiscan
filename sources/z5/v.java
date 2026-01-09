package z5;

import android.app.Activity;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class v implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.i f55738a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f55739b;

    public /* synthetic */ v(com.cv.lufick.common.model.i iVar, Activity activity) {
        this.f55738a = iVar;
        this.f55739b = activity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Integer w10;
        w10 = com.cv.lufick.cloudsystem.c.w(this.f55738a, this.f55739b);
        return w10;
    }
}
