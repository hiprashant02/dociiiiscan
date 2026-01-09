package l6;

import android.view.View;
import android.widget.Button;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
import y5.a;
/* compiled from: BSShareLayoutItem.java */
/* loaded from: classes2.dex */
public class j extends l6.a {

    /* renamed from: a */
    a.InterfaceC0752a f48312a;

    public j(a.InterfaceC0752a interfaceC0752a) {
        this.f48312a = interfaceC0752a;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.bottomsheetbuilder_list_share_layout_custom;
    }

    @Override // sg.l
    public int getType() {
        return R.id.share_buttons_container;
    }

    /* compiled from: BSShareLayoutItem.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<j> {

        /* renamed from: b */
        Button f48313b;

        /* renamed from: c */
        Button f48314c;

        a(View view) {
            super(view);
            this.f48313b = (Button) view.findViewById(R.id.share_button);
            this.f48314c = (Button) view.findViewById(R.id.cancel_button);
        }

        public static /* synthetic */ void f(j jVar, View view) {
            a.InterfaceC0752a interfaceC0752a = jVar.f48312a;
            if (interfaceC0752a != null) {
                interfaceC0752a.a();
            }
        }

        public static /* synthetic */ void g(j jVar, View view) {
            a.InterfaceC0752a interfaceC0752a = jVar.f48312a;
            if (interfaceC0752a != null) {
                interfaceC0752a.onCancel();
            }
        }

        @Override // sg.b.f
        /* renamed from: e */
        public void bindView(j jVar, List<Object> list) {
            this.f48313b.setOnClickListener(new h(jVar));
            this.f48314c.setOnClickListener(new i(jVar));
        }

        @Override // sg.b.f
        /* renamed from: h */
        public void unbindView(j jVar) {
        }
    }
}
