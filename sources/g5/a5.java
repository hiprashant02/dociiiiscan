package g5;

import com.cv.docscanner.activity.AppMainActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a5 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f42885a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AppMainActivity f42886b;

    public /* synthetic */ a5(ArrayList arrayList, AppMainActivity appMainActivity) {
        this.f42885a = arrayList;
        this.f42886b = appMainActivity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        File w10;
        w10 = g5.w(this.f42885a, this.f42886b);
        return w10;
    }
}
