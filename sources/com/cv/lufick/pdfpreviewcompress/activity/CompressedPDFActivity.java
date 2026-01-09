package com.cv.lufick.pdfpreviewcompress.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.common.activity.b;
import com.cv.lufick.common.enums.FileTypeEnum;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.h0;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.o4;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.y2;
import com.cv.lufick.common.misc.a1;
import com.cv.lufick.common.misc.f0;
import com.cv.lufick.common.misc.m;
import com.cv.lufick.common.misc.x;
import com.cv.lufick.common.misc.z0;
import com.cv.lufick.common.model.p;
import com.cv.lufick.pdfpreviewcompress.helper.c;
import com.cv.lufick.pdfpreviewcompress.helper.d;
import com.cv.lufick.pdfpreviewcompress.helper.m0;
import com.cv.lufick.pdfpreviewcompress.helper.p0;
import com.cv.lufick.pdfpreviewcompress.helper.s;
import com.github.barteksc.pdfviewer.PDFView;
import com.google.android.material.card.MaterialCardView;
import g5.j8;
import java.io.File;
import java.util.ArrayList;
import l8.f;
import l8.g;
import l8.h;
import m2.e;
import o2.b;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import sg.l;
import v5.a;
/* loaded from: classes2.dex */
public class CompressedPDFActivity extends b implements b.h, a {

    /* renamed from: a */
    public PDFView f15095a;

    /* renamed from: c */
    public h f15097c;

    /* renamed from: h */
    public u4 f15102h;

    /* renamed from: j */
    public m0 f15104j;

    /* renamed from: k */
    public d f15105k;

    /* renamed from: l */
    public s f15106l;

    /* renamed from: m */
    public p0 f15107m;

    /* renamed from: n */
    public y2 f15108n;

    /* renamed from: o */
    public RecyclerView f15109o;

    /* renamed from: p */
    public j8 f15110p;

    /* renamed from: q */
    public TextView f15111q;

    /* renamed from: r */
    public MaterialCardView f15112r;

    /* renamed from: t */
    private RelativeLayout f15114t;

    /* renamed from: u */
    private Toast f15115u;

    /* renamed from: b */
    public m8.a f15096b = new m8.a();

    /* renamed from: d */
    public int f15098d = 0;

    /* renamed from: e */
    public boolean f15099e = false;

    /* renamed from: f */
    public Throwable f15100f = null;

    /* renamed from: g */
    public double f15101g = -1.0d;

    /* renamed from: i */
    public c f15103i = new c();

    /* renamed from: s */
    public boolean f15113s = false;

    private void T(int i10) {
        h0.f13406a = String.valueOf(i10);
        b0();
    }

    public /* synthetic */ boolean W(View view, sg.c cVar, l lVar, int i10) {
        this.f15105k.f15164c = i10;
        b0();
        return false;
    }

    public /* synthetic */ Object X(k3 k3Var, long j10, e eVar) {
        ArrayList<File> a10;
        this.f15099e = false;
        this.f15114t.setVisibility(8);
        k3Var.e();
        if (e0.N(this)) {
            return null;
        }
        try {
            a10 = m8.c.a((ArrayList) eVar.j());
        } catch (Exception e10) {
            Toast.makeText(this, o6.a.h(e10), 1).show();
        }
        if (!eVar.m() && a10 != null && a10.size() > 0) {
            this.f15100f = null;
            File file = a10.get(0);
            w4.v("CompressedPDfActivity: PDF generated success:" + e0.g(file));
            c0(file);
            h.d(this, System.currentTimeMillis() - j10);
            return null;
        }
        w4.v("compressedPdfActivity's compressPdf error");
        String i10 = o6.a.i(eVar.i(), U().toString());
        if (eVar.i() != null && eVar.i().getCause() != null) {
            i10 = i10 + "\n" + eVar.i().getCause().getMessage();
        }
        d0(i10);
        return null;
    }

    public /* synthetic */ boolean Y(MotionEvent motionEvent) {
        if (this.f15104j.F()) {
            return false;
        }
        this.f15104j.a0();
        return false;
    }

    public /* synthetic */ void Z(Canvas canvas, float f10, float f11, int i10) {
        this.f15114t.setVisibility(8);
        this.f15105k.t(new y5.s(this.f15095a));
    }

    public /* synthetic */ void a0(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        this.f15105k.b();
    }

    private void d0(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            new bb.b(this).i(str).p(R.string.f11025ok, new g(this)).d(false).w();
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        try {
            Toast toast = this.f15115u;
            if (toast != null) {
                toast.cancel();
            }
            Toast makeText = Toast.makeText(getApplicationContext(), (int) R.string.please_wait, 0);
            this.f15115u = makeText;
            makeText.show();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        m0.l0(this, this.f15111q);
    }

    public JSONObject U() {
        JSONObject d10;
        try {
            JSONObject jSONObject = new JSONObject();
            String str = this.f15105k.f15165d;
            String str2 = "null";
            if (str == null) {
                str = "null";
            }
            jSONObject.put("compressedPDFPath", str);
            jSONObject.put("compressionRunning", this.f15099e);
            m8.a aVar = this.f15096b;
            if (aVar == null) {
                d10 = "null";
            } else {
                d10 = aVar.d();
            }
            jSONObject.put("compressionModel", d10);
            Throwable th2 = this.f15100f;
            if (th2 != null) {
                str2 = Log.getStackTraceString(th2);
            }
            jSONObject.put("compressionError", str2);
            jSONObject.put("availableStorageMB", this.f15101g);
            if (this.f15104j != null) {
                jSONObject.put("pdf_data", this.f15105k.c());
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("CompressedPDFActivity ", jSONObject);
            return jSONObject2;
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public void V() {
        this.f15109o = (RecyclerView) findViewById(R.id.multiple_pdf_list_view);
        View findViewById = findViewById(R.id.multi_doc_divider_view);
        tg.a aVar = new tg.a();
        sg.b l02 = sg.b.l0(aVar);
        l02.y0(true);
        l02.z0(true);
        l02.p0(false);
        l02.m0(false);
        l02.q0(new l8.d(this));
        ArrayList<m8.b> g10 = this.f15105k.g();
        if (!g10.isEmpty() && w4.S0(g10, this.f15105k.f15164c)) {
            g10.get(this.f15105k.f15164c).withSetSelected(true);
        }
        aVar.c(g10);
        this.f15109o.setLayoutManager(new LinearLayoutManager(this, 0, false));
        this.f15109o.setAdapter(l02);
        if (this.f15105k.p()) {
            this.f15109o.setVisibility(8);
            findViewById.setVisibility(8);
        }
    }

    public void b0() {
        if (this.f15099e) {
            return;
        }
        this.f15111q.setText(new SpannableString(com.cv.lufick.common.helper.c.d().f().j("pdf_page_size", "A4")));
        this.f15111q.setAlpha(0.7f);
        if (!this.f15105k.o()) {
            k3 k3Var = new k3(this);
            e0();
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList<ArrayList<p>> arrayList = new ArrayList<>();
            arrayList.add(this.f15105k.e());
            k3Var.a(this.f15105k.e().size());
            this.f15099e = true;
            this.f15106l.s(arrayList, k3Var, FileTypeEnum.PDF, null).g(new l8.c(this, k3Var, currentTimeMillis), e.f48664k);
            return;
        }
        c0(this.f15105k.f15170i);
    }

    public void c0(File file) {
        try {
            if (e0.N(this)) {
                return;
            }
            File file2 = new File(file.getPath());
            if (file2.exists() && file2.length() != 0) {
                this.f15095a.setVisibility(0);
                if (this.f15105k.f15165d != null) {
                    this.f15098d = this.f15095a.getCurrentPage();
                }
                this.f15105k.f15165d = file2.getPath();
                this.f15095a.i0();
                this.f15105k.a(this.f15095a);
                this.f15095a.C0(true);
                this.f15095a.setSaveEnabled(false);
                this.f15095a.setMaxZoom(4.0f);
                this.f15095a.B(file2).b(true).h(16).a(this.f15098d).g(new com.cv.lufick.pdfpreviewcompress.helper.a(this, false)).f(new l8.e(this)).d(new f(this)).c();
                this.f15104j.p0();
                this.f15104j.e0();
                return;
            }
            this.f15095a.setVisibility(8);
            w4.v("CompressedPDfActivity: PDF generated load error:" + e0.g(file2));
            throw new DSException(q3.e(R.string.unable_to_create_pdf_file_error) + e0.g(file2), true);
        } catch (Throwable th2) {
            w4.v("compressedPdfActivity;s loadPdfView error");
            Toast.makeText(this, o6.a.i(th2, U().toString()), 1).show();
        }
    }

    @Override // o2.b.h
    public void e(o2.b bVar, int i10) {
        T(i10);
    }

    public void e0() {
        this.f15114t.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 10234) {
            o4.k(this);
        } else if (this.f15110p.k(i10) && i11 == -1) {
            this.f15110p.j(i10, intent);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        h.c();
        super.onBackPressed();
        com.cv.docscanner.intents.b.P(this);
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        p0 p0Var = this.f15107m;
        if (p0Var != null) {
            p0Var.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_compressed_pdf);
        w4.i1();
        w4.v("CompressedPDfActivity Open");
        e0.U(x.class);
        w4.h(this);
        w4.i(this);
        this.f15102h = com.cv.lufick.common.helper.c.d().f();
        this.f15108n = new y2();
        d dVar = new d(this);
        this.f15105k = dVar;
        this.f15106l = new s(this, dVar);
        this.f15095a = (PDFView) findViewById(R.id.pdfView);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.pdf_loader);
        this.f15114t = relativeLayout;
        relativeLayout.setOnClickListener(new l8.a(this));
        this.f15111q = (TextView) findViewById(R.id.size_text_view);
        this.f15097c = new h(this, this.f15105k);
        this.f15110p = new j8(this);
        MaterialCardView materialCardView = (MaterialCardView) findViewById(R.id.size_card_view);
        this.f15112r = materialCardView;
        materialCardView.setOnClickListener(new l8.b(this));
        if (bundle != null) {
            this.f15105k.q(bundle);
        } else {
            this.f15105k.n();
        }
        if (!this.f15105k.m()) {
            Toast.makeText(this, q3.e(R.string.file_not_found), 0).show();
            finish();
            return;
        }
        this.f15107m = new p0(this);
        m0 m0Var = new m0(this);
        this.f15104j = m0Var;
        m0Var.y().i(bundle);
        this.f15104j.z().i(bundle);
        this.f15104j.o0();
        V();
        b0();
        to.c.d().p(new a1());
        u4 u4Var = this.f15102h;
        u4Var.n("INTERNAL_PDF_ACTIVITY_OPEN_TIME_KEY", u4Var.h("INTERNAL_PDF_ACTIVITY_OPEN_TIME_KEY", 0L) + 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        p0 p0Var = this.f15107m;
        if (p0Var != null) {
            p0Var.b();
        }
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(f0 f0Var) {
        to.c.d().u(f0Var);
        if (this.f15099e) {
            return;
        }
        b0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.fragment.app.j, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
        o4.k(this);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f15105k.r(bundle);
    }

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

    @Override // com.lufick.globalappsmodule.theme.a
    public void setThemeStyles() {
        super.setThemeStyles();
        setTheme(R.style.DarkStatusBarStyle);
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void showToast(m mVar) {
        String str = mVar.f13736a;
        if (str != null) {
            Toast.makeText(this, str, 1).show();
        }
    }

    @Override // v5.a
    public void u(boolean z10) {
        this.f15095a.setRefresh(z10);
        b0();
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void showToast(z0 z0Var) {
        String str = z0Var.f13761b;
        if (str != null) {
            w4.A1(this, z0Var.f13760a, str);
        }
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(x xVar) {
        to.c.d().u(xVar);
        if (this.f15099e) {
            return;
        }
        this.f15108n.a();
        b0();
    }

    @Override // o2.b.h
    public void z(o2.b bVar) {
    }
}
