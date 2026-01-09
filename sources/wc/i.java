package wc;

import io.grpc.n0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.remote.p f54211a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n0 f54212b;

    public /* synthetic */ i(com.google.firebase.firestore.remote.p pVar, n0 n0Var) {
        this.f54211a = pVar;
        this.f54212b = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54211a.r(this.f54212b);
    }
}
