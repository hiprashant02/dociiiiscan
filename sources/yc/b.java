package yc;

import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.heartbeatinfo.a f55187a;

    public /* synthetic */ b(com.google.firebase.heartbeatinfo.a aVar) {
        this.f55187a = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return com.google.firebase.heartbeatinfo.a.c(this.f55187a);
    }
}
