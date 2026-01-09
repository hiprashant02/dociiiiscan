package com.cv.lufick.advancepdfpreview.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.Toast;
import com.cv.docscanner.DocumentSubTypeEnum;
import com.cv.docscanner.R;
import com.cv.lufick.advancepdfpreview.helper.a3;
import com.cv.lufick.advancepdfpreview.helper.e2;
import com.cv.lufick.advancepdfpreview.helper.j;
import com.cv.lufick.advancepdfpreview.helper.p5;
import com.cv.lufick.advancepdfpreview.helper.u4;
import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.enums.FileTypeEnum;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.o4;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.y;
import com.cv.lufick.common.model.q;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.github.barteksc.pdfviewer.PDFView;
import g5.g6;
import g5.j8;
import g5.r0;
import g5.z7;
import h5.e;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import l4.i;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import to.l;
import w5.d;
import w5.f;
import w5.g;
import w5.h;
import y4.n;
import y5.s;
/* loaded from: classes2.dex */
public class AdvancePDFActivity extends com.cv.docscanner.intents.b implements e, v5.a {

    /* renamed from: a */
    public PDFView f12629a;

    /* renamed from: b */
    public j f12630b;

    /* renamed from: c */
    public u4 f12631c;

    /* renamed from: d */
    public e2 f12632d;

    /* renamed from: e */
    public a3 f12633e;

    /* renamed from: f */
    public com.cv.lufick.common.helper.u4 f12634f;

    /* renamed from: g */
    public double f12635g = -1.0d;

    /* renamed from: h */
    public j8 f12636h;

    /* renamed from: i */
    Activity f12637i;

    /* renamed from: j */
    b f12638j;

    /* loaded from: classes2.dex */
    public interface b {
        void a(ArrayList<File> arrayList, boolean z10);
    }

    public static ArrayList<File> i0(ArrayList<m4.a> arrayList) {
        ArrayList<File> arrayList2 = new ArrayList<>();
        if (!arrayList.isEmpty()) {
            Iterator<m4.a> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next().f48739a);
            }
        }
        return arrayList2;
    }

    private void l0(Bundle bundle) {
        a3 a3Var = new a3(this);
        this.f12633e = a3Var;
        a3Var.q(bundle);
        this.f12630b = new j(this, this.f12633e);
        u4 u4Var = new u4(this, this.f12633e);
        this.f12631c = u4Var;
        e2 e2Var = new e2(this, u4Var, this.f12633e);
        this.f12632d = e2Var;
        e2Var.c3();
        this.f12630b.S(this.f12632d);
    }

    private void m0() {
        this.f12637i = this;
        this.f12629a = (PDFView) findViewById(R.id.pdfView);
        this.f12634f = c.d().f();
    }

    public static /* synthetic */ Integer n0(File file) {
        return Integer.valueOf(i.o(file));
    }

    public static /* synthetic */ Object o0(y5.j jVar, m2.e eVar) {
        if (!eVar.m()) {
            jVar.F(((Integer) eVar.j()).intValue());
            return null;
        }
        return null;
    }

    public /* synthetic */ boolean p0(MotionEvent motionEvent) {
        this.f12632d.p2();
        return false;
    }

    public /* synthetic */ void q0(int i10) {
        this.f12632d.w2();
    }

    public /* synthetic */ void r0(y5.j jVar, Canvas canvas, float f10, float f11, int i10) {
        this.f12632d.T0();
        jVar.G(new s(this.f12629a));
    }

    public /* synthetic */ Object s0(m2.e eVar) {
        if (e0.N(this)) {
            return null;
        }
        w0();
        return null;
    }

    public /* synthetic */ void t0(ArrayList arrayList) {
        b bVar = this.f12638j;
        if (bVar != null) {
            bVar.a(arrayList, false);
        }
    }

    public /* synthetic */ void u0(ArrayList arrayList) {
        g6.g(this.f12637i, arrayList, FileTypeEnum.PDF);
        this.f12637i.finish();
    }

    public /* synthetic */ void v0(ArrayList arrayList) {
        this.f12633e.x(arrayList, true);
    }

    private void y0() {
        if (!this.f12629a.f16148j && this.f12632d.f12763z.getVisibility() != 0 && !this.f12632d.f12762y.isSelected()) {
            if (this.f12633e.h() == null) {
                super.onBackPressed();
                return;
            } else {
                this.f12632d.Q2();
                return;
            }
        }
        this.f12632d.U0();
    }

    @Override // h5.e
    public void B(long j10, boolean z10, boolean z11, boolean z12) {
        if (z11) {
            this.f12631c.h0(j10, z10);
            return;
        }
        this.f12631c.f0(null, z10, CVDatabaseHandler.c2().F1(j10), z12);
    }

    public JSONObject j0() {
        Long valueOf;
        try {
            JSONObject jSONObject = new JSONObject();
            Object obj = "null";
            if (this.f12633e.h() == null) {
                valueOf = "null";
            } else {
                valueOf = Long.valueOf(this.f12633e.h().l().length());
            }
            jSONObject.put("PDFToolPath", valueOf);
            m8.a aVar = this.f12633e.f12695f;
            if (aVar != null) {
                obj = aVar.d();
            }
            jSONObject.put("PDFToolModel", obj);
            jSONObject.put("PDFToolavailableStorageMB", this.f12635g);
            e2 e2Var = this.f12632d;
            if (e2Var != null) {
                jSONObject.put("pdf_data", e2Var.D0(false));
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("PDFToolActivity ", jSONObject);
            return jSONObject2;
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public void k0(b bVar, boolean z10, BSMenu bSMenu) {
        String name;
        this.f12638j = bVar;
        if (bSMenu == null) {
            name = BSMenu.OPEN_PDF.name();
        } else {
            name = bSMenu.name();
        }
        n.d(this.f12637i, name, z10, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        ArrayList<Uri> a10;
        super.onActivityResult(i10, i11, intent);
        if (i10 == 10234) {
            o4.k(this);
        } else if (this.f12636h.k(i10) && i11 == -1) {
            this.f12636h.j(i10, intent);
        } else if (i11 == -1) {
            if (this.f12629a.f16148j || this.f12632d.f12763z.getVisibility() == 0) {
                this.f12632d.U0();
            }
            if (i10 != 1) {
                if (i10 != 86) {
                    if (i10 != 101100110) {
                        if (i10 != 79) {
                            if (i10 == 80 && intent != null) {
                                n.c(this.f12637i, r0.n0(intent), new f(this));
                                return;
                            }
                            return;
                        }
                        HashSet<Uri> hashSet = new HashSet<>();
                        if (intent != null) {
                            hashSet = r0.l0(intent);
                        }
                        if (!hashSet.isEmpty()) {
                            e0.K(hashSet);
                            z7 z7Var = new z7(this.f12637i, hashSet, new a());
                            z7Var.f43670h = true;
                            z7Var.g(true);
                            return;
                        }
                        Toast.makeText(this.f12637i, q3.e(R.string.unable_to_find_pdf_file), 0).show();
                    } else if (intent != null && (a10 = NewGalleryActivity.f14978y.a(intent)) != null && !a10.isEmpty()) {
                        this.f12632d.t0(a10);
                    }
                } else if (intent == null) {
                } else {
                    ArrayList<Uri> n02 = r0.n0(intent);
                    if (!n02.isEmpty()) {
                        p5.c(this, n02, new h(this));
                    } else {
                        Toast.makeText(this.f12637i, q3.e(R.string.file_not_found), 0).show();
                    }
                }
            } else if (intent != null) {
                g6.d(this.f12637i, g6.c(NewGalleryActivity.f14978y.a(intent), false, "AdvancePDFActivity"), new g(this));
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        y0();
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        PDFView pDFView = this.f12629a;
        if (pDFView.f16148j) {
            pDFView.m0(this.f12632d.f12760w.getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_advance_p_d_f_options);
        m0();
        l0(bundle);
        this.f12633e.A(bundle);
        this.f12636h = new j8(this);
        this.f12632d.V0();
        this.f12632d.X0(0);
        w0();
        this.f12632d.H2();
        this.f12632d.K2();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ih.b.b(getMenuInflater(), this, R.menu.pdf_viewer_menu, menu, true);
        return super.onCreateOptionsMenu(menu);
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(y yVar) {
        to.c.d().u(yVar);
        finish();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return this.f12632d.o2(menuItem);
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onRefreshView(String str) {
        to.c.d().u(str);
        w0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
        o4.k(this);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f12633e.C(bundle);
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

    @Override // h5.e
    public void r(q qVar, boolean z10, boolean z11, boolean z12) {
        if (qVar != null) {
            if (qVar.m() == DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY) {
                if (qVar.n() == DocumentSubTypeEnum.PDF) {
                    if (z11) {
                        this.f12631c.g0(qVar, z10);
                        return;
                    } else {
                        this.f12631c.f0(qVar, z10, null, z12);
                        return;
                    }
                }
                return;
            }
            this.f12631c.f0(qVar, z10, null, z12);
        }
    }

    @Override // v5.a
    public void u(boolean z10) {
        this.f12630b.n(false, z10);
    }

    public void w0() {
        try {
            if (e0.N(this)) {
                return;
            }
            this.f12632d.V2();
            y5.j h10 = this.f12633e.h();
            if (h10 != null && h10.B()) {
                File l10 = h10.l();
                m2.e.d(new w5.a(l10)).g(new w5.b(h10), m2.e.f48664k);
                this.f12632d.f12754q.setVisibility(8);
                this.f12629a.setVisibility(0);
                this.f12629a.i0();
                h10.a(this.f12629a);
                this.f12629a.C0(true);
                this.f12629a.setSaveEnabled(false);
                this.f12629a.setMaxZoom(6.0f);
                this.f12629a.B(l10).b(true).h(16).a(h10.o()).g(new com.cv.lufick.pdfpreviewcompress.helper.a(this.f12637i, false)).f(new w5.c(this)).e(new d(this)).d(new w5.e(this, h10)).c();
                this.f12632d.v0(h10);
            } else {
                this.f12632d.w2();
                this.f12632d.T0();
                this.f12629a.setVisibility(8);
                this.f12632d.f12754q.setVisibility(0);
            }
        } catch (Throwable th2) {
            w4.v("compressedPdfActivity;s loadPdfView error");
            Toast.makeText(this, o6.a.h(th2), 1).show();
        }
    }

    public void x0() {
        this.f12632d.V2();
        this.f12630b.p(false, false, null).g(new w5.i(this), m2.e.f48664k);
    }

    public boolean z0(MenuItem menuItem) {
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // h5.e
    public void onCancel() {
    }

    /* loaded from: classes2.dex */
    class a implements z7.a {
        a() {
            AdvancePDFActivity.this = r1;
        }

        @Override // g5.z7.a
        public void b(ArrayList<m4.a> arrayList, boolean z10) {
            if (arrayList == null) {
                return;
            }
            ArrayList<File> i02 = AdvancePDFActivity.i0(arrayList);
            b bVar = AdvancePDFActivity.this.f12638j;
            if (bVar != null) {
                bVar.a(i02, z10);
            }
        }

        @Override // g5.z7.a
        public void a(m4.a aVar, boolean z10) {
        }
    }
}
