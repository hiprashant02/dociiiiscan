package p4;

import android.view.View;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
/* compiled from: SplitTagVertical.java */
/* loaded from: classes.dex */
public class f extends com.mikepenz.fastadapter.items.a<f, a> {
    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.split_tag_vertical;
    }

    @Override // sg.l
    public int getType() {
        return R.id.split_tag_vertical_id;
    }

    /* compiled from: SplitTagVertical.java */
    /* loaded from: classes.dex */
    public static class a extends b.f<f> {
        public a(View view) {
            super(view);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(f fVar) {
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(f fVar, List<Object> list) {
        }
    }
}
