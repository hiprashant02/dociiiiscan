package lh;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import lh.e;
/* compiled from: BaseDescribeableDrawerItem.java */
/* loaded from: classes2.dex */
public abstract class c<T, VH extends e> extends d<T, VH> {

    /* renamed from: q  reason: collision with root package name */
    private kh.e f48535q;

    /* JADX INFO: Access modifiers changed from: protected */
    public void E(e eVar) {
        Context context = eVar.itemView.getContext();
        eVar.itemView.setId(hashCode());
        eVar.itemView.setSelected(isSelected());
        eVar.itemView.setEnabled(isEnabled());
        int q10 = q(context);
        ColorStateList y10 = y(j(context), v(context));
        int n10 = n(context);
        int t10 = t(context);
        oh.a.h(context, eVar.f48543b, q10, d());
        rh.d.b(p(), eVar.f48545d);
        rh.d.d(F(), eVar.f48546e);
        eVar.f48545d.setTextColor(y10);
        G();
        rh.a.a(null, eVar.f48546e, y10);
        if (z() != null) {
            eVar.f48545d.setTypeface(z());
            eVar.f48546e.setTypeface(z());
        }
        Drawable h10 = kh.d.h(m(), context, n10, A(), 1);
        if (h10 != null) {
            rh.c.a(h10, n10, kh.d.h(s(), context, t10, A(), 1), t10, A(), eVar.f48544c);
        } else {
            kh.d.f(m(), eVar.f48544c, n10, A(), 1);
        }
        oh.a.g(eVar.f48543b, this.f48542p);
    }

    public kh.e F() {
        return this.f48535q;
    }

    public kh.b G() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T H(int i10) {
        this.f48535q = new kh.e(i10);
        return this;
    }
}
