package g5;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.ViewerModeEnum;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.activity.BatchEditorActivity;
import com.cv.docscanner.activity.NewBatchEditorActivity;
import com.cv.docscanner.activity.NotesOnDocumentActivity;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.model.ImageListBottomMenuModel;
import com.cv.docscanner.model.ImageListMenuEnum;
import com.cv.docscanner.newocr.OcrActivity;
import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.PDFOperation;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.SPEHRecycler;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.Chip;
import com.google.android.material.radiobutton.MaterialRadioButton;
import com.google.android.material.textfield.TextInputEditText;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.community_material_typeface_library.CustomCDSFont;
import com.mikepenz.iconics.view.IconicsImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: DocumentViewerHelper.java */
/* loaded from: classes2.dex */
public class r4 {

    /* renamed from: u */
    public static int f43379u;

    /* renamed from: a */
    BatchEditorActivity f43380a;

    /* renamed from: b */
    public ViewPager2 f43381b;

    /* renamed from: d */
    public SPEHRecycler f43383d;

    /* renamed from: e */
    public LinearLayout f43384e;

    /* renamed from: f */
    public Chip f43385f;

    /* renamed from: g */
    public ug.a f43386g;

    /* renamed from: h */
    public tg.a f43387h;

    /* renamed from: i */
    View f43388i;

    /* renamed from: k */
    public ug.a<s4.f> f43390k;

    /* renamed from: l */
    public ArrayList<s4.f> f43391l;

    /* renamed from: m */
    public IconicsImageView f43392m;

    /* renamed from: n */
    public IconicsImageView f43393n;

    /* renamed from: o */
    ua f43394o;

    /* renamed from: p */
    public RelativeLayout f43395p;

    /* renamed from: q */
    Handler f43396q;

    /* renamed from: r */
    public MaterialCardView f43397r;

    /* renamed from: s */
    public MaterialCardView f43398s;

    /* renamed from: t */
    public View f43399t;

    /* renamed from: c */
    String f43382c = "SHOW_HINT_FOR_EDIT";

    /* renamed from: j */
    public int f43389j = 0;

    /* compiled from: DocumentViewerHelper.java */
    /* loaded from: classes2.dex */
    public class a extends ViewPager2.i {
        a() {
            r4.this = r1;
        }

        public /* synthetic */ void b() {
            r4.N(com.cv.lufick.common.helper.c.d(), r4.this.f43385f);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageScrollStateChanged(int i10) {
            if (i10 == 0) {
                r4.this.f43396q.removeCallbacksAndMessages(null);
                r4.this.f43396q.postDelayed(new q4(this), 3000L);
            }
            super.onPageScrollStateChanged(i10);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageScrolled(int i10, float f10, int i11) {
            super.onPageScrolled(i10, f10, i11);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void onPageSelected(int i10) {
            r4 r4Var = r4.this;
            if (r4Var.f43380a != null) {
                if (r4Var.f43385f.getVisibility() == 8) {
                    r4 r4Var2 = r4.this;
                    e2.B0(r4Var2.f43380a, r4Var2.f43385f);
                }
                r4 r4Var3 = r4.this;
                r4Var3.f43380a.f11108e = i10;
                Chip chip = r4Var3.f43385f;
                chip.setText(TokenAuthenticationScheme.SCHEME_DELIMITER + (i10 + 1) + "/" + r4.this.f43380a.f11104a.size() + TokenAuthenticationScheme.SCHEME_DELIMITER);
                r4.this.y0();
                r4.this.z0();
                r4.this.O();
            }
        }
    }

    /* compiled from: DocumentViewerHelper.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class c {

        /* renamed from: a */
        static final /* synthetic */ int[] f43402a;

        static {
            int[] iArr = new int[BSMenu.values().length];
            f43402a = iArr;
            try {
                iArr[BSMenu.RENAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43402a[BSMenu.COMPRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43402a[BSMenu.FAVOURITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43402a[BSMenu.MOVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f43402a[BSMenu.DOCUMENT_EDITING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f43402a[BSMenu.MANUAL_EDIT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f43402a[BSMenu.DELETE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public r4(BatchEditorActivity batchEditorActivity) {
        this.f43380a = batchEditorActivity;
    }

    private void A0(int i10) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f43398s.getLayoutParams();
        layoutParams.topMargin = (int) TypedValue.applyDimension(1, i10, this.f43380a.getResources().getDisplayMetrics());
        this.f43398s.setLayoutParams(layoutParams);
    }

    private int G(ImageListMenuEnum imageListMenuEnum) {
        for (int i10 = 0; i10 < this.f43386g.I0().size(); i10++) {
            sg.l G0 = this.f43386g.G0(i10);
            if ((G0 instanceof ImageListBottomMenuModel) && ((ImageListBottomMenuModel) G0).imageListMenuEnum == imageListMenuEnum) {
                return i10;
            }
        }
        return -1;
    }

    private int I() {
        try {
            return Settings.System.getInt(this.f43380a.getContentResolver(), "screen_brightness");
        } catch (Settings.SettingNotFoundException unused) {
            return 0;
        }
    }

    private String L() {
        Integer num;
        com.cv.lufick.common.model.p pVar = this.f43380a.P().f13845a;
        try {
            num = Integer.valueOf(H() + 1);
        } catch (Exception unused) {
            num = null;
        }
        return pVar.L(num);
    }

    private float M() {
        int I;
        if (I() > 255) {
            I = I() / 14;
        } else {
            I = I();
        }
        return (I / 255.0f) / 1.8f;
    }

    public static void N(Context context, View view) {
        Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.fade_out);
        loadAnimation.setDuration(500L);
        view.startAnimation(loadAnimation);
        view.setVisibility(8);
    }

    public void O() {
        try {
            ArrayList<com.cv.lufick.common.model.e0> arrayList = this.f43380a.f11104a;
            if (arrayList != null && !arrayList.isEmpty()) {
                com.cv.lufick.common.model.p pVar = this.f43380a.P().f13845a;
                if (pVar.D() > 0) {
                    CVDatabaseHandler.c2().g3(0, pVar.B());
                    pVar.l0(0);
                    to.c.d().p(new com.cv.lufick.common.misc.y0());
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public /* synthetic */ Object R() {
        try {
            com.cv.lufick.common.model.p pVar = this.f43380a.P().f13845a;
            com.cv.lufick.common.helper.i0.c(pVar.Q(), 90);
            com.cv.lufick.common.helper.w2.a(pVar.B());
            return null;
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public /* synthetic */ Object S(MaterialDialog materialDialog, m2.e eVar) {
        com.cv.lufick.common.helper.w4.k(materialDialog);
        if (!eVar.m()) {
            k0();
            to.c.d().p(new com.cv.lufick.common.misc.y0());
            to.c.d().p(new com.cv.lufick.common.misc.n0());
            to.c.d().p(new com.cv.lufick.common.misc.r0());
            return null;
        }
        o6.a.h(eVar.i());
        return null;
    }

    public /* synthetic */ void U(com.cv.lufick.common.model.e0 e0Var, com.cv.lufick.common.model.p pVar, CheckBox checkBox, MaterialDialog materialDialog, DialogAction dialogAction) {
        BatchEditorActivity batchEditorActivity = this.f43380a;
        if (batchEditorActivity == null) {
            return;
        }
        batchEditorActivity.f11104a.remove(e0Var);
        k0();
        if (pVar == null) {
            return;
        }
        try {
            com.cv.lufick.common.helper.c.d().f().k(AppMainActivity.N, checkBox.isChecked());
            if (com.cv.lufick.common.helper.c.d().f().c(AppMainActivity.N)) {
                CVDatabaseHandler.c2().y2(pVar);
            } else {
                com.cv.lufick.common.helper.m0.e(pVar);
            }
            Chip chip = this.f43385f;
            chip.setText(TokenAuthenticationScheme.SCHEME_DELIMITER + (H() + 1) + "/" + this.f43380a.f11104a.size() + TokenAuthenticationScheme.SCHEME_DELIMITER);
            to.c.d().p(new com.cv.lufick.common.misc.r0());
            to.c.d().p(new com.cv.lufick.common.misc.n0());
            to.c.d().p(new com.cv.lufick.common.misc.y0());
            to.c.d().p(new com.cv.lufick.common.misc.l0());
            if (this.f43391l.size() == 0) {
                this.f43380a.finish();
            }
        } catch (Exception unused) {
            Toast.makeText(this.f43380a, (int) R.string.unable_to_process_request, 0).show();
        }
    }

    public static /* synthetic */ void X() {
        to.c.d().p(new com.cv.lufick.common.misc.n0());
        to.c.d().p(new com.cv.lufick.common.misc.l0());
        to.c.d().p(new com.cv.lufick.common.misc.r0());
        to.c.d().p(new com.cv.lufick.common.misc.p0());
    }

    public /* synthetic */ void Y(String str, String str2) {
        com.cv.lufick.common.model.p pVar = this.f43380a.P().f13845a;
        pVar.v0(str);
        r0.O1(pVar);
        Toast.makeText(this.f43380a, com.cv.lufick.common.helper.q3.e(R.string.page_name_saved_successfully), 0).show();
        to.c.d().p(new com.cv.lufick.common.misc.y0());
    }

    public /* synthetic */ void Z(MaterialRadioButton materialRadioButton, MaterialRadioButton materialRadioButton2, DialogInterface dialogInterface, int i10) {
        if (materialRadioButton.isChecked()) {
            com.cv.lufick.common.helper.l1.y(this.f43380a.f11107d.e(), this.f43380a, com.cv.lufick.common.helper.q3.e(R.string.set_document_name), true, new f4());
        } else if (materialRadioButton2.isChecked()) {
            com.cv.lufick.common.helper.w1.l(this.f43380a, com.cv.lufick.common.helper.q3.e(R.string.rename_page), this.f43380a.P().f13845a, new g4(this));
        } else {
            Toast.makeText(this.f43380a, (int) R.string.select_one_option, 0).show();
        }
    }

    public /* synthetic */ boolean a0(View view, sg.c cVar, ImageListBottomMenuModel imageListBottomMenuModel, int i10) {
        x(imageListBottomMenuModel.getImageListMenuEnum());
        com.cv.lufick.common.helper.a0.a(this.f43383d, i10);
        return true;
    }

    public /* synthetic */ void b0() {
        N(com.cv.lufick.common.helper.c.d(), this.f43385f);
    }

    public /* synthetic */ void c0(View view) {
        u0();
    }

    public /* synthetic */ void d0(View view) {
        C();
    }

    public /* synthetic */ void e0(ArrayList arrayList, DialogInterface dialogInterface, int i10) {
        if (i10 != 0) {
            if (i10 == 1) {
                com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(this.f43380a).i(J(arrayList)));
                return;
            }
            return;
        }
        z();
    }

    public /* synthetic */ void f0(PDFOperation pDFOperation, ArrayList arrayList, DialogInterface dialogInterface, int i10) {
        if (i10 != 0) {
            if (i10 == 1) {
                com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(this.f43380a).i(J(arrayList)).l(pDFOperation));
            }
        } else if (this.f43380a != null) {
            p0(pDFOperation);
        }
    }

    public /* synthetic */ void g0(TextInputEditText textInputEditText, int i10, MaterialDialog materialDialog, DialogAction dialogAction) {
        int i11;
        String obj = textInputEditText.getText().toString();
        if (!obj.isEmpty()) {
            try {
                i11 = Integer.parseInt(obj.trim());
            } catch (Exception e10) {
                o6.a.h(e10);
                i11 = -1;
            }
            if (i11 <= i10 && i11 >= 1 && !obj.startsWith("0")) {
                this.f43381b.j(i11 - 1, true);
                materialDialog.dismiss();
                return;
            }
            Toast.makeText(this.f43380a, com.cv.lufick.common.helper.q3.e(R.string.page_number_not_found), 0).show();
            textInputEditText.setError(com.cv.lufick.common.helper.q3.e(R.string.page_number_is_invalid));
            return;
        }
        Toast.makeText(this.f43380a, com.cv.lufick.common.helper.q3.e(R.string.please_enter_page_number), 0).show();
        textInputEditText.setError(com.cv.lufick.common.helper.q3.e(R.string.field_not_be_empty));
    }

    public /* synthetic */ void i0(l6.c cVar) {
        switch (c.f43402a[cVar.f48275a.ordinal()]) {
            case 1:
                x(ImageListMenuEnum.SET_NAME);
                return;
            case 2:
                x(ImageListMenuEnum.RESIZE);
                return;
            case 3:
                x(ImageListMenuEnum.FAVORITE);
                return;
            case 4:
                x(ImageListMenuEnum.MOVE);
                return;
            case 5:
                x(ImageListMenuEnum.ALL_EDITING);
                return;
            case 6:
                x(ImageListMenuEnum.MULTI_EDITING);
                return;
            case 7:
                x(ImageListMenuEnum.DELETE);
                return;
            default:
                return;
        }
    }

    private void j0() {
        View inflate = LayoutInflater.from(this.f43380a).inflate(R.layout.radio_button_box, (ViewGroup) null);
        MaterialRadioButton materialRadioButton = (MaterialRadioButton) inflate.findViewById(R.id.pdf_from_internal_storage_btn);
        MaterialRadioButton materialRadioButton2 = (MaterialRadioButton) inflate.findViewById(R.id.pdf_from_document_manager_btn);
        materialRadioButton.setText(R.string.document);
        materialRadioButton2.setText(R.string.page);
        new bb.b(this.f43380a).t(R.string.rename).d(false).v(inflate).p(R.string.f11025ok, new d4(this, materialRadioButton, materialRadioButton2)).l(com.cv.lufick.common.helper.q3.e(R.string.cancel), new e4()).w();
    }

    private void m0() {
        this.f43387h = new tg.a();
        ug.a aVar = new ug.a();
        this.f43386g = aVar;
        aVar.C0(K());
        this.f43383d.setAdapter(this.f43386g);
        this.f43386g.z0(false);
        this.f43386g.q0(new j4(this));
    }

    private void n0() {
        Chip chip = this.f43385f;
        chip.setText(TokenAuthenticationScheme.SCHEME_DELIMITER + (H() + 1) + "/" + this.f43380a.f11104a.size() + TokenAuthenticationScheme.SCHEME_DELIMITER);
        Handler handler = new Handler(Looper.getMainLooper());
        this.f43396q = handler;
        handler.postDelayed(new h4(this), 3000L);
        this.f43381b.g(new a());
        this.f43385f.setOnClickListener(new i4(this));
    }

    private void o0() {
        this.f43397r.setOnClickListener(new k4(this));
    }

    private void p0(PDFOperation pDFOperation) {
        com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(this.f43380a).h(this.f43380a.P().f13845a).l(pDFOperation).n(true));
    }

    private void q0(BatchEditorActivity batchEditorActivity, ArrayList<com.cv.lufick.common.model.e0> arrayList) {
        new bb.b(batchEditorActivity).t(R.string.open_pdf).c(new com.cv.lufick.common.misc.b(batchEditorActivity, new String[]{this.f43380a.getString(R.string.convert_current_document), this.f43380a.getString(R.string.convert_entire_document)}, new dh.c[]{com.cv.lufick.common.helper.k2.s(CustomCDSFont.Icon.cds_document_file_pdf1), com.cv.lufick.common.helper.k2.s(CustomCDSFont.Icon.cds_picture_as_pdf)}), new a4(this, arrayList)).w();
    }

    private void s0(View view, RecyclerView recyclerView, Context context) {
        com.cv.lufick.common.misc.r.k(recyclerView, 1, R.string.text_for_image_edit_button, this.f43382c, true);
    }

    public void t0() {
        int f10;
        try {
            if (!Q() || (f10 = com.cv.lufick.common.helper.c.d().f().f("document_viewer_intro_key", 0)) >= 3) {
                return;
            }
            com.cv.lufick.common.helper.c.d().f().l("document_viewer_intro_key", f10 + 1);
            e2.I(this.f43380a, com.cv.lufick.common.helper.q3.e(R.string.document_viewer_intro_dialog_title), com.cv.lufick.common.helper.q3.e(R.string.document_viewer_intro_dialog_description), R.drawable.intro_image_for_doc_viewer, com.lufick.globalappsmodule.theme.b.d(), new b());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void u0() {
        try {
            View inflate = this.f43380a.getLayoutInflater().inflate(R.layout.inflate_jump_to_layout, (ViewGroup) null);
            int size = this.f43391l.size();
            ((TextView) inflate.findViewById(R.id.total_page_txt)).setText(com.cv.lufick.common.helper.q3.e(R.string.total_page_number) + TokenAuthenticationScheme.SCHEME_DELIMITER + size);
            new MaterialDialog.e(this.f43380a).o(inflate, true).T(com.cv.lufick.common.helper.q3.e(R.string.jump_to)).c(false).M(com.cv.lufick.common.helper.q3.e(R.string.jump)).E(R.string.cancel).K(new n4(this, (TextInputEditText) inflate.findViewById(R.id.page_number_input), size)).I(new o4()).P();
        } catch (NumberFormatException unused) {
            Toast.makeText(this.f43380a, com.cv.lufick.common.helper.q3.e(R.string.please_enter_valid_page_number), 0).show();
        } catch (Exception e10) {
            Toast.makeText(this.f43380a, o6.a.h(e10), 0).show();
        }
    }

    public void v0() {
        j6.j jVar = new j6.j(this.f43380a, L());
        jVar.f47003a = true;
        jVar.j(BSMenu.MOVE, m6.e.l(CommunityMaterial.Icon.cmd_cursor_move), true);
        jVar.j(BSMenu.DOCUMENT_EDITING, m6.e.l(CommunityMaterial.Icon3.cmd_square_edit_outline), true);
        jVar.j(BSMenu.MANUAL_EDIT, m6.e.l(CommunityMaterial.Icon.cmd_checkbox_multiple_marked_circle_outline), true);
        jVar.j(BSMenu.DELETE, m6.e.l(CommunityMaterial.Icon.cmd_delete), true);
        jVar.E(new y3(this));
        jVar.H(null, m6.e.k(CommunityMaterial.Icon2.cmd_image).D(6));
        jVar.s().show();
    }

    private void w() {
        m2.e.d(new p4(this)).g(new x3(this, com.cv.lufick.common.helper.w4.B1(this.f43380a)), m2.e.f48664k);
    }

    private void w0(BatchEditorActivity batchEditorActivity, ArrayList<com.cv.lufick.common.model.e0> arrayList) {
        if (arrayList.size() > 1) {
            q0(batchEditorActivity, arrayList);
        } else {
            z();
        }
    }

    public void y0() {
        try {
            ArrayList<com.cv.lufick.common.model.e0> arrayList = this.f43380a.f11104a;
            if (arrayList != null && !arrayList.isEmpty()) {
                com.cv.lufick.common.model.p pVar = this.f43380a.P().f13845a;
                int G = G(ImageListMenuEnum.FAVORITE);
                if (G >= 0 && pVar != null && (this.f43386g.G0(G) instanceof ImageListBottomMenuModel)) {
                    ((ImageListBottomMenuModel) this.f43386g.G0(G)).viewMode = pVar.C();
                    this.f43386g.notifyItemChanged(G);
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void z() {
        com.cv.lufick.common.model.p pVar = this.f43380a.P().f13845a;
        ArrayList<com.cv.lufick.common.model.p> arrayList = new ArrayList<>();
        arrayList.add(pVar);
        com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(this.f43380a).i(arrayList).n(true));
    }

    public void A(boolean z10) {
        int i10;
        int i11;
        int i12;
        try {
            Window window = this.f43380a.getWindow();
            if (z10) {
                f43379u = window.getStatusBarColor();
            }
            float M = M();
            View view = this.f43399t;
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            view.setVisibility(i10);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (!z10) {
                M = -1.0f;
            }
            attributes.screenBrightness = M;
            View decorView = window.getDecorView();
            int r02 = h6.h.r0(this.f43380a, R.attr.colorSurface);
            if (this.f43394o.f43524c != ViewerModeEnum.READING) {
                if (!r2.a.g(r02)) {
                    decorView.setSystemUiVisibility(8448);
                }
                if (z10) {
                    i11 = this.f43380a.getResources().getColor(R.color.ec_color);
                } else {
                    i11 = f43379u;
                }
                window.setStatusBarColor(i11);
                if (z10) {
                    i12 = this.f43380a.getResources().getColor(R.color.ec_color);
                } else {
                    i12 = f43379u;
                }
                window.setNavigationBarColor(i12);
            }
            window.setAttributes(window.getAttributes());
            if (z10) {
                ColorMatrix colorMatrix = new ColorMatrix();
                colorMatrix.set(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.8f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                this.f43399t.getBackground().setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void B() {
        try {
            Window window = this.f43380a.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.flags &= -67108865;
            window.setAttributes(attributes);
            window.getDecorView().setSystemUiVisibility(5890);
            window.setStatusBarColor(0);
            A0(52);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void C() {
        if (l5.c.b()) {
            this.f43394o.f43524c = ViewerModeEnum.READING;
            this.f43381b.setOrientation(0);
            F(this.f43384e);
            this.f43397r.setVisibility(8);
            this.f43394o.s();
            B();
            return;
        }
        com.cv.lufick.common.helper.x0.o(this.f43380a, com.cv.lufick.common.helper.q3.e(R.string.reading_mode_premium_msg));
    }

    public void D() {
        WindowInsetsController insetsController;
        try {
            Window window = this.f43380a.getWindow();
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(256);
            int r02 = h6.h.r0(this.f43380a, R.attr.colorSurface);
            if (Build.VERSION.SDK_INT >= 30) {
                insetsController = window.getInsetsController();
                if (insetsController != null && !r2.a.g(r02)) {
                    insetsController.setSystemBarsAppearance(8, 8);
                }
            } else if (!r2.a.g(r02)) {
                decorView.setSystemUiVisibility(8448);
            }
            if (this.f43394o.j()) {
                window.setStatusBarColor(androidx.core.content.b.getColor(this.f43380a, R.color.ec_color));
                window.setNavigationBarColor(androidx.core.content.b.getColor(this.f43380a, R.color.ec_color));
            }
            A0(20);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void E(View view) {
        view.setVisibility(0);
        view.startAnimation(AnimationUtils.loadAnimation(this.f43380a, R.anim.slide_in_bottom));
    }

    public void F(View view) {
        view.startAnimation(AnimationUtils.loadAnimation(this.f43380a, R.anim.slide_out_bottom));
        view.setVisibility(8);
    }

    public int H() {
        return this.f43381b.getCurrentItem();
    }

    public ArrayList<com.cv.lufick.common.model.p> J(ArrayList<com.cv.lufick.common.model.e0> arrayList) {
        ArrayList<com.cv.lufick.common.model.p> arrayList2 = new ArrayList<>();
        Iterator<com.cv.lufick.common.model.e0> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(it2.next().f13845a);
        }
        return arrayList2;
    }

    public ArrayList<ImageListBottomMenuModel> K() {
        ArrayList<ImageListBottomMenuModel> arrayList = new ArrayList<>();
        arrayList.add(new ImageListBottomMenuModel(1, ImageListMenuEnum.BACK));
        arrayList.add(new ImageListBottomMenuModel(2, ImageListMenuEnum.EDIT));
        arrayList.add(new ImageListBottomMenuModel(3, ImageListMenuEnum.PDF));
        arrayList.add(new ImageListBottomMenuModel(4, ImageListMenuEnum.SHARE));
        arrayList.add(new ImageListBottomMenuModel(5, ImageListMenuEnum.SAVE));
        arrayList.add(new ImageListBottomMenuModel(10, ImageListMenuEnum.RETAKE));
        arrayList.add(new ImageListBottomMenuModel(19, ImageListMenuEnum.PRINT));
        arrayList.add(new ImageListBottomMenuModel(6, ImageListMenuEnum.OCR.largeWidth(true)));
        arrayList.add(new ImageListBottomMenuModel(20, ImageListMenuEnum.COPY_TEXT).withSelectable(false));
        arrayList.add(new ImageListBottomMenuModel(7, ImageListMenuEnum.SET_NAME));
        arrayList.add(new ImageListBottomMenuModel(14, ImageListMenuEnum.ROTATE));
        arrayList.add(new ImageListBottomMenuModel(15, ImageListMenuEnum.NOTE));
        arrayList.add(new ImageListBottomMenuModel(8, ImageListMenuEnum.FAVORITE).withSelectable(false));
        arrayList.add(new ImageListBottomMenuModel(13, ImageListMenuEnum.MORE_OPTIONS));
        return arrayList;
    }

    public void P() {
        this.f43395p = (RelativeLayout) this.f43380a.findViewById(R.id.document_viewer);
        this.f43392m = (IconicsImageView) this.f43380a.findViewById(R.id.view_mode_icon);
        this.f43393n = (IconicsImageView) this.f43380a.findViewById(R.id.reading_mode_icon);
        this.f43397r = (MaterialCardView) this.f43380a.findViewById(R.id.reading_mode_button);
        this.f43398s = (MaterialCardView) this.f43380a.findViewById(R.id.view_mode_button);
        this.f43383d = (SPEHRecycler) this.f43380a.findViewById(R.id.bottom_item_menu);
        this.f43385f = (Chip) this.f43380a.findViewById(R.id.document_count);
        this.f43384e = (LinearLayout) this.f43380a.findViewById(R.id.bottom_layout);
        this.f43381b = (ViewPager2) this.f43380a.findViewById(R.id.pager);
        this.f43399t = this.f43380a.findViewById(R.id.eye_comfort_mode_layout);
        this.f43390k = new ug.a<>();
        this.f43391l = new ArrayList<>();
        ua uaVar = new ua(this.f43380a);
        this.f43394o = uaVar;
        uaVar.t();
        this.f43381b.setAdapter(this.f43390k);
        k0();
        m0();
        n0();
        s0(this.f43388i, this.f43383d, this.f43380a);
        y0();
        z0();
        o0();
        new Handler(Looper.getMainLooper()).postDelayed(new w3(this), 200L);
    }

    public boolean Q() {
        if (this.f43395p.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void k0() {
        this.f43391l.clear();
        this.f43390k.E0();
        Iterator<com.cv.lufick.common.model.e0> it2 = this.f43380a.f11104a.iterator();
        while (it2.hasNext()) {
            this.f43391l.add(new s4.f(it2.next()));
        }
        this.f43390k.C0(this.f43391l);
        this.f43390k.T();
    }

    public void l0(long j10) {
        Intent intent = new Intent(this.f43380a, NewCameraXActivity.class);
        intent.putExtra("RETAKE_IMAGE_ID", j10);
        intent.putExtra("onlySignatureMenu", true);
        intent.putExtra("folderDataModalKey", this.f43380a.f11107d.e());
        this.f43380a.startActivity(intent);
    }

    protected void r0(ArrayList<com.cv.lufick.common.model.e0> arrayList, String[] strArr, dh.c[] cVarArr, PDFOperation pDFOperation) {
        if (this.f43380a == null) {
            return;
        }
        if (arrayList.size() == 1) {
            p0(pDFOperation);
            return;
        }
        new bb.b(this.f43380a).c(new com.cv.lufick.common.misc.b(this.f43380a, strArr, cVarArr), new z3(this, pDFOperation, arrayList)).w();
    }

    public void x(ImageListMenuEnum imageListMenuEnum) {
        String str;
        ArrayList<com.cv.lufick.common.model.e0> arrayList;
        BatchEditorActivity batchEditorActivity = this.f43380a;
        if (batchEditorActivity == null) {
            return;
        }
        ImageListMenuEnum imageListMenuEnum2 = ImageListMenuEnum.BACK;
        if (imageListMenuEnum != imageListMenuEnum2 && (arrayList = batchEditorActivity.f11104a) != null && arrayList.size() == 0) {
            Toast.makeText(this.f43380a, com.cv.lufick.common.helper.q3.e(R.string.no_items_found), 0).show();
        } else if (imageListMenuEnum == ImageListMenuEnum.DELETE) {
            y(this.f43380a);
        } else if (imageListMenuEnum == ImageListMenuEnum.EDIT) {
            BatchEditorActivity batchEditorActivity2 = this.f43380a;
            if (batchEditorActivity2 != null) {
                batchEditorActivity2.a0();
            }
        } else if (imageListMenuEnum == ImageListMenuEnum.MOVE) {
            BatchEditorActivity batchEditorActivity3 = this.f43380a;
            if (batchEditorActivity3 != null) {
                batchEditorActivity3.X();
            }
        } else if (imageListMenuEnum == ImageListMenuEnum.OCR) {
            if (com.cv.lufick.common.helper.w4.V0()) {
                T();
            } else {
                com.cv.lufick.common.helper.x0.q(this.f43380a, new l4(this));
            }
        } else if (imageListMenuEnum == imageListMenuEnum2) {
            this.f43380a.onBackPressed();
        } else if (imageListMenuEnum == ImageListMenuEnum.SHARE) {
            r0(this.f43380a.f11104a, new String[]{this.f43380a.getString(R.string.share_this_image), this.f43380a.getString(R.string.share_entire_image)}, new dh.c[]{com.cv.lufick.common.helper.k2.s(CommunityMaterial.Icon2.cmd_image_outline), com.cv.lufick.common.helper.k2.s(CommunityMaterial.Icon2.cmd_image_multiple_outline)}, PDFOperation.SHARE);
        } else if (imageListMenuEnum == ImageListMenuEnum.SAVE) {
            r0(this.f43380a.f11104a, new String[]{this.f43380a.getString(R.string.save_this_file), this.f43380a.getString(R.string.save_entire_file)}, new dh.c[]{com.cv.lufick.common.helper.k2.s(CommunityMaterial.Icon2.cmd_file_document_outline), com.cv.lufick.common.helper.k2.s(CommunityMaterial.Icon2.cmd_file_document_multiple_outline)}, PDFOperation.SAVE_AS_PDF);
        } else if (imageListMenuEnum == ImageListMenuEnum.RESIZE) {
            com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(this.f43380a).i(J(this.f43380a.f11104a)));
        } else if (imageListMenuEnum == ImageListMenuEnum.FAVORITE) {
            com.cv.lufick.common.model.p pVar = this.f43380a.P().f13845a;
            long B = pVar.B();
            if (pVar.C() == 1) {
                CVDatabaseHandler.c2().Q2(Long.valueOf(B), 0);
                pVar.k0(0);
                Toast.makeText(this.f43380a, com.cv.lufick.common.helper.q3.e(R.string.marked_as_unfavourite), 0).show();
            } else {
                CVDatabaseHandler.c2().Q2(Long.valueOf(B), 1);
                pVar.k0(1);
                Toast.makeText(this.f43380a, com.cv.lufick.common.helper.q3.e(R.string.marked_as_favourite), 0).show();
            }
            y0();
            to.c.d().p(new com.cv.lufick.common.misc.y0());
            to.c.d().p(new com.cv.lufick.common.misc.l0());
        } else if (imageListMenuEnum == ImageListMenuEnum.PDF) {
            BatchEditorActivity batchEditorActivity4 = this.f43380a;
            w0(batchEditorActivity4, batchEditorActivity4.f11104a);
        } else if (imageListMenuEnum == ImageListMenuEnum.RETAKE) {
            l0(this.f43380a.P().f13845a.B());
        } else if (imageListMenuEnum == ImageListMenuEnum.ALL_EDITING) {
            ArrayList<com.cv.lufick.common.model.p> s12 = CVDatabaseHandler.c2().s1(this.f43380a.f11107d.e().A());
            Intent intent = new Intent(this.f43380a, NewBatchEditorActivity.class);
            intent.putExtra("BATCH_MODE_FILE_LIST_IDS", com.cv.lufick.common.model.p.o(s12));
            intent.putExtra("BATCH_MODE_AUTO_CROP", false);
            this.f43380a.startActivity(intent);
        } else if (imageListMenuEnum == ImageListMenuEnum.MULTI_EDITING) {
            ArrayList<com.cv.lufick.common.model.p> s13 = CVDatabaseHandler.c2().s1(this.f43380a.f11107d.e().A());
            com.cv.lufick.common.model.o oVar = new com.cv.lufick.common.model.o();
            oVar.f(com.cv.lufick.common.model.p.o(s13));
            oVar.f13917i = true;
            p6.c(this.f43380a, oVar);
        } else if (imageListMenuEnum == ImageListMenuEnum.SET_NAME) {
            if (this.f43380a == null) {
                return;
            }
            j0();
        } else if (imageListMenuEnum == ImageListMenuEnum.ROTATE) {
            w();
        } else if (imageListMenuEnum == ImageListMenuEnum.NOTE) {
            com.cv.lufick.common.model.p pVar2 = this.f43380a.P().f13845a;
            Intent intent2 = new Intent(this.f43380a, NotesOnDocumentActivity.class);
            intent2.putExtra(NotesOnDocumentActivity.f11284q, pVar2);
            this.f43380a.startActivity(intent2);
        } else if (imageListMenuEnum == ImageListMenuEnum.MORE_OPTIONS) {
            com.cv.lufick.common.helper.w4.f13631g.b(new m4(this), 1000L);
        } else if (imageListMenuEnum == ImageListMenuEnum.PRINT) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new File(this.f43380a.f11104a.get(H()).a().Q().getPath()));
            try {
                str = com.cv.lufick.common.helper.h0.d(new com.cv.lufick.common.helper.y2(com.cv.lufick.common.helper.h0.h(), arrayList2, "folderName"));
            } catch (Throwable th2) {
                th2.printStackTrace();
                str = null;
            }
            com.cv.lufick.common.helper.w4.j1("IMAGE PRINT");
            com.cv.lufick.common.helper.w4.v("getActivity: click:print");
            i6.b.b();
            try {
                com.cv.lufick.common.helper.h3.L(this.f43380a, str);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } else if (imageListMenuEnum == ImageListMenuEnum.COPY_TEXT) {
            try {
                this.f43394o.r(true);
            } catch (Exception e11) {
                o6.a.h(e11);
            }
        }
    }

    /* renamed from: x0 */
    public void T() {
        ArrayList arrayList = new ArrayList();
        Iterator<com.cv.lufick.common.model.e0> it2 = this.f43380a.f11104a.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().f13845a);
        }
        BatchEditorActivity batchEditorActivity = this.f43380a;
        OcrActivity.h0(batchEditorActivity, arrayList, batchEditorActivity.P().f13845a);
    }

    public void y(Context context) {
        boolean z10;
        try {
            if (this.f43380a == null) {
                return;
            }
            View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_delete_folder_custom, (ViewGroup) null);
            TextView textView = (TextView) inflate.findViewById(R.id.note_tag);
            CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.checkbox_prompt);
            String e10 = com.cv.lufick.common.helper.q3.e(R.string.delete_confirm);
            String e11 = com.cv.lufick.common.helper.q3.e(R.string.single_doc_will_be_removed_all_server);
            ((TextView) inflate.findViewById(R.id.content_msg)).setText(e10);
            com.cv.lufick.common.model.e0 P = this.f43380a.P();
            com.cv.lufick.common.model.p pVar = P.f13845a;
            if (pVar != null && pVar.X()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                textView.setVisibility(0);
                textView.setText(e11);
            } else {
                textView.setVisibility(8);
            }
            checkBox.setText(com.cv.lufick.common.helper.q3.e(R.string.move_to_trash));
            checkBox.setChecked(com.cv.lufick.common.helper.w4.G0().d(AppMainActivity.N, true));
            new MaterialDialog.e(context).T(com.cv.lufick.common.helper.q3.e(R.string.confirmation)).o(inflate, true).f(false).M(com.cv.lufick.common.helper.q3.e(R.string.delete)).K(new b4(this, P, pVar, checkBox)).F(com.cv.lufick.common.helper.q3.e(R.string.cancel)).I(new c4()).P();
        } catch (Exception unused) {
            Toast.makeText(context, com.cv.lufick.common.helper.q3.e(R.string.unable_to_process_request), 0).show();
        }
    }

    public void z0() {
        try {
            ArrayList<com.cv.lufick.common.model.e0> arrayList = this.f43380a.f11104a;
            if (arrayList != null && !arrayList.isEmpty()) {
                long B = this.f43380a.P().f13845a.B();
                int G = G(ImageListMenuEnum.NOTE);
                if (G >= 0 && B > 0 && (this.f43386g.G0(G) instanceof ImageListBottomMenuModel)) {
                    ImageListBottomMenuModel imageListBottomMenuModel = (ImageListBottomMenuModel) this.f43386g.G0(G);
                    com.cv.lufick.common.model.p O1 = CVDatabaseHandler.c2().O1(B, false);
                    if (O1 != null) {
                        imageListBottomMenuModel.noteStr = O1.J();
                        this.f43386g.notifyItemChanged(G);
                    }
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* compiled from: DocumentViewerHelper.java */
    /* loaded from: classes2.dex */
    public class b implements l6 {
        b() {
            r4.this = r1;
        }

        @Override // g5.l6
        public void a() {
        }

        @Override // g5.l6
        public void b() {
        }
    }
}
