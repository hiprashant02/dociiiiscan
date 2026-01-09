package w4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.docscanner.collage.ModelEnum;
import com.cv.lufick.common.helper.k2;
import java.util.List;
import sg.b;
/* compiled from: BottomModel.java */
/* loaded from: classes2.dex */
public class b extends com.mikepenz.fastadapter.items.a<b, a> {

    /* renamed from: a  reason: collision with root package name */
    public String f54115a;

    /* renamed from: b  reason: collision with root package name */
    public ModelEnum f54116b;

    /* renamed from: c  reason: collision with root package name */
    public hh.a f54117c;

    public b(hh.a aVar, ModelEnum modelEnum) {
        this.f54116b = modelEnum;
        this.f54115a = modelEnum.name();
        this.f54117c = aVar;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.bottom_list;
    }

    @Override // sg.l
    public int getType() {
        return R.id.bottom_list_layout;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: BottomModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<b> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f54118b;

        /* renamed from: c  reason: collision with root package name */
        TextView f54119c;

        public a(View view) {
            super(view);
            this.f54118b = (ImageView) view.findViewById(R.id.bottom_list_image);
            this.f54119c = (TextView) view.findViewById(R.id.bottom_list_text);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(b bVar, List<Object> list) {
            this.f54119c.setText(bVar.f54115a);
            if (bVar.isSelected()) {
                this.f54118b.setImageDrawable(k2.i(bVar.f54117c).k(com.lufick.globalappsmodule.theme.b.f30219c));
                this.f54119c.setTextColor(com.lufick.globalappsmodule.theme.b.f30219c);
                return;
            }
            this.f54118b.setImageDrawable(k2.i(bVar.f54117c).k(com.lufick.globalappsmodule.theme.b.f30222f));
            this.f54119c.setTextColor(com.lufick.globalappsmodule.theme.b.f30221e);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(b bVar) {
        }
    }
}
