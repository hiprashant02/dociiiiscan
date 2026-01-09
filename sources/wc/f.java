package wc;

import io.grpc.n0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.remote.p f54205a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n0 f54206b;

    public /* synthetic */ f(com.google.firebase.firestore.remote.p pVar, n0 n0Var) {
        this.f54205a = pVar;
        this.f54206b = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54205a.o(this.f54206b);
    }
}
