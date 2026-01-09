package i7;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.e0;
import java.util.List;
import sg.b;
/* compiled from: AbstractFastAdapterComponentModel.java */
/* loaded from: classes2.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, b.f> {

    /* renamed from: a  reason: collision with root package name */
    private final String f44897a;

    /* renamed from: b  reason: collision with root package name */
    private final int f44898b;

    /* renamed from: c  reason: collision with root package name */
    public dh.c f44899c;

    /* JADX INFO: Access modifiers changed from: protected */
    public a(int i10, dh.c cVar) {
        this.f44898b = i10;
        this.f44897a = com.cv.lufick.common.helper.c.e().getString(i10);
        this.f44899c = cVar;
    }

    public String g() {
        return e0.s(this.f44898b);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_component_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.contentHolder;
    }

    public dh.c h() {
        return this.f44899c;
    }

    public String i() {
        return this.f44897a;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: j */
    public b.f getViewHolder(View view) {
        return new C0570a(view);
    }

    public boolean l() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: AbstractFastAdapterComponentModel.java */
    /* renamed from: i7.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0570a extends b.f<a> {

        /* renamed from: b  reason: collision with root package name */
        private final TextView f44900b;

        /* renamed from: c  reason: collision with root package name */
        private final ImageView f44901c;

        public C0570a(View view) {
            super(view);
            this.f44900b = (TextView) view.findViewById(R.id.label);
            this.f44901c = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a aVar, List<Object> list) {
            this.f44900b.setText(aVar.f44897a);
            this.f44901c.setImageDrawable(aVar.f44899c);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(a aVar) {
        }
    }
}
