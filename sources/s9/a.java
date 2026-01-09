package s9;

import android.view.MotionEvent;
/* compiled from: Callbacks.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private d f52358a;

    /* renamed from: b  reason: collision with root package name */
    private b f52359b;

    /* renamed from: c  reason: collision with root package name */
    private b f52360c;

    /* renamed from: d  reason: collision with root package name */
    private j f52361d;

    /* renamed from: e  reason: collision with root package name */
    private r9.b f52362e;

    public void a(t9.a aVar) {
        r9.b bVar = this.f52362e;
        if (bVar != null) {
            bVar.a(aVar);
        }
    }

    public void b(int i10) {
        d dVar = this.f52358a;
        if (dVar != null) {
            dVar.a(i10);
        }
    }

    public boolean e(int i10, Throwable th2) {
        return false;
    }

    public boolean h(MotionEvent motionEvent) {
        j jVar = this.f52361d;
        if (jVar != null && jVar.a(motionEvent)) {
            return true;
        }
        return false;
    }

    public b i() {
        return this.f52359b;
    }

    public b j() {
        return this.f52360c;
    }

    public c k() {
        return null;
    }

    public void l(r9.b bVar) {
        this.f52362e = bVar;
    }

    public void m(b bVar) {
        this.f52359b = bVar;
    }

    public void n(b bVar) {
        this.f52360c = bVar;
    }

    public void p(d dVar) {
        this.f52358a = dVar;
    }

    public void v(j jVar) {
        this.f52361d = jVar;
    }

    public void c(MotionEvent motionEvent) {
    }

    public void g(int i10) {
    }

    public void o(c cVar) {
    }

    public void q(e eVar) {
    }

    public void r(f fVar) {
    }

    public void s(g gVar) {
    }

    public void t(h hVar) {
    }

    public void u(i iVar) {
    }

    public void d(int i10, int i11) {
    }

    public void f(int i10, float f10) {
    }
}
