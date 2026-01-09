package g5;

import com.cv.docscanner.activity.AppMainActivity;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class v4 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43543a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppMainActivity f43544b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f43545c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f43546d;

    public /* synthetic */ v4(ArrayList arrayList, AppMainActivity appMainActivity, ArrayList arrayList2, boolean z10) {
        this.f43543a = arrayList;
        this.f43544b = appMainActivity;
        this.f43545c = arrayList2;
        this.f43546d = z10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object y10;
        y10 = g5.y(this.f43543a, this.f43544b, this.f43545c, this.f43546d);
        return y10;
    }
}
