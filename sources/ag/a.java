package ag;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import bg.f;
import com.google.android.material.card.MaterialCardView;
import com.lufick.globalappsmodule.R$id;
import com.lufick.globalappsmodule.R$layout;
import com.lufick.globalappsmodule.R$string;
import java.util.List;
import sg.b;
import wf.f0;
import zf.e;
/* compiled from: DonateInfoModel.java */
/* loaded from: classes4.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, C0003a> {

    /* renamed from: a  reason: collision with root package name */
    public f0 f488a;

    /* renamed from: b  reason: collision with root package name */
    private e f489b;

    /* renamed from: c  reason: collision with root package name */
    int f490c;

    public a(e eVar, f0 f0Var, int i10) {
        this.f489b = eVar;
        this.f488a = f0Var;
        this.f490c = i10;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public C0003a getViewHolder(View view) {
        return new C0003a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R$layout.donate_item_layout;
    }

    @Override // sg.l
    public int getType() {
        return R$id.donation_card_view;
    }

    /* compiled from: DonateInfoModel.java */
    /* renamed from: ag.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0003a extends b.f<a> {

        /* renamed from: b  reason: collision with root package name */
        MaterialCardView f491b;

        /* renamed from: c  reason: collision with root package name */
        MaterialCardView f492c;

        /* renamed from: d  reason: collision with root package name */
        TextView f493d;

        public C0003a(View view) {
            super(view);
            this.f491b = (MaterialCardView) view.findViewById(R$id.donation_check);
            this.f492c = (MaterialCardView) view.findViewById(R$id.donation_card_view);
            this.f493d = (TextView) view.findViewById(R$id.dAmount);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a aVar, List<Object> list) {
            if (!TextUtils.isEmpty(vf.a.c().e(aVar.f488a.f54274a))) {
                this.f491b.setVisibility(0);
            } else {
                this.f491b.setVisibility(8);
            }
            String b10 = aVar.f488a.b();
            if (!TextUtils.isEmpty(b10)) {
                this.f493d.setText(b10);
            } else if (aVar.f488a.f54276c) {
                this.f493d.setText(f.c(R$string.error));
            } else {
                this.f493d.setText(f.c(R$string.loading));
            }
            this.f492c.setCardBackgroundColor(aVar.f490c);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(a aVar) {
        }
    }
}
