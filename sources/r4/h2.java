package r4;

import com.cv.docscanner.activity.MoveFilesActivity;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class h2 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MoveFilesActivity f51438a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.q f51439b;

    public /* synthetic */ h2(MoveFilesActivity moveFilesActivity, com.cv.lufick.common.model.q qVar) {
        this.f51438a = moveFilesActivity;
        this.f51439b = qVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object a02;
        a02 = this.f51438a.a0(this.f51439b);
        return a02;
    }
}
