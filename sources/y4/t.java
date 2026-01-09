package y4;

import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.p4;
import java.util.List;
import sg.b;
/* compiled from: TitleViewModal.java */
/* loaded from: classes2.dex */
public class t extends com.mikepenz.fastadapter.items.a<t, a> implements p4 {

    /* renamed from: a  reason: collision with root package name */
    public String f55065a;

    public t(String str) {
        this.f55065a = str;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.inflate_title_view_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.header_txt;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: TitleViewModal.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<t> {

        /* renamed from: b  reason: collision with root package name */
        TextView f55066b;

        public a(View view) {
            super(view);
            this.f55066b = (TextView) view.findViewById(R.id.header_txt);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(t tVar, List<Object> list) {
            this.f55066b.setText(tVar.f55065a);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(t tVar) {
        }
    }
}
