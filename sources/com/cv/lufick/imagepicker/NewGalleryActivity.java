package com.cv.lufick.imagepicker;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.helper.FastScroller;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.ironsource.mediationsdk.demandOnly.e;
import com.mikepenz.iconics.view.IconicsImageView;
import g5.ha;
import g5.ka;
import h8.i;
import h8.k;
import h8.l;
import h8.m;
import h8.n;
import h8.o;
import h8.p;
import h8.q;
import h8.t;
import h8.u;
import h8.v;
import h8.w;
import h8.x;
import h8.z;
import i8.d;
import i8.e;
import j8.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import yj.s;
/* compiled from: NewGalleryActivity.kt */
/* loaded from: classes2.dex */
public final class NewGalleryActivity extends com.cv.lufick.common.activity.b implements View.OnClickListener {

    /* renamed from: y */
    public static final a f14978y = new a(null);

    /* renamed from: a */
    public TextView f14979a;

    /* renamed from: b */
    public TextView f14980b;

    /* renamed from: c */
    public Activity f14981c;

    /* renamed from: d */
    public i8.b f14982d;

    /* renamed from: e */
    public RecyclerView f14983e;

    /* renamed from: f */
    public RecyclerView f14984f;

    /* renamed from: g */
    public LinearLayout f14985g;

    /* renamed from: h */
    public LinearLayout f14986h;

    /* renamed from: i */
    public View f14987i;

    /* renamed from: j */
    public View f14988j;

    /* renamed from: k */
    public IconicsImageView f14989k;

    /* renamed from: l */
    public ProgressBar f14990l;

    /* renamed from: m */
    private j8.b f14991m;

    /* renamed from: n */
    private hg.a f14992n;

    /* renamed from: o */
    public SharedPreferences f14993o;

    /* renamed from: p */
    public FastScroller f14994p;

    /* renamed from: q */
    public i8.c f14995q = new i8.c(null, 0, q3.e(R.string.all_media));

    /* renamed from: r */
    public HashMap<Long, i8.c> f14996r = new HashMap<>();

    /* renamed from: s */
    public ug.a<i8.d> f14997s = new ug.a<>();

    /* renamed from: t */
    private ug.a<i8.e> f14998t = new ug.a<>();

    /* renamed from: u */
    private int f14999u;

    /* renamed from: v */
    private boolean f15000v;

    /* renamed from: w */
    private long f15001w;

    /* renamed from: x */
    public final androidx.activity.result.c<Intent> f15002x;

    /* compiled from: NewGalleryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class ImageSourceType {
        private static final /* synthetic */ dk.a $ENTRIES;
        private static final /* synthetic */ ImageSourceType[] $VALUES;
        public static final ImageSourceType GALLERY_IMAGE = new ImageSourceType("GALLERY_IMAGE", 0);
        public static final ImageSourceType SELECTED_IMAGE = new ImageSourceType("SELECTED_IMAGE", 1);

        private static final /* synthetic */ ImageSourceType[] $values() {
            return new ImageSourceType[]{GALLERY_IMAGE, SELECTED_IMAGE};
        }

        static {
            ImageSourceType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = dk.b.a($values);
        }

        private ImageSourceType(String str, int i10) {
            super(str, i10);
        }

        public static dk.a<ImageSourceType> getEntries() {
            return $ENTRIES;
        }

        public static ImageSourceType valueOf(String str) {
            return (ImageSourceType) Enum.valueOf(ImageSourceType.class, str);
        }

        public static ImageSourceType[] values() {
            return (ImageSourceType[]) $VALUES.clone();
        }
    }

    /* compiled from: NewGalleryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        public final ArrayList<Uri> a(Intent intent) {
            ArrayList<Uri> parcelableArrayListExtra;
            if (intent == null) {
                return new ArrayList<>();
            }
            if (Build.VERSION.SDK_INT >= 33) {
                parcelableArrayListExtra = intent.getParcelableArrayListExtra("EXTRA_SELECTION", Uri.class);
                return parcelableArrayListExtra;
            }
            return intent.getParcelableArrayListExtra("EXTRA_SELECTION");
        }
    }

    /* compiled from: NewGalleryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends androidx.activity.h {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b() {
            super(true);
            NewGalleryActivity.this = r1;
        }

        @Override // androidx.activity.h
        public void handleOnBackPressed() {
            NewGalleryActivity.this.u1();
        }
    }

    /* compiled from: NewGalleryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c<TTaskResult, TContinuationResult> implements m2.d {

        /* renamed from: a */
        final /* synthetic */ View f15004a;

        /* renamed from: b */
        final /* synthetic */ NewGalleryActivity f15005b;

        c(View view, NewGalleryActivity newGalleryActivity) {
            this.f15004a = view;
            this.f15005b = newGalleryActivity;
        }

        @Override // m2.d
        /* renamed from: b */
        public final Void a(m2.e<ArrayList<Uri>> eVar) {
            ka.a(this.f15004a);
            if (!eVar.m()) {
                ArrayList<Uri> j10 = eVar.j();
                if (j10 != null && j10.size() != 0) {
                    Intent intent = new Intent();
                    intent.putExtra("EXTRA_SELECTION", j10);
                    this.f15005b.setResult(-1, intent);
                    this.f15005b.finish();
                    return null;
                }
                Toast.makeText(this.f15005b, q3.e(R.string.please_select_at_least_one_image), 0).show();
                return null;
            }
            Toast.makeText(this.f15005b.n0(), o6.a.h(eVar.i()), 0).show();
            return null;
        }
    }

    /* compiled from: NewGalleryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d extends xg.a<i8.d> {
        d() {
            NewGalleryActivity.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 viewHolder) {
            r.g(viewHolder, "viewHolder");
            if (viewHolder instanceof d.a) {
                return ((d.a) viewHolder).e();
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View v10, int i10, sg.b<i8.d> fastAdapter, i8.d item) {
            r.g(v10, "v");
            r.g(fastAdapter, "fastAdapter");
            r.g(item, "item");
            NewGalleryActivity.this.G0(item, i10);
        }
    }

    /* compiled from: NewGalleryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e extends xg.a<i8.d> {
        e() {
            NewGalleryActivity.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 viewHolder) {
            r.g(viewHolder, "viewHolder");
            if (viewHolder instanceof d.a) {
                return ((d.a) viewHolder).d();
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View v10, int i10, sg.b<i8.d> fastAdapter, i8.d item) {
            r.g(v10, "v");
            r.g(fastAdapter, "fastAdapter");
            r.g(item, "item");
            NewGalleryActivity.this.T0(i10, ImageSourceType.GALLERY_IMAGE);
        }
    }

    /* compiled from: NewGalleryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f extends xg.a<i8.e> {
        f() {
            NewGalleryActivity.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 viewHolder) {
            r.g(viewHolder, "viewHolder");
            if (viewHolder instanceof e.a) {
                return ((e.a) viewHolder).d();
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View v10, int i10, sg.b<i8.e> fastAdapter, i8.e item) {
            r.g(v10, "v");
            r.g(fastAdapter, "fastAdapter");
            r.g(item, "item");
            NewGalleryActivity.this.W0(i10);
        }
    }

    /* compiled from: NewGalleryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class g extends xg.e<i8.d> {
        g() {
            NewGalleryActivity.this = r1;
        }

        @Override // xg.e, xg.c
        public View a(RecyclerView.e0 viewHolder) {
            r.g(viewHolder, "viewHolder");
            if (viewHolder instanceof d.a) {
                return ((d.a) viewHolder).e();
            }
            return null;
        }

        @Override // xg.e
        /* renamed from: d */
        public boolean c(View v10, int i10, sg.b<i8.d> fastAdapter, i8.d item) {
            r.g(v10, "v");
            r.g(fastAdapter, "fastAdapter");
            r.g(item, "item");
            NewGalleryActivity.this.G0(item, i10);
            NewGalleryActivity.this.x1(i10);
            return true;
        }
    }

    public NewGalleryActivity() {
        androidx.activity.result.c<Intent> registerForActivityResult = registerForActivityResult(new f.e(), new w(this));
        r.f(registerForActivityResult, "registerForActivityResult(...)");
        this.f15002x = registerForActivityResult;
    }

    private final m2.e<ArrayList<Uri>> D0() {
        m2.e<ArrayList<Uri>> d10 = m2.e.d(new x(this));
        r.f(d10, "callInBackground(...)");
        return d10;
    }

    public static final ArrayList E0(NewGalleryActivity newGalleryActivity) {
        int t10;
        List<i8.e> I0 = newGalleryActivity.f14998t.I0();
        r.f(I0, "getAdapterItems(...)");
        ArrayList<i8.e> arrayList = new ArrayList();
        for (Object obj : I0) {
            if (w4.e(((i8.e) obj).f(), newGalleryActivity, null)) {
                arrayList.add(obj);
            }
        }
        t10 = s.t(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(t10);
        for (i8.e eVar : arrayList) {
            arrayList2.add(eVar.f());
        }
        return arrayList2;
    }

    private final void F0(int i10, int i11, boolean z10) {
        if (i10 > i11) {
            return;
        }
        while (true) {
            Uri h10 = this.f14997s.G0(i10).h();
            List<i8.e> I0 = this.f14998t.I0();
            r.f(I0, "getAdapterItems(...)");
            Iterator<i8.e> it2 = I0.iterator();
            int i12 = 0;
            while (true) {
                if (it2.hasNext()) {
                    if (r.b(it2.next().f(), h10)) {
                        break;
                    }
                    i12++;
                } else {
                    i12 = -1;
                    break;
                }
            }
            if (!k0(i12) && z10) {
                j0(h10, i10);
            } else if (!z10) {
                X0(h10);
            }
            this.f14997s.U(i10);
            if (i10 != i11) {
                i10++;
            } else {
                return;
            }
        }
    }

    public final void G0(i8.d dVar, int i10) {
        Uri h10 = dVar.h();
        List<i8.e> I0 = this.f14998t.I0();
        r.f(I0, "getAdapterItems(...)");
        Iterator<i8.e> it2 = I0.iterator();
        int i11 = 0;
        while (true) {
            if (it2.hasNext()) {
                if (r.b(it2.next().f(), h10)) {
                    break;
                }
                i11++;
            } else {
                i11 = -1;
                break;
            }
        }
        if (i11 != -1) {
            X0(h10);
        } else {
            j0(h10, i10);
            this.f14997s.U(i10);
        }
        s0().t1(this.f14998t.I0().size() - 1);
    }

    private final void H0(Bundle bundle) {
        int intExtra;
        Z0(this);
        f1(new i8.b(this));
        if (Build.VERSION.SDK_INT <= 29) {
            intExtra = getIntent().getIntExtra("MAX_IMAGE_SELECTION", 2200);
        } else {
            intExtra = getIntent().getIntExtra("MAX_IMAGE_SELECTION", e.b.f25543p);
        }
        this.f14999u = intExtra;
        h1((RecyclerView) findViewById(R.id.selectedImagesList));
        g1((RecyclerView) findViewById(R.id.BucketImage_list));
        q1((TextView) findViewById(R.id.toolbar_text));
        j1((TextView) findViewById(R.id.numImages));
        m1((LinearLayout) findViewById(R.id.bucket_empty_view));
        setMainGalleryLayout(findViewById(R.id.linearLayout2));
        setSelectedImagesLayout(findViewById(R.id.materialCardView));
        o1((LinearLayout) findViewById(R.id.toolbar_text_parent));
        p1((IconicsImageView) findViewById(R.id.dropdown_icon));
        e1((FastScroller) findViewById(R.id.fastscroll));
        l1((ProgressBar) findViewById(R.id.loader_bar));
        View findViewById = findViewById(R.id.loading_progress_layout);
        r.f(findViewById, "findViewById(...)");
        View findViewById2 = findViewById(R.id.toolbar);
        r.f(findViewById2, "findViewById(...)");
        Toolbar toolbar = (Toolbar) findViewById2;
        View findViewById3 = findViewById(R.id.btnSelected);
        r.f(findViewById3, "findViewById(...)");
        View findViewById4 = findViewById(R.id.sys_gallery_button);
        r.f(findViewById4, "findViewById(...)");
        Button button = (Button) findViewById4;
        View findViewById5 = findViewById(R.id.permission_button);
        r.f(findViewById5, "findViewById(...)");
        Button button2 = (Button) findViewById5;
        n1(getSharedPreferences("my_shared_prefs", 0));
        toolbar.setTitle("");
        setSupportActionBar(toolbar);
        r1(bundle);
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.s(true);
        }
        this.f14991m = new j8.b();
        k1(getResources().getConfiguration().orientation);
        this.f14992n = new hg.a().t(new q(this));
        RecyclerView r02 = r0();
        hg.a aVar = this.f14992n;
        if (aVar == null) {
            r.x("mDragSelectTouchListener");
            aVar = null;
        }
        r02.k(aVar);
        getOnBackPressedDispatcher().b(this, new b());
        button2.setBackgroundTintList(ColorStateList.valueOf(com.lufick.globalappsmodule.theme.b.f30219c));
        button.setOnClickListener(new h8.r(this));
        if (!getPermissionHelper().e(new h8.s(this, bundle), false)) {
            button2.setOnClickListener(new t(this, bundle));
        }
        p0().p(r0(), 1);
        p0().o();
        toolbar.setNavigationOnClickListener(new u(this));
        findViewById3.setOnClickListener(new v(findViewById, this));
    }

    public static final void I0(NewGalleryActivity newGalleryActivity, int i10, int i11, boolean z10) {
        newGalleryActivity.F0(i10, i11, z10);
    }

    public static final void J0(NewGalleryActivity newGalleryActivity, View view) {
        newGalleryActivity.U0();
    }

    public static final void K0(NewGalleryActivity newGalleryActivity, Bundle bundle) {
        newGalleryActivity.Q0(bundle);
    }

    public static final void L0(NewGalleryActivity newGalleryActivity, Bundle bundle, View view) {
        newGalleryActivity.getPermissionHelper().e(new n(newGalleryActivity, bundle), true);
    }

    public static final void M0(NewGalleryActivity newGalleryActivity, Bundle bundle) {
        newGalleryActivity.Q0(bundle);
    }

    public static final void N0(NewGalleryActivity newGalleryActivity, View view) {
        newGalleryActivity.u1();
    }

    public static final void O0(View view, NewGalleryActivity newGalleryActivity, View view2) {
        ka.b(view);
        newGalleryActivity.D0().g(new c(view, newGalleryActivity), m2.e.f48664k);
    }

    private final void Q0(Bundle bundle) {
        w0().setVisibility(8);
        v0().setVisibility(0);
        y0().setVisibility(0);
        u0().setVisibility(0);
        z1(bundle);
        r1(bundle);
    }

    private final void R0(Bundle bundle) {
        if (!this.f15000v) {
            this.f15000v = true;
            q0().f(bundle);
            new Handler(Looper.getMainLooper()).postDelayed(new o(this), 1000L);
        }
    }

    public static final void S0(NewGalleryActivity newGalleryActivity) {
        newGalleryActivity.f15000v = false;
    }

    public final void T0(int i10, ImageSourceType imageSourceType) {
        Activity n02 = n0();
        r.e(n02, "null cannot be cast to non-null type com.cv.lufick.imagepicker.NewGalleryActivity");
        new com.cv.lufick.imagepicker.a((NewGalleryActivity) n02, i10, imageSourceType).show(getSupportFragmentManager(), "fullscreen_dialog");
    }

    private final void U0() {
        int d10 = ha.d();
        boolean z10 = z0().getBoolean("KEY_NEVER_REMIND", false);
        if (!w4.d1() && !z10 && !ha.i()) {
            if (d10 < 2) {
                com.cv.lufick.common.helper.c.d().f().l(ha.f43137b, d10 + 1);
                ha.k(this);
                return;
            }
            ha.j(this);
            return;
        }
        ha.k(this);
    }

    private final boolean X0(Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            List<i8.e> I0 = this.f14998t.I0();
            r.f(I0, "getAdapterItems(...)");
            Iterator<i8.e> it2 = I0.iterator();
            int i10 = 0;
            while (true) {
                if (it2.hasNext()) {
                    if (r.b(it2.next().f(), uri)) {
                        break;
                    }
                    i10++;
                } else {
                    i10 = -1;
                    break;
                }
            }
            W0(i10);
        } catch (Exception e10) {
            Toast.makeText(this, o6.a.h(e10), 0).show();
        }
        return false;
    }

    public final void Y0(Bundle bundle) {
        try {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("SELECTED_IMAGE_PATH_LIST");
            if (stringArrayList != null && stringArrayList.size() > 0) {
                int size = stringArrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Uri parse = Uri.parse(stringArrayList.get(i10));
                    r.f(parse, "parse(...)");
                    j0(parse, i10);
                }
            }
            this.f15001w = bundle.getLong("SELECTED_IMAGE_BUCKET_ID", 0L);
            C0().setText(bundle.getString("SELECTED_IMAGE_BUCKET_TITLE", ""));
            this.f14997s.F0(String.valueOf(this.f15001w));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private final void a1() {
        r0().setAdapter(this.f14997s);
        i1();
        s0().setLayoutManager(new LinearLayoutManager(this, 0, false));
        s0().setAdapter(this.f14998t);
        this.f14997s.n0(new d());
        this.f14997s.n0(new e());
        this.f14998t.r0(new h8.h(this));
        this.f14998t.s0(new p(this));
        this.f14998t.n0(new f());
        this.f14997s.n0(new g());
    }

    public static final boolean b1(NewGalleryActivity newGalleryActivity, View view, sg.c cVar, i8.e eVar, int i10) {
        if (!newGalleryActivity.P0()) {
            newGalleryActivity.T0(i10, ImageSourceType.SELECTED_IMAGE);
            return true;
        }
        return false;
    }

    public static final boolean c1(NewGalleryActivity newGalleryActivity, View view, sg.c cVar, i8.e eVar, int i10) {
        if (!newGalleryActivity.P0()) {
            newGalleryActivity.T0(i10, ImageSourceType.SELECTED_IMAGE);
            return true;
        }
        return false;
    }

    private final void i1() {
        r0().setLayoutManager(new GridLayoutManager(this, GalleryActivity.T()));
        r0().setItemAnimator(new androidx.recyclerview.widget.g());
    }

    private final boolean k0(int i10) {
        if (i10 != -1) {
            return true;
        }
        return false;
    }

    private final void k1(int i10) {
        View findViewById = findViewById(R.id.permission_view_child);
        r.f(findViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) findViewById;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        r.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (i10 != 1) {
            if (i10 == 2) {
                marginLayoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.margin_start));
                linearLayout.setLayoutParams(marginLayoutParams);
                w0().setOrientation(0);
                return;
            }
            return;
        }
        marginLayoutParams.setMarginStart(0);
        linearLayout.setLayoutParams(marginLayoutParams);
        w0().setOrientation(1);
    }

    public static final void l0(NewGalleryActivity newGalleryActivity, androidx.activity.result.a aVar) {
        ClipData clipData;
        List<i8.e> I0;
        int t10;
        Uri data;
        if (aVar.e() == -1) {
            try {
                ArrayList<Uri> arrayList = new ArrayList<>();
                Intent a10 = aVar.a();
                if (a10 != null && (data = a10.getData()) != null) {
                    arrayList.add(data);
                }
                if (a10 != null) {
                    clipData = a10.getClipData();
                } else {
                    clipData = null;
                }
                if (clipData != null) {
                    int itemCount = clipData.getItemCount();
                    for (int i10 = 0; i10 < itemCount; i10++) {
                        arrayList.add(clipData.getItemAt(i10).getUri());
                    }
                }
                if (Build.VERSION.SDK_INT <= 29 && arrayList.size() > 1300) {
                    Toast.makeText(newGalleryActivity, q3.e(R.string.device_not_support_large_selection), 0).show();
                    return;
                }
                r.f(newGalleryActivity.f14998t.I0(), "getAdapterItems(...)");
                if (!I0.isEmpty()) {
                    List<i8.e> I02 = newGalleryActivity.f14998t.I0();
                    r.f(I02, "getAdapterItems(...)");
                    List<i8.e> list = I02;
                    t10 = s.t(list, 10);
                    ArrayList arrayList2 = new ArrayList(t10);
                    for (i8.e eVar : list) {
                        arrayList2.add(eVar.f());
                    }
                    arrayList.addAll(arrayList2);
                }
                if ((!arrayList.isEmpty()) && arrayList.size() <= newGalleryActivity.f14999u) {
                    newGalleryActivity.y1(arrayList);
                } else {
                    new MaterialDialog.e(newGalleryActivity).u(R.drawable.confirmation_alert).D().T(q3.e(R.string.max_selection_reached)).m(newGalleryActivity.getString(R.string.max_selection_message, Integer.valueOf(newGalleryActivity.f14999u))).f(false).M(q3.e(R.string.f11025ok)).K(new k()).P();
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public static final void m0(MaterialDialog dialog, DialogAction dialogAction) {
        r.g(dialog, "dialog");
        dialog.dismiss();
    }

    public static final void t1(NewGalleryActivity newGalleryActivity, Bundle bundle, View view) {
        newGalleryActivity.R0(bundle);
    }

    public final void u1() {
        if (this.f14998t.I0().size() > 0) {
            new MaterialDialog.e(this).m(q3.e(R.string.confirm_discard_images_exit)).f(true).M(q3.e(R.string.exit)).K(new i(this)).F(q3.e(R.string.cancel)).I(new h8.j()).P();
        } else {
            n0().finish();
        }
    }

    public static final void v1(NewGalleryActivity newGalleryActivity, MaterialDialog materialDialog, DialogAction dialogAction) {
        newGalleryActivity.n0().finish();
    }

    public static final void w1(MaterialDialog dialog, DialogAction dialogAction) {
        r.g(dialog, "dialog");
        dialog.dismiss();
    }

    public final void x1(int i10) {
        hg.a aVar = this.f14992n;
        hg.a aVar2 = null;
        if (aVar == null) {
            r.x("mDragSelectTouchListener");
            aVar = null;
        }
        aVar.n(true);
        hg.a aVar3 = this.f14992n;
        if (aVar3 == null) {
            r.x("mDragSelectTouchListener");
        } else {
            aVar2 = aVar3;
        }
        aVar2.p(i10);
    }

    private final void y1(ArrayList<Uri> arrayList) {
        Intent intent = new Intent();
        intent.putExtra("EXTRA_SELECTION", arrayList);
        setResult(-1, intent);
        e0.J(arrayList);
        finish();
    }

    private final void z1(Bundle bundle) {
        j8.b bVar = this.f14991m;
        j8.b bVar2 = null;
        if (bVar == null) {
            r.x("mMediaLoader");
            bVar = null;
        }
        bVar.e(this, new h(bundle));
        j8.b bVar3 = this.f14991m;
        if (bVar3 == null) {
            r.x("mMediaLoader");
        } else {
            bVar2 = bVar3;
        }
        bVar2.d(0L);
    }

    public final LinearLayout A0() {
        LinearLayout linearLayout = this.f14985g;
        if (linearLayout != null) {
            return linearLayout;
        }
        r.x("toolbarBSButton");
        return null;
    }

    public final IconicsImageView B0() {
        IconicsImageView iconicsImageView = this.f14989k;
        if (iconicsImageView != null) {
            return iconicsImageView;
        }
        r.x("toolbarDropDownIcon");
        return null;
    }

    public final TextView C0() {
        TextView textView = this.f14980b;
        if (textView != null) {
            return textView;
        }
        r.x("toolbarText");
        return null;
    }

    public final boolean P0() {
        Fragment k02 = getSupportFragmentManager().k0("fullscreen_dialog");
        if (k02 != null && k02.isAdded()) {
            return true;
        }
        return false;
    }

    public final void V0() {
        try {
            this.f14997s.T();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public final void W0(int i10) {
        if (i10 >= 0) {
            try {
                this.f14998t.M0(i10);
            } catch (Exception e10) {
                o6.a.h(e10);
                return;
            }
        }
        t0().setText(getString(R.string.image_count_placeholder, Integer.valueOf(this.f14998t.I0().size())));
        V0();
    }

    public final void Z0(Activity activity) {
        r.g(activity, "<set-?>");
        this.f14981c = activity;
    }

    public final void d1(long j10) {
        this.f15001w = j10;
    }

    public final void e1(FastScroller fastScroller) {
        r.g(fastScroller, "<set-?>");
        this.f14994p = fastScroller;
    }

    public final void f1(i8.b bVar) {
        r.g(bVar, "<set-?>");
        this.f14982d = bVar;
    }

    public final void g1(RecyclerView recyclerView) {
        r.g(recyclerView, "<set-?>");
        this.f14983e = recyclerView;
    }

    public final void h1(RecyclerView recyclerView) {
        r.g(recyclerView, "<set-?>");
        this.f14984f = recyclerView;
    }

    public final void j0(Uri data, int i10) {
        r.g(data, "data");
        if (this.f14998t.I0().size() < this.f14999u) {
            this.f14998t.D0(new i8.e(data));
            ug.a<i8.e> aVar = this.f14998t;
            aVar.notifyItemInserted(aVar.I0().size());
            int size = this.f14998t.I0().size();
            s0().t1(size - 1);
            t0().setText(getString(R.string.image_count_placeholder, Integer.valueOf(size)));
            return;
        }
        Toast.makeText(this, q3.e(R.string.max_selection_reached), 0).show();
    }

    public final void j1(TextView textView) {
        r.g(textView, "<set-?>");
        this.f14979a = textView;
    }

    public final void l1(ProgressBar progressBar) {
        r.g(progressBar, "<set-?>");
        this.f14990l = progressBar;
    }

    public final void m1(LinearLayout linearLayout) {
        r.g(linearLayout, "<set-?>");
        this.f14986h = linearLayout;
    }

    public final Activity n0() {
        Activity activity = this.f14981c;
        if (activity != null) {
            return activity;
        }
        r.x("activity");
        return null;
    }

    public final void n1(SharedPreferences sharedPreferences) {
        r.g(sharedPreferences, "<set-?>");
        this.f14993o = sharedPreferences;
    }

    public final long o0() {
        return this.f15001w;
    }

    public final void o1(LinearLayout linearLayout) {
        r.g(linearLayout, "<set-?>");
        this.f14985g = linearLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        r.g(v10, "v");
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        r.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        i1();
        k1(newConfig.orientation);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_new_gallery);
        H0(bundle);
        a1();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        r.g(menu, "menu");
        ih.b.a(getMenuInflater(), this, R.menu.gallery_new_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j8.b bVar = this.f14991m;
        if (bVar == null) {
            r.x("mMediaLoader");
            bVar = null;
        }
        bVar.f();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        r.g(item, "item");
        if (item.getItemId() == R.id.system_gallery) {
            U0();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        int t10;
        r.g(outState, "outState");
        super.onSaveInstanceState(outState);
        try {
            ArrayList<String> arrayList = new ArrayList<>();
            List<i8.e> I0 = this.f14998t.I0();
            r.f(I0, "getAdapterItems(...)");
            ArrayList<i8.e> arrayList2 = new ArrayList();
            for (Object obj : I0) {
                if (w4.e(((i8.e) obj).f(), this, null)) {
                    arrayList2.add(obj);
                }
            }
            t10 = s.t(arrayList2, 10);
            ArrayList arrayList3 = new ArrayList(t10);
            for (i8.e eVar : arrayList2) {
                arrayList3.add(eVar.f());
            }
            Iterator it2 = arrayList3.iterator();
            r.f(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                r.f(next, "next(...)");
                arrayList.add(((Uri) next).toString());
            }
            outState.putStringArrayList("SELECTED_IMAGE_PATH_LIST", arrayList);
            outState.putLong("SELECTED_IMAGE_BUCKET_ID", this.f15001w);
            outState.putString("SELECTED_IMAGE_BUCKET_TITLE", C0().getText().toString());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public final FastScroller p0() {
        FastScroller fastScroller = this.f14994p;
        if (fastScroller != null) {
            return fastScroller;
        }
        r.x("fastScroller");
        return null;
    }

    public final void p1(IconicsImageView iconicsImageView) {
        r.g(iconicsImageView, "<set-?>");
        this.f14989k = iconicsImageView;
    }

    public final i8.b q0() {
        i8.b bVar = this.f14982d;
        if (bVar != null) {
            return bVar;
        }
        r.x("galleryBSBucketHelper");
        return null;
    }

    public final void q1(TextView textView) {
        r.g(textView, "<set-?>");
        this.f14980b = textView;
    }

    public final RecyclerView r0() {
        RecyclerView recyclerView = this.f14983e;
        if (recyclerView != null) {
            return recyclerView;
        }
        r.x("galleryImageRecycleView");
        return null;
    }

    public final void r1(Bundle bundle) {
        String e10;
        try {
            if (getPermissionHelper().e(new l(), false)) {
                e10 = q3.e(R.string.all_media);
                B0().setVisibility(0);
                A0().setOnClickListener(new m(this, bundle));
            } else {
                e10 = q3.e(R.string.gallery_permission);
                B0().setVisibility(8);
            }
            if (!TextUtils.isEmpty(e10)) {
                C0().setText(e10);
            }
        } catch (Exception e11) {
            o6.a.h(e11);
        }
    }

    public final RecyclerView s0() {
        RecyclerView recyclerView = this.f14984f;
        if (recyclerView != null) {
            return recyclerView;
        }
        r.x("gallerySelectedRecycleView");
        return null;
    }

    public final void setMainGalleryLayout(View view) {
        r.g(view, "<set-?>");
        this.f14987i = view;
    }

    public final void setSelectedImagesLayout(View view) {
        r.g(view, "<set-?>");
        this.f14988j = view;
    }

    public final TextView t0() {
        TextView textView = this.f14979a;
        if (textView != null) {
            return textView;
        }
        r.x("imageCount");
        return null;
    }

    public final ProgressBar u0() {
        ProgressBar progressBar = this.f14990l;
        if (progressBar != null) {
            return progressBar;
        }
        r.x("loaderBar");
        return null;
    }

    public final View v0() {
        View view = this.f14987i;
        if (view != null) {
            return view;
        }
        r.x("mainGalleryLayout");
        return null;
    }

    public final LinearLayout w0() {
        LinearLayout linearLayout = this.f14986h;
        if (linearLayout != null) {
            return linearLayout;
        }
        r.x("permissionLayout");
        return null;
    }

    public final ug.a<i8.e> x0() {
        return this.f14998t;
    }

    public final View y0() {
        View view = this.f14988j;
        if (view != null) {
            return view;
        }
        r.x("selectedImagesLayout");
        return null;
    }

    public final SharedPreferences z0() {
        SharedPreferences sharedPreferences = this.f14993o;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        r.x("sharedPreferences");
        return null;
    }

    /* compiled from: NewGalleryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h implements b.a, xg.d<i8.d> {

        /* renamed from: b */
        final /* synthetic */ Bundle f15011b;

        h(Bundle bundle) {
            NewGalleryActivity.this = r1;
            this.f15011b = bundle;
        }

        public static final boolean c(i8.d dVar, CharSequence charSequence) {
            if (!r.b(charSequence, "0") && !TextUtils.equals(String.valueOf(dVar.g()), charSequence)) {
                return false;
            }
            return true;
        }

        @Override // j8.b.a
        public void i(Cursor cursor) {
            if (cursor == null) {
                NewGalleryActivity.this.u0().setVisibility(8);
            }
            if (cursor != null) {
                NewGalleryActivity newGalleryActivity = NewGalleryActivity.this;
                j8.b bVar = newGalleryActivity.f14991m;
                if (bVar == null) {
                    r.x("mMediaLoader");
                    bVar = null;
                }
                bVar.b(newGalleryActivity, cursor);
            }
            NewGalleryActivity.this.q0().c();
            NewGalleryActivity.this.f14997s.L0().b(new z());
            NewGalleryActivity.this.f14997s.L0().c(this);
            Bundle bundle = this.f15011b;
            if (bundle != null) {
                NewGalleryActivity.this.Y0(bundle);
            }
        }

        @Override // xg.d
        public void A() {
        }

        @Override // j8.b.a
        public void b(Cursor cursor) {
        }

        @Override // xg.d
        public void g(CharSequence charSequence, List<i8.d> list) {
        }
    }

    public static final void s1() {
    }
}
