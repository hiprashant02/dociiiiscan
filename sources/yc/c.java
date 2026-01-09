package yc;

import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.heartbeatinfo.a f55188a;

    public /* synthetic */ c(com.google.firebase.heartbeatinfo.a aVar) {
        this.f55188a = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String i10;
        i10 = this.f55188a.i();
        return i10;
    }
}
