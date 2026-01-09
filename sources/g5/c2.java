package g5;

import g5.e2;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e2.a f42927a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.mikepenz.fastadapter.items.a f42928b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f42929c;

    public /* synthetic */ c2(e2.a aVar, com.mikepenz.fastadapter.items.a aVar2, int i10) {
        this.f42927a = aVar;
        this.f42928b = aVar2;
        this.f42929c = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42927a.j(this.f42928b, this.f42929c);
    }
}
