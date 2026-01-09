package g5;

import com.cv.docscanner.activity.AppMainActivity;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d5 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f42969a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f42970b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AppMainActivity f42971c;

    public /* synthetic */ d5(ArrayList arrayList, boolean z10, AppMainActivity appMainActivity) {
        this.f42969a = arrayList;
        this.f42970b = z10;
        this.f42971c = appMainActivity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object r10;
        r10 = g5.r(this.f42969a, this.f42970b, this.f42971c);
        return r10;
    }
}
