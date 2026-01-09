package i7;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ImageBlendModesEnum;
import java.util.List;
import sg.b;
/* compiled from: ImageBlendModel.java */
/* loaded from: classes2.dex */
public class l extends com.mikepenz.fastadapter.items.a<l, a> {

    /* renamed from: a  reason: collision with root package name */
    public final ImageBlendModesEnum f44964a;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: ImageBlendModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<l> {

        /* renamed from: b  reason: collision with root package name */
        TextView f44965b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f44966c;

        public a(View view) {
            super(view);
            this.f44965b = (TextView) view.findViewById(R.id.label);
            this.f44966c = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(l lVar, List<Object> list) {
            this.f44965b.setText(lVar.f44964a.getName());
            this.f44966c.setImageDrawable(k2.i(lVar.f44964a.getIcon()));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(l lVar) {
            this.f44965b.setText((CharSequence) null);
        }
    }

    public l(ImageBlendModesEnum imageBlendModesEnum) {
        this.f44964a = imageBlendModesEnum;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && super.equals(obj) && this.f44964a == ((l) obj).f44964a) {
            return true;
        }
        return false;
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

    @Override // com.mikepenz.fastadapter.items.a
    public int hashCode() {
        int i10;
        int hashCode = super.hashCode() * 31;
        ImageBlendModesEnum imageBlendModesEnum = this.f44964a;
        if (imageBlendModesEnum != null) {
            i10 = imageBlendModesEnum.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }
}
