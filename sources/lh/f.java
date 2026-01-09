package lh;

import android.content.Context;
import android.view.View;
import androidx.core.view.g1;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.materialdrawer.R$attr;
import com.mikepenz.materialdrawer.R$color;
import com.mikepenz.materialdrawer.R$id;
import com.mikepenz.materialdrawer.R$layout;
import java.util.List;
/* compiled from: DividerDrawerItem.java */
/* loaded from: classes2.dex */
public class f extends lh.b<f, b> {

    /* compiled from: DividerDrawerItem.java */
    /* loaded from: classes2.dex */
    public static class b extends RecyclerView.e0 {

        /* renamed from: b  reason: collision with root package name */
        private View f48547b;

        /* renamed from: c  reason: collision with root package name */
        private View f48548c;

        private b(View view) {
            super(view);
            this.f48547b = view;
            this.f48548c = view.findViewById(R$id.material_drawer_divider);
        }
    }

    @Override // mh.a, sg.l
    public int getLayoutRes() {
        return R$layout.material_drawer_item_divider;
    }

    @Override // sg.l
    public int getType() {
        return R$id.material_drawer_item_divider;
    }

    @Override // lh.b, sg.l
    /* renamed from: j */
    public void bindView(b bVar, List list) {
        super.bindView(bVar, list);
        Context context = bVar.itemView.getContext();
        bVar.itemView.setId(hashCode());
        bVar.f48547b.setClickable(false);
        bVar.f48547b.setEnabled(false);
        bVar.f48547b.setMinimumHeight(1);
        g1.A0(bVar.f48547b, 2);
        bVar.f48548c.setBackgroundColor(sh.a.m(context, R$attr.material_drawer_divider, R$color.material_drawer_divider));
        e(this, bVar.itemView);
    }

    @Override // lh.b
    /* renamed from: k */
    public b c(View view) {
        return new b(view);
    }
}
