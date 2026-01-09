package wc;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import io.grpc.MethodDescriptor;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.remote.p f54209a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MethodDescriptor f54210b;

    public /* synthetic */ h(com.google.firebase.firestore.remote.p pVar, MethodDescriptor methodDescriptor) {
        this.f54209a = pVar;
        this.f54210b = methodDescriptor;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Task l10;
        l10 = this.f54209a.l(this.f54210b, task);
        return l10;
    }
}
