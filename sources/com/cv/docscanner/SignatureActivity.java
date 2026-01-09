package com.cv.docscanner;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.activity.SignatureImportActivity;
import com.cv.docscanner.fragement.IMAGE_ACTION_MODE;
import com.cv.docscanner.scanner.NativeScanner;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.n3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.t0;
import com.cv.lufick.qrgenratorpro.history_fragment.DeleteItemActionBarCallBack;
import com.cv.lufick.qrgenratorpro.history_fragment.DeleteItemsInterface;
import com.google.android.material.card.MaterialCardView;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import d8.b;
import g5.bb;
import g5.s9;
import g5.y9;
import h6.p;
import java.io.File;
import java.util.concurrent.Callable;
import org.greenrobot.eventbus.ThreadMode;
import sg.l;
import xg.h;
import xg.k;
/* loaded from: classes.dex */
public class SignatureActivity extends com.cv.lufick.common.activity.b implements h, k, p.b, DeleteItemsInterface {

    /* renamed from: a  reason: collision with root package name */
    Toolbar f11048a;

    /* renamed from: b  reason: collision with root package name */
    RecyclerView f11049b;

    /* renamed from: c  reason: collision with root package name */
    MaterialCardView f11050c;

    /* renamed from: d  reason: collision with root package name */
    IconicsImageView f11051d;

    /* renamed from: e  reason: collision with root package name */
    ug.a<d8.b> f11052e;

    /* renamed from: f  reason: collision with root package name */
    LinearLayout f11053f;

    /* renamed from: g  reason: collision with root package name */
    Activity f11054g;

    /* renamed from: i  reason: collision with root package name */
    yg.a f11056i;

    /* renamed from: j  reason: collision with root package name */
    public n3 f11057j;

    /* renamed from: k  reason: collision with root package name */
    public androidx.appcompat.view.b f11058k;

    /* renamed from: l  reason: collision with root package name */
    private ah.a f11059l;

    /* renamed from: m  reason: collision with root package name */
    y9 f11060m;

    /* renamed from: n  reason: collision with root package name */
    IconicsImageView f11061n;

    /* renamed from: q  reason: collision with root package name */
    LinearLayout f11064q;

    /* renamed from: h  reason: collision with root package name */
    private IMAGE_ACTION_MODE f11055h = IMAGE_ACTION_MODE.NORMAL_MODE;

    /* renamed from: o  reason: collision with root package name */
    boolean f11062o = false;

    /* renamed from: p  reason: collision with root package name */
    boolean f11063p = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends xg.a<d8.b> {
        a() {
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (!SignatureActivity.this.f11062o && (e0Var instanceof b.a)) {
                return ((b.a) e0Var).f41402c;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<d8.b> bVar, d8.b bVar2) {
            if (SignatureActivity.this.f11055h == IMAGE_ACTION_MODE.NORMAL_MODE) {
                SignatureActivity.this.f11060m.i(q3.e(R.string.signature), i10, bVar2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements k<d8.b> {
        b() {
        }

        @Override // xg.k
        /* renamed from: a */
        public boolean f(View view, sg.c<d8.b> cVar, d8.b bVar, int i10) {
            return false;
        }
    }

    private void V() {
        if (this.f11060m.d(this.f11062o).size() == 0) {
            this.f11053f.setVisibility(0);
            this.f11049b.setVisibility(8);
            return;
        }
        this.f11053f.setVisibility(8);
        this.f11049b.setVisibility(0);
    }

    private void W() {
        this.f11054g = this;
        this.f11048a = (Toolbar) findViewById(R.id.signature_toolbar);
        this.f11050c = (MaterialCardView) findViewById(R.id.signature_card_view);
        this.f11051d = (IconicsImageView) findViewById(R.id.add_signature_btn);
        this.f11049b = (RecyclerView) findViewById(R.id.signature_list_view);
        this.f11053f = (LinearLayout) findViewById(R.id.empty_signature_list);
        this.f11064q = (LinearLayout) findViewById(R.id.signature_add_button);
        this.f11061n = (IconicsImageView) findViewById(R.id.signature_help_icon);
        this.f11060m = new y9(this.f11054g);
        this.f11057j = new n3();
        this.f11062o = getIntent().getBooleanExtra("HIDE_SIGNATURE_BUTTON_VIEW", false);
        this.f11063p = getIntent().getBooleanExtra("SHOW_SIGNATURE_PREVIEW_VIEW", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ File X(Bitmap bitmap) {
        try {
            if (bitmap != null) {
                File K = s9.K(this.f11054g, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.c.g(bitmap), true);
                NativeScanner.applySignEffect(K.getPath(), K.getPath());
                return K;
            }
            throw new DSException(q3.e(R.string.unable_to_process_request), false);
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object Y(MaterialDialog materialDialog, m2.e eVar) {
        materialDialog.dismiss();
        if (!eVar.m() && eVar.j() != null && ((File) eVar.j()).exists()) {
            Toast.makeText(this.f11054g, (int) R.string.signature_saved_successfully, 0).show();
            to.c.d().p(new t0());
            finish();
            return null;
        } else if (eVar.i() != null) {
            Toast.makeText(this.f11054g, o6.a.h(eVar.i()), 0).show();
            return null;
        } else {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(MaterialDialog materialDialog, DialogAction dialogAction) {
        try {
            boolean z10 = false;
            for (d8.b bVar : this.f11052e.P()) {
                z10 = new File(bVar.f()).delete();
            }
            if (z10) {
                Toast.makeText(this.f11054g, (int) R.string.sign_delete_success_msg, 0).show();
            } else {
                Toast.makeText(this.f11054g, (int) R.string.failed_to_delete, 0).show();
            }
            U();
            c0();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(View view) {
        finish();
    }

    private void c0() {
        V();
        e0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        Intent intent = new Intent(this.f11054g, SignatureImportActivity.class);
        intent.putExtra("OPEN_MODE", SignatureImportActivity.Mode.OPEN.name());
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(View view) {
        startActivity(new Intent(this.f11054g, SignatureImportActivity.class));
        if (this.f11058k != null) {
            U();
        }
    }

    private void setToolbar() {
        this.f11048a.setTitle("");
        this.f11048a.setTitle(R.string.signature);
        setSupportActionBar(this.f11048a);
        getSupportActionBar().s(true);
        this.f11048a.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SignatureActivity.this.b0(view);
            }
        });
        bb.g(this.f11054g, YoutubeVideoKeyEnum.SIGNATURE_SCREEN.getKey(), null, this.f11061n, null);
    }

    public void U() {
        this.f11055h = IMAGE_ACTION_MODE.NORMAL_MODE;
        androidx.appcompat.view.b bVar = this.f11058k;
        if (bVar != null) {
            bVar.c();
            this.f11058k = null;
        }
    }

    public void d0() {
        if (this.f11058k != null && this.f11056i.v().size() != 0) {
            this.f11056i.C(true);
            this.f11058k.r(getString(R.string.selected_count) + TokenAuthenticationScheme.SCHEME_DELIMITER + this.f11056i.v().size());
        }
    }

    public void e0() {
        ug.a<d8.b> aVar = new ug.a<>();
        this.f11052e = aVar;
        this.f11049b.setAdapter(aVar);
        RecyclerView recyclerView = this.f11049b;
        Activity activity = this.f11054g;
        recyclerView.setLayoutManager(new GridLayoutManager(activity, h6.a.c(activity)));
        this.f11052e.C0(this.f11060m.d(this.f11062o));
        this.f11052e.y0(true);
        this.f11052e.z0(true);
        this.f11052e.p0(true);
        this.f11052e.x0(true);
        yg.a aVar2 = (yg.a) this.f11052e.A(yg.a.class);
        this.f11056i = aVar2;
        aVar2.J(this.f11057j);
        this.f11059l = new ah.a(this.f11052e, R.menu.delete_menu, new DeleteItemActionBarCallBack(this.f11054g, this));
        this.f11052e.q0(this);
        this.f11052e.n0(new a());
        if (this.f11062o) {
            this.f11064q.setVisibility(8);
            this.f11052e.x0(false);
            this.f11052e.z0(false);
            this.f11052e.y0(false);
            this.f11052e.r0(new b());
            return;
        }
        this.f11064q.setVisibility(0);
        this.f11052e.r0(this);
    }

    @Override // xg.k
    public boolean f(View view, sg.c cVar, l lVar, int i10) {
        if (this.f11055h == IMAGE_ACTION_MODE.NORMAL_MODE) {
            f0(i10);
            return true;
        }
        return true;
    }

    public void f0(int i10) {
        this.f11055h = IMAGE_ACTION_MODE.MULTI_SELECT_MODE;
        this.f11056i.I(true);
        androidx.appcompat.view.b g10 = this.f11059l.g(this);
        this.f11058k = g10;
        if (g10 != null) {
            this.f11058k.r(getString(R.string.selected_count) + TokenAuthenticationScheme.SCHEME_DELIMITER + this.f11056i.v().size());
            this.f11058k.o("");
        }
    }

    @Override // xg.h
    public boolean k(View view, sg.c cVar, l lVar, int i10) {
        if (this.f11055h == IMAGE_ACTION_MODE.MULTI_SELECT_MODE) {
            if (this.f11059l.i() != null) {
                this.f11059l.i().r(getString(R.string.selected_count) + TokenAuthenticationScheme.SCHEME_DELIMITER + this.f11056i.v().size());
                this.f11059l.i().k();
                if (this.f11056i.v().size() == 0 && this.f11058k != null) {
                    U();
                }
            }
        } else if (lVar instanceof d8.b) {
            y9.l(this.f11054g, i10, false);
        }
        return false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f11058k != null) {
            U();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ug.a<d8.b> aVar = this.f11052e;
        if (aVar != null) {
            aVar.E0();
        }
        if (this.f11058k != null) {
            U();
        }
        c0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_signature_list_view);
        W();
        setToolbar();
        V();
        e0();
        this.f11051d.setImageDrawable(k2.u(CommunityMaterial.Icon.cmd_draw, R.color.white, 25));
        this.f11050c.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SignatureActivity.this.lambda$onCreate$0(view);
            }
        });
        if (this.f11063p) {
            y9.l(this.f11054g, 0, false);
        }
        this.f11051d.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SignatureActivity.this.lambda$onCreate$1(view);
            }
        });
    }

    @Override // com.cv.lufick.qrgenratorpro.history_fragment.DeleteItemsInterface
    public void onDeleteItems() {
        new MaterialDialog.e(this.f11054g).S(R.string.delete).m(q3.e(R.string.delete_confirm)).M(q3.e(R.string.delete)).K(new MaterialDialog.k() { // from class: com.cv.docscanner.c
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                SignatureActivity.this.Z(materialDialog, dialogAction);
            }
        }).F(q3.e(R.string.close)).I(new MaterialDialog.k() { // from class: com.cv.docscanner.d
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                materialDialog.dismiss();
            }
        }).P();
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(t0 t0Var) {
        to.c.d().u(t0Var);
        c0();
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

    @Override // h6.p.b
    public void p(final Bitmap bitmap, String str) {
        r2.j("Signature image size:" + e0.a(bitmap), 3);
        final MaterialDialog B1 = w4.B1(this.f11054g);
        m2.e.d(new Callable() { // from class: com.cv.docscanner.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                File X;
                X = SignatureActivity.this.X(bitmap);
                return X;
            }
        }).g(new m2.d() { // from class: com.cv.docscanner.g
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object Y;
                Y = SignatureActivity.this.Y(B1, eVar);
                return Y;
            }
        }, m2.e.f48664k);
    }
}
