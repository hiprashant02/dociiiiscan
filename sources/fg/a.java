package fg;

import android.view.View;
import android.widget.TextView;
import com.lufick.globalappsmodule.R$id;
import com.lufick.globalappsmodule.R$layout;
import java.util.List;
import sg.b;
/* compiled from: ThemeColorSchemeHeader.java */
/* loaded from: classes4.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, C0538a> {

    /* renamed from: a  reason: collision with root package name */
    String f42601a;

    public a(String str) {
        this.f42601a = str;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        String str = this.f42601a;
        String str2 = ((a) obj).f42601a;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public C0538a getViewHolder(View view) {
        return new C0538a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R$layout.theme_color_scheme_header_layout;
    }

    @Override // sg.l
    public int getType() {
        return R$id.header_layout;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public int hashCode() {
        int i10;
        int hashCode = super.hashCode() * 31;
        String str = this.f42601a;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: ThemeColorSchemeHeader.java */
    /* renamed from: fg.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0538a extends b.f<a> {

        /* renamed from: b  reason: collision with root package name */
        TextView f42602b;

        public C0538a(View view) {
            super(view);
            this.f42602b = (TextView) view.findViewById(R$id.header_text_view);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a aVar, List<Object> list) {
            this.f42602b.setText(aVar.f42601a);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(a aVar) {
        }
    }
}
