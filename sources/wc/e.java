package wc;

import io.grpc.n0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.remote.p f54203a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n0 f54204b;

    public /* synthetic */ e(com.google.firebase.firestore.remote.p pVar, n0 n0Var) {
        this.f54203a = pVar;
        this.f54204b = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54203a.m(this.f54204b);
    }
}
