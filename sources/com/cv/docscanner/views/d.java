package com.cv.docscanner.views;

import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.docscanner.model.FAQModel;
import com.cv.lufick.common.helper.k2;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* compiled from: FAQView.java */
/* loaded from: classes2.dex */
public class d extends com.mikepenz.fastadapter.items.a<d, a> {

    /* renamed from: a  reason: collision with root package name */
    public FAQModel f12436a;

    /* compiled from: FAQView.java */
    /* loaded from: classes2.dex */
    public class a extends b.f<d> {

        /* renamed from: b  reason: collision with root package name */
        TextView f12437b;

        /* renamed from: c  reason: collision with root package name */
        public IconicsImageView f12438c;

        /* renamed from: d  reason: collision with root package name */
        MaterialCardView f12439d;

        public a(View view) {
            super(view);
            this.f12437b = (TextView) view.findViewById(R.id.faq_titleView);
            this.f12438c = (IconicsImageView) view.findViewById(R.id.faq_icon);
            this.f12439d = (MaterialCardView) view.findViewById(R.id.parent_layout_faq);
            this.f12438c.setIcon(k2.d(CommunityMaterial.Icon.cmd_chevron_right, 28, 8).k(com.lufick.globalappsmodule.theme.b.f30222f));
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(d dVar, List<Object> list) {
            this.f12437b.setText(dVar.f12436a.title);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(d dVar) {
            this.f12437b.setText("");
        }
    }

    public d(FAQModel fAQModel) {
        this.f12436a = fAQModel;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.inflate_faq_view_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout_faq;
    }
}
