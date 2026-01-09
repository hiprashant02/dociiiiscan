package y5;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.i0;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.w4;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* compiled from: PageAdjustmentViewModel.java */
/* loaded from: classes2.dex */
public class r extends com.mikepenz.fastadapter.items.a<r, a> implements bh.a<r, sg.l> {

    /* renamed from: a */
    public com.cv.lufick.common.model.p f55145a;

    public r(com.cv.lufick.common.model.p pVar) {
        this.f55145a = pVar;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.page_adjustment_view_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout;
    }

    @Override // bh.a
    public boolean isDraggable() {
        return true;
    }

    /* compiled from: PageAdjustmentViewModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<r> {

        /* renamed from: b */
        ImageView f55146b;

        /* renamed from: c */
        LinearLayout f55147c;

        /* renamed from: d */
        public MaterialCheckBox f55148d;

        /* renamed from: e */
        TextView f55149e;

        /* renamed from: f */
        IconicsImageView f55150f;

        /* renamed from: g */
        ProgressBar f55151g;

        /* renamed from: h */
        public MaterialCardView f55152h;

        public a(View view) {
            super(view);
            this.f55146b = (ImageView) view.findViewById(R.id.imageView);
            this.f55147c = (LinearLayout) view.findViewById(R.id.multi_selection_row_layout);
            this.f55148d = (MaterialCheckBox) view.findViewById(R.id.checkbox);
            this.f55149e = (TextView) view.findViewById(R.id.name_txt);
            this.f55151g = (ProgressBar) view.findViewById(R.id.progress_bar);
            this.f55152h = (MaterialCardView) view.findViewById(R.id.parent_layout);
            IconicsImageView iconicsImageView = (IconicsImageView) view.findViewById(R.id.rotation_icon);
            this.f55150f = iconicsImageView;
            iconicsImageView.setIcon(k2.a(CommunityMaterial.Icon3.cmd_rotate_right));
        }

        private void g(com.cv.lufick.common.model.p pVar) {
            if (pVar == null) {
                return;
            }
            this.f55151g.setVisibility(0);
            m2.e.d(new p(pVar)).g(new q(this, pVar), m2.e.f48664k);
        }

        public /* synthetic */ void h(r rVar, View view) {
            g(rVar.f55145a);
        }

        public static /* synthetic */ Object i(com.cv.lufick.common.model.p pVar) {
            try {
                i0.c(pVar.Q(), 90);
                return null;
            } catch (Throwable th2) {
                throw o6.a.l(th2);
            }
        }

        public /* synthetic */ Object j(com.cv.lufick.common.model.p pVar, m2.e eVar) {
            this.f55151g.setVisibility(8);
            if (!eVar.m()) {
                com.bumptech.glide.b.u(this.f55146b.getContext()).s(pVar.Q()).g(com.bumptech.glide.load.engine.i.f9681b).o0(true).I0(this.f55146b);
                return null;
            }
            o6.a.h(eVar.i());
            return null;
        }

        @Override // sg.b.f
        /* renamed from: f */
        public void bindView(r rVar, List<Object> list) {
            this.f55149e.setText(String.valueOf(getAdapterPosition() + 1));
            com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).s(rVar.f55145a.Q()).m0(w4.B0(rVar.f55145a.Q())).c().V0(0.1f).I0(this.f55146b);
            if (rVar.isSelected()) {
                this.f55148d.setChecked(true);
            } else {
                this.f55148d.setChecked(false);
            }
            this.f55147c.setVisibility(8);
            this.f55150f.setOnClickListener(new o(this, rVar));
        }

        @Override // sg.b.f
        /* renamed from: k */
        public void unbindView(r rVar) {
        }
    }
}
