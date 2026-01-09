package com.cv.lufick.pdfpreviewcompress.helper;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.SparseArray;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.ImageActivity;
import com.cv.docscanner.activity.PDFSettingActivity;
import com.cv.docscanner.activity.SettingsNativeActivity;
import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.FileTypeEnum;
import com.cv.lufick.common.helper.HorizontalRecyclerView;
import com.cv.lufick.common.helper.PDFOperation;
import com.cv.lufick.common.helper.ScannerOptions;
import com.cv.lufick.common.helper.b3;
import com.cv.lufick.common.helper.i4;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.l1;
import com.cv.lufick.common.helper.o4;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.y2;
import com.cv.lufick.pdfpreviewcompress.activity.CompressedPDFActivity;
import com.cv.lufick.pdfpreviewcompress.helper.WatermarkUIHandler;
import com.cv.lufick.pdfpreviewcompress.model.PDFShareSaveModel;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.community_material_typeface_library.CustomCDSFont;
import com.mikepenz.iconics.view.IconicsImageView;
import com.xw.repo.BubbleSeekBar;
import g5.h3;
import g5.j8;
import g5.o6;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import o2.b;
/* compiled from: PDFUIHelper.java */
/* loaded from: classes2.dex */
public class m0 {

    /* renamed from: a */
    CompressedPDFActivity f15211a;

    /* renamed from: b */
    l8.h f15212b;

    /* renamed from: c */
    public WatermarkUIHandler f15213c;

    /* renamed from: d */
    public t0 f15214d;

    /* renamed from: e */
    public HorizontalRecyclerView f15215e;

    /* renamed from: f */
    public HorizontalRecyclerView f15216f;

    /* renamed from: g */
    public HorizontalRecyclerView f15217g;

    /* renamed from: h */
    public BubbleSeekBar f15218h;

    /* renamed from: i */
    public BubbleSeekBar f15219i;

    /* renamed from: j */
    public tg.a f15220j;

    /* renamed from: k */
    public sg.b f15221k;

    /* renamed from: l */
    View f15222l;

    /* renamed from: m */
    View f15223m;

    /* renamed from: n */
    com.cv.lufick.pdfpreviewcompress.helper.d f15224n;

    /* renamed from: o */
    s f15225o;

    /* renamed from: p */
    y2 f15226p;

    /* renamed from: q */
    PDFShareSaveModel f15227q;

    /* renamed from: r */
    PDFShareSaveModel f15228r;

    /* renamed from: s */
    public RelativeLayout f15229s;

    /* renamed from: t */
    public TextView f15230t;

    /* renamed from: u */
    SwitchCompat f15231u;

    /* renamed from: w */
    View f15233w;

    /* renamed from: v */
    boolean f15232v = false;

    /* renamed from: x */
    u0 f15234x = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PDFUIHelper.java */
    /* loaded from: classes2.dex */
    public class a extends u0 {
        a() {
            m0.this = r1;
        }

        @Override // com.cv.lufick.pdfpreviewcompress.helper.u0
        public boolean a() {
            return m0.this.f15226p.f13667f;
        }

        @Override // com.cv.lufick.pdfpreviewcompress.helper.u0
        public void b(boolean z10) {
            m0.this.f15226p.f13667f = z10;
        }
    }

    /* compiled from: PDFUIHelper.java */
    /* loaded from: classes2.dex */
    public class c implements PDFShareSaveModel.a {

        /* renamed from: a */
        final /* synthetic */ j6.j f15237a;

        c(j6.j jVar) {
            m0.this = r1;
            this.f15237a = jVar;
        }

        @Override // com.cv.lufick.pdfpreviewcompress.model.PDFShareSaveModel.a
        public void a() {
            this.f15237a.r();
            m0 m0Var = m0.this;
            m0Var.f15225o.W(m0Var.z());
        }

        @Override // com.cv.lufick.pdfpreviewcompress.model.PDFShareSaveModel.a
        public void b() {
            this.f15237a.r();
            m0.this.b0(ScannerOptions.COMPRESS);
        }

        @Override // com.cv.lufick.pdfpreviewcompress.model.PDFShareSaveModel.a
        public void onCancel() {
            this.f15237a.r();
        }
    }

    /* compiled from: PDFUIHelper.java */
    /* loaded from: classes2.dex */
    public class d implements PDFShareSaveModel.a {

        /* renamed from: a */
        final /* synthetic */ j6.j f15239a;

        d(j6.j jVar) {
            m0.this = r1;
            this.f15239a = jVar;
        }

        @Override // com.cv.lufick.pdfpreviewcompress.model.PDFShareSaveModel.a
        public void a() {
            this.f15239a.r();
            m0 m0Var = m0.this;
            m0Var.f15225o.W(m0Var.f15227q);
        }

        @Override // com.cv.lufick.pdfpreviewcompress.model.PDFShareSaveModel.a
        public void b() {
            this.f15239a.r();
            m0.this.b0(ScannerOptions.COMPRESS);
        }

        @Override // com.cv.lufick.pdfpreviewcompress.model.PDFShareSaveModel.a
        public void onCancel() {
            this.f15239a.r();
        }
    }

    /* compiled from: PDFUIHelper.java */
    /* loaded from: classes2.dex */
    public class e implements o6.a {

        /* renamed from: a */
        final /* synthetic */ PDFShareSaveModel f15241a;

        e(PDFShareSaveModel pDFShareSaveModel) {
            m0.this = r1;
            this.f15241a = pDFShareSaveModel;
        }

        public /* synthetic */ void d(com.cv.lufick.common.model.b0 b0Var, PDFShareSaveModel pDFShareSaveModel) {
            m0.this.f15225o.U(b0Var, pDFShareSaveModel);
        }

        @Override // g5.o6.a
        public void a() {
            m0.this.d0(this.f15241a);
        }

        @Override // g5.o6.a
        public void b(com.cv.lufick.common.model.b0 b0Var) {
            if (j8.m() && h3.g(m0.this.f15211a) != null) {
                h3.g(m0.this.f15211a).f(new n0(this, b0Var, this.f15241a));
            } else {
                m0.this.f15225o.U(b0Var, this.f15241a);
            }
        }
    }

    /* compiled from: PDFUIHelper.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class f {

        /* renamed from: a */
        static final /* synthetic */ int[] f15243a;

        static {
            int[] iArr = new int[ScannerOptions.values().length];
            f15243a = iArr;
            try {
                iArr[ScannerOptions.COMPRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15243a[ScannerOptions.SHARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15243a[ScannerOptions.SAVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15243a[ScannerOptions.FIT_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15243a[ScannerOptions.WATERMARK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15243a[ScannerOptions.MORE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15243a[ScannerOptions.PRINT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15243a[ScannerOptions.SIZE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15243a[ScannerOptions.ORIENTATION.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public m0(CompressedPDFActivity compressedPDFActivity) {
        this.f15211a = compressedPDFActivity;
        this.f15226p = compressedPDFActivity.f15108n;
        this.f15212b = compressedPDFActivity.f15097c;
        this.f15224n = compressedPDFActivity.f15105k;
        this.f15225o = compressedPDFActivity.f15106l;
        this.f15215e = (HorizontalRecyclerView) compressedPDFActivity.findViewById(R.id.main_tools_list);
        this.f15216f = (HorizontalRecyclerView) compressedPDFActivity.findViewById(R.id.tool_options_list);
        this.f15217g = (HorizontalRecyclerView) compressedPDFActivity.findViewById(R.id.tool_sub_option_list);
        this.f15218h = (BubbleSeekBar) compressedPDFActivity.findViewById(R.id.tool_seekbar);
        this.f15230t = (TextView) compressedPDFActivity.findViewById(R.id.size_txt);
        this.f15229s = (RelativeLayout) compressedPDFActivity.findViewById(R.id.compress_text_layout);
        this.f15231u = (SwitchCompat) compressedPDFActivity.findViewById(R.id.quality_switch_btn);
        this.f15219i = (BubbleSeekBar) compressedPDFActivity.findViewById(R.id.snap_rotation_tool_seekbar);
        this.f15222l = compressedPDFActivity.findViewById(R.id.main_tool_container);
        this.f15223m = compressedPDFActivity.findViewById(R.id.tools_container);
        this.f15233w = compressedPDFActivity.findViewById(R.id.close_btn_parent);
        IconicsImageView iconicsImageView = (IconicsImageView) compressedPDFActivity.findViewById(R.id.close_btn);
        this.f15216f.setVisibility(8);
        this.f15217g.setVisibility(8);
        this.f15218h.setVisibility(8);
        this.f15229s.setVisibility(8);
        this.f15219i.setVisibility(8);
        this.f15213c = new WatermarkUIHandler(WatermarkUIHandler.PDFType.IMAGE_PDF, compressedPDFActivity, compressedPDFActivity, this, null, this.f15234x);
        this.f15214d = new t0(compressedPDFActivity, this);
        E();
        i0();
        iconicsImageView.setIcon(k2.h(CommunityMaterial.Icon.cmd_close).D(9).k(com.lufick.globalappsmodule.theme.b.f30222f));
        iconicsImageView.setOnClickListener(new t(compressedPDFActivity));
    }

    private void A(BSMenu bSMenu, PDFShareSaveModel pDFShareSaveModel) {
        if (bSMenu == BSMenu.SAVE_TO_GOOGLE_DRIVE) {
            this.f15225o.S(pDFShareSaveModel);
        } else if (bSMenu == BSMenu.PHONE_STORAGE) {
            this.f15211a.f15110p.q(new y(this, pDFShareSaveModel));
        } else if (bSMenu == BSMenu.MY_DOCUMENTS) {
            c0(pDFShareSaveModel);
        } else if (bSMenu == BSMenu.SAVE_TO_CLOUD) {
            this.f15225o.R(pDFShareSaveModel);
        } else if (bSMenu == BSMenu.SEND_TO_ME) {
            new i4().j(this.f15211a, new z(this, pDFShareSaveModel));
        }
    }

    private void B(BSMenu bSMenu) {
        if (bSMenu == BSMenu.RESIZE) {
            this.f15212b.e();
            w4.j1("PDF Resize");
            w4.v("CompressedPDfActivity: click:resize");
        } else if (bSMenu != BSMenu.MERGE_DOCUMENTS) {
            if (bSMenu == BSMenu.PDF_SETTINGS) {
                w4.v("CompressedPDfActivity: click:pdf_settings");
                this.f15211a.startActivity(new Intent(this.f15211a, com.cv.lufick.common.helper.c.f13337n));
            } else if (bSMenu == BSMenu.PRINT) {
                w4.j1("PDF PRINT");
                w4.v("CompressedPDfActivity: click:print");
                if (this.f15224n.f15165d == null) {
                    w4.v("compressedPdfActivity's pprint error because of compressPdfPath is null");
                    o6.a.h(new Exception(this.f15211a.U().toString()));
                    Toast.makeText(com.cv.lufick.common.helper.c.d(), (int) R.string.file_not_found, 0).show();
                    return;
                }
                i6.b.b();
                com.cv.lufick.common.helper.h3.L(this.f15211a, this.f15224n.f15165d);
            } else if (bSMenu == BSMenu.PDF_MARGIN) {
                w4.v("CompressedPDfActivity: click:margin_pdf");
                if (!this.f15211a.f15102h.d("pdf_margin", q3.a(R.bool.pdf_margin_visibility_dv).booleanValue())) {
                    this.f15211a.f15102h.k("pdf_margin", true);
                } else {
                    this.f15211a.f15102h.k("pdf_margin", q3.a(R.bool.pdf_margin_visibility_dv).booleanValue());
                }
                this.f15211a.b0();
            } else if (bSMenu == BSMenu.PDF_BG_COLOR) {
                w4.j1("PDF BG COLOR");
                w4.v("CompressedPDfActivity: click:background_color");
                k0();
            } else if (bSMenu == BSMenu.PDF_HEADER_FOOTER) {
                w4.v("CompressedPDfActivity: click:pdf_header_footer_settings");
                Intent intent = new Intent(this.f15211a, com.cv.lufick.common.helper.c.f13329f);
                intent.putExtra("PDF_LOCAL_CREATOR_SOURCE", true);
                com.cv.lufick.common.helper.c.d().c().a("PDF_HF_CREATOR_SETTING", this.f15226p);
                this.f15211a.startActivity(intent);
            } else if (bSMenu == BSMenu.SAVE_COMPRESSED_FILE_INSIDE_APPLICATION) {
                com.cv.lufick.common.helper.x0.m(this.f15211a, null, q3.e(R.string.save_compress_file_info), R.string.continu, q3.e(R.string.cancel), new a0(this));
            } else if (bSMenu == BSMenu.OPEN_WITH) {
                if (this.f15224n.f15165d == null) {
                    o6.a.h(new Exception(this.f15211a.U().toString()));
                    Toast.makeText(this.f15211a, (int) R.string.file_not_found, 0).show();
                    return;
                }
                i6.b.b();
                o4.i(this.f15224n.f15165d, this.f15211a);
                w4.j1("PDF OPEN_WITH");
            }
        }
    }

    private boolean G(ArrayList<com.cv.lufick.common.model.p> arrayList) {
        if (arrayList.size() != 1 || arrayList.get(0).U().isEmpty() || this.f15232v) {
            return false;
        }
        return true;
    }

    public /* synthetic */ void H(PDFShareSaveModel pDFShareSaveModel, com.cv.lufick.common.model.b0 b0Var) {
        this.f15225o.U(b0Var, pDFShareSaveModel);
    }

    public /* synthetic */ void I(PDFShareSaveModel pDFShareSaveModel, String[] strArr) {
        this.f15225o.V(pDFShareSaveModel, strArr);
    }

    public /* synthetic */ void J() {
        this.f15225o.Q();
    }

    public /* synthetic */ SparseArray K(int i10, SparseArray sparseArray) {
        sparseArray.clear();
        sparseArray.put(0, this.f15211a.getString(R.string.low));
        sparseArray.put(1, this.f15211a.getString(R.string.good));
        sparseArray.put(2, this.f15211a.getString(R.string.high));
        return sparseArray;
    }

    public /* synthetic */ void L(CompoundButton compoundButton, boolean z10) {
        if (l5.c.b()) {
            this.f15211a.f15096b.k(z10);
            this.f15211a.f15095a.setRefresh(true);
            this.f15211a.b0();
            return;
        }
        com.cv.lufick.common.helper.x0.o(this.f15211a, null);
        if (z10) {
            this.f15231u.setChecked(false);
        }
    }

    public /* synthetic */ boolean M(View view, sg.c cVar, sg.l lVar, int i10) {
        return this.f15211a.f15113s;
    }

    public /* synthetic */ boolean N(View view, sg.c cVar, com.mikepenz.fastadapter.items.a aVar, int i10) {
        if (aVar instanceof com.cv.lufick.common.model.j) {
            C((com.cv.lufick.common.model.j) aVar);
            com.cv.lufick.common.helper.a0.a(this.f15215e, i10);
            return true;
        }
        return true;
    }

    public /* synthetic */ void P(PDFShareSaveModel pDFShareSaveModel) {
        this.f15225o.T(pDFShareSaveModel);
    }

    public /* synthetic */ void Q(PDFShareSaveModel pDFShareSaveModel, com.cv.lufick.common.model.b0 b0Var) {
        this.f15225o.U(b0Var, pDFShareSaveModel);
    }

    public /* synthetic */ void S(PDFShareSaveModel pDFShareSaveModel, ArrayList arrayList, boolean z10, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        pDFShareSaveModel.f15306j = w4.y0(str);
        PDFShareSaveModel.ACTION_TYPE action_type = pDFShareSaveModel.f15301e;
        if (action_type == PDFShareSaveModel.ACTION_TYPE.SHARE) {
            n0();
        } else if (action_type == PDFShareSaveModel.ACTION_TYPE.SAVE) {
            m0();
        }
        boolean d10 = com.cv.lufick.common.helper.c.d().f().d("NAME_UPDATE_IN_APP", false);
        if (arrayList != null && !arrayList.isEmpty() && d10) {
            if (z10) {
                ((com.cv.lufick.common.model.p) arrayList.get(0)).v0(str);
                g5.r0.O1((com.cv.lufick.common.model.p) arrayList.get(0));
                to.c.d().p(new com.cv.lufick.common.misc.y0());
                return;
            }
            com.cv.lufick.common.model.q qVar = new com.cv.lufick.common.model.q();
            qVar.g0(v(pDFShareSaveModel));
            qVar.Y(((com.cv.lufick.common.model.p) arrayList.get(0)).z());
            qVar.m0(CVDatabaseHandler.c2().Z1(Long.valueOf(((com.cv.lufick.common.model.p) arrayList.get(0)).z())) + 1);
            CVDatabaseHandler.c2().Z2(qVar);
            to.c.d().p(new com.cv.lufick.common.misc.f1(str));
            g5.r0.w1(new ImageActivity());
        }
    }

    public /* synthetic */ void T(ArrayList arrayList, PDFShareSaveModel pDFShareSaveModel) {
        String e10 = q3.e(R.string.name);
        boolean G = G(arrayList);
        l1.n(this.f15211a, v(pDFShareSaveModel), e10, G, new x(this, pDFShareSaveModel, arrayList, G));
    }

    public /* synthetic */ void U(l6.c cVar) {
        B(cVar.f48275a);
    }

    public static /* synthetic */ void V(DialogInterface dialogInterface) {
        if (dialogInterface instanceof MaterialDialog) {
            try {
                AppCompatTextView appCompatTextView = (AppCompatTextView) ((MaterialDialog) dialogInterface).h();
                if (appCompatTextView == null) {
                    return;
                }
                appCompatTextView.setTextSize(2, 14.0f);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public static /* synthetic */ boolean W(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        return false;
    }

    public static /* synthetic */ void X(String[] strArr, TextView textView, MaterialDialog materialDialog, DialogAction dialogAction) {
        int n10 = materialDialog.n();
        if (w4.T0(strArr, n10)) {
            String str = strArr[n10];
            if (TextUtils.isEmpty(str)) {
                str = b3.a();
            }
            w4.G0().o("pdf_page_size", str);
            if (textView != null) {
                textView.setText(b3.b(str));
            }
            to.c.d().p(new com.cv.lufick.common.misc.f0());
        }
    }

    public /* synthetic */ void Z(l6.c cVar) {
        A(cVar.f48275a, y());
    }

    public void b0(ScannerOptions scannerOptions) {
        try {
            int x10 = x(scannerOptions);
            if (x10 > 0) {
                this.f15221k.j0(x10, true);
                HorizontalRecyclerView horizontalRecyclerView = this.f15215e;
                if (horizontalRecyclerView != null) {
                    horizontalRecyclerView.C1(x10);
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void c0(PDFShareSaveModel pDFShareSaveModel) {
        if (o6.c().size() > 0) {
            o6.g(this.f15211a, new e(pDFShareSaveModel));
        } else {
            d0(pDFShareSaveModel);
        }
    }

    /* renamed from: f0 */
    public void R() {
        int x10;
        try {
            PDFOperation pDFOperation = this.f15224n.f15167f;
            if (pDFOperation == null) {
                return;
            }
            if (pDFOperation == PDFOperation.COMPRESS) {
                int x11 = x(ScannerOptions.COMPRESS);
                if (x11 > 0) {
                    this.f15221k.j0(x11, true);
                    HorizontalRecyclerView horizontalRecyclerView = this.f15215e;
                    if (horizontalRecyclerView != null) {
                        horizontalRecyclerView.C1(x11);
                    }
                }
            } else if (pDFOperation == PDFOperation.SHARE) {
                int x12 = x(ScannerOptions.SHARE);
                if (x12 > 0) {
                    this.f15221k.j0(x12, true);
                }
            } else if (pDFOperation == PDFOperation.SAVE_AS_PDF && (x10 = x(ScannerOptions.SAVE)) > 0) {
                this.f15221k.j0(x10, true);
                HorizontalRecyclerView horizontalRecyclerView2 = this.f15215e;
                if (horizontalRecyclerView2 != null) {
                    horizontalRecyclerView2.C1(x10);
                }
            }
            this.f15224n.f15167f = null;
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void g0() {
        if (this.f15224n.f15168g != null) {
            y().f15297a = this.f15224n.f15168g;
            PDFShareSaveModel z10 = z();
            com.cv.lufick.pdfpreviewcompress.helper.d dVar = this.f15224n;
            z10.f15297a = dVar.f15168g;
            dVar.f15168g = null;
        }
    }

    private void h0(j6.j jVar, PDFShareSaveModel pDFShareSaveModel) {
        try {
            ArrayList<com.cv.lufick.common.model.p> u10 = u();
            if (this.f15224n.p()) {
                jVar.F(new v(this, u10, pDFShareSaveModel));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void i0() {
        if (F()) {
            this.f15222l.setVisibility(8);
            this.f15223m.setVisibility(8);
            this.f15211a.f15112r.setVisibility(8);
            this.f15233w.setVisibility(0);
            return;
        }
        this.f15222l.setVisibility(0);
        this.f15223m.setVisibility(0);
        this.f15211a.f15112r.setVisibility(0);
        this.f15233w.setVisibility(8);
    }

    private void k0() {
        new b.g(this.f15211a, R.string.change_pdf_background_color).f(R.string.done_button).d(R.string.cancel).b(R.string.back).g(false).a(true).e(com.cv.lufick.common.helper.c0.f13341a, com.cv.lufick.common.helper.c0.f13342b).h(this.f15211a);
    }

    public static void l0(CompressedPDFActivity compressedPDFActivity, TextView textView) {
        String[] f10 = b3.f();
        new MaterialDialog.e(compressedPDFActivity).S(R.string.title_pdf_page_size).k(R.string.auto_size_info).Q(new d0()).z(b3.g()).L(R.string.apply).C(SettingsNativeActivity.N(b3.d(), f10), new e0()).K(new f0(f10, textView)).E(R.string.close).I(new g0()).P();
    }

    public void C(com.cv.lufick.common.model.j jVar) {
        yg.a aVar;
        if (jVar.f13883a instanceof ScannerOptions) {
            w4.v("CompressedPDfActivity: click:" + ((ScannerOptions) jVar.f13883a).name());
        }
        this.f15216f.setVisibility(8);
        this.f15217g.setVisibility(8);
        this.f15218h.setVisibility(8);
        this.f15229s.setVisibility(8);
        this.f15218h.setOnProgressChangedListener(null);
        this.f15219i.setVisibility(8);
        if (jVar.isSelectable() && !jVar.isSelected()) {
            return;
        }
        if (!jVar.isSelectable() && (aVar = (yg.a) this.f15221k.A(yg.a.class)) != null) {
            aVar.o();
        }
        switch (f.f15243a[((ScannerOptions) jVar.f13883a).ordinal()]) {
            case 1:
                D(this.f15218h);
                w4.j1("PDF Compress");
                return;
            case 2:
                n0();
                return;
            case 3:
                m0();
                w4.j1("PDF SAVE");
                return;
            case 4:
                this.f15214d.d(this.f15216f);
                return;
            case 5:
                this.f15213c.A(this.f15216f, this.f15217g);
                return;
            case 6:
                j0();
                return;
            case 7:
                w4.j1("PDF PRINT");
                w4.v("CompressedPDfActivity: click:print");
                if (this.f15224n.f15165d == null) {
                    w4.v("compressedPdfActivity's pprint error because of compressPdfPath is null");
                    o6.a.h(new Exception(this.f15211a.U().toString()));
                    Toast.makeText(com.cv.lufick.common.helper.c.d(), (int) R.string.file_not_found, 0).show();
                    return;
                }
                i6.b.b();
                com.cv.lufick.common.helper.h3.L(this.f15211a, this.f15224n.f15165d);
                return;
            case 8:
                l0(this.f15211a, null);
                return;
            case 9:
                PDFSettingActivity.a.W(this.f15211a, null);
                return;
            default:
                return;
        }
    }

    public void D(BubbleSeekBar bubbleSeekBar) {
        bubbleSeekBar.getConfigBuilder().f(1.0f).e(100.0f).g(this.f15211a.f15096b.e()).i(2).s(androidx.core.content.b.getColor(this.f15211a, R.color.white)).h(com.lufick.globalappsmodule.theme.b.f30219c).o(com.lufick.globalappsmodule.theme.b.f30219c).n().j(androidx.core.content.b.getColor(this.f15211a, R.color.white)).l(14).p(8).q(12).r(18).a(com.lufick.globalappsmodule.theme.b.f30219c).b(18).k(2).c();
        bubbleSeekBar.setOnProgressChangedListener(new b());
        bubbleSeekBar.setCustomSectionTextArray(new l0(this));
        bubbleSeekBar.setVisibility(0);
        this.f15229s.setVisibility(0);
        this.f15231u.setOnCheckedChangeListener(null);
        this.f15231u.setChecked(this.f15211a.f15096b.h());
        this.f15231u.setOnCheckedChangeListener(new u(this));
    }

    public void E() {
        tg.a aVar = new tg.a();
        this.f15220j = aVar;
        sg.b l02 = sg.b.l0(aVar);
        this.f15221k = l02;
        this.f15215e.setAdapter(l02);
        this.f15220j.r(this.f15212b.b());
        this.f15221k.p0(false);
        this.f15221k.z0(true);
        this.f15221k.y0(true);
        this.f15221k.m0(true);
        this.f15221k.s0(new i0(this));
        this.f15221k.q0(new j0(this));
    }

    public boolean F() {
        try {
            Object obj = this.f15211a.f15105k.f15169h;
            if (!(obj instanceof com.cv.lufick.common.model.y)) {
                return false;
            }
            if (!((com.cv.lufick.common.model.y) obj).f14025h) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void a0() {
        RecyclerView recyclerView;
        if (F()) {
            return;
        }
        if (this.f15222l.getVisibility() == 0) {
            this.f15211a.f15113s = true;
            this.f15222l.setVisibility(8);
            this.f15223m.setVisibility(8);
        } else {
            this.f15222l.setVisibility(0);
            this.f15223m.setVisibility(0);
            this.f15211a.f15113s = false;
        }
        if (!this.f15224n.p() && (recyclerView = this.f15211a.f15109o) != null) {
            if (recyclerView.getVisibility() == 0) {
                this.f15211a.f15109o.setVisibility(8);
            } else {
                this.f15211a.f15109o.setVisibility(0);
            }
        }
    }

    public void d0(PDFShareSaveModel pDFShareSaveModel) {
        if (j8.m() && h3.g(this.f15211a) != null) {
            h3.g(this.f15211a).f(new b0(this, pDFShareSaveModel));
        } else {
            this.f15211a.f15110p.q(new c0(this, pDFShareSaveModel));
        }
    }

    public void e0() {
        try {
            if (this.f15224n.f15167f == null) {
                return;
            }
            new Handler().postDelayed(new h0(this), 500L);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void j0() {
        String e10;
        if (!this.f15211a.f15102h.d("pdf_margin", q3.a(R.bool.pdf_margin_visibility_dv).booleanValue())) {
            e10 = q3.e(R.string.add_margin_pdf);
        } else {
            e10 = q3.e(R.string.remove_margin_pdf);
        }
        j6.j jVar = new j6.j(this.f15211a, this.f15224n.d());
        jVar.f47003a = true;
        jVar.j(BSMenu.PRINT, m6.e.i(CommunityMaterial.Icon3.cmd_printer, R.color.red_500), false);
        jVar.l(BSMenu.PDF_MARGIN, e10, m6.e.i(CustomCDSFont.Icon.cds_document_file_pdf1, R.color.orange_500).D(12), false);
        jVar.j(BSMenu.PDF_SETTINGS, m6.e.i(CommunityMaterial.Icon.cmd_cog, R.color.blue_500), false);
        jVar.n(new l6.d(0));
        jVar.j(BSMenu.OPEN_WITH, m6.e.l(CommunityMaterial.Icon3.cmd_open_in_new), true);
        jVar.j(BSMenu.RESIZE, m6.e.l(CommunityMaterial.Icon.cmd_crop), true);
        jVar.j(BSMenu.PDF_BG_COLOR, m6.e.l(CommunityMaterial.Icon3.cmd_palette), true);
        if (!this.f15211a.f15096b.g()) {
            jVar.j(BSMenu.SAVE_COMPRESSED_FILE_INSIDE_APPLICATION, m6.e.l(CommunityMaterial.Icon2.cmd_file_multiple), true);
        }
        jVar.j(BSMenu.PDF_HEADER_FOOTER, m6.e.l(CommunityMaterial.Icon3.cmd_page_layout_body), true);
        jVar.E(new k0(this));
        jVar.H(null, m6.e.k(CustomCDSFont.Icon.cds_picture_as_pdf).D(6));
        jVar.K(this.f15224n.c());
        jVar.s().show();
    }

    public void m0() {
        j6.j jVar = new j6.j(this.f15211a, v(y()));
        jVar.f47003a = true;
        jVar.f47014l = true;
        g0();
        y().f15299c = new d(jVar);
        y().l(this.f15224n.h());
        jVar.n(y());
        jVar.n(new l6.d(0, q3.e(R.string.save_file_to)));
        jVar.j(BSMenu.PHONE_STORAGE, m6.e.i(CommunityMaterial.Icon.cmd_cellphone_android, R.color.red_500), false);
        jVar.j(BSMenu.MY_DOCUMENTS, m6.e.i(CommunityMaterial.Icon2.cmd_folder, R.color.green_500), false);
        jVar.j(BSMenu.SAVE_TO_CLOUD, m6.e.i(CommunityMaterial.Icon.cmd_cloud_upload, R.color.blue_500), false);
        if (o4.e(this.f15211a)) {
            jVar.j(BSMenu.SAVE_TO_GOOGLE_DRIVE, m6.e.i(CommunityMaterial.Icon2.cmd_google_drive, R.color.orange_500), false);
        }
        jVar.j(BSMenu.SEND_TO_ME, m6.e.i(CommunityMaterial.Icon.cmd_email, R.color.red_500), false);
        jVar.H(null, m6.e.k(CommunityMaterial.Icon.cmd_content_save).D(6));
        jVar.E(new w(this));
        h0(jVar, y());
        jVar.K(this.f15224n.c());
        jVar.s().show();
        this.f15211a.f15107m.c();
    }

    public void n0() {
        j6.j jVar = new j6.j(this.f15211a, v(z()));
        jVar.f47003a = true;
        jVar.f47014l = true;
        g0();
        z().f15299c = new c(jVar);
        z().l(this.f15224n.h());
        jVar.n(z());
        jVar.H(null, m6.e.k(CommunityMaterial.Icon3.cmd_share).D(6));
        h0(jVar, z());
        jVar.K(this.f15224n.c());
        jVar.s().show();
    }

    public void o0() {
        try {
            this.f15211a.f15101g = com.cv.lufick.common.helper.e0.m();
            CompressedPDFActivity compressedPDFActivity = this.f15211a;
            if (compressedPDFActivity.f15101g < 300.0d) {
                Toast.makeText(compressedPDFActivity, q3.e(R.string.insufficient_storage_warning), 1).show();
            }
        } catch (Throwable th2) {
            w4.v("compressedPdfActivity;s memory error");
            o6.a.h(th2);
        }
    }

    public void p0() {
        try {
            if (this.f15224n.f15165d == null) {
                return;
            }
            String formatFileSize = Formatter.formatFileSize(com.cv.lufick.common.helper.c.d(), new File(this.f15224n.f15165d).length());
            this.f15212b.f48394b.g(formatFileSize);
            TextView textView = this.f15230t;
            textView.setText(q3.e(R.string.size) + " : " + formatFileSize);
            this.f15221k.notifyItemChanged(0);
        } catch (Exception e10) {
            w4.v("compressedPdfActivity's size update error");
            o6.a.i(e10, this.f15211a.U().toString());
        }
    }

    ArrayList<com.cv.lufick.common.model.p> u() {
        Object obj = this.f15224n.f15169h;
        ArrayList<com.cv.lufick.common.model.p> arrayList = new ArrayList<>();
        if (obj instanceof com.cv.lufick.common.model.y) {
            com.cv.lufick.common.model.y yVar = (com.cv.lufick.common.model.y) obj;
            this.f15232v = yVar.f14024g;
            ArrayList<Long> arrayList2 = yVar.f14019b;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                arrayList.addAll(com.cv.lufick.common.helper.e0.B(yVar.f14019b));
            }
            ArrayList<Long> arrayList3 = yVar.f14020c;
            if (arrayList3 != null && arrayList3.size() > 0) {
                Iterator<com.cv.lufick.common.model.q> it2 = com.cv.lufick.common.helper.e0.D(yVar.f14020c).iterator();
                while (it2.hasNext()) {
                    ArrayList<com.cv.lufick.common.model.p> u12 = CVDatabaseHandler.c2().u1(new com.cv.lufick.common.db.a(it2.next().A(), Boolean.FALSE));
                    if (!u12.isEmpty()) {
                        arrayList.addAll(u12);
                    }
                }
            }
        }
        return arrayList;
    }

    public String v(PDFShareSaveModel pDFShareSaveModel) {
        if (!TextUtils.isEmpty(pDFShareSaveModel.f15306j)) {
            return pDFShareSaveModel.f15306j;
        }
        if (!TextUtils.isEmpty(this.f15225o.z())) {
            return this.f15225o.z();
        }
        return this.f15224n.d();
    }

    public String w(PDFShareSaveModel pDFShareSaveModel) {
        String v10 = v(pDFShareSaveModel);
        if (v10 != null && pDFShareSaveModel.f15297a == FileTypeEnum.PDF && this.f15224n.p() && !v10.toLowerCase().endsWith(".pdf")) {
            return v10 + ".pdf";
        }
        return v10;
    }

    public int x(ScannerOptions scannerOptions) {
        for (int i10 = 0; i10 < this.f15220j.l().size(); i10++) {
            Item m10 = this.f15220j.m(i10);
            if ((m10 instanceof com.cv.lufick.common.model.j) && ((com.cv.lufick.common.model.j) m10).f13883a == scannerOptions) {
                return i10;
            }
        }
        return -1;
    }

    public PDFShareSaveModel y() {
        if (this.f15228r == null) {
            PDFShareSaveModel pDFShareSaveModel = new PDFShareSaveModel(this.f15211a);
            this.f15228r = pDFShareSaveModel;
            pDFShareSaveModel.f15301e = PDFShareSaveModel.ACTION_TYPE.SAVE;
        }
        return this.f15228r;
    }

    public PDFShareSaveModel z() {
        if (this.f15227q == null) {
            PDFShareSaveModel pDFShareSaveModel = new PDFShareSaveModel(this.f15211a);
            this.f15227q = pDFShareSaveModel;
            pDFShareSaveModel.f15301e = PDFShareSaveModel.ACTION_TYPE.SHARE;
        }
        return this.f15227q;
    }

    /* compiled from: PDFUIHelper.java */
    /* loaded from: classes2.dex */
    public class b implements BubbleSeekBar.k {
        b() {
            m0.this = r1;
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void b(BubbleSeekBar bubbleSeekBar, int i10, float f10) {
            CompressedPDFActivity compressedPDFActivity = m0.this.f15211a;
            if (!compressedPDFActivity.f15113s && !compressedPDFActivity.f15099e) {
                compressedPDFActivity.f15096b.l(i10);
                m0.this.f15211a.f15095a.setRefresh(true);
                m0.this.f15211a.b0();
                return;
            }
            bubbleSeekBar.setProgress(compressedPDFActivity.f15096b.e());
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void a(BubbleSeekBar bubbleSeekBar, int i10, float f10, boolean z10) {
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void c(BubbleSeekBar bubbleSeekBar, int i10, float f10, boolean z10) {
        }
    }
}
