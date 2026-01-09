package o4;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.h;
import com.bumptech.glide.load.engine.i;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
/* compiled from: IntroScreenAdapterModel.java */
/* loaded from: classes.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, C0648a> {

    /* renamed from: a  reason: collision with root package name */
    String f49380a;

    /* renamed from: b  reason: collision with root package name */
    String f49381b;

    /* renamed from: c  reason: collision with root package name */
    String f49382c;

    public a(String str, String str2, String str3) {
        this.f49380a = str;
        this.f49381b = str2;
        this.f49382c = str3;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public C0648a getViewHolder(View view) {
        return new C0648a(view);
    }

    public void g(View view) {
        if (view == null) {
            return;
        }
        try {
            int f10 = sh.a.f(view.getContext());
            int e10 = sh.a.e(view.getContext());
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.container_layout);
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.images);
            LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.desc_container);
            if (linearLayout != null) {
                if (f10 > e10) {
                    linearLayout.setOrientation(0);
                    linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
                    linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
                } else {
                    linearLayout.setOrientation(1);
                    linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 4.0f));
                    linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 2.0f));
                }
            }
        } catch (Exception e11) {
            o6.a.h(e11);
        }
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.welcome_fragment1;
    }

    @Override // sg.l
    public int getType() {
        return R.id.container_layout;
    }

    /* compiled from: IntroScreenAdapterModel.java */
    /* renamed from: o4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0648a extends b.f<a> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f49383b;

        /* renamed from: c  reason: collision with root package name */
        TextView f49384c;

        /* renamed from: d  reason: collision with root package name */
        TextView f49385d;

        public C0648a(View view) {
            super(view);
            this.f49383b = (ImageView) view.findViewById(R.id.a000);
            this.f49384c = (TextView) view.findViewById(R.id.intro_heading);
            this.f49385d = (TextView) view.findViewById(R.id.intro_content);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a aVar, List list) {
            try {
                aVar.g(this.f49383b.getRootView());
                this.f49384c.setText(aVar.f49381b);
                this.f49385d.setText(aVar.f49382c);
                h u10 = com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d());
                u10.u("file:///android_asset/intro_screen/" + aVar.f49380a).g(i.f9681b).h().I0(this.f49383b);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(a aVar) {
        }
    }
}
