package jd;

import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.remoteconfig.a f47117a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i f47118b;

    public /* synthetic */ d(com.google.firebase.remoteconfig.a aVar, i iVar) {
        this.f47117a = aVar;
        this.f47118b = iVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return com.google.firebase.remoteconfig.a.a(this.f47117a, this.f47118b);
    }
}
