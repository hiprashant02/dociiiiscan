package h6;

import h6.b;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b.C0563b.a f44212a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b f44213b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ float f44214c;

    public /* synthetic */ c(b.C0563b.a aVar, b bVar, float f10) {
        this.f44212a = aVar;
        this.f44213b = bVar;
        this.f44214c = f10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.C0563b.a.a(this.f44212a, this.f44213b, this.f44214c);
    }
}
