package o9;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.futuremind.recyclerviewfastscroll.FastScroller;
/* compiled from: ScrollerViewProvider.java */
/* loaded from: classes2.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    private FastScroller f49458a;

    /* renamed from: b  reason: collision with root package name */
    private d f49459b;

    /* renamed from: c  reason: collision with root package name */
    private d f49460c;

    protected d a() {
        if (this.f49460c == null) {
            this.f49460c = j();
        }
        return this.f49460c;
    }

    public abstract int b();

    /* JADX INFO: Access modifiers changed from: protected */
    public Context c() {
        return this.f49458a.getContext();
    }

    protected d d() {
        if (this.f49459b == null) {
            this.f49459b = m();
        }
        return this.f49459b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public FastScroller e() {
        return this.f49458a;
    }

    public void f() {
        if (d() != null) {
            d().a();
        }
        if (a() != null) {
            a().a();
        }
    }

    public void g() {
        if (d() != null) {
            d().b();
        }
        if (a() != null) {
            a().b();
        }
    }

    public void h() {
        if (d() != null) {
            d().c();
        }
        if (a() != null) {
            a().c();
        }
    }

    public void i() {
        if (d() != null) {
            d().d();
        }
        if (a() != null) {
            a().d();
        }
    }

    protected abstract d j();

    public abstract TextView k();

    public abstract View l(ViewGroup viewGroup);

    protected abstract d m();

    public abstract View n(ViewGroup viewGroup);

    public void o(FastScroller fastScroller) {
        this.f49458a = fastScroller;
    }
}
