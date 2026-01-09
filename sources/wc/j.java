package wc;

import io.grpc.n0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.remote.p f54213a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n0 f54214b;

    public /* synthetic */ j(com.google.firebase.firestore.remote.p pVar, n0 n0Var) {
        this.f54213a = pVar;
        this.f54214b = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54213a.p(this.f54214b);
    }
}
