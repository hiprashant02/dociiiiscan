package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.core.view.z2;
/* compiled from: DecorToolbar.java */
/* loaded from: classes.dex */
public interface l0 {
    boolean a();

    boolean b();

    boolean c();

    void collapseActionView();

    void d(Menu menu, m.a aVar);

    boolean e();

    void f();

    boolean g();

    Context getContext();

    CharSequence getTitle();

    boolean h();

    void i(int i10);

    Menu j();

    int k();

    z2 l(int i10, long j10);

    ViewGroup m();

    void n(boolean z10);

    void o(int i10);

    void p();

    void q(boolean z10);

    void r();

    void s(h1 h1Var);

    void setIcon(int i10);

    void setIcon(Drawable drawable);

    void setTitle(CharSequence charSequence);

    void setVisibility(int i10);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    void t(int i10);

    void u(m.a aVar, g.a aVar2);

    int v();

    void w();

    void x(Drawable drawable);
}
