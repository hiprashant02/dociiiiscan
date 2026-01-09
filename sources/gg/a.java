package gg;

import android.text.Html;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.card.MaterialCardView;
import com.lufick.globalappsmodule.R$id;
import com.lufick.globalappsmodule.R$layout;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* compiled from: PremiumFAQView.java */
/* loaded from: classes4.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, C0550a> {

    /* renamed from: a  reason: collision with root package name */
    public cg.a f43781a;

    /* compiled from: PremiumFAQView.java */
    /* renamed from: gg.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class C0550a extends b.f<a> {

        /* renamed from: b  reason: collision with root package name */
        public RelativeLayout f43782b;

        /* renamed from: c  reason: collision with root package name */
        public RelativeLayout f43783c;

        /* renamed from: d  reason: collision with root package name */
        MaterialCardView f43784d;

        /* renamed from: e  reason: collision with root package name */
        TextView f43785e;

        /* renamed from: f  reason: collision with root package name */
        TextView f43786f;

        /* renamed from: g  reason: collision with root package name */
        TextView f43787g;

        /* renamed from: h  reason: collision with root package name */
        public IconicsImageView f43788h;

        public C0550a(View view) {
            super(view);
            this.f43782b = (RelativeLayout) view.findViewById(R$id.parent_layout_faq);
            this.f43784d = (MaterialCardView) view.findViewById(R$id.title_card_view);
            this.f43785e = (TextView) view.findViewById(R$id.faq_titleView);
            this.f43786f = (TextView) view.findViewById(R$id.message_text);
            this.f43787g = (TextView) view.findViewById(R$id.loading_text);
            this.f43783c = (RelativeLayout) view.findViewById(R$id.content_layout);
            this.f43788h = (IconicsImageView) view.findViewById(R$id.faq_icon);
            this.f43784d.setCardBackgroundColor(com.lufick.globalappsmodule.theme.b.f30230n);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a aVar, List<Object> list) {
            if (aVar.f43781a != null) {
                this.f43783c.setVisibility(0);
                this.f43787g.setVisibility(8);
                if (aVar.f43781a.f8058d) {
                    this.f43786f.setVisibility(0);
                    this.f43788h.setRotation(180.0f);
                } else {
                    this.f43786f.setVisibility(8);
                    this.f43788h.setRotation(0.0f);
                }
                this.f43785e.setText(aVar.f43781a.f8056b);
                this.f43786f.setText(Html.fromHtml(aVar.f43781a.f8057c));
                return;
            }
            this.f43783c.setVisibility(8);
            this.f43787g.setVisibility(0);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(a aVar) {
            this.f43785e.setText("");
        }
    }

    public a(cg.a aVar) {
        this.f43781a = aVar;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public C0550a getViewHolder(View view) {
        return new C0550a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R$layout.inflate_premium_faq_layout;
    }

    @Override // sg.l
    public int getType() {
        return R$id.parent_layout_faq;
    }
}
