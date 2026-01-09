package g5;

import g5.e2;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class a2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e2.a f42878a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.mikepenz.fastadapter.items.a f42879b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f42880c;

    public /* synthetic */ a2(e2.a aVar, com.mikepenz.fastadapter.items.a aVar2, int i10) {
        this.f42878a = aVar;
        this.f42879b = aVar2;
        this.f42880c = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42878a.h(this.f42879b, this.f42880c);
    }
}
