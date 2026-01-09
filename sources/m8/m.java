package m8;

import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
/* compiled from: SizeHeaderModelView.java */
/* loaded from: classes2.dex */
public class m extends com.mikepenz.fastadapter.items.a<m, a> {

    /* renamed from: a  reason: collision with root package name */
    String f48793a;

    public m(String str) {
        this.f48793a = str;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    public void g(String str) {
        this.f48793a = str;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.size_header_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.resizeContentHolderRoot;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: SizeHeaderModelView.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<m> {

        /* renamed from: b  reason: collision with root package name */
        TextView f48794b;

        /* renamed from: c  reason: collision with root package name */
        TextView f48795c;

        public a(View view) {
            super(view);
            this.f48794b = (TextView) view.findViewById(R.id.size_value);
            this.f48795c = (TextView) view.findViewById(R.id.size_label);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(m mVar, List<Object> list) {
            this.f48794b.setText(mVar.f48793a);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(m mVar) {
        }
    }
}
