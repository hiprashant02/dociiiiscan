package i7;

import android.view.View;
import android.widget.ImageView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.ColorSubMenuOptionEnum;
import java.util.List;
import sg.b;
/* compiled from: ColorSubMenuModel.java */
/* loaded from: classes2.dex */
public class f extends com.mikepenz.fastadapter.items.a<f, a> {

    /* renamed from: a  reason: collision with root package name */
    public ColorSubMenuOptionEnum f44939a;

    public f(ColorSubMenuOptionEnum colorSubMenuOptionEnum) {
        this.f44939a = colorSubMenuOptionEnum;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_color_sub_menu_item_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: ColorSubMenuModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<f> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f44940b;

        public a(View view) {
            super(view);
            this.f44940b = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(f fVar, List<Object> list) {
            ColorSubMenuOptionEnum colorSubMenuOptionEnum = fVar.f44939a;
            if (colorSubMenuOptionEnum.color == 0) {
                this.f44940b.setImageDrawable(k2.i(colorSubMenuOptionEnum.getIcon()));
            } else {
                this.f44940b.setImageDrawable(k2.t(colorSubMenuOptionEnum.getIcon(), fVar.f44939a.color));
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(f fVar) {
        }
    }
}
