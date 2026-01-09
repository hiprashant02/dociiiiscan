package com.cv.docscanner.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import com.box.androidsdk.content.models.BoxFolder;
import com.cv.docscanner.R;
import com.cv.docscanner.common.SearchManager;
import com.cv.docscanner.favorite.FavoriteActivity;
import com.cv.docscanner.views.guide.DashboardInfoLayout;
import com.cv.docscanner.views.guide.GuideLayoutHelper;
import com.cv.docscanner.views.guide.r;
import com.cv.lufick.advancepdfpreview.helper.x2;
import com.cv.lufick.cloudsystem.sync.CloudSyncWorker;
import com.cv.lufick.cloudsystem.sync.LocalBackupDBSync;
import com.cv.lufick.cloudsystem.sync.l0;
import com.cv.lufick.cloudsystem.sync.q0;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.c4;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.f;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.m3;
import com.cv.lufick.common.helper.o4;
import com.cv.lufick.common.helper.p0;
import com.cv.lufick.common.helper.p2;
import com.cv.lufick.common.helper.q2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.helper.y0;
import com.cv.lufick.common.misc.a1;
import com.cv.lufick.common.misc.b1;
import com.cv.lufick.common.misc.c1;
import com.cv.lufick.common.misc.d0;
import com.cv.lufick.common.misc.d1;
import com.cv.lufick.common.misc.g1;
import com.cv.lufick.common.misc.h0;
import com.cv.lufick.common.misc.j0;
import com.cv.lufick.common.misc.k0;
import com.cv.lufick.common.misc.s;
import com.cv.lufick.common.misc.t;
import com.cv.lufick.common.misc.u;
import com.cv.lufick.common.model.e;
import com.cv.lufick.common.model.p;
import com.cv.lufick.common.model.q;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.b7;
import g5.d7;
import g5.e2;
import g5.e8;
import g5.h6;
import g5.ha;
import g5.j8;
import g5.k6;
import g5.p2;
import g5.p6;
import g5.r0;
import g5.t0;
import g5.u2;
import g5.u8;
import g5.v3;
import g5.x5;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import l4.i;
import l5.d;
import org.greenrobot.eventbus.ThreadMode;
import r4.g;
import r4.n;
import xg.h;
import xg.k;
import z5.m;
/* loaded from: classes.dex */
public class AppMainActivity extends com.cv.lufick.common.activity.b implements h, k {
    public static String N = "DELETE_REMEMBER_ME_KEY";
    r A;
    public p2 B;
    public LinearLayout C;
    DashboardInfoLayout D;
    com.cv.docscanner.views.c E;
    public androidx.activity.result.c<String[]> G;
    public p0 H;
    public i I;
    public j8 J;
    ScaleGestureDetector K;
    public LocalBackupDBSync L;
    private f M;

    /* renamed from: a */
    public RecyclerView f11074a;

    /* renamed from: c */
    u4 f11076c;

    /* renamed from: d */
    public ug.a f11077d;

    /* renamed from: e */
    public Context f11078e;

    /* renamed from: f */
    public LinearLayout f11079f;

    /* renamed from: g */
    public Uri f11080g;

    /* renamed from: j */
    h6.a f11083j;

    /* renamed from: k */
    public Button f11084k;

    /* renamed from: l */
    public Toolbar f11085l;

    /* renamed from: m */
    b7 f11086m;

    /* renamed from: n */
    private k6 f11087n;

    /* renamed from: p */
    public l5.d f11089p;

    /* renamed from: q */
    public n f11090q;

    /* renamed from: r */
    public e2 f11091r;

    /* renamed from: s */
    public t0 f11092s;

    /* renamed from: t */
    public r0 f11093t;

    /* renamed from: u */
    SearchManager f11094u;

    /* renamed from: v */
    public com.cv.docscanner.common.a f11095v;

    /* renamed from: w */
    public com.cv.docscanner.common.b f11096w;

    /* renamed from: x */
    public x5 f11097x;

    /* renamed from: y */
    ProgressBar f11098y;

    /* renamed from: z */
    q0 f11099z;

    /* renamed from: b */
    public int f11075b = 0;

    /* renamed from: h */
    public long f11081h = 0;

    /* renamed from: i */
    String f11082i = "FOLDER_FIRST_KEY";

    /* renamed from: o */
    private boolean f11088o = false;
    boolean F = false;

    /* loaded from: classes.dex */
    public class a implements m {
        a() {
            AppMainActivity.this = r1;
        }

        @Override // z5.m
        public void a(androidx.work.f fVar, boolean z10) {
            int i10;
            int i11;
            ProgressBar progressBar = AppMainActivity.this.f11098y;
            if (progressBar == null) {
                return;
            }
            if (z10) {
                progressBar.setVisibility(0);
                if (fVar != null) {
                    i11 = fVar.h("SYNC_PROGRESS_MAX", 0);
                    i10 = fVar.h("SYNC_PROGRES", 0);
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                if (i11 > 0 && i10 > 0) {
                    AppMainActivity.this.f11098y.setIndeterminate(false);
                    AppMainActivity.this.f11098y.setMax(i11);
                    AppMainActivity.this.f11098y.setProgress(i10);
                    return;
                }
                AppMainActivity.this.f11098y.setIndeterminate(true);
                return;
            }
            progressBar.setVisibility(8);
        }

        @Override // z5.m
        public void b() {
            b7 b7Var = AppMainActivity.this.f11086m;
            if (b7Var != null) {
                b7Var.O();
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
            AppMainActivity.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AppMainActivity.this.recreate();
        }
    }

    /* loaded from: classes.dex */
    class c implements SearchManager.c {
        c() {
            AppMainActivity.this = r1;
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public long a() {
            return AppMainActivity.this.f11081h;
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public void b() {
            AppMainActivity.this.X(8);
            l lVar = AppMainActivity.this.f11092s.f43468l;
            if (lVar != null) {
                lVar.g(null);
            }
            AppMainActivity appMainActivity = AppMainActivity.this;
            appMainActivity.f11092s.f43468l = null;
            appMainActivity.f11097x.p(0);
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public void c() {
            AppMainActivity.this.X(0);
            AppMainActivity appMainActivity = AppMainActivity.this;
            t0 t0Var = appMainActivity.f11092s;
            if (t0Var.f43468l == null) {
                t0Var.m(appMainActivity.f11074a);
            }
            AppMainActivity.this.m0();
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public void d(int i10) {
            LinearLayout linearLayout = AppMainActivity.this.f11079f;
            if (linearLayout != null) {
                linearLayout.setVisibility(i10);
            }
        }
    }

    /* loaded from: classes.dex */
    class d extends LocalBackupDBSync.c {
        d() {
            AppMainActivity.this = r1;
        }

        @Override // com.cv.lufick.cloudsystem.sync.LocalBackupDBSync.c
        public void b(Throwable th2) {
            o6.a.h(th2);
            if (com.cv.lufick.cloudsystem.sync.r0.E() && com.cv.lufick.cloudsystem.sync.r0.A()) {
                r2.j("Call for auto add sync started.", 3);
                com.cv.lufick.cloudsystem.sync.a.d(AppMainActivity.this, false);
                return;
            }
            r2.j("Call for auto add sync, but disabled", 3);
        }
    }

    static {
        w4.i1();
        q6.f.a();
    }

    public void X(int i10) {
        DashboardInfoLayout dashboardInfoLayout = this.D;
        if (dashboardInfoLayout != null) {
            dashboardInfoLayout.setVisibility(i10);
        }
    }

    private void Y() {
        this.G = registerForActivityResult(new f.c(), new r4.h(this));
    }

    public /* synthetic */ void a0(List list) {
        p0.n(list, this, this.f11081h);
    }

    public /* synthetic */ void b0(boolean z10, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            x2.w(this, arrayList, false);
        }
    }

    public /* synthetic */ void c0(int i10, sg.l lVar, boolean z10) {
        if (z10 && i10 >= 0) {
            this.f11091r.m0(i10);
        }
        j0(lVar, i10);
    }

    public /* synthetic */ void d0() {
        try {
            this.D.i();
            LocalBackupDBSync localBackupDBSync = this.L;
            if (localBackupDBSync != null) {
                localBackupDBSync.l0();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static /* synthetic */ void e0(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        w4.G0().k("IS_LANGUAGE_TRANSLATE_WARNING_SHOWN", true);
    }

    public /* synthetic */ void f0(int i10, sg.l lVar, boolean z10) {
        if (z10) {
            this.f11091r.m0(i10);
        }
        j0(lVar, i10);
    }

    public /* synthetic */ boolean g0(View view, MotionEvent motionEvent) {
        if (this.f11091r.B() > 3 && !Z()) {
            if (this.K.onTouchEvent(motionEvent) && motionEvent.getPointerCount() == 2) {
                return true;
            }
            return this.f11074a.onTouchEvent(motionEvent);
        }
        return this.f11074a.onTouchEvent(motionEvent);
    }

    private void k0(sg.l lVar, int i10) {
        e b10;
        if (!(lVar instanceof e) && !(lVar instanceof q)) {
            if (lVar instanceof p) {
                b10 = m3.b(W(FavoriteActivity.X(this.f11078e, lVar)));
            } else {
                b10 = null;
            }
        } else {
            b10 = m3.b(W(lVar));
        }
        if (b10 != null) {
            n5.p.E(this, b10, new g(this, i10, lVar));
        } else {
            j0(lVar, i10);
        }
    }

    private void l0(Intent intent) {
        if (intent != null && intent.getExtras() != null) {
            this.f11081h = v3.n(intent);
            v3.B(intent, this.f11098y, this);
        }
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        if (this.f11090q.a()) {
            this.f11091r.x();
            return;
        }
        jh.b bVar = this.f11086m.f42918b;
        if (bVar != null) {
            bVar.h();
        }
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        this.f11093t.E1(this.f11090q.f());
    }

    private void n0() {
        ProgressBar progressBar = this.f11098y;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        this.f11099z.c(new a());
    }

    private void p0() {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                this.K = new ScaleGestureDetector(this, new u8(this.f11074a));
                this.f11074a.setOnTouchListener(new r4.i(this));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public e W(sg.l lVar) {
        return r0.j0(lVar);
    }

    public boolean Z() {
        SearchManager searchManager = this.f11094u;
        if (searchManager != null && searchManager.i()) {
            return true;
        }
        return false;
    }

    @Override // xg.k
    public boolean f(View view, sg.c cVar, sg.l lVar, int i10) {
        return this.f11092s.o(lVar, i10);
    }

    public void h0() {
        i0(this.f11081h, false);
    }

    public void i0(long j10, boolean z10) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f11091r.o0(this.f11081h);
        this.f11077d.E0();
        this.f11077d.t();
        this.f11077d.C0(this.f11090q.d(j10));
        this.f11081h = j10;
        this.f11091r.n0(j10, z10);
        int D = this.f11091r.D();
        this.f11091r.D0(this.f11081h, D);
        this.f11097x.p(D);
        int i10 = this.f11090q.f51521c;
        if (i10 >= 0) {
            this.f11074a.t1(i10);
            this.f11090q.f51521c = -1;
        }
        r2.j("Load Bucket Time:" + (System.currentTimeMillis() - currentTimeMillis), 1);
        this.f11091r.z(D);
        this.f11097x.h(D);
    }

    public void j0(sg.l lVar, int i10) {
        if (lVar instanceof e) {
            SearchManager searchManager = this.f11094u;
            if (searchManager != null) {
                searchManager.f();
            }
            i0(((e) lVar).i(), true);
        } else if (lVar instanceof q) {
            q qVar = (q) lVar;
            SearchManager searchManager2 = this.f11094u;
            if (searchManager2 != null) {
                searchManager2.t();
            }
            if (y0.f(qVar)) {
                File h10 = qVar.h(this);
                if (h10 != null && h10.exists()) {
                    if (y0.g(qVar)) {
                        p0.j(this, qVar, null);
                    } else {
                        o4.j(h10.getPath(), this);
                    }
                } else if (CloudSyncWorker.f13077c) {
                    w4.z1(this, q3.e(R.string.files_sync_processing_msg));
                    return;
                } else {
                    boolean D = com.cv.lufick.cloudsystem.sync.r0.D();
                    if (com.cv.lufick.cloudsystem.sync.r0.E() && !D) {
                        w4.z1(this, q3.e(R.string.files_last_sync_failed_msg));
                        return;
                    } else if (CVDatabaseHandler.c2().t2(BoxFolder.TYPE, qVar.A())) {
                        w4.z1(this, q3.e(R.string.sync_old_deleted_warning));
                        return;
                    } else {
                        new d7(this).c(qVar);
                        return;
                    }
                }
            } else if (y0.h(qVar)) {
                Intent intent = new Intent(this, ImageActivity.class);
                intent.putExtra("folderDataModalKey", qVar);
                startActivity(intent);
            }
            if (qVar.E() == 1) {
                CVDatabaseHandler.c2().a3(0, qVar.A());
                if (i10 >= 0) {
                    qVar.h0(0);
                    this.f11091r.m0(i10);
                }
            }
        } else if (lVar instanceof p) {
            q X = FavoriteActivity.X(this.f11078e, lVar);
            p pVar = (p) lVar;
            if (X != null) {
                SearchManager searchManager3 = this.f11094u;
                if (searchManager3 != null) {
                    searchManager3.t();
                }
                com.cv.lufick.common.model.c cVar = new com.cv.lufick.common.model.c();
                if (pVar.D() > 0) {
                    CVDatabaseHandler.c2().g3(0, pVar.B());
                    pVar.l0(0);
                }
                cVar.i(X);
                cVar.j(pVar);
                cVar.f13797i = -1;
                cVar.f13799k = "AppMainActivity";
                p6.a(this, cVar);
            }
        }
    }

    @Override // xg.h
    public boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
        q2 q2Var;
        if (this.f11092s.f43460d.i() != null) {
            this.f11092s.i();
        } else {
            boolean z10 = lVar instanceof e;
            if (!z10 && !(lVar instanceof q) && !(lVar instanceof p)) {
                boolean z11 = lVar instanceof p4.h;
            } else {
                if (!z10 && !(lVar instanceof q)) {
                    q2Var = FavoriteActivity.X(this.f11078e, lVar);
                    if (q2Var == null) {
                        return false;
                    }
                } else {
                    q2Var = (q2) lVar;
                }
                if (m3.i(q2Var)) {
                    n5.p.E(this, q2Var, new r4.e(this, i10, lVar));
                } else {
                    k0(lVar, i10);
                }
            }
        }
        return false;
    }

    public void m0() {
        if (this.f11074a == null) {
            return;
        }
        if (Z()) {
            this.f11094u.n();
            SearchManager searchManager = this.f11094u;
            searchManager.r(searchManager.g(), true);
            return;
        }
        i0(this.f11081h, false);
    }

    public void o0(String str, String str2) {
        Toolbar toolbar = this.f11085l;
        if (toolbar == null) {
            return;
        }
        toolbar.setTitle(str);
        if (!TextUtils.isEmpty(str2)) {
            this.f11085l.setSubtitle(str2);
        } else {
            this.f11085l.setSubtitle("");
        }
    }

    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 10234) {
            o4.k(this);
            return;
        }
        if (i11 == -1) {
            try {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 != 77) {
                                if (i10 != 201) {
                                    if (i10 != 11212) {
                                        if (i10 == 12308) {
                                            if (w4.d1()) {
                                                ArrayList<Uri> e10 = ha.e(intent);
                                                if (e10 != null && !e10.isEmpty()) {
                                                    p6.b(this, e10, null, this.f11090q.f(), false, "IMAGE_PICKER", 12308, 0);
                                                }
                                            } else {
                                                ArrayList<Uri> a10 = NewGalleryActivity.f14978y.a(intent);
                                                if (a10 != null && !a10.isEmpty()) {
                                                    p6.b(this, a10, null, this.f11090q.f(), false, "IMAGE_PICKER", 12308, 0);
                                                }
                                            }
                                        }
                                    } else {
                                        Toast.makeText(this, getString(R.string.feedback_sent), 0).show();
                                    }
                                } else {
                                    ArrayList<Uri> a11 = NewGalleryActivity.f14978y.a(intent);
                                    if (a11 != null && !a11.isEmpty()) {
                                        p6.b(this, a11, null, this.f11090q.f(), false, "IMAGE_PICKER", 0, a11.size());
                                    }
                                }
                            } else {
                                h6 h6Var = new h6();
                                h6Var.f43127a = r0.l0(intent);
                                h6Var.f43129c = this.f11090q.f();
                                new x2(this).k(h6Var, new r4.a(this));
                            }
                        } else {
                            Bundle extras = intent.getExtras();
                            if (extras == null) {
                                return;
                            }
                            ArrayList parcelableArrayList = extras.getParcelableArrayList("obj");
                            if (parcelableArrayList != null) {
                                p6.b(this, parcelableArrayList, null, this.f11090q.f(), true, "FOLDER_CAMERA", 0, 0);
                            }
                        }
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(this.f11080g);
                        if (this.f11080g != null) {
                            p6.b(this, arrayList, null, this.f11090q.f(), true, "FOLDER_CAMERA", 0, 0);
                        }
                    }
                } else if (w4.d1()) {
                    ArrayList<Uri> e11 = ha.e(intent);
                    if (e11 != null && !e11.isEmpty()) {
                        p6.b(this, e11, null, this.f11090q.f(), false, "IMAGE_PICKER", 0, 0);
                    }
                } else {
                    ArrayList<Uri> a12 = NewGalleryActivity.f14978y.a(intent);
                    if (a12 != null && !a12.isEmpty()) {
                        p6.b(this, a12, null, this.f11090q.f(), false, "IMAGE_PICKER", 0, 0);
                    }
                }
                if (this.J.k(i10)) {
                    this.J.j(i10, intent);
                }
            } catch (Exception e12) {
                o6.a.h(e12);
            }
        }
        this.L.a0(i10, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        b7 b7Var = this.f11086m;
        if (b7Var == null) {
            super.onBackPressed();
            return;
        }
        jh.b bVar = b7Var.f42918b;
        if (bVar != null && bVar.f()) {
            this.f11086m.f42918b.a();
        } else if (this.f11090q.a()) {
            this.f11091r.x();
        } else if (s6.a.f52285a != com.cv.lufick.common.model.f.f13847d) {
            e2.p0();
        } else if (!w4.V0() && !this.f11088o) {
            if (l5.c.b()) {
                this.f11091r.A();
                return;
            }
            com.cv.docscanner.views.c cVar = this.E;
            if (cVar != null) {
                cVar.g(this);
            } else {
                this.f11091r.A();
            }
        } else {
            this.f11091r.A();
        }
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.F || this.f11092s == null) {
            return;
        }
        this.f11075b++;
        h6.a aVar = this.f11083j;
        if (aVar != null) {
            aVar.b();
        }
        com.cv.docscanner.views.c cVar = this.E;
        if (cVar != null) {
            cVar.c();
        }
        DashboardInfoLayout dashboardInfoLayout = this.D;
        if (dashboardInfoLayout != null) {
            dashboardInfoLayout.h();
        }
        e2 e2Var = this.f11091r;
        if (e2Var != null) {
            e2Var.f0(configuration);
        }
        SearchManager searchManager = this.f11094u;
        if (searchManager != null) {
            searchManager.n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        super.onCreate(bundle);
        if (o4.d.a(this)) {
            this.F = true;
            return;
        }
        w4.i1();
        w4.v("AppMainActivity open");
        GuideLayoutHelper.a(null);
        setContentView(R.layout.activity_app_main);
        this.f11093t = new r0(this);
        this.f11097x = new x5(this);
        p0 p0Var = new p0(this);
        this.H = p0Var;
        this.I = new i(this, p0Var, this.f11093t);
        this.f11090q = new n(this);
        this.f11091r = new e2(this, this.f11093t, this.I);
        this.f11092s = new t0(this, this.f11093t);
        this.f11095v = new com.cv.docscanner.common.a(this);
        this.f11096w = new com.cv.docscanner.common.b(this);
        this.E = new com.cv.docscanner.views.c();
        if (bundle == null) {
            this.f11091r.C0();
        } else {
            this.f11080g = (Uri) bundle.getParcelable("FILE_URI_KEY");
            this.f11081h = bundle.getLong("CURRENT_BUCKET_KEY", 0L);
            if (m3.f13518a.isEmpty() && (serializable = bundle.getSerializable("UNLOCK_FILE_LIST")) != null) {
                m3.f13518a = (HashMap) serializable;
            }
        }
        DashboardInfoLayout dashboardInfoLayout = (DashboardInfoLayout) findViewById(R.id.messagae_templete);
        this.D = dashboardInfoLayout;
        dashboardInfoLayout.f12469a = this;
        this.f11085l = (Toolbar) findViewById(R.id.toolbar);
        o0("", "");
        setSupportActionBar(this.f11085l);
        o0(q3.e(R.string.application_name), "");
        b7 b7Var = new b7(this);
        this.f11086m = b7Var;
        b7Var.k(bundle, this.f11085l);
        this.f11085l.setNavigationOnClickListener(new r4.b(this));
        if (getSupportActionBar() != null) {
            getSupportActionBar().s(false);
            getSupportActionBar().w(false);
            k2.v(this.f11085l, CommunityMaterial.Icon3.cmd_menu);
        }
        try {
            this.f11087n = new k6(this);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (bundle == null) {
            this.f11086m.f42918b.m(3L, true);
        }
        e0.U(com.cv.lufick.common.misc.r0.class);
        this.f11088o = false;
        this.B = new p2(this);
        this.f11091r.u0(getIntent());
        com.cv.docscanner.common.e.g();
        this.f11076c = com.cv.lufick.common.helper.c.d().f();
        this.f11078e = this;
        this.f11074a = (RecyclerView) findViewById(R.id.recycler_view);
        this.f11079f = (LinearLayout) findViewById(R.id.bucket_empty_view);
        this.f11084k = (Button) findViewById(R.id.demo_button);
        this.C = (LinearLayout) findViewById(R.id.search_not_found_layout);
        this.f11098y = (ProgressBar) findViewById(R.id.progress_infinite);
        this.f11099z = new q0(this);
        this.f11084k.setOnClickListener(new r4.c(this));
        ug.a aVar = new ug.a();
        this.f11077d = aVar;
        this.f11090q.f51519a = aVar;
        this.f11091r.f42997c = aVar;
        aVar.y0(true);
        this.f11074a.setAdapter(this.f11077d);
        this.f11077d.z0(true);
        this.f11077d.p0(true);
        this.f11077d.x0(true);
        this.f11092s.k(this.f11074a, this.f11077d);
        this.f11092s.m(this.f11074a);
        this.f11077d.q0(this);
        this.f11077d.r0(this);
        this.f11091r.r0();
        h6.a aVar2 = new h6.a(this.f11077d, this.f11074a, this, "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        this.f11083j = aVar2;
        aVar2.b();
        long longExtra = getIntent().getLongExtra("pdf_bucket_id_key", 0L);
        if (longExtra != 0) {
            this.f11081h = longExtra;
        }
        i0(this.f11081h, false);
        if (v3.q(getIntent()) && bundle == null) {
            l0(getIntent());
        }
        l5.d dVar = new l5.d(this);
        this.f11089p = dVar;
        dVar.f();
        l0.j(this);
        com.cv.lufick.cloudsystem.sync.a.b(false);
        l0.k(this);
        com.cv.lufick.common.misc.h.c();
        n0();
        r rVar = new r(this);
        this.A = rVar;
        rVar.i();
        l8.h.c();
        c4.o(this);
        e8.g(this);
        Y();
        p0();
        this.J = new j8(this);
        this.L = new LocalBackupDBSync(this);
        LocalBackupDBSync.c0(false);
        this.D.post(new r4.d(this));
        f fVar = new f(this);
        this.M = fVar;
        fVar.f();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        this.f11091r.g0(menu);
        this.f11094u = new SearchManager(this, this.C, menu, this.f11077d, new c(), true);
        return super.onCreateOptionsMenu(menu);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        try {
            l5.d dVar = this.f11089p;
            if (dVar != null) {
                dVar.c();
            }
            super.onDestroy();
            m3.c();
            w4.g(new File(x3.l()));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(b1 b1Var) {
        to.c.d().u(b1Var);
        recreate();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        e2 e2Var;
        super.onNewIntent(intent);
        long j10 = 0;
        long longExtra = intent.getLongExtra("pdf_bucket_id_key", 0L);
        if (longExtra != 0) {
            j10 = longExtra;
        }
        this.f11081h = j10;
        if (Z() || this.F || (e2Var = this.f11091r) == null) {
            return;
        }
        e2Var.u0(intent);
        i0(this.f11081h, false);
        if (v3.q(intent)) {
            l0(intent);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return this.f11091r.i0(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.fragment.app.j, android.app.Activity
    public void onPause() {
        DashboardInfoLayout dashboardInfoLayout = this.D;
        if (dashboardInfoLayout != null) {
            dashboardInfoLayout.e();
        }
        super.onPause();
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onRefreshView(String str) {
        to.c.d().u(str);
        h0();
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        DashboardInfoLayout dashboardInfoLayout = this.D;
        if (dashboardInfoLayout != null) {
            dashboardInfoLayout.f();
        }
        super.onResume();
        o4.k(this);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        jh.b bVar;
        if (bundle == null || this.F) {
            return;
        }
        try {
            b7 b7Var = this.f11086m;
            if (b7Var != null && (bVar = b7Var.f42918b) != null) {
                bVar.i(bundle);
            }
        } catch (Exception unused) {
        }
        try {
            super.onSaveInstanceState(bundle);
            Uri uri = this.f11080g;
            if (uri != null) {
                bundle.putParcelable("FILE_URI_KEY", uri);
            }
            bundle.putLong("CURRENT_BUCKET_KEY", this.f11081h);
            bundle.putSerializable("UNLOCK_FILE_LIST", m3.f13518a);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onShowDialog(a1 a1Var) {
        to.c.d().u(a1Var);
        k6 k6Var = this.f11087n;
        if (k6Var != null) {
            k6Var.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        super.onStart();
        to.c.d().r(this);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStop() {
        super.onStop();
        to.c.d().w(this);
    }

    public void q0() {
        super.onBackPressed();
    }

    public boolean r0(MenuItem menuItem) {
        return super.onOptionsItemSelected(menuItem);
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void recreateActivityToReload(s sVar) {
        to.c.d().u(sVar);
        new Handler().post(new b());
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void showToast(com.cv.lufick.common.misc.m mVar) {
        String str = mVar.f13736a;
        if (str != null) {
            Toast.makeText(this, str, 1).show();
        }
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(g1 g1Var) {
        to.c.d().u(g1Var);
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(com.cv.lufick.common.misc.r0 r0Var) {
        to.c.d().u(r0Var);
        h6.a aVar = this.f11083j;
        if (aVar != null) {
            aVar.b();
        }
        if (r0Var.f13754a) {
            this.f11095v.d();
        }
        androidx.appcompat.view.b bVar = this.f11092s.f43457a;
        if (bVar != null) {
            bVar.c();
            t0 t0Var = this.f11092s;
            t0Var.f43465i = true;
            t0Var.f43458b.o();
            this.f11092s.f43457a = null;
        }
        m0();
        u2.j(this);
        this.D.i();
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(t tVar) {
        to.c.d().u(tVar);
        h6.a aVar = this.f11083j;
        if (aVar != null) {
            aVar.b();
        }
        m0();
        u2.j(this);
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(h0 h0Var) {
        to.c.d().u(h0Var);
        i0(h0Var.f13730a, true);
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(d.c cVar) {
        to.c.d().u(cVar);
        l5.d dVar = this.f11089p;
        if (dVar != null) {
            dVar.g();
        }
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(c1 c1Var) {
        to.c.d().u(c1Var);
        l0.l(c1Var.f13723a, this, c1Var.f13724b);
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(d1 d1Var) {
        to.c.d().u(d1Var);
        l0.k(this);
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(p2.a aVar) {
        String str;
        to.c.d().u(aVar);
        try {
            if (TextUtils.isEmpty(aVar.f13560a)) {
                str = null;
            } else {
                str = getString(R.string.current_language) + ": " + aVar.f13560a;
            }
            new bb.b(this).u(str).i(getString(R.string.incomplete_translate_warning)).p(R.string.f11025ok, new r4.f()).d(false).w();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(j0 j0Var) {
        to.c.d().u(j0Var);
        b7 b7Var = this.f11086m;
        if (b7Var != null) {
            b7Var.O();
        }
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(k0 k0Var) {
        to.c.d().u(k0Var);
        b7 b7Var = this.f11086m;
        if (b7Var != null) {
            b7Var.I();
        }
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(u uVar) {
        to.c.d().u(uVar);
        LocalBackupDBSync localBackupDBSync = this.L;
        if (localBackupDBSync != null) {
            localBackupDBSync.M(false, new d());
        }
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(d0 d0Var) {
        to.c.d().u(d0Var);
        long j10 = d0Var.f13725a;
        if (j10 > 0) {
            i0(j10, true);
        }
    }
}
