package y5;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import java.util.List;
import sg.b;
/* compiled from: PageAdjustmentModel.java */
/* loaded from: classes2.dex */
public class n extends com.mikepenz.fastadapter.items.a<n, b> {

    /* renamed from: a  reason: collision with root package name */
    public final a f55136a;

    /* renamed from: b  reason: collision with root package name */
    public int f55137b;

    /* compiled from: PageAdjustmentModel.java */
    /* loaded from: classes2.dex */
    public interface a {
        hh.a getIcon();

        int getName();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: PageAdjustmentModel.java */
    /* loaded from: classes2.dex */
    public static class b extends b.f<n> {

        /* renamed from: b  reason: collision with root package name */
        TextView f55138b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f55139c;

        public b(View view) {
            super(view);
            this.f55138b = (TextView) view.findViewById(R.id.label);
            this.f55139c = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(n nVar, List<Object> list) {
            this.f55138b.setText(nVar.f55136a.getName());
            this.f55139c.setImageDrawable(k2.i(nVar.f55136a.getIcon()).k(nVar.f55137b));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(n nVar) {
            this.f55138b.setText((CharSequence) null);
        }
    }

    public n(a aVar, int i10) {
        this.f55136a = aVar;
        this.f55137b = i10;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public b getViewHolder(View view) {
        return new b(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.camera_view_pager_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.contentHolder;
    }
}
