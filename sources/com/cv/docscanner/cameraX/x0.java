package com.cv.docscanner.cameraX;

import android.content.Intent;
import android.graphics.PorterDuff;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.docscanner.SignatureActivity;
import com.cv.docscanner.activity.SettingsNativeActivity;
import com.cv.docscanner.cameraview.CameraViewOCRPagerActivity;
import com.cv.docscanner.cameraview.CameraViewPagerActivity;
import com.cv.docscanner.helper.SliderLayoutManager;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.ExportModeEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.o8;
import g5.x2;
import g5.y2;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: CameraXUIManager.java */
/* loaded from: classes2.dex */
public class x0 {

    /* renamed from: a  reason: collision with root package name */
    private NewCameraXActivity f11752a;

    /* renamed from: b  reason: collision with root package name */
    private k0 f11753b;

    /* renamed from: c  reason: collision with root package name */
    public RecyclerView f11754c;

    /* renamed from: d  reason: collision with root package name */
    public RecyclerView f11755d;

    /* renamed from: e  reason: collision with root package name */
    public ug.a f11756e;

    /* renamed from: f  reason: collision with root package name */
    private CameraGridLines f11757f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f11758g;

    /* renamed from: h  reason: collision with root package name */
    private TextView f11759h;

    /* renamed from: i  reason: collision with root package name */
    public LinearLayout f11760i;

    /* renamed from: j  reason: collision with root package name */
    public MaterialCardView f11761j;

    /* renamed from: k  reason: collision with root package name */
    private Handler f11762k = new Handler();

    /* renamed from: l  reason: collision with root package name */
    private b f11763l;

    /* renamed from: m  reason: collision with root package name */
    private c f11764m;

    /* renamed from: n  reason: collision with root package name */
    public ImageView f11765n;

    /* renamed from: o  reason: collision with root package name */
    j f11766o;

    /* renamed from: p  reason: collision with root package name */
    public SpiritLevelView f11767p;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CameraXUIManager.java */
    /* loaded from: classes2.dex */
    public class a implements com.cv.lufick.common.misc.l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ExportModeEnum f11768a;

        a(ExportModeEnum exportModeEnum) {
            this.f11768a = exportModeEnum;
        }

        @Override // com.cv.lufick.common.misc.l
        public void a() {
            if (this.f11768a != com.cv.lufick.common.misc.i.b()) {
                x0.this.f11752a.L0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CameraXUIManager.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (com.cv.lufick.common.helper.e0.N(x0.this.f11752a)) {
                    return;
                }
                x0.this.f11765n.setAlpha(0.5f);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        /* synthetic */ b(x0 x0Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CameraXUIManager.java */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (com.cv.lufick.common.helper.e0.N(x0.this.f11752a)) {
                    return;
                }
                x0.this.f11752a.b1();
                x0.this.K(true);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        /* synthetic */ c(x0 x0Var, a aVar) {
            this();
        }
    }

    public x0(NewCameraXActivity newCameraXActivity, j jVar) {
        this.f11752a = newCameraXActivity;
        this.f11753b = newCameraXActivity.f11500q;
        this.f11766o = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean B(sg.b bVar, View view, sg.c cVar, e0 e0Var, int i10) {
        p(e0Var, bVar);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        try {
            u4.j jVar = this.f11752a.f11503t;
            if (jVar == null) {
                return;
            }
            ArrayList<com.cv.lufick.common.model.p> e10 = jVar.e();
            if (e10 != null && !e10.isEmpty()) {
                this.f11761j.setVisibility(0);
                File f10 = jVar.f();
                if (f10 != null) {
                    com.bumptech.glide.b.v(this.f11752a).s(f10).c().g(com.bumptech.glide.load.engine.i.f9681b).o0(true).I0(this.f11758g);
                }
                this.f11759h.setText(Integer.toString(e10.size()));
            } else {
                this.f11761j.setVisibility(8);
            }
            J();
        } catch (Exception e11) {
            String h10 = o6.a.h(e11);
            w4.v("NewCameraXActivity showImageView Error " + h10);
            Toast.makeText(this.f11752a, h10, 0).show();
        }
    }

    private void H() {
        ei.d e10 = ei.d.e(this.f11752a, R.layout.camerax_setting_custom_layout);
        e10.n(new ei.f() { // from class: com.cv.docscanner.cameraX.s0
            @Override // ei.f
            public final void a() {
                x0.this.u();
            }
        });
        e10.f(true);
        e10.o(q3.e(R.string.camera_setting));
        e10.m(false);
        e10.h(false);
        e10.g();
        e10.l(R.color.black_transparent_75);
        e10.p();
        View i10 = e10.i();
        if (i10 == null) {
            Toast.makeText(this.f11752a, (int) R.string.some_error_occurred, 1).show();
            return;
        }
        RecyclerView recyclerView = (RecyclerView) i10.findViewById(R.id.camera_setting_recycle_view);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new l(CommunityMaterial.Icon.cmd_camera, CameraSettingEnum.CAPTURESOUND));
        arrayList.add(new l(CommunityMaterial.Icon.cmd_cellphone_sound, CameraSettingEnum.FOCUSSOUND));
        arrayList.add(new l(CommunityMaterial.Icon.cmd_crop, CameraSettingEnum.CROPDIALOG).withSelectable(false));
        arrayList.add(new l(CommunityMaterial.Icon2.cmd_image_filter_none, CameraSettingEnum.COLOR_FILTER).withSelectable(false));
        arrayList.add(new l(CommunityMaterial.Icon3.cmd_screen_rotation, CameraSettingEnum.DEFAULT_ROTATION).withSelectable(false));
        arrayList.add(new l(CommunityMaterial.Icon.cmd_cog, CameraSettingEnum.SETTING).withSelectable(false));
        arrayList.add(new l(CommunityMaterial.Icon2.cmd_home, CameraSettingEnum.HOMESCREEN));
        arrayList.add(new l(CommunityMaterial.Icon.cmd_circle_slice_4, CameraSettingEnum.SPIRIT_LEVEL));
        arrayList.add(new l(CommunityMaterial.Icon3.cmd_quality_high, CameraSettingEnum.SAVE_QUALITY));
        arrayList.add(new l(CommunityMaterial.Icon3.cmd_timer, CameraSettingEnum.AUTO_CAPTURE_TIMER));
        tg.a aVar = new tg.a();
        final sg.b l02 = sg.b.l0(aVar);
        recyclerView.setAdapter(l02);
        recyclerView.setLayoutManager(new GridLayoutManager(this.f11752a, 3));
        aVar.r(arrayList);
        l02.y0(true);
        l02.z0(true);
        l02.p0(true);
        l02.m0(true);
        l02.q0(new xg.h() { // from class: com.cv.docscanner.cameraX.t0
            @Override // xg.h
            public final boolean k(View view, sg.c cVar, sg.l lVar, int i11) {
                boolean x10;
                x10 = x0.this.x(l02, view, cVar, (l) lVar, i11);
                return x10;
            }
        });
        ((MaterialButton) i10.findViewById(R.id.camera_setting_close_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x0.this.y(view);
            }
        });
    }

    private void J() {
        try {
            u4.j jVar = this.f11752a.f11503t;
            if (jVar == null) {
                return;
            }
            if (!jVar.e().isEmpty()) {
                this.f11752a.f11490g.setVisibility(0);
            } else {
                this.f11752a.f11490g.setVisibility(8);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void N() {
        if (m0.d()) {
            this.f11767p.setVisibility(0);
        } else {
            this.f11767p.setVisibility(8);
        }
    }

    private ArrayList<y0> l() {
        CaptureTypeMenuEnum captureTypeMenuEnum;
        ArrayList<y0> arrayList = new ArrayList<>();
        NewCameraXActivity newCameraXActivity = this.f11752a;
        if (newCameraXActivity.K && (captureTypeMenuEnum = newCameraXActivity.f11484a) != null) {
            arrayList.add(new y0(4, captureTypeMenuEnum).withIdentifier(4L));
            return arrayList;
        }
        arrayList.add(new y0(0, CaptureTypeMenuEnum.PHOTO).withIdentifier(0L));
        arrayList.add(new y0(1, CaptureTypeMenuEnum.ID).withIdentifier(1L));
        arrayList.add(new y0(2, CaptureTypeMenuEnum.DOCUMENT).withIdentifier(2L));
        arrayList.add(new y0(3, CaptureTypeMenuEnum.BOOK).withIdentifier(3L));
        arrayList.add(new y0(4, CaptureTypeMenuEnum.SIGNATURE).withIdentifier(4L));
        arrayList.add(new y0(5, CaptureTypeMenuEnum.QR).withIdentifier(5L));
        arrayList.add(new y0(6, CaptureTypeMenuEnum.OCR).withIdentifier(6L));
        return arrayList;
    }

    private void p(e0 e0Var, sg.b bVar) {
        CameraXHeaderMenuEnum cameraXHeaderMenuEnum = e0Var.f11583b;
        if (cameraXHeaderMenuEnum == CameraXHeaderMenuEnum.BACK) {
            this.f11752a.onBackPressed();
        } else if (cameraXHeaderMenuEnum == CameraXHeaderMenuEnum.FLASHLIGHT) {
            if (this.f11753b.i(this.f11752a)) {
                k0 k0Var = this.f11753b;
                NewCameraXActivity newCameraXActivity = this.f11752a;
                k0Var.G(newCameraXActivity, newCameraXActivity.f11499p, newCameraXActivity.f11493j, bVar);
                return;
            }
            Toast.makeText(this.f11752a, q3.e(R.string.your_device_did_not_support_flash_light), 0).show();
        } else if (cameraXHeaderMenuEnum == CameraXHeaderMenuEnum.GRID) {
            if (this.f11757f.getVisibility() == 0) {
                this.f11757f.setVisibility(4);
            } else {
                this.f11757f.setVisibility(0);
            }
        } else if (cameraXHeaderMenuEnum == CameraXHeaderMenuEnum.CAMERAROTATE) {
            if (l0.f11648b == 1) {
                l0.f11648b = 0;
            } else {
                l0.f11648b = 1;
            }
            this.f11752a.L0();
        } else if (cameraXHeaderMenuEnum == CameraXHeaderMenuEnum.SETTING) {
            H();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(View view) {
        Intent intent;
        if (this.f11752a.x0()) {
            Toast.makeText(this.f11752a, q3.e(R.string.please_wait_processing), 0).show();
            return;
        }
        w4.f13630f = false;
        NewCameraXActivity newCameraXActivity = this.f11752a;
        if (newCameraXActivity.f11484a == CaptureTypeMenuEnum.SIGNATURE) {
            Intent intent2 = new Intent(this.f11752a.getApplicationContext(), SignatureActivity.class);
            intent2.putExtra("HIDE_SIGNATURE_BUTTON_VIEW", true);
            this.f11752a.startActivity(intent2);
            return;
        }
        u4.j jVar = newCameraXActivity.f11503t;
        if (jVar != null && jVar.g() != null && this.f11752a.f11503t.e().size() > 0) {
            if (this.f11752a.f11484a == CaptureTypeMenuEnum.OCR) {
                intent = new Intent(this.f11752a, CameraViewOCRPagerActivity.class);
            } else {
                intent = new Intent(this.f11752a, CameraViewPagerActivity.class);
            }
            intent.putExtra("CURRENT_MODE_FOR_OTHER_ACTIVITY", this.f11752a.f11484a.name());
            intent.putExtra(l0.f11662p, com.cv.lufick.common.model.p.o(this.f11752a.f11503t.e()));
            this.f11752a.startActivityForResult(intent, 201);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        if (this.f11752a.p0() != null) {
            this.f11752a.p0().n0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(ColorOptionEnum colorOptionEnum) {
        if (colorOptionEnum != null) {
            this.f11752a.P = colorOptionEnum;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        u4.j jVar = this.f11752a.f11503t;
        if (jVar instanceof u4.f) {
            ((u4.f) jVar).S();
        }
        q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean x(sg.b bVar, View view, sg.c cVar, l lVar, int i10) {
        CameraSettingEnum cameraSettingEnum = lVar.f11642b;
        if (cameraSettingEnum == CameraSettingEnum.SETTING) {
            lVar.withSetSelected(false);
            this.f11752a.startActivity(new Intent(this.f11752a, SettingsNativeActivity.class));
        } else if (cameraSettingEnum == CameraSettingEnum.DEFAULT_ROTATION) {
            lVar.withSetSelected(false);
            this.f11753b.z(this.f11752a);
            q();
        } else if (cameraSettingEnum == CameraSettingEnum.CROPDIALOG) {
            lVar.withSetSelected(false);
            this.f11766o.u(null);
            q();
        } else if (cameraSettingEnum == CameraSettingEnum.COLOR_FILTER) {
            NewCameraXActivity newCameraXActivity = this.f11752a;
            x2.h(newCameraXActivity, newCameraXActivity.P, new y2() { // from class: com.cv.docscanner.cameraX.v0
                @Override // g5.y2
                public final void a(ColorOptionEnum colorOptionEnum) {
                    x0.this.v(colorOptionEnum);
                }
            });
            q();
        } else if (cameraSettingEnum == CameraSettingEnum.SAVE_QUALITY) {
            o8.i(this.f11752a, new a(com.cv.lufick.common.misc.i.b()));
            q();
        } else if (cameraSettingEnum == CameraSettingEnum.AUTO_CAPTURE_TIMER) {
            o8.j(this.f11752a, new com.cv.lufick.common.misc.l() { // from class: com.cv.docscanner.cameraX.w0
                @Override // com.cv.lufick.common.misc.l
                public final void a() {
                    x0.this.w();
                }
            });
        } else if (cameraSettingEnum == CameraSettingEnum.SPIRIT_LEVEL) {
            q();
            if (this.f11752a.L.a()) {
                if (m0.d()) {
                    m0.f(false);
                    this.f11767p.setVisibility(8);
                    this.f11752a.L.b();
                } else {
                    m0.f(true);
                    this.f11767p.setVisibility(0);
                    this.f11752a.L.e();
                }
            } else {
                Toast.makeText(this.f11752a, q3.e(R.string.system_did_not_support_sensor), 0).show();
            }
        } else if (!k0.r(lVar)) {
            com.cv.lufick.common.helper.c.d().f().k(lVar.f11642b.name(), true);
        } else {
            com.cv.lufick.common.helper.c.d().f().k(lVar.f11642b.name(), false);
        }
        bVar.notifyDataSetChanged();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(View view) {
        q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(int i10) {
        this.f11752a.W0(this.f11756e.K0(), (y0) this.f11756e.G0(i10), i10);
    }

    public void D() {
        E(n());
    }

    public void E(y0 y0Var) {
        if (y0Var != null) {
            try {
                this.f11754c.t1(this.f11756e.K(y0Var));
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public void F(CaptureTypeMenuEnum captureTypeMenuEnum) {
        try {
            if (captureTypeMenuEnum == CaptureTypeMenuEnum.DOCUMENT) {
                return;
            }
            ArrayList<y0> l10 = l();
            for (int i10 = 0; i10 < l10.size(); i10++) {
                if (captureTypeMenuEnum == l10.get(i10).f11779b) {
                    this.f11754c.C1(i10);
                    return;
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void G() {
        try {
            ug.a aVar = this.f11756e;
            if (aVar == null) {
                return;
            }
            sg.d A = aVar.A(yg.a.class);
            if (A instanceof yg.a) {
                ((yg.a) A).o();
                ((yg.a) A).z(m(), false);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void I(final xg.h<y0> hVar) {
        ArrayList<y0> l10 = l();
        new androidx.recyclerview.widget.q().b(this.f11754c);
        Iterator<y0> it2 = l10.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            y0 next = it2.next();
            if (next.f11779b == this.f11752a.f11484a) {
                next.withSetSelected(true);
                break;
            }
        }
        ug.a aVar = new ug.a();
        this.f11756e = aVar;
        aVar.C0(l10);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        w4.Q0().getDefaultDisplay().getMetrics(displayMetrics);
        int d10 = (displayMetrics.widthPixels / 2) - (q3.d(R.dimen.cam_capture_mode_width) / 2);
        this.f11754c.setPadding(d10, 0, d10, 0);
        SliderLayoutManager sliderLayoutManager = new SliderLayoutManager(this.f11752a, this.f11754c, 0);
        sliderLayoutManager.Y2(new SliderLayoutManager.a() { // from class: com.cv.docscanner.cameraX.o0
            @Override // com.cv.docscanner.helper.SliderLayoutManager.a
            public final void a(int i10) {
                x0.this.z(i10);
            }
        });
        this.f11754c.setLayoutManager(sliderLayoutManager);
        this.f11754c.setItemAnimator(new androidx.recyclerview.widget.g());
        this.f11754c.setAdapter(this.f11756e);
        this.f11756e.m0(false);
        this.f11756e.y0(true);
        this.f11756e.z0(true);
        this.f11756e.p0(false);
        this.f11756e.s0(new xg.h() { // from class: com.cv.docscanner.cameraX.p0
            @Override // xg.h
            public final boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
                boolean k10;
                k10 = xg.h.this.k(view, cVar, (y0) lVar, i10);
                return k10;
            }
        });
        D();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(boolean z10) {
        try {
            this.f11765n.setAlpha(1.0f);
            b bVar = this.f11763l;
            if (bVar != null) {
                this.f11762k.removeCallbacks(bVar);
            }
            c cVar = this.f11764m;
            if (cVar != null) {
                this.f11762k.removeCallbacks(cVar);
            }
            n2.f(this.f11765n);
            if (z10) {
                this.f11765n.getDrawable().setColorFilter(q3.b(R.color.light_blue_A400), PorterDuff.Mode.SRC_IN);
            } else {
                this.f11765n.getDrawable().setColorFilter(q3.b(R.color.white), PorterDuff.Mode.SRC_IN);
            }
            b bVar2 = new b(this, null);
            this.f11763l = bVar2;
            this.f11762k.postDelayed(bVar2, 3000L);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void L() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new e0(CommunityMaterial.Icon.cmd_arrow_left, CameraXHeaderMenuEnum.BACK));
        arrayList.add(new e0(CommunityMaterial.Icon2.cmd_flash, CameraXHeaderMenuEnum.FLASHLIGHT));
        arrayList.add(new e0(CommunityMaterial.Icon2.cmd_grid, CameraXHeaderMenuEnum.GRID));
        arrayList.add(new e0(CommunityMaterial.Icon.cmd_camera_switch, CameraXHeaderMenuEnum.CAMERAROTATE));
        arrayList.add(new e0(CommunityMaterial.Icon.cmd_cog, CameraXHeaderMenuEnum.SETTING));
        tg.a aVar = new tg.a();
        final sg.b l02 = sg.b.l0(aVar);
        this.f11755d.setAdapter(l02);
        this.f11755d.setLayoutManager(new GridLayoutManager(this.f11752a, arrayList.size()));
        aVar.r(arrayList);
        l02.y0(true);
        l02.z0(true);
        l02.p0(false);
        l02.m0(false);
        l02.q0(new xg.h() { // from class: com.cv.docscanner.cameraX.q0
            @Override // xg.h
            public final boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
                boolean B;
                B = x0.this.B(l02, view, cVar, (e0) lVar, i10);
                return B;
            }
        });
    }

    public void M() {
        this.f11752a.runOnUiThread(new Runnable() { // from class: com.cv.docscanner.cameraX.r0
            @Override // java.lang.Runnable
            public final void run() {
                x0.this.C();
            }
        });
    }

    public int m() {
        try {
            ArrayList<y0> l10 = l();
            for (int i10 = 0; i10 < l10.size(); i10++) {
                if (this.f11752a.f11484a == l10.get(i10).f11779b) {
                    return i10;
                }
            }
            return 1;
        } catch (Exception e10) {
            o6.a.h(e10);
            return 1;
        }
    }

    public y0 n() {
        Iterator<y0> it2 = l().iterator();
        while (it2.hasNext()) {
            y0 next = it2.next();
            if (next.f11779b == this.f11752a.f11484a) {
                return next;
            }
        }
        return null;
    }

    public ImageView o() {
        return this.f11765n;
    }

    void q() {
        ei.d.j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        try {
            b bVar = this.f11763l;
            if (bVar != null) {
                this.f11762k.removeCallbacks(bVar);
                this.f11763l = null;
            }
            c cVar = this.f11764m;
            if (cVar != null) {
                this.f11762k.removeCallbacks(cVar);
            }
            n2.h(this.f11765n);
            c cVar2 = new c(this, null);
            this.f11764m = cVar2;
            this.f11762k.postDelayed(cVar2, 2000L);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void s() {
        this.f11759h = (TextView) this.f11752a.findViewById(R.id.image_size);
        this.f11760i = (LinearLayout) this.f11752a.findViewById(R.id.capture_count);
        this.f11761j = (MaterialCardView) this.f11752a.findViewById(R.id.image_card_view);
        this.f11758g = (ImageView) this.f11752a.findViewById(R.id.image_view);
        this.f11757f = (CameraGridLines) this.f11752a.findViewById(R.id.grid_lines);
        this.f11754c = (RecyclerView) this.f11752a.findViewById(R.id.capture_menu);
        this.f11755d = (RecyclerView) this.f11752a.findViewById(R.id.top_relative);
        this.f11765n = (ImageView) this.f11752a.findViewById(R.id.focus_img);
        this.f11767p = (SpiritLevelView) this.f11752a.findViewById(R.id.spirit_card_view);
        N();
        this.f11761j.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x0.this.t(view);
            }
        });
    }
}
