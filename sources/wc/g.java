package wc;

import io.grpc.n0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.remote.p f54207a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n0 f54208b;

    public /* synthetic */ g(com.google.firebase.firestore.remote.p pVar, n0 n0Var) {
        this.f54207a = pVar;
        this.f54208b = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54207a.q(this.f54208b);
    }
}
