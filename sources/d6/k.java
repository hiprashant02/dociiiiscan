package d6;

import com.cv.docscanner.model.SAFImportModel;
import com.cv.lufick.cloudsystem.sync.CONFLICT_MODE;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class k implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SAFImportModel f41337a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CONFLICT_MODE f41338b;

    public /* synthetic */ k(SAFImportModel sAFImportModel, CONFLICT_MODE conflict_mode) {
        this.f41337a = sAFImportModel;
        this.f41338b = conflict_mode;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        w B;
        B = v.B(this.f41337a, this.f41338b);
        return B;
    }
}
