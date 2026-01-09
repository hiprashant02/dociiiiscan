package lh;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.mikepenz.materialdrawer.R$id;
import com.mikepenz.materialdrawer.R$layout;
import java.util.List;
import lh.a;
/* compiled from: AbstractBadgeableDrawerItem.java */
/* loaded from: classes2.dex */
public abstract class a<Item extends a> extends c<Item, C0623a> {

    /* renamed from: r  reason: collision with root package name */
    protected kh.e f48522r;

    /* renamed from: s  reason: collision with root package name */
    protected kh.a f48523s = new kh.a();

    /* compiled from: AbstractBadgeableDrawerItem.java */
    /* renamed from: lh.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0623a extends e {

        /* renamed from: f  reason: collision with root package name */
        private View f48524f;

        /* renamed from: g  reason: collision with root package name */
        private TextView f48525g;

        public C0623a(View view) {
            super(view);
            this.f48524f = view.findViewById(R$id.material_drawer_badge_container);
            this.f48525g = (TextView) view.findViewById(R$id.material_drawer_badge);
        }
    }

    @Override // lh.b, sg.l
    /* renamed from: I */
    public void bindView(C0623a c0623a, List list) {
        super.bindView(c0623a, list);
        Context context = c0623a.itemView.getContext();
        E(c0623a);
        if (rh.d.d(this.f48522r, c0623a.f48525g)) {
            this.f48523s.e(c0623a.f48525g, y(j(context), v(context)));
            c0623a.f48524f.setVisibility(0);
        } else {
            c0623a.f48524f.setVisibility(8);
        }
        if (z() != null) {
            c0623a.f48525g.setTypeface(z());
        }
        e(this, c0623a.itemView);
    }

    @Override // lh.b
    /* renamed from: J */
    public C0623a c(View view) {
        return new C0623a(view);
    }

    @Override // mh.a, sg.l
    public int getLayoutRes() {
        return R$layout.material_drawer_item_primary;
    }

    @Override // sg.l
    public int getType() {
        return R$id.material_drawer_item_primary;
    }
}
