package r5;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.y;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* compiled from: SBAppInfoBanner.java */
/* loaded from: classes2.dex */
public class b extends com.mikepenz.fastadapter.items.a<b, a> {

    /* renamed from: a  reason: collision with root package name */
    l f51684a;

    /* renamed from: b  reason: collision with root package name */
    n f51685b;

    /* renamed from: c  reason: collision with root package name */
    t f51686c;

    /* renamed from: d  reason: collision with root package name */
    Context f51687d;

    public b(Context context, t tVar, l lVar, n nVar) {
        this.f51686c = tVar;
        this.f51687d = context;
        this.f51684a = lVar;
        this.f51685b = nVar;
    }

    public static int f(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1178781136:
                if (str.equals("italic")) {
                    c10 = 0;
                    break;
                }
                break;
            case 3029637:
                if (str.equals("bold")) {
                    c10 = 1;
                    break;
                }
                break;
            case 1734741290:
                if (str.equals("bold_italic")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return 2;
            case 1:
                return 1;
            case 2:
                return 3;
            default:
                return 0;
        }
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: g */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.apps_info_banner1;
    }

    @Override // sg.l
    public int getType() {
        return R.id.app_info_layout_banner;
    }

    /* compiled from: SBAppInfoBanner.java */
    /* loaded from: classes2.dex */
    public class a extends b.f<b> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f51688b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f51689c;

        /* renamed from: d  reason: collision with root package name */
        ImageView f51690d;

        /* renamed from: e  reason: collision with root package name */
        MaterialCardView f51691e;

        /* renamed from: f  reason: collision with root package name */
        MaterialCardView f51692f;

        /* renamed from: g  reason: collision with root package name */
        IconicsImageView f51693g;

        /* renamed from: h  reason: collision with root package name */
        RelativeLayout f51694h;

        /* renamed from: i  reason: collision with root package name */
        RelativeLayout f51695i;

        /* renamed from: j  reason: collision with root package name */
        ProgressBar f51696j;

        /* renamed from: k  reason: collision with root package name */
        ProgressBar f51697k;

        /* renamed from: l  reason: collision with root package name */
        LinearLayout f51698l;

        /* renamed from: m  reason: collision with root package name */
        LinearLayout f51699m;

        /* renamed from: n  reason: collision with root package name */
        TextView f51700n;

        /* renamed from: o  reason: collision with root package name */
        TextView f51701o;

        /* renamed from: p  reason: collision with root package name */
        TextView f51702p;

        /* renamed from: q  reason: collision with root package name */
        TextView f51703q;

        /* renamed from: r  reason: collision with root package name */
        TextView f51704r;

        /* renamed from: s  reason: collision with root package name */
        TextView f51705s;

        /* renamed from: t  reason: collision with root package name */
        TextView f51706t;

        /* renamed from: u  reason: collision with root package name */
        View f51707u;

        /* renamed from: v  reason: collision with root package name */
        LinearLayout f51708v;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: SBAppInfoBanner.java */
        /* renamed from: r5.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0686a implements com.bumptech.glide.request.g<Drawable> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f51710a;

            /* compiled from: SBAppInfoBanner.java */
            /* renamed from: r5.b$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            class View$OnClickListenerC0687a implements View.OnClickListener {
                View$OnClickListenerC0687a() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C0686a c0686a = C0686a.this;
                    a.this.k(c0686a.f51710a);
                }
            }

            C0686a(b bVar) {
                this.f51710a = bVar;
            }

            @Override // com.bumptech.glide.request.g
            /* renamed from: a */
            public boolean b(Drawable drawable, Object obj, q3.h<Drawable> hVar, DataSource dataSource, boolean z10) {
                ProgressBar progressBar = a.this.f51696j;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                LinearLayout linearLayout = a.this.f51698l;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                    return false;
                }
                return false;
            }

            @Override // com.bumptech.glide.request.g
            public boolean c(GlideException glideException, Object obj, q3.h<Drawable> hVar, boolean z10) {
                ProgressBar progressBar = a.this.f51696j;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                LinearLayout linearLayout = a.this.f51698l;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                    a.this.f51698l.setOnClickListener(new View$OnClickListenerC0687a());
                }
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: SBAppInfoBanner.java */
        /* renamed from: r5.b$a$b  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0688b implements com.bumptech.glide.request.g<Drawable> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f51713a;

            /* compiled from: SBAppInfoBanner.java */
            /* renamed from: r5.b$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            class View$OnClickListenerC0689a implements View.OnClickListener {
                View$OnClickListenerC0689a() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C0688b c0688b = C0688b.this;
                    a.this.h(c0688b.f51713a);
                }
            }

            C0688b(b bVar) {
                this.f51713a = bVar;
            }

            @Override // com.bumptech.glide.request.g
            /* renamed from: a */
            public boolean b(Drawable drawable, Object obj, q3.h<Drawable> hVar, DataSource dataSource, boolean z10) {
                LinearLayout linearLayout = a.this.f51708v;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                ProgressBar progressBar = a.this.f51697k;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                    return false;
                }
                return false;
            }

            @Override // com.bumptech.glide.request.g
            public boolean c(GlideException glideException, Object obj, q3.h<Drawable> hVar, boolean z10) {
                LinearLayout linearLayout = a.this.f51708v;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                    a.this.f51708v.setOnClickListener(new View$OnClickListenerC0689a());
                }
                ProgressBar progressBar = a.this.f51697k;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: SBAppInfoBanner.java */
        /* loaded from: classes2.dex */
        public class c implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f51716a;

            c(b bVar) {
                this.f51716a = bVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b.this.f51686c.C(this.f51716a.f51684a);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: SBAppInfoBanner.java */
        /* loaded from: classes2.dex */
        public class d implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f51718a;

            d(b bVar) {
                this.f51718a = bVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b.this.f51686c.B(this.f51718a.f51684a);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: SBAppInfoBanner.java */
        /* loaded from: classes2.dex */
        public class e implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f51720a;

            e(b bVar) {
                this.f51720a = bVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b.this.f51686c.C(this.f51720a.f51684a);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: SBAppInfoBanner.java */
        /* loaded from: classes2.dex */
        public class f implements View.OnClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f51722a;

            f(b bVar) {
                this.f51722a = bVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b bVar = this.f51722a;
                bVar.f51686c.B(bVar.f51684a);
            }
        }

        public a(View view) {
            super(view);
            this.f51707u = view;
            this.f51688b = (ImageView) view.findViewById(R.id.app_icon);
            this.f51693g = (IconicsImageView) view.findViewById(R.id.close_icon);
            this.f51690d = (ImageView) view.findViewById(R.id.feature_image);
            this.f51699m = (LinearLayout) view.findViewById(R.id.feature_area);
            this.f51691e = (MaterialCardView) view.findViewById(R.id.learn_more_btn);
            this.f51700n = (TextView) view.findViewById(R.id.feature_title_text);
            this.f51701o = (TextView) view.findViewById(R.id.app_feature_info_txt);
            this.f51702p = (TextView) view.findViewById(R.id.app_feature_info_txt_two);
            this.f51703q = (TextView) view.findViewById(R.id.learn_more_txt);
            this.f51705s = (TextView) view.findViewById(R.id.close_text);
            this.f51706t = (TextView) view.findViewById(R.id.share_text);
            this.f51704r = (TextView) view.findViewById(R.id.info_action_button);
            this.f51689c = (ImageView) view.findViewById(R.id.card_background_images);
            this.f51694h = (RelativeLayout) view.findViewById(R.id.banner_content);
            this.f51696j = (ProgressBar) view.findViewById(R.id.loading_bar);
            this.f51697k = (ProgressBar) view.findViewById(R.id.loading_bar_center);
            this.f51708v = (LinearLayout) view.findViewById(R.id.errorImg);
            MaterialCardView materialCardView = (MaterialCardView) view.findViewById(R.id.banner_card_view);
            this.f51692f = materialCardView;
            if (materialCardView == null) {
                this.f51692f = (MaterialCardView) view.findViewById(R.id.cardview);
            }
            this.f51695i = (RelativeLayout) view.findViewById(R.id.bg_transparent_img);
            this.f51698l = (LinearLayout) view.findViewById(R.id.reload_image);
        }

        private void f(b bVar) {
            r5.a aVar;
            l lVar = bVar.f51684a;
            if (lVar != null && (aVar = lVar.E) != null && !TextUtils.isEmpty(aVar.f51681b)) {
                this.f51691e.setVisibility(0);
                try {
                    int i10 = bVar.f51684a.E.f51683d;
                    if (i10 > 0) {
                        j(this.f51691e, i10);
                    }
                    int i11 = bVar.f51684a.E.f51682c;
                    if (i11 > 0) {
                        this.f51691e.setRadius(i11);
                    }
                    if (!TextUtils.isEmpty(bVar.f51684a.E.f51680a)) {
                        this.f51691e.getBackground().setTint(t.n(bVar.f51684a.E.f51680a, -1));
                    }
                } catch (Exception unused) {
                }
                TextView textView = this.f51703q;
                if (textView != null) {
                    textView.setText(bVar.f51684a.E.f51681b);
                    return;
                }
                return;
            }
            this.f51691e.setVisibility(8);
        }

        private void g(b bVar) {
            n nVar;
            GradientDrawable.Orientation valueOf;
            try {
                int[] iArr = new int[bVar.f51685b.f51765e.length];
                int i10 = 0;
                while (true) {
                    nVar = bVar.f51685b;
                    String[] strArr = nVar.f51765e;
                    if (i10 >= strArr.length) {
                        break;
                    }
                    iArr[i10] = t.n(strArr[i10], -1);
                    i10++;
                }
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                try {
                    valueOf = GradientDrawable.Orientation.valueOf(nVar.f51764d);
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                GradientDrawable gradientDrawable = new GradientDrawable(valueOf, iArr);
                gradientDrawable.setCornerRadius(0.0f);
                this.f51694h.setBackground(gradientDrawable);
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(b bVar) {
            ProgressBar progressBar = this.f51697k;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            LinearLayout linearLayout = this.f51708v;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            com.bumptech.glide.g<Drawable> u10 = com.bumptech.glide.b.u(b.this.f51687d).u(bVar.f51685b.f51761a);
            if (!TextUtils.isEmpty(bVar.f51685b.f51769i)) {
                try {
                    if (TextUtils.equals(bVar.f51685b.f51769i, "centerCrop")) {
                        u10.q0(new com.bumptech.glide.load.resource.bitmap.m());
                    } else if (TextUtils.equals(bVar.f51685b.f51769i, "fitCenter")) {
                        u10.q0(new y());
                    }
                } catch (Exception unused) {
                }
            }
            u10.g(com.bumptech.glide.load.engine.i.f9680a);
            u10.K0(new C0688b(bVar)).I0(this.f51689c);
        }

        private void i(View view, b bVar, ImageView imageView) {
            if (view != null) {
                view.setVisibility(0);
                String[] strArr = bVar.f51685b.f51765e;
                if (strArr.length == 1) {
                    view.setBackgroundColor(t.n(strArr[0], -1));
                } else if (strArr.length > 1) {
                    g(bVar);
                }
            }
            if (imageView != null) {
                n nVar = bVar.f51685b;
                if (nVar != null && !TextUtils.isEmpty(nVar.f51761a)) {
                    imageView.setVisibility(0);
                    h(bVar);
                    return;
                }
                imageView.setVisibility(8);
            }
        }

        private void j(View view, int i10) {
            try {
                w4.Q0().getDefaultDisplay().getMetrics(new DisplayMetrics());
                int c10 = q3.c(i10);
                if (c10 == 0) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = c10;
                view.setLayoutParams(layoutParams);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(b bVar) {
            n nVar = bVar.f51685b;
            if (nVar != null && TextUtils.isEmpty(nVar.f51763c)) {
                this.f51690d.setVisibility(8);
                LinearLayout linearLayout = this.f51699m;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                    return;
                }
                return;
            }
            n nVar2 = bVar.f51685b;
            if (nVar2 != null && !TextUtils.isEmpty(nVar2.f51763c)) {
                this.f51690d.setVisibility(0);
                LinearLayout linearLayout2 = this.f51699m;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
            }
            ProgressBar progressBar = this.f51696j;
            if (progressBar != null) {
                progressBar.setVisibility(0);
            }
            LinearLayout linearLayout3 = this.f51698l;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            com.bumptech.glide.g<Drawable> u10 = com.bumptech.glide.b.u(b.this.f51687d).u(bVar.f51685b.f51763c);
            if (!TextUtils.isEmpty(bVar.f51685b.f51769i)) {
                try {
                    if (TextUtils.equals(bVar.f51685b.f51769i, "centerCrop")) {
                        u10.q0(new com.bumptech.glide.load.resource.bitmap.o());
                    } else if (TextUtils.equals(bVar.f51685b.f51769i, "fitCenter")) {
                        u10.q0(new y());
                    }
                } catch (Exception unused) {
                }
            }
            u10.g(com.bumptech.glide.load.engine.i.f9680a);
            u10.K0(new C0686a(bVar)).I0(this.f51690d);
        }

        private void l(b bVar) {
            IconicsImageView iconicsImageView = this.f51693g;
            if (iconicsImageView != null) {
                iconicsImageView.setOnClickListener(new c(bVar));
            }
            MaterialCardView materialCardView = this.f51691e;
            if (materialCardView != null) {
                materialCardView.setOnClickListener(new d(bVar));
            }
            TextView textView = this.f51705s;
            if (textView != null) {
                textView.setOnClickListener(new e(bVar));
            }
            TextView textView2 = this.f51704r;
            if (textView2 != null) {
                textView2.setOnClickListener(new f(bVar));
            }
        }

        private void m(TextView textView, g gVar, String str) {
            if (TextUtils.isEmpty(str)) {
                textView.setVisibility(8);
                return;
            }
            try {
                textView.setGravity(t.y(gVar.f51732d));
                int i10 = gVar.f51733e;
                if (i10 > 0) {
                    textView.setTextSize(i10);
                }
                try {
                    if (!TextUtils.isEmpty(gVar.f51729a)) {
                        if (gVar.f51729a.endsWith(".ttf")) {
                            textView.setTypeface(Typeface.createFromAsset(b.this.f51687d.getAssets(), gVar.f51729a));
                        } else {
                            textView.setTypeface(Typeface.create(gVar.f51729a, 0));
                        }
                    }
                } catch (Exception unused) {
                }
                if (!TextUtils.isEmpty(gVar.f51730b)) {
                    textView.setTypeface(textView.getTypeface(), b.f(gVar.f51730b));
                }
                if (!TextUtils.isEmpty(gVar.f51731c)) {
                    textView.setTextColor(t.n(gVar.f51731c, -16777216));
                }
                vf.c.m(textView, gVar.f51734f);
            } catch (Exception unused2) {
            }
            textView.setText(str);
            textView.setVisibility(0);
        }

        @Override // sg.b.f
        /* renamed from: e */
        public void bindView(b bVar, List list) {
            l lVar;
            int i10;
            n nVar;
            r5.a aVar;
            try {
                TextView textView = this.f51706t;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                if (this.f51691e != null) {
                    f(bVar);
                }
                if (this.f51704r != null) {
                    l lVar2 = bVar.f51684a;
                    if (lVar2 != null && (aVar = lVar2.E) != null && !TextUtils.isEmpty(aVar.f51681b)) {
                        this.f51704r.setVisibility(0);
                        this.f51704r.setText(bVar.f51684a.E.f51681b);
                    }
                    this.f51704r.setVisibility(8);
                }
                IconicsImageView iconicsImageView = this.f51693g;
                if (iconicsImageView != null) {
                    iconicsImageView.setVisibility(8);
                }
                i(this.f51694h, bVar, this.f51689c);
                TextView textView2 = this.f51705s;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                l(bVar);
                if (this.f51695i != null) {
                    if (TextUtils.isEmpty(bVar.f51685b.f51766f) && TextUtils.isEmpty(bVar.f51685b.f51767g)) {
                        this.f51695i.setVisibility(8);
                    } else {
                        this.f51695i.setVisibility(0);
                    }
                }
                TextView textView3 = this.f51701o;
                if (textView3 != null) {
                    m(textView3, bVar.f51684a.H, bVar.f51685b.f51767g);
                }
                TextView textView4 = this.f51702p;
                if (textView4 != null) {
                    m(textView4, bVar.f51684a.I, bVar.f51685b.f51768h);
                }
                TextView textView5 = this.f51700n;
                if (textView5 != null && (nVar = bVar.f51685b) != null) {
                    m(textView5, bVar.f51684a.G, nVar.f51766f);
                }
                if (this.f51690d != null) {
                    k(bVar);
                }
                if (this.f51688b != null) {
                    l lVar3 = bVar.f51684a;
                    if (lVar3 != null && !TextUtils.isEmpty(lVar3.f51739e)) {
                        try {
                            this.f51688b.setVisibility(0);
                            com.bumptech.glide.b.u(b.this.f51687d).u(bVar.f51684a.f51739e).g(com.bumptech.glide.load.engine.i.f9680a).I0(this.f51688b);
                        } catch (Exception unused) {
                            this.f51688b.setVisibility(8);
                        }
                    } else {
                        this.f51688b.setVisibility(8);
                    }
                }
                MaterialCardView materialCardView = this.f51692f;
                if (materialCardView != null && (lVar = bVar.f51684a) != null && (i10 = lVar.K) > 0) {
                    materialCardView.setRadius(q3.c(i10));
                }
            } catch (Exception e10) {
                o6.a.h(e10);
                View view = this.f51707u;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        }

        @Override // sg.b.f
        /* renamed from: n */
        public void unbindView(b bVar) {
        }
    }
}
