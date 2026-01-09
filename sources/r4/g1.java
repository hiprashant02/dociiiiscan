package r4;

import com.cv.docscanner.activity.ManualSaveToCloudActivity;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ManualSaveToCloudActivity f51425a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f51426b;

    public /* synthetic */ g1(ManualSaveToCloudActivity manualSaveToCloudActivity, String str) {
        this.f51425a = manualSaveToCloudActivity;
        this.f51426b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return ManualSaveToCloudActivity.N(this.f51425a, this.f51426b);
    }
}
