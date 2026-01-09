package r4;

import com.cv.docscanner.activity.ImageActivity;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageActivity f51345a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f51346b;

    public /* synthetic */ b0(ImageActivity imageActivity, ArrayList arrayList) {
        this.f51345a = imageActivity;
        this.f51346b = arrayList;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object s02;
        s02 = this.f51345a.s0(this.f51346b);
        return s02;
    }
}
