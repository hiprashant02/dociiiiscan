package g5;

import g5.e2;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e2.a f42903a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.mikepenz.fastadapter.items.a f42904b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f42905c;

    public /* synthetic */ b2(e2.a aVar, com.mikepenz.fastadapter.items.a aVar2, int i10) {
        this.f42903a = aVar;
        this.f42904b = aVar2;
        this.f42905c = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42903a.i(this.f42904b, this.f42905c);
    }
}
