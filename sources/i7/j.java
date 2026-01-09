package i7;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
/* compiled from: FastTitleBarActionMode.java */
/* loaded from: classes2.dex */
public class j extends com.mikepenz.fastadapter.items.a<j, a> {

    /* renamed from: a  reason: collision with root package name */
    public int f44956a;

    /* renamed from: b  reason: collision with root package name */
    public dh.c f44957b;

    /* renamed from: c  reason: collision with root package name */
    public int f44958c;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: FastTitleBarActionMode.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<j> {

        /* renamed from: b  reason: collision with root package name */
        public ImageView f44959b;

        /* renamed from: c  reason: collision with root package name */
        public TextView f44960c;

        public a(View view) {
            super(view);
            this.f44960c = (TextView) view.findViewById(R.id.label);
            this.f44959b = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(j jVar, List<Object> list) {
            this.f44960c.setText(jVar.f44958c);
            this.f44959b.setImageDrawable(jVar.f44957b);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(j jVar) {
            this.f44960c.setText((CharSequence) null);
        }
    }

    public j(int i10, dh.c cVar, int i11) {
        this.f44956a = i11;
        this.f44958c = i10;
        this.f44957b = cVar;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_titlebar_tool_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.contentHolder;
    }
}
