package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.f0;
import com.cv.docscanner.R;
import com.cv.docscanner.SelectableOcrHelper.OCRTouchImageView;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.j;
import com.cv.lufick.common.helper.j2;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.c0;
import com.cv.lufick.common.misc.e1;
import com.cv.lufick.common.misc.m;
import com.cv.lufick.common.misc.u0;
import com.cv.lufick.common.misc.w0;
import com.cv.lufick.common.misc.x0;
import com.cv.lufick.common.model.EDITING_MODE;
import com.cv.lufick.common.model.e0;
import com.cv.lufick.common.model.o;
import com.cv.lufick.common.model.p;
import com.google.android.material.chip.Chip;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import g5.b7;
import g5.p6;
import g5.q6;
import g5.r4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m2.e;
import org.greenrobot.eventbus.ThreadMode;
import r4.k;
import s4.f;
import to.l;
import w7.d;
/* loaded from: classes.dex */
public class BatchEditorActivity extends com.cv.lufick.common.activity.b {

    /* renamed from: b  reason: collision with root package name */
    public b7 f11105b;

    /* renamed from: c  reason: collision with root package name */
    public d f11106c;

    /* renamed from: d  reason: collision with root package name */
    public com.cv.lufick.common.model.c f11107d;

    /* renamed from: f  reason: collision with root package name */
    RelativeLayout f11109f;

    /* renamed from: g  reason: collision with root package name */
    Activity f11110g;

    /* renamed from: h  reason: collision with root package name */
    j2 f11111h;

    /* renamed from: i  reason: collision with root package name */
    public r4 f11112i;

    /* renamed from: a  reason: collision with root package name */
    public ArrayList<e0> f11104a = new ArrayList<>();

    /* renamed from: e  reason: collision with root package name */
    public int f11108e = 0;

    static {
        w4.i1();
    }

    private int O(com.cv.lufick.common.model.c cVar) {
        try {
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        if (cVar.f() == null) {
            return 0;
        }
        for (int i10 = 0; i10 < this.f11104a.size(); i10++) {
            if (this.f11104a.get(i10).f13845a.B() == cVar.f().B()) {
                return i10;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object S(k3 k3Var, com.cv.lufick.common.model.c cVar, e eVar) {
        if (com.cv.lufick.common.helper.e0.N(this)) {
            return null;
        }
        k3Var.e();
        if (!eVar.m()) {
            ArrayList arrayList = (ArrayList) eVar.j();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (!this.f11104a.isEmpty()) {
                    this.f11104a.clear();
                    this.f11108e = 0;
                }
                this.f11104a.addAll(arrayList);
                int i10 = cVar.f13797i;
                if (i10 < 0) {
                    this.f11108e = O(cVar);
                } else {
                    this.f11108e = i10;
                }
                to.c.d().p(new w0(this.f11108e, false));
                if (j.k(cVar.f13799k)) {
                    ArrayList<p> arrayList2 = new ArrayList<>();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        e0 e0Var = (e0) it2.next();
                        if (e0Var.f13846b) {
                            arrayList2.add(e0Var.f13845a);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        Z(arrayList2);
                    } else {
                        this.f11112i.f43395p.setVisibility(0);
                    }
                } else {
                    this.f11112i.f43395p.setVisibility(0);
                }
            } else {
                Toast.makeText(this, q3.e(R.string.image_not_found), 0).show();
                finish();
            }
        } else {
            Toast.makeText(this, o6.a.i(eVar.i(), cVar.g().toString()), 0).show();
            finish();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(ArrayList arrayList, boolean z10) {
        View view = this.f11111h.f13463m;
        if (view != null) {
            this.f11109f.removeView(view);
        }
        if (!z10) {
            finish();
            return;
        }
        j2 j2Var = this.f11111h;
        Y(arrayList, j2Var.f13452b, j2Var.f13453c);
    }

    private void V(Configuration configuration) {
        RelativeLayout relativeLayout;
        try {
            j2 j2Var = this.f11111h;
            if (j2Var != null && (relativeLayout = j2Var.f13458h) != null) {
                if (configuration.orientation == 2) {
                    relativeLayout.setVisibility(8);
                } else {
                    relativeLayout.setVisibility(0);
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void W(ArrayList<p> arrayList) {
        View view = this.f11111h.f13463m;
        if (view != null) {
            this.f11109f.addView(view);
        }
        this.f11111h.B(new k(this, arrayList));
    }

    private void Y(ArrayList<p> arrayList, float f10, float f11) {
        o oVar = new o();
        oVar.f(p.o(arrayList));
        oVar.f13913e = EDITING_MODE.PASSPORT_PHOTO_EDITING;
        oVar.j((int) f10);
        oVar.g((int) f11);
        oVar.f13918j = true;
        p6.e(this, oVar);
    }

    private void Z(ArrayList<p> arrayList) {
        if (this.f11107d.f13802n == 12308) {
            W(arrayList);
            return;
        }
        o oVar = new o();
        oVar.f(p.o(arrayList));
        oVar.h(this.f11107d.f13799k);
        com.cv.lufick.common.model.c cVar = this.f11107d;
        oVar.f13919k = cVar.f13801m;
        if (cVar.f13803o > 0) {
            oVar.f13913e = EDITING_MODE.PHOTO_ID_CARD_EDITING;
            p6.c(this, oVar);
            finish();
        } else if (arrayList.size() == 1) {
            p6.c(this, oVar);
        } else {
            q6.a(this, oVar);
        }
    }

    public e0 P() {
        return this.f11104a.get(this.f11108e);
    }

    public void Q(boolean z10, int i10) {
        try {
            this.f11112i.f43395p.setVisibility(0);
            if (z10) {
                to.c.d().p(new w0(i10, false));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void R(com.cv.lufick.common.model.c cVar) {
        this.f11111h = new j2(this);
        k3 k3Var = new k3(this);
        List<Uri> list = cVar.f13792d;
        if (list != null && list.size() > 20) {
            k3Var.f13499h = true;
        }
        k3Var.j();
        j.m(this, cVar, k3Var).g(new r4.j(this, k3Var, cVar), e.f48664k);
    }

    public void U(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.f11108e = bundle.getInt("CURRENT_PAGER_POSITION", 0);
        com.cv.lufick.common.model.c cVar = new com.cv.lufick.common.model.c();
        long j10 = bundle.getLong("BATCH_EDITOR_BUCKET_ID");
        if (j10 != 0) {
            cVar.h(CVDatabaseHandler.c2().F1(j10));
        }
        cVar.i(CVDatabaseHandler.c2().S1(bundle.getLong("BATCH_EDITOR_FOLDER_ID")));
        if (cVar.e() != null && cVar.e().A() != 0) {
            this.f11104a = j.j(cVar.e().A());
        } else {
            cVar.i(null);
        }
        cVar.j(CVDatabaseHandler.c2().O1(bundle.getLong("BATCH_EDITOR_IMAGE_ID"), false));
        this.f11107d = cVar;
    }

    public void X() {
        try {
            this.f11112i.f43395p.setVisibility(8);
            f0 q10 = getSupportFragmentManager().q();
            q10.u(R.anim.fragment_slide_in_left, R.anim.fragment_slide_out_left, R.anim.fragment_slide_in_right, R.anim.fragment_slide_out_right);
            q10.s(R.id.fragment_container, new i5.a());
            q10.g(i5.a.class.getName());
            q10.j();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void a0() {
        w4.v("ImageListFragment Edit menu click");
        p6.d(this, P().f13845a);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getSupportFragmentManager().q0() == 1) {
            finish();
        } else {
            super.onBackPressed();
            f.f52220c = false;
            OCRTouchImageView.f11034f0 = false;
        }
        w4.h(this);
        w4.i(this);
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        V(configuration);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        w4.i1();
        w4.v("Started BatchEditorActivity");
        this.f11110g = this;
        setContentView(R.layout.activity_batch_editor);
        setSupportActionBar((Toolbar) findViewById(R.id.toolbar));
        this.f11105b = new b7();
        this.f11106c = new d(this);
        this.f11109f = (RelativeLayout) findViewById(R.id.passport_view_layout);
        com.cv.lufick.common.helper.e0.U(u0.class);
        r4 r4Var = new r4(this);
        this.f11112i = r4Var;
        r4Var.P();
        if (bundle == null) {
            if (getIntent() != null) {
                this.f11107d = (com.cv.lufick.common.model.c) getIntent().getParcelableExtra("BATCH_EDITOR_DATA");
            }
            com.cv.lufick.common.model.c cVar = this.f11107d;
            if (cVar == null) {
                Toast.makeText(this, q3.e(R.string.image_not_found), 0).show();
                finish();
                return;
            }
            R(cVar);
        } else {
            U(bundle);
            ArrayList<e0> arrayList = this.f11104a;
            if (arrayList != null && !arrayList.isEmpty() && this.f11107d != null) {
                this.f11112i.f43395p.setVisibility(0);
                to.c.d().p(new w0(this.f11108e, false));
            } else {
                Toast.makeText(this, q3.e(R.string.image_not_found), 0).show();
                finish();
                return;
            }
        }
        com.cv.lufick.common.model.c cVar2 = this.f11107d;
        if (cVar2 != null) {
            List<Uri> list = cVar2.f13792d;
            if (list != null && !list.isEmpty()) {
                com.cv.lufick.common.activity.b.hideAdLayout(findViewById(R.id.banner_view_wrapper), this);
            } else {
                initGlobal(r6.b.f51793l);
            }
        }
        V(getResources().getConfiguration());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(w0 w0Var) {
        if (this.f11110g != null) {
            r4 r4Var = this.f11112i;
            if (r4Var.f43381b == null || r4Var.f43391l == null) {
                return;
            }
            to.c.d().u(w0Var);
            this.f11112i.k0();
            try {
                int i10 = w0Var.f13758a;
                if (i10 >= 0 && i10 < this.f11112i.f43391l.size()) {
                    this.f11112i.f43381b.j(w0Var.f13758a, w0Var.f13759b);
                    this.f11108e = w0Var.f13758a;
                }
                Chip chip = this.f11112i.f43385f;
                chip.setText(TokenAuthenticationScheme.SCHEME_DELIMITER + (this.f11112i.H() + 1) + "/" + this.f11104a.size() + TokenAuthenticationScheme.SCHEME_DELIMITER);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.fragment.app.j, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        com.cv.lufick.common.model.c cVar = this.f11107d;
        if (cVar != null) {
            if (cVar.a() != null) {
                bundle.putLong("BATCH_EDITOR_BUCKET_ID", this.f11107d.a().i());
            }
            if (this.f11107d.e() != null) {
                bundle.putLong("BATCH_EDITOR_FOLDER_ID", this.f11107d.e().A());
            }
            if (this.f11107d.f() != null) {
                bundle.putLong("BATCH_EDITOR_IMAGE_ID", this.f11107d.f().B());
            }
        }
        bundle.putInt("CURRENT_PAGER_POSITION", this.f11108e);
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onSingleImageScanFinished(u0 u0Var) {
        to.c.d().u(u0Var);
        com.cv.lufick.common.model.c cVar = this.f11107d;
        if (cVar != null && cVar.e() != null) {
            ArrayList<e0> j10 = j.j(this.f11107d.e().A());
            int i10 = this.f11108e;
            int i11 = 0;
            while (true) {
                if (i11 >= j10.size()) {
                    break;
                } else if (j10.get(i11).f13845a.B() == u0Var.f13755a) {
                    i10 = i11;
                    break;
                } else {
                    i11++;
                }
            }
            if (j10.size() > 0) {
                this.f11104a = j10;
                Q(true, i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        super.onStart();
        if (!to.c.d().k(this)) {
            to.c.d().r(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStop() {
        super.onStop();
        if (to.c.d().k(this)) {
            to.c.d().w(this);
        }
    }

    @Override // com.lufick.globalappsmodule.theme.a
    public void setThemeStyles() {
        super.setThemeStyles();
        if (com.lufick.globalappsmodule.theme.b.g(com.lufick.globalappsmodule.theme.b.f30229m)) {
            setTheme(R.style.StatusBarDarkWithBGColorStyle);
        } else {
            setTheme(R.style.StatusBarLightWithBGColorStyle);
        }
    }

    @l(threadMode = ThreadMode.MAIN)
    public void showToast(m mVar) {
        String str = mVar.f13736a;
        if (str != null) {
            Toast.makeText(this, str, 1).show();
        }
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void showToastStickery(e1 e1Var) {
        to.c.d().u(e1Var);
        String str = e1Var.f13726a;
        if (str != null) {
            Toast.makeText(this, str, 1).show();
        }
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(c0 c0Var) {
        to.c.d().u(c0Var);
        this.f11112i.z0();
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(x0 x0Var) {
        OCRTouchImageView g10;
        try {
            to.c.d().u(x0Var);
            ug.a<f> aVar = this.f11112i.f43390k;
            if (aVar != null) {
                List<f> I0 = aVar.I0();
                int H = this.f11112i.H();
                if (!w4.S0(I0, H) || (g10 = I0.get(H).g()) == null) {
                    return;
                }
                g10.r0();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
