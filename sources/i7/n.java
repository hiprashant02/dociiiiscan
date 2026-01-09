package i7;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import java.util.ArrayList;
import java.util.List;
import sg.b;
/* compiled from: StickerCategoryModel.java */
/* loaded from: classes2.dex */
public class n extends com.mikepenz.fastadapter.items.a<n, a> {

    /* renamed from: a  reason: collision with root package name */
    int f44969a;

    /* renamed from: b  reason: collision with root package name */
    public int f44970b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList<com.mikepenz.fastadapter.items.a> f44971c;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: StickerCategoryModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<n> {

        /* renamed from: b  reason: collision with root package name */
        TextView f44972b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f44973c;

        public a(View view) {
            super(view);
            this.f44972b = (TextView) view.findViewById(R.id.label);
            this.f44973c = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(n nVar, List<Object> list) {
            this.f44972b.setVisibility(8);
            ImageView imageView = this.f44973c;
            imageView.setImageDrawable(g.a.b(imageView.getContext(), nVar.f44969a));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(n nVar) {
            this.f44972b.setText((CharSequence) null);
        }
    }

    public n(int i10, ArrayList<com.mikepenz.fastadapter.items.a> arrayList, int i11) {
        this.f44969a = i10;
        this.f44971c = arrayList;
        this.f44970b = i11;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && super.equals(obj) && this.f44969a == ((n) obj).f44969a) {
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
        return R.layout.pes_image_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.contentHolder;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public int hashCode() {
        return (super.hashCode() * 31) + this.f44969a;
    }
}
