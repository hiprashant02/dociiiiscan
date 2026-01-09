package g5;

import g5.e2;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e2.a f42961a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.q f42962b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.mikepenz.fastadapter.items.a f42963c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f42964d;

    public /* synthetic */ d2(e2.a aVar, com.cv.lufick.common.model.q qVar, com.mikepenz.fastadapter.items.a aVar2, int i10) {
        this.f42961a = aVar;
        this.f42962b = qVar;
        this.f42963c = aVar2;
        this.f42964d = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42961a.k(this.f42962b, this.f42963c, this.f42964d);
    }
}
