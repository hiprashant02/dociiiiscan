package r4;

import com.cv.docscanner.activity.MoveDocumentsActivity;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d2 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MoveDocumentsActivity f51385a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f51386b;

    public /* synthetic */ d2(MoveDocumentsActivity moveDocumentsActivity, long j10) {
        this.f51385a = moveDocumentsActivity;
        this.f51386b = j10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object e02;
        e02 = this.f51385a.e0(this.f51386b);
        return e02;
    }
}
