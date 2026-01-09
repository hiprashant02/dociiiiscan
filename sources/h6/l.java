package h6;

import android.view.View;
import com.cv.docscanner.R;
import com.google.android.material.chip.Chip;
import java.util.List;
import sg.b;
/* compiled from: SearchHistoryBean.java */
/* loaded from: classes2.dex */
public class l extends com.mikepenz.fastadapter.items.a<l, a> {

    /* renamed from: a  reason: collision with root package name */
    public String f44274a;

    /* compiled from: SearchHistoryBean.java */
    /* loaded from: classes2.dex */
    public class a extends b.f<l> {

        /* renamed from: b  reason: collision with root package name */
        public Chip f44275b;

        public a(View view) {
            super(view);
            this.f44275b = (Chip) view.findViewById(R.id.recent_Search_txt);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(l lVar, List<Object> list) {
            this.f44275b.setText(lVar.f44274a);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(l lVar) {
            this.f44275b.setText("");
        }
    }

    public l(String str) {
        this.f44274a = str;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.inflate_search_history_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.inflate_search_history_layout;
    }
}
