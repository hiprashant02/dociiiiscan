package g5;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.model.IntroInfoDialogModel;
import com.cv.docscanner.proApp.InAppActivity;
import com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity;
import com.cv.lufick.common.ViewTypeModels.ViewLayout;
import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.EmptyStateEnum;
import com.cv.lufick.common.helper.PDFOperation;
import com.cv.lufick.common.model.e;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.ironsource.b9;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.community_material_typeface_library.CustomCDSFont;
import com.mikepenz.iconics.view.IconicsImageView;
import h6.b;
import h6.d;
import h6.f;
import h6.h;
import java.io.File;
import java.util.HashMap;
import java.util.Objects;
import o7.e;
/* compiled from: AppMainUIHelper.java */
/* loaded from: classes2.dex */
public class e2 {

    /* renamed from: a */
    public AppMainActivity f42995a;

    /* renamed from: b */
    r0 f42996b;

    /* renamed from: c */
    public ug.a f42997c;

    /* renamed from: e */
    l4.i f42999e;

    /* renamed from: d */
    HashMap<Long, Parcelable> f42998d = new HashMap<>();

    /* renamed from: f */
    boolean f43000f = false;

    /* compiled from: AppMainUIHelper.java */
    /* loaded from: classes2.dex */
    public class a extends xg.a<com.mikepenz.fastadapter.items.a> {
        a() {
            e2.this = r1;
        }

        public /* synthetic */ void h(com.mikepenz.fastadapter.items.a aVar, int i10) {
            e2.this.x0((com.cv.lufick.common.model.e) aVar, i10);
        }

        public /* synthetic */ void i(com.mikepenz.fastadapter.items.a aVar, int i10) {
            com.cv.lufick.common.model.q qVar = (com.cv.lufick.common.model.q) aVar;
            e2.this.f42999e.A(qVar.o(), i10, qVar);
        }

        public /* synthetic */ void j(com.mikepenz.fastadapter.items.a aVar, int i10) {
            e2.this.f42996b.I1((com.cv.lufick.common.model.q) aVar, i10);
        }

        public /* synthetic */ void k(com.cv.lufick.common.model.q qVar, com.mikepenz.fastadapter.items.a aVar, int i10) {
            e2.this.f42996b.K1(qVar, (com.cv.lufick.common.model.p) aVar, i10);
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof f.b) {
                return ((f.b) e0Var).f44237e;
            }
            if (e0Var instanceof h.b) {
                return ((h.b) e0Var).f44254e;
            }
            if (e0Var instanceof d.b) {
                return ((d.b) e0Var).f44219f;
            }
            if (e0Var instanceof b.C0563b) {
                return ((b.C0563b) e0Var).f44197e;
            }
            if (e0Var instanceof e.b) {
                return ((e.b) e0Var).f13839d;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: l */
        public void c(View view, int i10, sg.b<com.mikepenz.fastadapter.items.a> bVar, com.mikepenz.fastadapter.items.a aVar) {
            if (!e2.this.f42995a.f11092s.f43465i) {
                return;
            }
            if (aVar instanceof com.cv.lufick.common.model.e) {
                com.cv.lufick.common.helper.w4.f13631g.b(new a2(this, aVar, i10), 1000L);
            } else if (aVar instanceof com.cv.lufick.common.model.q) {
                com.cv.lufick.common.model.q qVar = (com.cv.lufick.common.model.q) aVar;
                if (com.cv.lufick.common.helper.y0.f(qVar)) {
                    com.cv.lufick.common.helper.w4.f13631g.b(new b2(this, aVar, i10), 1000L);
                } else if (com.cv.lufick.common.helper.y0.h(qVar)) {
                    com.cv.lufick.common.helper.w4.f13631g.b(new c2(this, aVar, i10), 1000L);
                }
            }
            if (aVar instanceof com.cv.lufick.common.model.p) {
                try {
                    com.cv.lufick.common.helper.w4.f13631g.b(new d2(this, CVDatabaseHandler.c2().S1(((com.cv.lufick.common.model.p) aVar).z()), aVar, i10), 1000L);
                } catch (Exception e10) {
                    o6.a.h(e10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppMainUIHelper.java */
    /* loaded from: classes2.dex */
    public class b extends xg.a {
        b() {
            e2.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof f.b) {
                return ((f.b) e0Var).f44247o;
            }
            if (e0Var instanceof h.b) {
                return ((h.b) e0Var).f44263n;
            }
            return null;
        }

        @Override // xg.a
        public void c(View view, int i10, sg.b bVar, sg.l lVar) {
            if ((lVar instanceof com.cv.lufick.common.model.q) && ((com.cv.lufick.common.model.q) lVar).f13973z.booleanValue()) {
                AppMainActivity appMainActivity = e2.this.f42995a;
                Toast.makeText(appMainActivity, appMainActivity.getString(R.string.document_moved_in_trash), 0).show();
            }
        }
    }

    /* compiled from: AppMainUIHelper.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class c {

        /* renamed from: a */
        static final /* synthetic */ int[] f43003a;

        static {
            int[] iArr = new int[BSMenu.values().length];
            f43003a = iArr;
            try {
                iArr[BSMenu.DELETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43003a[BSMenu.RENAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43003a[BSMenu.PDF_JPEG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43003a[BSMenu.ADD_TAG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f43003a[BSMenu.LOCK_MENU.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f43003a[BSMenu.BUCKET_COLOR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f43003a[BSMenu.MOVE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f43003a[BSMenu.ADD_TO_HOME_SCREEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f43003a[BSMenu.TIME_DATE_SETTING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public e2(AppMainActivity appMainActivity, r0 r0Var, l4.i iVar) {
        this.f42995a = appMainActivity;
        this.f42996b = r0Var;
        this.f42999e = iVar;
    }

    public static void B0(Context context, View view) {
        Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.fade_in);
        loadAnimation.setDuration(500L);
        view.startAnimation(loadAnimation);
        view.setVisibility(0);
    }

    private int C() {
        if (this.f42997c != null) {
            for (int i10 = 0; i10 < this.f42997c.I0().size(); i10++) {
                if (this.f42997c.G0(i10) instanceof com.cv.lufick.common.model.q) {
                    return i10;
                }
            }
        }
        return -1;
    }

    private void E(BSMenu bSMenu, com.cv.lufick.common.model.e eVar, int i10) {
        if (com.cv.lufick.common.helper.m3.i(eVar)) {
            n5.p.E(this.f42995a, eVar, new l1(this, bSMenu, eVar, i10));
        } else {
            h0(bSMenu, eVar, i10);
        }
    }

    private void E0(boolean z10, TextView textView, TextView textView2, IconicsImageView iconicsImageView, IconicsImageView iconicsImageView2, RadioButton radioButton, RadioButton radioButton2, MaterialCardView materialCardView, MaterialCardView materialCardView2) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (z10) {
            i10 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i10 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        textView.setTextColor(i10);
        if (z10) {
            i11 = com.lufick.globalappsmodule.theme.b.f30221e;
        } else {
            i11 = com.lufick.globalappsmodule.theme.b.f30219c;
        }
        textView2.setTextColor(i11);
        dh.c p10 = com.cv.lufick.common.helper.k2.p(CommunityMaterial.Icon3.cmd_view_list);
        if (z10) {
            i12 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i12 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        iconicsImageView.setIcon(p10.k(i12));
        dh.c p11 = com.cv.lufick.common.helper.k2.p(CommunityMaterial.Icon3.cmd_view_grid);
        if (z10) {
            i13 = com.lufick.globalappsmodule.theme.b.f30221e;
        } else {
            i13 = com.lufick.globalappsmodule.theme.b.f30219c;
        }
        iconicsImageView2.setIcon(p11.k(i13));
        radioButton.setChecked(z10);
        radioButton2.setChecked(!z10);
        int i17 = 4;
        if (z10) {
            i14 = 4;
        } else {
            i14 = 1;
        }
        materialCardView.setStrokeWidth(i14);
        if (z10) {
            i17 = 1;
        }
        materialCardView2.setStrokeWidth(i17);
        if (z10) {
            i15 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i15 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        materialCardView.setStrokeColor(i15);
        if (z10) {
            i16 = com.lufick.globalappsmodule.theme.b.f30221e;
        } else {
            i16 = com.lufick.globalappsmodule.theme.b.f30219c;
        }
        materialCardView2.setStrokeColor(i16);
    }

    private void F(Configuration configuration, LinearLayout linearLayout) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
        if (configuration.orientation == 2) {
            if (this.f42995a.f11081h == 0) {
                layoutParams.setMargins(0, com.cv.lufick.common.helper.q3.c(100), 0, 0);
            } else {
                layoutParams.setMargins(0, com.cv.lufick.common.helper.q3.c(30), 0, 0);
            }
        } else {
            layoutParams.setMargins(0, com.cv.lufick.common.helper.q3.c(100), 0, 0);
        }
        linearLayout.setLayoutParams(layoutParams);
    }

    private void G(Configuration configuration, LinearLayout linearLayout, ImageView imageView, boolean z10) {
        int i10;
        int i11;
        if (z10) {
            i11 = 300;
            i10 = 300;
        } else {
            i10 = 190;
            i11 = 230;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (configuration.orientation == 2) {
            linearLayout.setOrientation(0);
            layoutParams.width = com.cv.lufick.common.helper.q3.c(SubsamplingScaleImageView.ORIENTATION_180);
            layoutParams.height = com.cv.lufick.common.helper.q3.c(160);
        } else {
            linearLayout.setOrientation(1);
            layoutParams.width = com.cv.lufick.common.helper.q3.c(i11);
            layoutParams.height = com.cv.lufick.common.helper.q3.c(i10);
        }
        imageView.setLayoutParams(layoutParams);
    }

    public static void H(Activity activity) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("application/pdf");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        activity.startActivityForResult(intent, 77);
    }

    public static void I(androidx.appcompat.app.d dVar, String str, String str2, int i10, int i11, l6 l6Var) {
        Bundle bundle = new Bundle();
        w0(bundle, str, str2, i10, i11);
        e.f v10 = new e.f((Activity) dVar).x(R.string.document).p(true).y(true).u(true).p(false).q(true).v(new d1(l6Var));
        Objects.requireNonNull(l6Var);
        v10.w(new o1(l6Var)).t(com.cv.docscanner.views.r.class, bundle).o().show(dVar.getSupportFragmentManager(), "intro_dialog");
    }

    public /* synthetic */ void J(com.cv.lufick.common.model.e eVar, MaterialDialog materialDialog, DialogAction dialogAction) {
        com.cv.lufick.common.helper.c.d().f().k(AppMainActivity.N, materialDialog.s());
        if (com.cv.lufick.common.helper.c.d().f().c(AppMainActivity.N)) {
            this.f42996b.j1(eVar.i());
        } else {
            this.f42996b.t1(eVar.i());
        }
    }

    public /* synthetic */ void L() {
        this.f43000f = false;
    }

    public /* synthetic */ void M(BSMenu bSMenu, com.cv.lufick.common.model.e eVar, int i10, boolean z10) {
        h0(bSMenu, eVar, i10);
        if (z10) {
            m0(i10);
        }
    }

    public /* synthetic */ void O(com.cv.lufick.common.model.e eVar, int i10, String str, String str2) {
        eVar.I(CVDatabaseHandler.c2().I1(Long.valueOf(eVar.i())) + 1);
        eVar.G(str);
        CVDatabaseHandler.c2().M2(eVar);
        if (v3.D(this.f42995a, String.valueOf(eVar.i()))) {
            v3.G(this.f42995a, eVar.n(), eVar.i());
        }
        AppMainActivity appMainActivity = this.f42995a;
        if (appMainActivity != null) {
            appMainActivity.f11077d.notifyItemChanged(i10);
        }
    }

    public /* synthetic */ void P() {
        com.cv.lufick.common.helper.m3.f13519b = null;
        r0.x1(this.f42995a, true);
    }

    public /* synthetic */ void Q(int i10, int i11) {
        AppMainActivity appMainActivity = this.f42995a;
        if (i10 == appMainActivity.f11075b) {
            m0(i11);
            this.f42995a.f11075b = 0;
            return;
        }
        appMainActivity.m0();
    }

    public /* synthetic */ void S(String str, View view) {
        this.f42995a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    public /* synthetic */ void T(com.cv.lufick.common.model.e eVar, int i10, l6.c cVar) {
        E(cVar.f48275a, eVar, i10);
    }

    public /* synthetic */ void U(com.cv.lufick.common.model.e eVar, int i10) {
        E(BSMenu.RENAME, eVar, i10);
    }

    public static /* synthetic */ void W(androidx.appcompat.app.c cVar, Activity activity, View view) {
        cVar.dismiss();
        r0.N1(activity, 1);
    }

    public static /* synthetic */ void X(androidx.appcompat.app.c cVar, Activity activity, View view) {
        cVar.dismiss();
        r0.N1(activity, 2);
    }

    public /* synthetic */ void Y(MaterialDialog materialDialog, DialogAction dialogAction) {
        AppMainActivity appMainActivity = this.f42995a;
        appMainActivity.H.i(appMainActivity.G);
        materialDialog.dismiss();
    }

    public /* synthetic */ void Z(MaterialDialog materialDialog, DialogAction dialogAction) {
        H(this.f42995a);
        materialDialog.dismiss();
    }

    public /* synthetic */ void a0(TextView textView, TextView textView2, IconicsImageView iconicsImageView, IconicsImageView iconicsImageView2, RadioButton radioButton, RadioButton radioButton2, MaterialCardView materialCardView, MaterialCardView materialCardView2, View view) {
        E0(true, textView, textView2, iconicsImageView, iconicsImageView2, radioButton, radioButton2, materialCardView, materialCardView2);
    }

    public /* synthetic */ void b0(TextView textView, TextView textView2, IconicsImageView iconicsImageView, IconicsImageView iconicsImageView2, RadioButton radioButton, RadioButton radioButton2, MaterialCardView materialCardView, MaterialCardView materialCardView2, View view) {
        E0(false, textView, textView2, iconicsImageView, iconicsImageView2, radioButton, radioButton2, materialCardView, materialCardView2);
    }

    public static /* synthetic */ void c0(Switch r02, IconicsImageView iconicsImageView, int i10, int i11, CompoundButton compoundButton, boolean z10) {
        int i12;
        if (z10) {
            i12 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i12 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        r02.setTextColor(i12);
        dh.c p10 = com.cv.lufick.common.helper.k2.p(CommunityMaterial.Icon3.cmd_view_comfy);
        if (!z10) {
            i10 = i11;
        }
        iconicsImageView.setIcon(p10.k(i10));
    }

    public /* synthetic */ void d0(Switch r12, RadioButton radioButton, MaterialDialog materialDialog, DialogAction dialogAction) {
        w(r12, radioButton);
    }

    private void h0(BSMenu bSMenu, com.cv.lufick.common.model.e eVar, int i10) {
        switch (c.f43003a[bSMenu.ordinal()]) {
            case 1:
                y(eVar);
                return;
            case 2:
                String n10 = eVar.n();
                AppMainActivity appMainActivity = this.f42995a;
                new com.cv.lufick.common.helper.z(appMainActivity, appMainActivity.f11081h, new m1(this, eVar, i10)).F(com.cv.lufick.common.helper.q3.e(R.string.rename)).E(n10).u(true).H();
                return;
            case 3:
                this.f42996b.D1(eVar);
                return;
            case 4:
                r0.M1(this.f42995a, eVar);
                return;
            case 5:
                n5.p.D(this.f42995a, eVar, new n1(this));
                return;
            case 6:
                AppMainActivity appMainActivity2 = this.f42995a;
                com.cv.lufick.common.helper.p.g(appMainActivity2, eVar, new p1(this, appMainActivity2.f11075b, i10));
                return;
            case 7:
                e7.g(this.f42995a, eVar);
                return;
            case 8:
                if (!v3.D(this.f42995a, String.valueOf(eVar.i()))) {
                    v3.E(this.f42995a, null, eVar, eVar.n());
                    return;
                } else {
                    v3.F(this.f42995a);
                    return;
                }
            case 9:
                r0.s1(this.f42995a);
                return;
            default:
                return;
        }
    }

    /* renamed from: l0 */
    public void R() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        File A = com.cv.lufick.common.helper.w4.A(this.f42995a);
        AppMainActivity appMainActivity = this.f42995a;
        appMainActivity.f11080g = FileProvider.f(appMainActivity, this.f42995a.getPackageName() + ".provider", A);
        AppMainActivity appMainActivity2 = this.f42995a;
        com.cv.lufick.common.helper.w4.M(appMainActivity2, intent, appMainActivity2.f11080g);
        intent.putExtra("output", this.f42995a.f11080g);
        this.f42995a.startActivityForResult(intent, 2);
    }

    public static void p0() {
        s6.a.f52285a = com.cv.lufick.common.model.f.f13847d;
        to.c.d().p(new com.cv.lufick.common.misc.r0().a());
    }

    public static void s0(Menu menu, MenuItem menuItem, boolean z10) {
        for (int i10 = 0; i10 < menu.size(); i10++) {
            MenuItem item = menu.getItem(i10);
            if (item != menuItem) {
                item.setVisible(z10);
            }
        }
    }

    private void t0(EmptyStateEnum emptyStateEnum, TextView textView) {
        textView.setOnClickListener(new f1(this, com.cv.lufick.common.helper.q3.e(R.string.manage_tags_link)));
    }

    private void w(Switch r22, RadioButton radioButton) {
        ViewLayout viewLayout;
        com.cv.lufick.common.helper.w4.v(com.cv.lufick.common.helper.q3.e(R.string.click_list_view));
        if (r22.isChecked()) {
            if (radioButton.isChecked()) {
                viewLayout = ViewLayout.LIST_VIEW_COMPACT;
            } else {
                viewLayout = ViewLayout.GRID_VIEW_COMPAT;
            }
        } else if (radioButton.isChecked()) {
            viewLayout = ViewLayout.LIST_VIEW;
        } else {
            viewLayout = ViewLayout.GRID_VIEW;
        }
        com.cv.lufick.common.helper.e0.b(viewLayout, "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        com.cv.lufick.common.helper.w4.G1(viewLayout);
    }

    private static void w0(Bundle bundle, String str, String str2, int i10, int i11) {
        IntroInfoDialogModel introInfoDialogModel = new IntroInfoDialogModel();
        introInfoDialogModel.dialogTitle = str;
        introInfoDialogModel.dialogDescription = str2;
        introInfoDialogModel.dialogImage = i10;
        introInfoDialogModel.color = i11;
        bundle.putParcelable("info_dialog_key", introInfoDialogModel);
    }

    private void y(com.cv.lufick.common.model.e eVar) {
        MaterialDialog.e T = new MaterialDialog.e(this.f42995a).T(com.cv.lufick.common.helper.q3.e(R.string.confirmation));
        T.m(com.cv.lufick.common.helper.q3.e(R.string.delete_confirm) + " \n " + eVar.n()).f(false).M(com.cv.lufick.common.helper.q3.e(R.string.delete)).K(new q1(this, eVar)).F(com.cv.lufick.common.helper.q3.e(R.string.cancel)).I(new r1()).h(com.cv.lufick.common.helper.q3.e(R.string.move_to_trash), com.cv.lufick.common.helper.c.d().f().d(AppMainActivity.N, true), null).P();
    }

    public static void y0(Activity activity) {
        View inflate = activity.getLayoutInflater().inflate(R.layout.inflate_voter_id_card, (ViewGroup) null);
        androidx.appcompat.app.c w10 = new bb.b(activity).v(inflate).w();
        IconicsImageView iconicsImageView = (IconicsImageView) inflate.findViewById(R.id.close_img);
        iconicsImageView.setIcon(com.cv.lufick.common.helper.k2.q(CommunityMaterial.Icon.cmd_close).D(9).m(R.color.white));
        ScrollView scrollView = (ScrollView) inflate.findViewById(R.id.parent_id_card_layout);
        scrollView.setVisibility(0);
        scrollView.setPadding(0, 0, 0, 0);
        iconicsImageView.setOnClickListener(new g1(w10));
        ((MaterialButton) inflate.findViewById(R.id.one_side_id_btn)).setOnClickListener(new h1(w10, activity));
        ((MaterialButton) inflate.findViewById(R.id.two_side_id_btn)).setOnClickListener(new i1(w10, activity));
    }

    private void z0() {
        new MaterialDialog.e(this.f42995a).T(com.cv.lufick.common.helper.q3.e(R.string.warning)).m(com.cv.lufick.common.helper.q3.e(R.string.size_increment_warning)).M(com.cv.lufick.common.helper.q3.e(R.string.import_as_image)).K(new z1(this)).H(com.cv.lufick.common.helper.q3.e(R.string.import_as_pdf)).J(new e1(this)).P();
    }

    public void A() {
        if (this.f43000f) {
            this.f42995a.finish();
            return;
        }
        this.f43000f = true;
        Toast.makeText(this.f42995a, (int) R.string.pressagain, 0).show();
        new Handler().postDelayed(new s1(this), 2000L);
    }

    public void A0() {
        int i10;
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        int i13;
        boolean z12;
        int i14;
        int i15;
        View inflate = LayoutInflater.from(this.f42995a).inflate(R.layout.view_mode_new_layout, (ViewGroup) null);
        ViewLayout i16 = h6.a.i(com.cv.lufick.common.helper.c.d(), "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.list_item);
        LinearLayout linearLayout2 = (LinearLayout) inflate.findViewById(R.id.grid_item);
        TextView textView = (TextView) inflate.findViewById(R.id.list_text_view);
        TextView textView2 = (TextView) inflate.findViewById(R.id.grid_text_view);
        MaterialCardView materialCardView = (MaterialCardView) inflate.findViewById(R.id.list_card);
        MaterialCardView materialCardView2 = (MaterialCardView) inflate.findViewById(R.id.grid_card);
        RadioButton radioButton = (RadioButton) inflate.findViewById(R.id.list_btn);
        RadioButton radioButton2 = (RadioButton) inflate.findViewById(R.id.grid_btn);
        Switch r52 = (Switch) inflate.findViewById(R.id.compact_item);
        IconicsImageView iconicsImageView = (IconicsImageView) inflate.findViewById(R.id.list_image);
        IconicsImageView iconicsImageView2 = (IconicsImageView) inflate.findViewById(R.id.grid_image);
        IconicsImageView iconicsImageView3 = (IconicsImageView) inflate.findViewById(R.id.compact_grid_image);
        textView.setText(R.string.list);
        textView2.setText(R.string.grid);
        int i17 = com.lufick.globalappsmodule.theme.b.f30219c;
        int i18 = com.lufick.globalappsmodule.theme.b.f30221e;
        ViewLayout viewLayout = ViewLayout.LIST_VIEW;
        if (i16 != viewLayout && i16 != ViewLayout.LIST_VIEW_COMPACT) {
            i11 = i18;
            i10 = i11;
        } else {
            i10 = i18;
            i11 = i17;
        }
        ViewLayout viewLayout2 = ViewLayout.GRID_VIEW;
        if (i16 != viewLayout2 && i16 != ViewLayout.GRID_VIEW_COMPAT) {
            i12 = i10;
        } else {
            i12 = i17;
        }
        textView.setTextColor(i11);
        textView2.setTextColor(i12);
        iconicsImageView.setIcon(com.cv.lufick.common.helper.k2.p(CommunityMaterial.Icon3.cmd_view_list).k(i11));
        iconicsImageView2.setIcon(com.cv.lufick.common.helper.k2.p(CommunityMaterial.Icon3.cmd_view_grid).k(i12));
        if (i16 != viewLayout && i16 != ViewLayout.LIST_VIEW_COMPACT) {
            z10 = false;
        } else {
            z10 = true;
        }
        radioButton.setChecked(z10);
        if (i16 != viewLayout2 && i16 != ViewLayout.GRID_VIEW_COMPAT) {
            z11 = false;
        } else {
            z11 = true;
        }
        radioButton2.setChecked(z11);
        int i19 = 4;
        if (i16 != viewLayout && i16 != ViewLayout.LIST_VIEW_COMPACT) {
            i13 = 1;
        } else {
            i13 = 4;
        }
        materialCardView.setStrokeWidth(i13);
        if (i16 != viewLayout2 && i16 != ViewLayout.GRID_VIEW_COMPAT) {
            i19 = 1;
        }
        materialCardView2.setStrokeWidth(i19);
        materialCardView.setStrokeColor(i11);
        materialCardView2.setStrokeColor(i12);
        if (i16 != ViewLayout.GRID_VIEW_COMPAT && i16 != ViewLayout.LIST_VIEW_COMPACT) {
            z12 = false;
        } else {
            z12 = true;
        }
        r52.setChecked(z12);
        RecyclerView.o layoutManager = this.f42995a.f11074a.getLayoutManager();
        if (layoutManager != null) {
            if (layoutManager instanceof GridLayoutManager) {
                this.f42995a.f11090q.f51521c = ((GridLayoutManager) layoutManager).i2();
            } else {
                this.f42995a.f11090q.f51521c = ((LinearLayoutManager) layoutManager).i2();
            }
        }
        linearLayout.setOnClickListener(new u1(this, textView, textView2, iconicsImageView, iconicsImageView2, radioButton, radioButton2, materialCardView, materialCardView2));
        linearLayout2.setOnClickListener(new v1(this, textView, textView2, iconicsImageView, iconicsImageView2, radioButton, radioButton2, materialCardView, materialCardView2));
        if (r52.isChecked()) {
            i14 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i14 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        r52.setTextColor(i14);
        dh.c p10 = com.cv.lufick.common.helper.k2.p(CommunityMaterial.Icon3.cmd_view_comfy);
        if (r52.isChecked()) {
            i15 = i17;
        } else {
            i15 = i10;
        }
        iconicsImageView3.setIcon(p10.k(i15));
        r52.setOnCheckedChangeListener(new w1(r52, iconicsImageView3, i17, i10));
        new MaterialDialog.e(this.f42995a).o(inflate, true).t(com.cv.lufick.common.helper.k2.p(CommunityMaterial.Icon.cmd_eye)).S(R.string.view_mode).f(false).L(R.string.apply).E(R.string.cancel).K(new x1(this, r52, radioButton)).I(new y1()).P();
    }

    public int B() {
        try {
            ug.a aVar = this.f42997c;
            if (aVar == null) {
                return 0;
            }
            return aVar.I0().size();
        } catch (Exception e10) {
            o6.a.h(e10);
            return 0;
        }
    }

    public void C0() {
        try {
            if (com.cv.lufick.common.helper.c.d().f().d("start_screen", false)) {
                if (com.cv.docscanner.cameraX.k0.m()) {
                    j0();
                } else {
                    this.f42995a.startActivityForResult(new Intent(this.f42995a, NewCameraXActivity.class), 3);
                }
            }
        } catch (Exception e10) {
            String h10 = o6.a.h(e10);
            com.cv.lufick.common.helper.w4.v("AppMainActivity startScreen (AppMainUiHelper) = " + h10);
        }
    }

    public int D() {
        ug.a aVar = this.f42997c;
        int i10 = 0;
        if (aVar == null) {
            return 0;
        }
        for (Object obj : aVar.I0()) {
            if ((obj instanceof com.cv.lufick.common.model.e) || (obj instanceof com.cv.lufick.common.model.q) || (obj instanceof com.cv.lufick.common.model.p)) {
                i10++;
            }
        }
        return i10;
    }

    public void D0(long j10, int i10) {
        if (j10 == 0) {
            if (this.f42995a.f11095v.c()) {
                this.f42995a.f11095v.f();
            } else {
                this.f42995a.o0(com.cv.lufick.common.helper.q3.e(R.string.application_name), "");
            }
            com.cv.lufick.common.helper.k2.v(this.f42995a.f11085l, CommunityMaterial.Icon3.cmd_menu);
        } else {
            com.cv.lufick.common.model.e F1 = CVDatabaseHandler.c2().F1(j10);
            if (F1 != null) {
                this.f42995a.o0(F1.n(), "");
            }
            com.cv.lufick.common.helper.k2.v(this.f42995a.f11085l, CommunityMaterial.Icon.cmd_arrow_left);
        }
        z(i10);
        this.f42995a.B.e(j10);
    }

    public void f0(Configuration configuration) {
        try {
            AppMainActivity appMainActivity = this.f42995a;
            LinearLayout linearLayout = appMainActivity.f11079f;
            LinearLayout linearLayout2 = appMainActivity.C;
            LinearLayout linearLayout3 = (LinearLayout) appMainActivity.findViewById(R.id.empty_view_scrollbar);
            ImageView imageView = (ImageView) this.f42995a.findViewById(R.id.empty_image_view);
            ImageView imageView2 = (ImageView) this.f42995a.findViewById(R.id.empty_image_view_search);
            if (linearLayout != null) {
                G(configuration, linearLayout, imageView, false);
            }
            if (linearLayout2 != null) {
                G(configuration, linearLayout2, imageView2, true);
            }
            if (linearLayout3 != null) {
                F(configuration, linearLayout3);
            }
            AppMainActivity appMainActivity2 = this.f42995a;
            appMainActivity2.f11097x.p(appMainActivity2.f11091r.D());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void g0(Menu menu) {
        menu.clear();
        ih.b.b(this.f42995a.getMenuInflater(), this.f42995a, R.menu.app_main_toolbar, menu, true);
        menu.findItem(R.id.group_by).setVisible(false);
        if (!com.cv.lufick.common.helper.w4.V0()) {
            MenuItem findItem = menu.findItem(R.id.app_pro);
            findItem.setIcon(com.cv.lufick.common.helper.k2.i(CommunityMaterial.Icon.cmd_crown).m(R.color.colorAccent));
            findItem.setVisible(true);
        }
    }

    public boolean i0(MenuItem menuItem) {
        switch (menuItem.getItemId()) {
            case R.id.app_pro /* 2131362022 */:
                this.f42995a.startActivity(new Intent(this.f42995a, InAppActivity.class));
                return true;
            case R.id.create_folder /* 2131362442 */:
                this.f42996b.Y(this.f42995a);
                return true;
            case R.id.group_by /* 2131362888 */:
                this.f42996b.J1();
                return true;
            case R.id.import_document /* 2131363016 */:
                this.f42995a.f11097x.f();
                return true;
            case R.id.import_from_gallary /* 2131363017 */:
                i5.c.a(this.f42995a);
                return true;
            case R.id.import_pdf /* 2131363019 */:
                z0();
                return true;
            case R.id.multi_select /* 2131363419 */:
                int C = C();
                if (C >= 0) {
                    this.f42995a.f11092s.r(C);
                    this.f42995a.f11074a.t1(C);
                } else {
                    Toast.makeText(this.f42995a, (int) R.string.no_document_to_select, 0).show();
                }
                return true;
            case R.id.passport_photo /* 2131363596 */:
                this.f42996b.r1();
                return true;
            case R.id.pdf_jpeg /* 2131363621 */:
                r0.q1(this.f42995a, r4.n.g(this.f42997c.I0(), true), null);
                return true;
            case R.id.pdf_options /* 2131363626 */:
                com.cv.lufick.common.model.a aVar = new com.cv.lufick.common.model.a();
                aVar.g(PDFOperation.PDF_TOOLKIT);
                Intent intent = new Intent(this.f42995a, AdvancePDFActivity.class);
                intent.putExtra("PDF_TOOL_LIST_DATA", aVar);
                this.f42995a.startActivity(intent);
                return true;
            case R.id.photo_id_photo /* 2131363640 */:
                y0(this.f42995a);
                return true;
            case R.id.sort_by_section /* 2131364221 */:
                this.f42996b.G1();
                return true;
            case R.id.sync_now /* 2131364298 */:
                com.cv.lufick.cloudsystem.sync.a.d(this.f42995a, true);
                return true;
            case R.id.view_mode_new /* 2131364604 */:
                A0();
                return true;
            default:
                return this.f42995a.r0(menuItem);
        }
    }

    public void j0() {
        try {
            R();
        } catch (SecurityException unused) {
            this.f42995a.getPermissionHelper().c(new t1(this));
        } catch (Throwable th2) {
            Toast.makeText(this.f42995a, o6.a.h(th2), 0).show();
        }
    }

    public void k0() {
        if (com.cv.docscanner.cameraX.k0.m()) {
            j0();
            return;
        }
        Intent intent = new Intent(this.f42995a, NewCameraXActivity.class);
        intent.putExtra("bucketid", this.f42995a.f11081h);
        this.f42995a.startActivityForResult(intent, 3);
    }

    public void m0(int i10) {
        if (i10 < 0) {
            return;
        }
        try {
            ug.a aVar = this.f42997c;
            if (aVar != null) {
                aVar.notifyItemChanged(i10);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void n0(long j10, boolean z10) {
        try {
            if (this.f42998d.get(Long.valueOf(j10)) != null && !z10) {
                r0.y1(this.f42995a.f11074a, this.f42998d.get(Long.valueOf(j10)));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void o0(long j10) {
        try {
            this.f42998d.put(Long.valueOf(j10), r0.m0(this.f42995a.f11074a));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void q0(EmptyStateEnum emptyStateEnum) {
        int i10;
        try {
            AppMainActivity appMainActivity = this.f42995a;
            if (appMainActivity == null) {
                return;
            }
            TextView textView = (TextView) this.f42995a.findViewById(R.id.empty_state_description);
            LinearLayout linearLayout = (LinearLayout) this.f42995a.findViewById(R.id.empty_state_link_layout);
            TextView textView2 = (TextView) this.f42995a.findViewById(R.id.empty_state_link_left_text);
            TextView textView3 = (TextView) this.f42995a.findViewById(R.id.empty_state_link_right_text);
            TextView textView4 = (TextView) this.f42995a.findViewById(R.id.empty_state_space_view);
            ((TextView) this.f42995a.findViewById(R.id.empty_state_title)).setText(emptyStateEnum.getTitle());
            ((ImageView) appMainActivity.findViewById(R.id.empty_image_view)).setImageResource(emptyStateEnum.getImage());
            Button button = this.f42995a.f11084k;
            int i11 = 0;
            if (emptyStateEnum.isDemoBtnEnabled()) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            button.setVisibility(i10);
            if (emptyStateEnum.getDescription() != 0) {
                textView.setVisibility(0);
                textView.setText(com.cv.docscanner.views.r.v(com.cv.lufick.common.helper.q3.e(emptyStateEnum.getDescription())));
            } else {
                textView.setVisibility(8);
            }
            if (emptyStateEnum.getLinkTextL() != 0) {
                linearLayout.setVisibility(0);
                textView2.setText(com.cv.docscanner.views.r.v(com.cv.lufick.common.helper.q3.e(emptyStateEnum.getLinkTextL())));
                textView3.setText(emptyStateEnum.getLinkTextR());
                t0(emptyStateEnum, textView3);
            } else {
                linearLayout.setVisibility(8);
            }
            if (emptyStateEnum != EmptyStateEnum.TAG_DEFAULT) {
                i11 = 8;
            }
            textView4.setVisibility(i11);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void r0() {
        this.f42997c.n0(new a());
        this.f42997c.n0(new b());
    }

    public void u0(Intent intent) {
        if (intent != null && intent.getExtras() != null) {
            Bundle extras = intent.getExtras();
            if (extras.containsKey("translate")) {
                new c5.a(this.f42995a).c();
            } else if (extras.containsKey("offer")) {
                new c5.a(this.f42995a).b(extras.getString("offer"));
            } else if (extras.containsKey("AUTH_ERROR")) {
                com.cv.lufick.cloudsystem.sync.l0.v(this.f42995a, extras.getString("AUTH_ERROR"));
            } else if (extras.containsKey("SYNC_CONFLICT_ERROR")) {
                com.cv.lufick.cloudsystem.sync.l0.j(this.f42995a);
            } else {
                String stringExtra = intent.getStringExtra("NOTIFICATION_TITLE_INTENT_KEY");
                String stringExtra2 = intent.getStringExtra("NOTIFICATION_MESSAGE_INTENT_KEY");
                if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(stringExtra2)) {
                    new c5.f(this.f42995a, intent).c();
                } else {
                    new c5.a(this.f42995a).a(extras.getString(b9.h.D0), extras.getString("message"));
                }
            }
        }
    }

    public void v0() {
        try {
            long j10 = s6.a.f52285a.f13850a;
            if (j10 == 1) {
                q0(EmptyStateEnum.RECENT_TAG);
            } else if (j10 == 2) {
                q0(EmptyStateEnum.FAVOURITE_TAG);
            } else if (this.f42995a.f11081h == 0) {
                q0(EmptyStateEnum.TAG_DEFAULT);
            } else {
                q0(EmptyStateEnum.BUCKET_DEFAULT);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void x() {
        if (s6.a.f52285a == com.cv.lufick.common.model.f.f13849f || s6.a.f52285a == com.cv.lufick.common.model.f.f13848e) {
            p0();
        }
        this.f42995a.f11090q.j();
    }

    public void x0(com.cv.lufick.common.model.e eVar, int i10) {
        j6.j jVar = new j6.j(this.f42995a, eVar.n());
        jVar.f47003a = true;
        jVar.j(BSMenu.PDF_JPEG, m6.e.i(CustomCDSFont.Icon.cds_document_file_pdf1, R.color.red_500), false);
        jVar.l(BSMenu.LOCK_MENU, com.cv.lufick.common.helper.m3.e(eVar), m6.e.i(CommunityMaterial.Icon2.cmd_lock, R.color.orange_500), false);
        jVar.j(BSMenu.BUCKET_COLOR, m6.e.i(CommunityMaterial.Icon3.cmd_palette, R.color.green_500), false);
        jVar.n(new l6.d(0));
        jVar.j(BSMenu.MOVE, m6.e.l(CommunityMaterial.Icon.cmd_cursor_move), true);
        jVar.j(BSMenu.RENAME, m6.e.l(CommunityMaterial.Icon3.cmd_rename_box), true);
        jVar.n(new l6.d(56));
        jVar.j(BSMenu.ADD_TAG, m6.e.l(CommunityMaterial.Icon3.cmd_tag_plus), true);
        jVar.j(BSMenu.ADD_TO_HOME_SCREEN, m6.e.l(CommunityMaterial.Icon2.cmd_home_export_outline), true);
        jVar.j(BSMenu.DELETE, m6.e.l(CommunityMaterial.Icon.cmd_delete), true);
        jVar.j(BSMenu.TIME_DATE_SETTING, m6.e.l(CommunityMaterial.Icon.cmd_calendar), true);
        jVar.E(new j1(this, eVar, i10));
        jVar.F(new k1(this, eVar, i10));
        jVar.H(null, m6.e.k(CommunityMaterial.Icon2.cmd_folder).k(h6.k.b(eVar)));
        jVar.K(com.cv.lufick.common.helper.q3.e(R.string.calculating));
        jVar.s().show();
        m6.e.f(eVar, jVar.f47019q);
    }

    public void z(int i10) {
        f0(this.f42995a.getResources().getConfiguration());
        if (i10 > 0) {
            this.f42995a.f11079f.setVisibility(8);
            return;
        }
        this.f42995a.f11079f.setVisibility(0);
        v0();
    }
}
