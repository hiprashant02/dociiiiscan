package i7;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.AdjustOptionEnum;
import java.util.List;
import sg.b;
/* compiled from: AdjustImageModel.java */
/* loaded from: classes2.dex */
public class b extends com.mikepenz.fastadapter.items.a<b, a> {

    /* renamed from: a  reason: collision with root package name */
    public final AdjustOptionEnum f44902a;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: AdjustImageModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<b> {

        /* renamed from: b  reason: collision with root package name */
        TextView f44903b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f44904c;

        public a(View view) {
            super(view);
            this.f44903b = (TextView) view.findViewById(R.id.label);
            this.f44904c = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(b bVar, List<Object> list) {
            this.f44903b.setText(bVar.f44902a.getName());
            if (bVar.isSelected()) {
                this.f44904c.setImageDrawable(k2.i(bVar.f44902a.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30219c));
            } else {
                this.f44904c.setImageDrawable(k2.i(bVar.f44902a.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30222f));
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(b bVar) {
            this.f44903b.setText((CharSequence) null);
        }
    }

    public b(AdjustOptionEnum adjustOptionEnum) {
        this.f44902a = adjustOptionEnum;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_component_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.contentHolder;
    }
}
