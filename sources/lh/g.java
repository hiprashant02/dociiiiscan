package lh;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.g1;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.mikepenz.materialdrawer.R$id;
import com.mikepenz.materialdrawer.R$layout;
import com.mikepenz.materialdrawer.icons.MaterialDrawerFont;
import java.util.List;
import jh.b;
/* compiled from: ExpandableDrawerItem.java */
/* loaded from: classes2.dex */
public class g extends c<g, b> {

    /* renamed from: r  reason: collision with root package name */
    private b.a f48549r;

    /* renamed from: s  reason: collision with root package name */
    protected int f48550s = 0;

    /* renamed from: t  reason: collision with root package name */
    protected int f48551t = SubsamplingScaleImageView.ORIENTATION_180;

    /* renamed from: u  reason: collision with root package name */
    private b.a f48552u = new a();

    /* compiled from: ExpandableDrawerItem.java */
    /* loaded from: classes2.dex */
    class a implements b.a {
        a() {
        }

        @Override // jh.b.a
        public boolean a(View view, int i10, mh.a aVar) {
            if ((aVar instanceof lh.b) && aVar.isEnabled()) {
                lh.b bVar = (lh.b) aVar;
                if (bVar.getSubItems() != null) {
                    if (bVar.isExpanded()) {
                        g1.e(view.findViewById(R$id.material_drawer_arrow)).f(g.this.f48551t).m();
                    } else {
                        g1.e(view.findViewById(R$id.material_drawer_arrow)).f(g.this.f48550s).m();
                    }
                }
            }
            if (g.this.f48549r != null && g.this.f48549r.a(view, i10, aVar)) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: ExpandableDrawerItem.java */
    /* loaded from: classes2.dex */
    public static class b extends e {

        /* renamed from: f  reason: collision with root package name */
        public ImageView f48554f;

        public b(View view) {
            super(view);
            ImageView imageView = (ImageView) view.findViewById(R$id.material_drawer_arrow);
            this.f48554f = imageView;
            imageView.setImageDrawable(new dh.c(view.getContext(), MaterialDrawerFont.Icon.mdf_expand_more).L(16).D(2).k(-16777216));
        }
    }

    @Override // lh.b, sg.l
    /* renamed from: J */
    public void bindView(b bVar, List list) {
        super.bindView(bVar, list);
        Context context = bVar.itemView.getContext();
        E(bVar);
        if (bVar.f48554f.getDrawable() instanceof dh.c) {
            ((dh.c) bVar.f48554f.getDrawable()).k(n(context));
        }
        bVar.f48554f.clearAnimation();
        if (!isExpanded()) {
            bVar.f48554f.setRotation(this.f48550s);
        } else {
            bVar.f48554f.setRotation(this.f48551t);
        }
        e(this, bVar.itemView);
    }

    @Override // lh.b
    /* renamed from: K */
    public b c(View view) {
        return new b(view);
    }

    @Override // lh.b
    public b.a a() {
        return this.f48552u;
    }

    @Override // mh.a, sg.l
    public int getLayoutRes() {
        return R$layout.material_drawer_item_expandable;
    }

    @Override // sg.l
    public int getType() {
        return R$id.material_drawer_item_expandable;
    }
}
