package w5;

import com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity;
import java.io.File;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ File f54123a;

    public /* synthetic */ a(File file) {
        this.f54123a = file;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return AdvancePDFActivity.c0(this.f54123a);
    }
}
