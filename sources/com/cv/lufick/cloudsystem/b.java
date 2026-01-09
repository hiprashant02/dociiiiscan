package com.cv.lufick.cloudsystem;

import android.text.Html;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* compiled from: CloudFaqViewModel.java */
/* loaded from: classes2.dex */
public class b extends com.mikepenz.fastadapter.items.a<b, a> {

    /* renamed from: a  reason: collision with root package name */
    e6.b f13064a;

    /* compiled from: CloudFaqViewModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<b> {

        /* renamed from: b  reason: collision with root package name */
        public RelativeLayout f13065b;

        /* renamed from: c  reason: collision with root package name */
        public RelativeLayout f13066c;

        /* renamed from: d  reason: collision with root package name */
        MaterialCardView f13067d;

        /* renamed from: e  reason: collision with root package name */
        TextView f13068e;

        /* renamed from: f  reason: collision with root package name */
        TextView f13069f;

        /* renamed from: g  reason: collision with root package name */
        TextView f13070g;

        /* renamed from: h  reason: collision with root package name */
        public IconicsImageView f13071h;

        public a(View view) {
            super(view);
            this.f13065b = (RelativeLayout) view.findViewById(R.id.parent_layout_faq);
            this.f13067d = (MaterialCardView) view.findViewById(R.id.title_card_view);
            this.f13068e = (TextView) view.findViewById(R.id.faq_titleView);
            this.f13069f = (TextView) view.findViewById(R.id.message_text);
            this.f13070g = (TextView) view.findViewById(R.id.loading_text);
            this.f13066c = (RelativeLayout) view.findViewById(R.id.content_layout);
            this.f13071h = (IconicsImageView) view.findViewById(R.id.faq_icon);
            this.f13067d.setCardBackgroundColor(com.lufick.globalappsmodule.theme.b.f30230n);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(b bVar, List<Object> list) {
            if (bVar.f13064a != null) {
                this.f13066c.setVisibility(0);
                this.f13070g.setVisibility(8);
                if (bVar.f13064a.f41906b) {
                    this.f13069f.setVisibility(0);
                    this.f13071h.setRotation(180.0f);
                } else {
                    this.f13069f.setVisibility(8);
                    this.f13071h.setRotation(0.0f);
                }
                this.f13068e.setText(bVar.f13064a.b());
                this.f13069f.setText(Html.fromHtml(bVar.f13064a.a()));
                return;
            }
            this.f13066c.setVisibility(8);
            this.f13070g.setVisibility(0);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(b bVar) {
            this.f13068e.setText("");
        }
    }

    public b(e6.b bVar) {
        this.f13064a = bVar;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.inflate_premium_faq_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout_faq;
    }
}
