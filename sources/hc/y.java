package hc;

import ad.a;
/* compiled from: OptionalProvider.java */
/* loaded from: classes2.dex */
public class y<T> implements ad.b<T>, ad.a<T> {

    /* renamed from: c */
    private static final a.InterfaceC0002a<Object> f44468c = new v();

    /* renamed from: d */
    private static final ad.b<Object> f44469d = new w();

    /* renamed from: a */
    private a.InterfaceC0002a<T> f44470a;

    /* renamed from: b */
    private volatile ad.b<T> f44471b;

    private y(a.InterfaceC0002a<T> interfaceC0002a, ad.b<T> bVar) {
        this.f44470a = interfaceC0002a;
        this.f44471b = bVar;
    }

    public static <T> y<T> e() {
        return new y<>(f44468c, f44469d);
    }

    public static /* synthetic */ Object g() {
        return null;
    }

    public static /* synthetic */ void h(a.InterfaceC0002a interfaceC0002a, a.InterfaceC0002a interfaceC0002a2, ad.b bVar) {
        interfaceC0002a.a(bVar);
        interfaceC0002a2.a(bVar);
    }

    public static <T> y<T> i(ad.b<T> bVar) {
        return new y<>(null, bVar);
    }

    @Override // ad.a
    public void a(a.InterfaceC0002a<T> interfaceC0002a) {
        ad.b<T> bVar;
        ad.b<T> bVar2;
        ad.b<T> bVar3 = this.f44471b;
        ad.b<Object> bVar4 = f44469d;
        if (bVar3 != bVar4) {
            interfaceC0002a.a(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.f44471b;
            if (bVar != bVar4) {
                bVar2 = bVar;
            } else {
                this.f44470a = new x(this.f44470a, interfaceC0002a);
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            interfaceC0002a.a(bVar);
        }
    }

    @Override // ad.b
    public T get() {
        return this.f44471b.get();
    }

    public void j(ad.b<T> bVar) {
        a.InterfaceC0002a<T> interfaceC0002a;
        if (this.f44471b == f44469d) {
            synchronized (this) {
                interfaceC0002a = this.f44470a;
                this.f44470a = null;
                this.f44471b = bVar;
            }
            interfaceC0002a.a(bVar);
            return;
        }
        throw new IllegalStateException("provide() can be called only once.");
    }

    public static /* synthetic */ void f(ad.b bVar) {
    }
}
