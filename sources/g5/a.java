package g5;

import com.cv.docscanner.helper.ModuleAppConfig;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ModuleAppConfig f42869a;

    public /* synthetic */ a(ModuleAppConfig moduleAppConfig) {
        this.f42869a = moduleAppConfig;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object c10;
        c10 = b.c(this.f42869a);
        return c10;
    }
}
