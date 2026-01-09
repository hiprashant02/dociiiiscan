package f8;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
/* compiled from: VideoAdapterItem.java */
/* loaded from: classes2.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, C0534a> {

    /* renamed from: a  reason: collision with root package name */
    public g8.a f42540a;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: VideoAdapterItem.java */
    /* renamed from: f8.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0534a extends b.f<a> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f42541b;

        /* renamed from: c  reason: collision with root package name */
        TextView f42542c;

        /* renamed from: d  reason: collision with root package name */
        TextView f42543d;

        public C0534a(View view) {
            super(view);
            this.f42541b = (ImageView) view.findViewById(R.id.thumbnail_view);
            this.f42542c = (TextView) view.findViewById(R.id.title);
            this.f42543d = (TextView) view.findViewById(R.id.subtitle);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a aVar, List<Object> list) {
            androidx.swiperefreshlayout.widget.b bVar = new androidx.swiperefreshlayout.widget.b(this.f42542c.getContext());
            bVar.l(5.0f);
            bVar.f(30.0f);
            bVar.start();
            com.bumptech.glide.b.u(this.f42541b.getContext()).u(aVar.f42540a.b()).c().e0(bVar).I0(this.f42541b);
            this.f42542c.setText(aVar.f42540a.c());
            this.f42543d.setText(aVar.f42540a.a());
            this.f42543d.setVisibility(8);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(a aVar) {
            this.f42542c.setText("");
            this.f42543d.setText("");
        }
    }

    public a(g8.a aVar) {
        this.f42540a = aVar;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public C0534a getViewHolder(View view) {
        return new C0534a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.video_item_row;
    }

    @Override // sg.l
    public int getType() {
        return R.id.container;
    }
}
