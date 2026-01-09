package m8;

import android.view.View;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.model.WaterMarkDataModel;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import sg.b;
/* compiled from: WaterMarkColorModel.java */
/* loaded from: classes2.dex */
public class n extends com.mikepenz.fastadapter.items.a<n, a> {

    /* renamed from: a  reason: collision with root package name */
    public WaterMarkDataModel.WatermarkColor f48796a;

    public n(WaterMarkDataModel.WatermarkColor watermarkColor) {
        this.f48796a = watermarkColor;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.water_mark_color;
    }

    @Override // sg.l
    public int getType() {
        return 0;
    }

    /* compiled from: WaterMarkColorModel.java */
    /* loaded from: classes2.dex */
    public class a extends b.f<n> {

        /* renamed from: b  reason: collision with root package name */
        MaterialCardView f48797b;

        public a(View view) {
            super(view);
            this.f48797b = (MaterialCardView) view.findViewById(R.id.color_card);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(n nVar, List list) {
            if (nVar.isSelected()) {
                this.f48797b.setStrokeWidth(q3.c(2));
            } else {
                this.f48797b.setStrokeWidth(0);
            }
            this.f48797b.setCardBackgroundColor(nVar.f48796a.color.e());
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(n nVar) {
        }
    }
}
