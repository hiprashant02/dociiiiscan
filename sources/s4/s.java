package s4;

import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import sg.b;
/* compiled from: SubFilterAdapterModel.java */
/* loaded from: classes.dex */
public class s extends com.mikepenz.fastadapter.items.a<s, a> {

    /* renamed from: a  reason: collision with root package name */
    public ColorOptionEnum f52270a;

    /* renamed from: b  reason: collision with root package name */
    public float f52271b;

    /* renamed from: c  reason: collision with root package name */
    public float f52272c;

    /* renamed from: d  reason: collision with root package name */
    public String f52273d;

    public s(String str, ColorOptionEnum colorOptionEnum, float f10, float f11) {
        this.f52270a = colorOptionEnum;
        this.f52271b = f10;
        this.f52272c = f11;
        this.f52273d = str;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.sub_filter_model_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.intensity_card_view;
    }

    /* compiled from: SubFilterAdapterModel.java */
    /* loaded from: classes.dex */
    public static class a extends b.f<s> {

        /* renamed from: b  reason: collision with root package name */
        TextView f52274b;

        /* renamed from: c  reason: collision with root package name */
        MaterialCardView f52275c;

        public a(View view) {
            super(view);
            this.f52274b = (TextView) view.findViewById(R.id.intensity_text_v);
            this.f52275c = (MaterialCardView) view.findViewById(R.id.intensity_card_view);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(s sVar, List<Object> list) {
            if (sVar.isSelected()) {
                this.f52275c.setStrokeColor(com.lufick.globalappsmodule.theme.b.f());
            } else {
                this.f52275c.setStrokeColor(com.lufick.globalappsmodule.theme.b.f30230n);
            }
            this.f52274b.setText(sVar.f52273d);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(s sVar) {
        }
    }
}
