package wc;

import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.remote.p f54202a;

    public /* synthetic */ d(com.google.firebase.firestore.remote.p pVar) {
        this.f54202a = pVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return com.google.firebase.firestore.remote.p.d(this.f54202a);
    }
}
