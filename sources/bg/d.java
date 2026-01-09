package bg;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.lufick.globalappsmodule.R$id;
import com.lufick.globalappsmodule.R$layout;
import java.util.List;
import sg.b;
/* compiled from: HeaderTitleViewModal.java */
/* loaded from: classes4.dex */
public class d extends com.mikepenz.fastadapter.items.a<d, a> {

    /* renamed from: a  reason: collision with root package name */
    public String f7674a;

    /* renamed from: b  reason: collision with root package name */
    String f7675b;

    /* renamed from: c  reason: collision with root package name */
    public String f7676c;

    public d(String str, String str2, String str3) {
        this.f7674a = str;
        this.f7675b = str2;
        this.f7676c = str3;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R$layout.inflate_header_title_layout;
    }

    @Override // sg.l
    public int getType() {
        return R$id.header_txt;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: HeaderTitleViewModal.java */
    /* loaded from: classes4.dex */
    public static class a extends b.f<d> {

        /* renamed from: b  reason: collision with root package name */
        TextView f7677b;

        /* renamed from: c  reason: collision with root package name */
        TextView f7678c;

        public a(View view) {
            super(view);
            this.f7677b = (TextView) view.findViewById(R$id.header_txt);
            this.f7678c = (TextView) view.findViewById(R$id.subtitle_textview);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(d dVar, List<Object> list) {
            this.f7677b.setText(dVar.f7674a);
            if (TextUtils.isEmpty(dVar.f7675b)) {
                this.f7678c.setVisibility(8);
                return;
            }
            this.f7678c.setVisibility(0);
            this.f7678c.setText(dVar.f7675b);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(d dVar) {
        }
    }
}
