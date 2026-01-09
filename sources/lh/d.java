package lh;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.e0;
import com.mikepenz.materialdrawer.R$attr;
import com.mikepenz.materialdrawer.R$color;
import com.mikepenz.materialdrawer.R$styleable;
/* compiled from: BaseDrawerItem.java */
/* loaded from: classes2.dex */
public abstract class d<T, VH extends RecyclerView.e0> extends b<T, VH> {

    /* renamed from: j  reason: collision with root package name */
    protected kh.d f48536j;

    /* renamed from: k  reason: collision with root package name */
    protected kh.d f48537k;

    /* renamed from: l  reason: collision with root package name */
    protected kh.e f48538l;

    /* renamed from: o  reason: collision with root package name */
    protected Pair<Integer, ColorStateList> f48541o;

    /* renamed from: m  reason: collision with root package name */
    protected boolean f48539m = false;

    /* renamed from: n  reason: collision with root package name */
    protected Typeface f48540n = null;

    /* renamed from: p  reason: collision with root package name */
    protected int f48542p = 1;

    public boolean A() {
        return this.f48539m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T B(Drawable drawable) {
        this.f48536j = new kh.d(drawable);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T C(int i10) {
        this.f48542p = i10;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T D(int i10) {
        this.f48538l = new kh.e(i10);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int j(Context context) {
        if (isEnabled()) {
            x();
            return rh.a.c(null, context, R$attr.material_drawer_primary_text, R$color.material_drawer_primary_text);
        }
        l();
        return rh.a.c(null, context, R$attr.material_drawer_hint_text, R$color.material_drawer_hint_text);
    }

    public kh.b k() {
        return null;
    }

    public kh.b l() {
        return null;
    }

    public kh.d m() {
        return this.f48536j;
    }

    public int n(Context context) {
        if (isEnabled()) {
            o();
            return rh.a.c(null, context, R$attr.material_drawer_primary_icon, R$color.material_drawer_primary_icon);
        }
        k();
        return rh.a.c(null, context, R$attr.material_drawer_hint_icon, R$color.material_drawer_hint_icon);
    }

    public kh.b o() {
        return null;
    }

    public kh.e p() {
        return this.f48538l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int q(Context context) {
        if (oh.a.a(context, R$styleable.MaterialDrawer_material_drawer_legacy_style, false)) {
            r();
            return rh.a.c(null, context, R$attr.material_drawer_selected_legacy, R$color.material_drawer_selected_legacy);
        }
        r();
        return rh.a.c(null, context, R$attr.material_drawer_selected, R$color.material_drawer_selected);
    }

    public kh.b r() {
        return null;
    }

    public kh.d s() {
        return this.f48537k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int t(Context context) {
        u();
        return rh.a.c(null, context, R$attr.material_drawer_selected_text, R$color.material_drawer_selected_text);
    }

    public kh.b u() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int v(Context context) {
        w();
        return rh.a.c(null, context, R$attr.material_drawer_selected_text, R$color.material_drawer_selected_text);
    }

    public kh.b w() {
        return null;
    }

    public kh.b x() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ColorStateList y(int i10, int i11) {
        Pair<Integer, ColorStateList> pair = this.f48541o;
        if (pair == null || i10 + i11 != ((Integer) pair.first).intValue()) {
            this.f48541o = new Pair<>(Integer.valueOf(i10 + i11), oh.a.d(i10, i11));
        }
        return (ColorStateList) this.f48541o.second;
    }

    public Typeface z() {
        return this.f48540n;
    }
}
