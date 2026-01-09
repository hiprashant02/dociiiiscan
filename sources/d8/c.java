package d8;

import android.graphics.Typeface;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import sg.b;
/* compiled from: TextToSignatureModel.java */
/* loaded from: classes2.dex */
public class c extends com.mikepenz.fastadapter.items.a<c, a> {

    /* renamed from: b  reason: collision with root package name */
    public static String f41407b;

    /* renamed from: a  reason: collision with root package name */
    private Typeface f41408a;

    public Typeface f() {
        return this.f41408a;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: g */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.text_to_signature;
    }

    @Override // sg.l
    public int getType() {
        return R.id.text_to_signautre_layout;
    }

    public void h(Typeface typeface) {
        this.f41408a = typeface;
    }

    /* compiled from: TextToSignatureModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<c> {

        /* renamed from: b  reason: collision with root package name */
        RelativeLayout f41409b;

        /* renamed from: c  reason: collision with root package name */
        MaterialCardView f41410c;

        /* renamed from: d  reason: collision with root package name */
        TextView f41411d;

        public a(View view) {
            super(view);
            this.f41409b = (RelativeLayout) view.findViewById(R.id.text_to_signautre_layout);
            this.f41411d = (TextView) view.findViewById(R.id.text_to_signautre_textview);
            this.f41410c = (MaterialCardView) view.findViewById(R.id.sign_card);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(c cVar, List<Object> list) {
            this.f41411d.setText(c.f41407b);
            this.f41411d.setTypeface(cVar.f());
            if (cVar.isSelected()) {
                this.f41410c.setStrokeWidth(0);
                this.f41409b.setBackgroundColor(com.lufick.globalappsmodule.theme.b.f30219c);
                return;
            }
            this.f41410c.setStrokeWidth(2);
            this.f41409b.setBackgroundColor(com.lufick.globalappsmodule.theme.b.f30220d);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(c cVar) {
        }
    }
}
