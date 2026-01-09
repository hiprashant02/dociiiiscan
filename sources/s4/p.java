package s4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.docscanner.model.PremiumDialogModal;
import com.cv.lufick.common.helper.q3;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import sg.b;
/* compiled from: PremiumDialogAdapter.java */
/* loaded from: classes.dex */
public class p extends com.mikepenz.fastadapter.items.a<p, a> {

    /* renamed from: a  reason: collision with root package name */
    PremiumDialogModal f52258a;

    public p(PremiumDialogModal premiumDialogModal) {
        this.f52258a = premiumDialogModal;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.premium_dialog_view;
    }

    @Override // sg.l
    public int getType() {
        return R.id.card_view;
    }

    /* compiled from: PremiumDialogAdapter.java */
    /* loaded from: classes.dex */
    public static class a extends b.f<p> {

        /* renamed from: b  reason: collision with root package name */
        MaterialCardView f52259b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f52260c;

        /* renamed from: d  reason: collision with root package name */
        TextView f52261d;

        public a(View view) {
            super(view);
            this.f52259b = (MaterialCardView) view.findViewById(R.id.card_view);
            this.f52260c = (ImageView) view.findViewById(R.id.icon_img);
            this.f52261d = (TextView) view.findViewById(R.id.title_txt);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(p pVar, List<Object> list) {
            this.f52259b.setCardBackgroundColor(q3.b(pVar.f52258a.getColor()));
            this.f52260c.setImageResource(pVar.f52258a.getImageId());
            this.f52261d.setText(pVar.f52258a.getTitle());
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(p pVar) {
        }
    }
}
