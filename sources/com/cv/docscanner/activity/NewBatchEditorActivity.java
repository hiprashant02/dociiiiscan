package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import at.grabner.circleprogress.CircleProgressView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.model.FilterBatchModel;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.BottomItemsEnum;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.l1;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x1;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.misc.o0;
import com.cv.lufick.common.misc.r0;
import com.cv.lufick.common.model.q;
import com.cv.lufick.common.model.u;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.Chip;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import e5.p;
import g5.f8;
import g5.g3;
import g5.o5;
import g5.p7;
import g5.q7;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import r4.m2;
import r4.n2;
import r4.o2;
import r4.p2;
import r4.q2;
import r4.r2;
import r4.s2;
import r4.t2;
import r4.u2;
import r4.v2;
import s4.j;
import sg.d;
import xg.h;
/* loaded from: classes.dex */
public class NewBatchEditorActivity extends com.cv.lufick.common.activity.b implements o5 {

    /* renamed from: a */
    Activity f11255a;

    /* renamed from: b */
    public ViewPager f11256b;

    /* renamed from: c */
    RecyclerView f11257c;

    /* renamed from: d */
    Toolbar f11258d;

    /* renamed from: e */
    TextView f11259e;

    /* renamed from: f */
    MaterialCardView f11260f;

    /* renamed from: g */
    IconicsImageView f11261g;

    /* renamed from: h */
    CircleProgressView f11262h;

    /* renamed from: i */
    RelativeLayout f11263i;

    /* renamed from: j */
    LinearLayout f11264j;

    /* renamed from: k */
    LinearLayout f11265k;

    /* renamed from: l */
    Chip f11266l;

    /* renamed from: m */
    sg.b<u> f11267m;

    /* renamed from: n */
    public j f11268n;

    /* renamed from: o */
    public ArrayList<q7> f11269o;

    /* renamed from: p */
    public q f11270p;

    /* renamed from: q */
    public p f11271q;

    /* renamed from: r */
    public p7 f11272r;

    /* renamed from: x */
    View f11278x;

    /* renamed from: z */
    public g3 f11280z;

    /* renamed from: s */
    public boolean f11273s = false;

    /* renamed from: t */
    public boolean f11274t = false;

    /* renamed from: u */
    public int f11275u = 0;

    /* renamed from: v */
    public int f11276v = 0;

    /* renamed from: w */
    public boolean f11277w = true;

    /* renamed from: y */
    public int f11279y = -1;

    /* loaded from: classes.dex */
    public class b implements h<u> {
        b() {
            NewBatchEditorActivity.this = r1;
        }

        @Override // xg.h
        /* renamed from: a */
        public boolean k(View view, sg.c<u> cVar, u uVar, int i10) {
            NewBatchEditorActivity.this.X(uVar);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class c {

        /* renamed from: a */
        static final /* synthetic */ int[] f11283a;

        static {
            int[] iArr = new int[BottomItemsEnum.values().length];
            f11283a = iArr;
            try {
                iArr[BottomItemsEnum.CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11283a[BottomItemsEnum.COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11283a[BottomItemsEnum.ROTATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11283a[BottomItemsEnum.REARRANGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11283a[BottomItemsEnum.DELETE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        w4.i1();
    }

    private void B0() {
        new BatchPageAdjustmentActivity().show(getSupportFragmentManager().q(), "BatchPageAdjustmentActivity");
    }

    public void X(u uVar) {
        BottomItemsEnum bottomItemsEnum;
        if (this.f11272r.f43309b || (bottomItemsEnum = uVar.f13991a) == null) {
            return;
        }
        int i10 = c.f11283a[bottomItemsEnum.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 == 5) {
                            z0();
                        }
                    } else {
                        B0();
                    }
                } else {
                    r0();
                }
            } else {
                this.f11280z.S();
                this.f11280z.K();
            }
        } else {
            y0();
        }
        if (uVar.f13991a != BottomItemsEnum.COLOR) {
            this.f11280z.s(8, 8);
            a0();
        }
    }

    private void b0() {
        ArrayList<com.cv.lufick.common.model.p> arrayList = new ArrayList<>();
        this.f11273s = getIntent().getBooleanExtra("BATCH_MODE_AUTO_CROP", false);
        long[] longArrayExtra = getIntent().getLongArrayExtra("BATCH_MODE_FILE_LIST_IDS");
        if (longArrayExtra != null && longArrayExtra.length > 0) {
            for (long j10 : longArrayExtra) {
                com.cv.lufick.common.model.p O1 = CVDatabaseHandler.c2().O1(j10, false);
                if (O1 != null) {
                    arrayList.add(O1);
                }
            }
            this.f11270p = CVDatabaseHandler.c2().S1(arrayList.get(0).z());
        }
        this.f11269o = c0(arrayList);
    }

    private ArrayList<u> e0() {
        ArrayList<u> arrayList = new ArrayList<>();
        arrayList.add(new u(BottomItemsEnum.CROP, this).withSelectable(false));
        arrayList.add(new u(BottomItemsEnum.COLOR, this));
        arrayList.add(new u(BottomItemsEnum.ROTATE, this).withSelectable(false));
        arrayList.add(new u(BottomItemsEnum.REARRANGE, this).withSelectable(false));
        arrayList.add(new u(BottomItemsEnum.DELETE, this).withSelectable(false));
        return arrayList;
    }

    private void g0() {
        this.f11255a = this;
        this.f11256b = (ViewPager) findViewById(R.id.viewpager);
        this.f11257c = (RecyclerView) findViewById(R.id.option_list_recycler_view);
        this.f11258d = (Toolbar) findViewById(R.id.toolbar);
        this.f11259e = (TextView) findViewById(R.id.title_txt);
        this.f11261g = (IconicsImageView) findViewById(R.id.save_icon);
        this.f11262h = (CircleProgressView) findViewById(R.id.progress_bar);
        this.f11260f = (MaterialCardView) findViewById(R.id.save_layout);
        this.f11265k = (LinearLayout) findViewById(R.id.batch_edit_preview_parent);
        this.f11263i = (RelativeLayout) findViewById(R.id.doc_preview_layout);
        this.f11264j = (LinearLayout) findViewById(R.id.title_layout);
        this.f11266l = (Chip) findViewById(R.id.document_count_chip);
        this.f11278x = findViewById(R.id.batch_before_after);
        k3.g(this.f11262h);
        this.f11269o = new ArrayList<>();
        this.f11272r = new p7(this);
        this.f11268n = new j(this);
        this.f11280z = new g3(this);
        ((ImageView) findViewById(R.id.batch_before_after_icon)).setImageDrawable(k2.r(CommunityMaterial.Icon.cmd_compare, R.color.white));
    }

    public /* synthetic */ boolean h0(View view, MotionEvent motionEvent) {
        this.f11268n.b(this.f11256b.getCurrentItem(), motionEvent);
        return true;
    }

    public /* synthetic */ void i0() {
        v0();
        to.c.d().p(new o0());
        to.c.d().p(new r0());
    }

    public /* synthetic */ void j0(View view) {
        if (this.f11270p != null) {
            com.cv.lufick.common.helper.c.d().f().k("TOOLBAR_SUBTITLE", false);
            this.f11258d.setSubtitle("");
            l1.y(this.f11270p, this.f11255a, q3.e(R.string.rename), true, new r2(this));
        }
    }

    public /* synthetic */ void k0(View view) {
        this.f11272r.D();
    }

    public /* synthetic */ void l0(View view) {
        if (this.f11280z.f43048a.getVisibility() == 0 && this.f11280z.f43053f.getVisibility() == 0) {
            this.f11280z.s(8, 8);
            return;
        }
        Iterator<q7> it2 = this.f11269o.iterator();
        while (it2.hasNext()) {
            if (it2.next().m()) {
                x0();
                return;
            }
        }
        finish();
    }

    public /* synthetic */ void m0(androidx.appcompat.app.c cVar, View view) {
        cVar.dismiss();
        Z();
        finish();
    }

    public /* synthetic */ void o0(CheckBox checkBox, MaterialDialog materialDialog, DialogAction dialogAction) {
        w4.G0().k(AppMainActivity.N, checkBox.isChecked());
        materialDialog.dismiss();
        this.f11272r.j();
    }

    public /* synthetic */ void q0(boolean z10, int i10, int i11) {
        CircleProgressView circleProgressView = this.f11262h;
        if (circleProgressView != null) {
            if (z10) {
                circleProgressView.t(i10, 300L);
                this.f11262h.setMaxValue(i11);
                return;
            }
            circleProgressView.F();
        }
    }

    private void r0() {
        q7 q7Var = this.f11269o.get(this.f11256b.getCurrentItem());
        q7Var.f43355n.setPreviewRotation(r1);
        q7Var.f43356o.setPreviewRotation(r1);
        Y(q7Var);
        this.f11272r.F(false, null);
        this.f11280z.R();
    }

    private void s0() {
        tg.a aVar = new tg.a();
        this.f11267m = sg.b.l0(aVar);
        aVar.r(e0());
        this.f11257c.setAdapter(this.f11267m);
        this.f11257c.setLayoutManager(new LinearLayoutManager(com.cv.lufick.common.helper.c.d(), 0, false));
        this.f11267m.p0(false);
        this.f11267m.z0(true);
        this.f11267m.y0(true);
        this.f11267m.m0(true);
        this.f11267m.q0(new b());
    }

    private void setToolbar() {
        v0();
        setSupportActionBar(this.f11258d);
        getSupportActionBar().s(true);
        this.f11258d.setNavigationOnClickListener(new u2(this));
    }

    private void w0(Configuration configuration) {
        try {
            View findViewById = findViewById(R.id.filter_divider);
            if (configuration.orientation == 2) {
                findViewById.setVisibility(8);
                this.f11265k.setOrientation(0);
                this.f11263i.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
                this.f11280z.f43053f.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
                this.f11280z.f43048a.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
            } else {
                findViewById.setVisibility(0);
                this.f11265k.setOrientation(1);
                this.f11263i.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
                this.f11280z.f43053f.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 0.0f));
                this.f11280z.f43048a.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 0.0f));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void x0() {
        View inflate = this.f11255a.getLayoutInflater().inflate(R.layout.inflate_confirmation_dialog, (ViewGroup) null);
        androidx.appcompat.app.c w10 = new bb.b(this).u(q3.e(R.string.confirmation_navigation)).v(inflate).w();
        ((Button) inflate.findViewById(R.id.leave_btn)).setOnClickListener(new m2(this, w10));
        ((Button) inflate.findViewById(R.id.stay_btn)).setOnClickListener(new n2(w10));
    }

    private void y0() {
        this.f11271q = new p();
        this.f11271q.setArguments(new Bundle());
        this.f11271q.show(getSupportFragmentManager().q(), "NewBatchEditorCropDialog");
    }

    private void z0() {
        com.cv.lufick.common.model.p pVar = this.f11269o.get(this.f11256b.getCurrentItem()).f43344c;
        String str = q3.e(R.string.delete_confirm) + " \n " + pVar.K();
        View inflate = LayoutInflater.from(this.f11255a).inflate(R.layout.dialog_delete_folder_custom, (ViewGroup) null);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.checkbox_prompt);
        TextView textView = (TextView) inflate.findViewById(R.id.content_msg);
        TextView textView2 = (TextView) inflate.findViewById(R.id.note_tag);
        String e10 = q3.e(R.string.single_doc_will_be_removed_all_server);
        if (pVar.X()) {
            textView2.setVisibility(0);
            textView2.setText(e10);
        } else {
            textView2.setVisibility(8);
        }
        textView.setText(str);
        checkBox.setChecked(w4.G0().d(AppMainActivity.N, true));
        new MaterialDialog.e(this).T(q3.e(R.string.confirmation)).o(inflate, true).L(R.string.delete).K(new s2(this, checkBox)).E(R.string.cancel).I(new t2()).P();
    }

    public void A0() {
        this.f11260f.setVisibility(8);
        this.f11262h.setVisibility(0);
        this.f11267m.T();
        C0(false, 0, 0);
    }

    public void C0(boolean z10, int i10, int i11) {
        try {
            this.f11255a.runOnUiThread(new v2(this, z10, i10, i11));
        } catch (Exception e10) {
            Log.e("NewBatchEditorActivity", "Error:", e10);
        }
    }

    public void D0(ArrayList<com.cv.lufick.common.model.p> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            com.cv.lufick.common.model.p pVar = arrayList.get(i10);
            Iterator<q7> it2 = this.f11269o.iterator();
            while (it2.hasNext()) {
                q7 next = it2.next();
                if (next.f43344c.B() == pVar.B()) {
                    next.f43352k = i10;
                    arrayList2.add(next);
                }
            }
        }
        if (arrayList2.size() > 0) {
            this.f11269o.clear();
            this.f11269o.addAll(arrayList2);
            this.f11268n.notifyDataSetChanged();
        }
    }

    public void Y(q7 q7Var) {
        try {
            String l10 = q7Var.l();
            Iterator<FilterBatchModel> it2 = d0().iterator();
            while (it2.hasNext()) {
                File file = new File(x3.w(com.cv.lufick.common.helper.c.d()), it2.next().colorOptionEnum.getName() + "_thumb_filter_" + new File(l10).getName());
                if (file.exists()) {
                    file.delete();
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void Z() {
        try {
            Iterator<q7> it2 = this.f11269o.iterator();
            while (it2.hasNext()) {
                q7 next = it2.next();
                File file = new File(next.h());
                if (file.exists() && x1.e(file)) {
                    file.delete();
                }
                File file2 = new File(next.j());
                if (file2.exists() && x1.e(file2)) {
                    file2.delete();
                }
            }
            this.f11269o.clear();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void a0() {
        try {
            d A = this.f11267m.A(yg.a.class);
            if (A instanceof yg.a) {
                ((yg.a) A).o();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public ArrayList<q7> c0(ArrayList<com.cv.lufick.common.model.p> arrayList) {
        ArrayList<q7> arrayList2 = new ArrayList<>();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            q7 q7Var = new q7(arrayList.get(i10), this.f11273s);
            q7Var.u(i10);
            arrayList2.add(q7Var);
        }
        return arrayList2;
    }

    public ArrayList<FilterBatchModel> d0() {
        q7 q7Var = this.f11269o.get(this.f11256b.getCurrentItem());
        ArrayList<FilterBatchModel> arrayList = new ArrayList<>();
        arrayList.add(new FilterBatchModel(ColorOptionEnum.ORIGINAL, q7Var.k()));
        arrayList.add(new FilterBatchModel(ColorOptionEnum.NATIVE_COLOR_BRIGHTNESS_FILTER, q7Var.k()));
        arrayList.add(new FilterBatchModel(ColorOptionEnum.NATIVE_COLOR_FILTER, q7Var.k()));
        arrayList.add(new FilterBatchModel(ColorOptionEnum.NEW_BLACK_AND_WHITE, q7Var.k()));
        arrayList.add(new FilterBatchModel(ColorOptionEnum.BW_OPEN_CV_FILTER, q7Var.k()));
        return arrayList;
    }

    public void f0() {
        this.f11262h.setVisibility(8);
        this.f11260f.setVisibility(0);
        this.f11267m.T();
    }

    @Override // g5.o5
    public boolean m(ColorOptionEnum colorOptionEnum, float f10, float f11, f8 f8Var) {
        try {
            if (this.f11272r.f43309b) {
                Toast.makeText(this, (int) R.string.filter_in_progress, 0).show();
                this.f11280z.f43059l.G(this.f11279y).withSetSelected(true);
                this.f11280z.f43059l.notifyItemChanged(this.f11279y);
                return false;
            }
            int i10 = this.f11279y;
            if (i10 != -1) {
                this.f11280z.f43059l.G(i10).withSetSelected(false);
                this.f11280z.f43059l.notifyItemChanged(this.f11279y);
            }
            q7 q7Var = this.f11269o.get(this.f11256b.getCurrentItem());
            q7Var.q(f10);
            q7Var.t(f11);
            q7Var.s(colorOptionEnum);
            this.f11272r.F(false, f8Var);
            return true;
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f11280z.f43048a.getVisibility() == 0 && this.f11280z.f43053f.getVisibility() == 0) {
            this.f11280z.s(8, 8);
            return;
        }
        Iterator<q7> it2 = this.f11269o.iterator();
        while (it2.hasNext()) {
            if (it2.next().m()) {
                x0();
                return;
            }
        }
        finish();
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        w0(configuration);
        super.onConfigurationChanged(configuration);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_new_batch_editor);
        g0();
        w0(getResources().getConfiguration());
        if (bundle != null) {
            this.f11272r.x(bundle);
        } else {
            Z();
            b0();
        }
        if (this.f11269o.size() == 0) {
            Toast.makeText(this.f11255a, q3.e(R.string.file_not_found), 0).show();
            finish();
            return;
        }
        setToolbar();
        u0();
        s0();
        this.f11280z.O(this.f11269o);
        this.f11278x.setOnTouchListener(new o2(this));
        this.f11264j.setOnClickListener(new p2(this));
        this.f11260f.setOnClickListener(new q2(this));
        this.f11256b.c(new a());
        if (this.f11273s && bundle == null) {
            y0();
        } else if (bundle != null && this.f11274t) {
            this.f11271q = new p();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f11277w = false;
        this.f11280z.N(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f11272r.y(bundle);
    }

    public void t0(int i10) {
        Chip chip = this.f11266l;
        chip.setText(TokenAuthenticationScheme.SCHEME_DELIMITER + (i10 + 1) + "/" + this.f11269o.size() + TokenAuthenticationScheme.SCHEME_DELIMITER);
    }

    public void u0() {
        this.f11268n.g(this.f11269o);
        this.f11256b.setAdapter(this.f11268n);
        this.f11256b.setCurrentItem(this.f11276v);
        this.f11268n.notifyDataSetChanged();
        t0(this.f11276v);
    }

    public void v0() {
        try {
            this.f11258d.setTitle("");
            q qVar = this.f11270p;
            if (qVar != null && qVar.D() != null && this.f11258d != null) {
                this.f11259e.setText(this.f11270p.D());
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* loaded from: classes.dex */
    class a implements ViewPager.j {
        a() {
            NewBatchEditorActivity.this = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageSelected(int i10) {
            NewBatchEditorActivity.this.t0(i10);
            NewBatchEditorActivity newBatchEditorActivity = NewBatchEditorActivity.this;
            newBatchEditorActivity.f11275u = i10;
            newBatchEditorActivity.f11280z.I(i10);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrolled(int i10, float f10, int i11) {
        }
    }
}
