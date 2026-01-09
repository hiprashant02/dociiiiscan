package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
/* compiled from: FragmentController.java */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final o<?> f5551a;

    private m(o<?> oVar) {
        this.f5551a = oVar;
    }

    public static m b(o<?> oVar) {
        return new m((o) androidx.core.util.i.h(oVar, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        o<?> oVar = this.f5551a;
        oVar.f5557e.o(oVar, oVar, fragment);
    }

    public void c() {
        this.f5551a.f5557e.z();
    }

    public boolean d(MenuItem menuItem) {
        return this.f5551a.f5557e.C(menuItem);
    }

    public void e() {
        this.f5551a.f5557e.D();
    }

    public void f() {
        this.f5551a.f5557e.F();
    }

    public void g() {
        this.f5551a.f5557e.O();
    }

    public void h() {
        this.f5551a.f5557e.S();
    }

    public void i() {
        this.f5551a.f5557e.T();
    }

    public void j() {
        this.f5551a.f5557e.V();
    }

    public boolean k() {
        return this.f5551a.f5557e.c0(true);
    }

    public w l() {
        return this.f5551a.f5557e;
    }

    public void m() {
        this.f5551a.f5557e.b1();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f5551a.f5557e.y0().onCreateView(view, str, context, attributeSet);
    }
}
