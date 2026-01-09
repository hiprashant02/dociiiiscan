package d6;

import com.cv.docscanner.activity.ImportExportSettings;
import com.cv.lufick.common.model.b0;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b0 f41325a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImportExportSettings f41326b;

    public /* synthetic */ d(b0 b0Var, ImportExportSettings importExportSettings) {
        this.f41325a = b0Var;
        this.f41326b = importExportSettings;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        w R;
        R = v.R(this.f41325a, this.f41326b);
        return R;
    }
}
