package zendesk.belvedere;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.spectrum.image.ImageSize;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import zendesk.belvedere.FixedWidthImageView;
import zendesk.belvedere.SelectableView;
import zendesk.belvedere.f;
/* compiled from: ImageStreamItems.java */
/* loaded from: classes5.dex */
class i {

    /* renamed from: a  reason: collision with root package name */
    private static final int f55951a = zendesk.belvedere.ui.R$drawable.belvedere_ic_camera_black;

    /* renamed from: b  reason: collision with root package name */
    private static final int f55952b = zendesk.belvedere.ui.R$layout.belvedere_stream_list_item_square_static;

    /* compiled from: ImageStreamItems.java */
    /* loaded from: classes5.dex */
    static class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f.b f55953a;

        a(f.b bVar) {
            this.f55953a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f55953a.b();
        }
    }

    /* compiled from: ImageStreamItems.java */
    /* loaded from: classes5.dex */
    static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        private final int f55954a;

        /* renamed from: c  reason: collision with root package name */
        private final t f55956c;

        /* renamed from: b  reason: collision with root package name */
        private final long f55955b = UUID.randomUUID().hashCode();

        /* renamed from: d  reason: collision with root package name */
        private boolean f55957d = false;

        b(int i10, t tVar) {
            this.f55954a = i10;
            this.f55956c = tVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract void a(View view);

        /* JADX INFO: Access modifiers changed from: package-private */
        public long b() {
            return this.f55955b;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int c() {
            return this.f55954a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public t d() {
            return this.f55956c;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean e() {
            return this.f55957d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void f(boolean z10) {
            this.f55957d = z10;
        }
    }

    /* compiled from: ImageStreamItems.java */
    /* loaded from: classes5.dex */
    static class c extends b {

        /* renamed from: e  reason: collision with root package name */
        private final int f55958e;

        /* renamed from: f  reason: collision with root package name */
        private final View.OnClickListener f55959f;

        /* synthetic */ c(int i10, int i11, View.OnClickListener onClickListener, a aVar) {
            this(i10, i11, onClickListener);
        }

        @Override // zendesk.belvedere.i.b
        public void a(View view) {
            ((ImageView) view.findViewById(zendesk.belvedere.ui.R$id.list_item_static_image)).setImageResource(this.f55958e);
            view.findViewById(zendesk.belvedere.ui.R$id.list_item_static_click_area).setOnClickListener(this.f55959f);
        }

        private c(int i10, int i11, View.OnClickListener onClickListener) {
            super(i10, null);
            this.f55958e = i11;
            this.f55959f = onClickListener;
        }
    }

    /* compiled from: ImageStreamItems.java */
    /* loaded from: classes5.dex */
    static class d extends b {

        /* renamed from: e  reason: collision with root package name */
        private final t f55960e;

        /* renamed from: f  reason: collision with root package name */
        private final ResolveInfo f55961f;

        /* renamed from: g  reason: collision with root package name */
        private final f.b f55962g;

        /* compiled from: ImageStreamItems.java */
        /* loaded from: classes5.dex */
        class a implements SelectableView.c {
            a() {
            }

            @Override // zendesk.belvedere.SelectableView.c
            public boolean a(boolean z10) {
                return d.this.f55962g.a(d.this);
            }
        }

        d(f.b bVar, t tVar, Context context) {
            super(zendesk.belvedere.ui.R$layout.belvedere_stream_list_item_genric_file, tVar);
            this.f55960e = tVar;
            this.f55961f = h(tVar.i(), context);
            this.f55962g = bVar;
        }

        private ResolveInfo h(String str, Context context) {
            PackageManager packageManager = context.getPackageManager();
            t d10 = zendesk.belvedere.a.c(context).d("tmp", str);
            if (d10 == null) {
                return null;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(d10.m());
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, ImageSize.MAX_IMAGE_SIDE_DIMENSION);
            if (queryIntentActivities == null || queryIntentActivities.size() <= 0) {
                return null;
            }
            return queryIntentActivities.get(0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // zendesk.belvedere.i.b
        public void a(View view) {
            Context context = view.getContext();
            ImageView imageView = (ImageView) view.findViewById(zendesk.belvedere.ui.R$id.list_item_file_icon);
            TextView textView = (TextView) view.findViewById(zendesk.belvedere.ui.R$id.list_item_file_label);
            SelectableView selectableView = (SelectableView) view.findViewById(zendesk.belvedere.ui.R$id.list_item_file_holder);
            selectableView.h(context.getString(zendesk.belvedere.ui.R$string.belvedere_stream_item_unselect_file_desc, this.f55960e.i()), context.getString(zendesk.belvedere.ui.R$string.belvedere_stream_item_select_file_desc, this.f55960e.i()));
            ((TextView) view.findViewById(zendesk.belvedere.ui.R$id.list_item_file_title)).setText(this.f55960e.i());
            if (this.f55961f != null) {
                PackageManager packageManager = context.getPackageManager();
                textView.setText(this.f55961f.loadLabel(packageManager));
                imageView.setImageDrawable(this.f55961f.loadIcon(packageManager));
            } else {
                textView.setText(zendesk.belvedere.ui.R$string.belvedere_image_stream_unknown_app);
                imageView.setImageResource(17301651);
            }
            selectableView.setSelected(e());
            selectableView.setSelectionListener(new a());
        }
    }

    /* compiled from: ImageStreamItems.java */
    /* loaded from: classes5.dex */
    static class e extends b {

        /* renamed from: e  reason: collision with root package name */
        private final t f55964e;

        /* renamed from: f  reason: collision with root package name */
        private final f.b f55965f;

        /* renamed from: g  reason: collision with root package name */
        private FixedWidthImageView.b f55966g;

        /* compiled from: ImageStreamItems.java */
        /* loaded from: classes5.dex */
        class a implements FixedWidthImageView.c {
            a() {
            }

            @Override // zendesk.belvedere.FixedWidthImageView.c
            public void a(FixedWidthImageView.b bVar) {
                e.this.f55966g = bVar;
            }
        }

        /* compiled from: ImageStreamItems.java */
        /* loaded from: classes5.dex */
        class b implements SelectableView.c {
            b() {
            }

            @Override // zendesk.belvedere.SelectableView.c
            public boolean a(boolean z10) {
                return e.this.f55965f.a(e.this);
            }
        }

        e(f.b bVar, t tVar) {
            super(zendesk.belvedere.ui.R$layout.belvedere_stream_list_item, tVar);
            this.f55965f = bVar;
            this.f55964e = tVar;
        }

        @Override // zendesk.belvedere.i.b
        public void a(View view) {
            Context context = view.getContext();
            FixedWidthImageView fixedWidthImageView = (FixedWidthImageView) view.findViewById(zendesk.belvedere.ui.R$id.list_item_image);
            SelectableView selectableView = (SelectableView) view.findViewById(zendesk.belvedere.ui.R$id.list_item_selectable);
            selectableView.h(context.getString(zendesk.belvedere.ui.R$string.belvedere_stream_item_unselect_image_desc, this.f55964e.i()), context.getString(zendesk.belvedere.ui.R$string.belvedere_stream_item_select_image_desc, this.f55964e.i()));
            if (this.f55966g != null) {
                fixedWidthImageView.g(Picasso.get(), this.f55964e.j(), this.f55966g);
            } else {
                fixedWidthImageView.f(Picasso.get(), this.f55964e.j(), this.f55964e.n(), this.f55964e.g(), new a());
            }
            selectableView.setSelected(e());
            selectableView.setSelectionListener(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c a(f.b bVar) {
        return new c(f55952b, f55951a, new a(bVar), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<b> b(List<t> list, f.b bVar, Context context) {
        ArrayList arrayList = new ArrayList(list.size());
        for (t tVar : list) {
            if (tVar.h() != null && tVar.h().startsWith("image")) {
                arrayList.add(new e(bVar, tVar));
            } else {
                arrayList.add(new d(bVar, tVar, context));
            }
        }
        return arrayList;
    }
}
