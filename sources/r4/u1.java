package r4;

import com.cv.docscanner.activity.MoveDocumentsActivity;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class u1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MoveDocumentsActivity f51605a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.q f51606b;

    public /* synthetic */ u1(MoveDocumentsActivity moveDocumentsActivity, com.cv.lufick.common.model.q qVar) {
        this.f51605a = moveDocumentsActivity;
        this.f51606b = qVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object p02;
        p02 = this.f51605a.p0(this.f51606b);
        return p02;
    }
}
