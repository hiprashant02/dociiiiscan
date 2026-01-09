package qc;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f51060a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f51061b;

    public /* synthetic */ h(i iVar, int i10) {
        this.f51060a = iVar;
        this.f51061b = i10;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Task g10;
        g10 = this.f51060a.g(this.f51061b, task);
        return g10;
    }
}
