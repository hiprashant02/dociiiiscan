package com.cv.lufick.advancepdfpreview.helper;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity;
import com.cv.lufick.advancepdfpreview.helper.u4;
import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.FileTypeEnum;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.PDFOperation;
import com.ironsource.b9;
import g5.h6;
import g5.j8;
import g5.t7;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Callable;
/* compiled from: PDFToolsController.java */
/* loaded from: classes2.dex */
public class u4 {

    /* renamed from: a  reason: collision with root package name */
    AdvancePDFActivity f12966a;

    /* renamed from: c  reason: collision with root package name */
    a3 f12968c;

    /* renamed from: d  reason: collision with root package name */
    BSMenu f12969d = BSMenu.OPEN_PDF;

    /* renamed from: b  reason: collision with root package name */
    public com.cv.lufick.common.helper.u4 f12967b = com.cv.lufick.common.helper.c.d().f();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PDFToolsController.java */
    /* loaded from: classes2.dex */
    public class b implements MaterialDialog.k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f12971a;

        b(String str) {
            this.f12971a = str;
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            materialDialog.dismiss();
            ((ClipboardManager) u4.this.f12966a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(b9.h.K0, this.f12971a));
            Toast.makeText(u4.this.f12966a, com.cv.lufick.common.helper.q3.e(R.string.text_copied_to_clipboard), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PDFToolsController.java */
    /* loaded from: classes2.dex */
    public class c implements MaterialDialog.k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f12973a;

        c(String str) {
            this.f12973a = str;
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            materialDialog.dismiss();
            try {
                u4.this.h1(com.cv.lufick.common.helper.w4.T(), this.f12973a);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PDFToolsController.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f12975a;

        static {
            int[] iArr = new int[BSMenu.values().length];
            f12975a = iArr;
            try {
                iArr[BSMenu.OPEN_PDF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12975a[BSMenu.MERGE_OPEN_PDF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12975a[BSMenu.ADD_MERGE_PDF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12975a[BSMenu.SPLIT_PDF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12975a[BSMenu.ADD_PASSWORD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12975a[BSMenu.REMOVE_PASSWORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12975a[BSMenu.PDF_TO_IMAGE_TOOL_KIT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12975a[BSMenu.IMAGE_TO_PDF.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12975a[BSMenu.LONG_IMAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12975a[BSMenu.LINK.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f12975a[BSMenu.PDF_TO_ZIP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f12975a[BSMenu.COMPRESS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f12975a[BSMenu.TEXT_TO_PDF.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f12975a[BSMenu.PDF_TO_TEXT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f12975a[BSMenu.PAGE_SIZE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f12975a[BSMenu.SIGNATURE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f12975a[BSMenu.RENAME.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f12975a[BSMenu.PDF_PAGE_ADJUSTMENT.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f12975a[BSMenu.ADD_PAGE_FROM_GALLERY.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }

    /* compiled from: PDFToolsController.java */
    /* loaded from: classes2.dex */
    public interface e {
        void a(ArrayList<File> arrayList);
    }

    public u4(AdvancePDFActivity advancePDFActivity, a3 a3Var) {
        this.f12966a = advancePDFActivity;
        this.f12968c = a3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(AdvancePDFActivity.b bVar, boolean z10, DialogInterface dialogInterface, int i10) {
        this.f12966a.k0(bVar, z10, this.f12969d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B0(ArrayList arrayList, boolean z10) {
        this.f12966a.f12633e.x(arrayList, true);
        e2.U2(this.f12966a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C0(ArrayList arrayList, boolean z10) {
        this.f12966a.f12633e.x(arrayList, true);
        c1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0(ArrayList arrayList, boolean z10) {
        this.f12966a.f12633e.x(arrayList, true);
        this.f12966a.f12632d.a3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object E0(ArrayList arrayList) {
        x2.y(arrayList, this.f12966a);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F0(com.cv.lufick.common.model.q qVar, com.cv.lufick.common.model.e eVar, boolean z10, boolean z11, final ArrayList arrayList) {
        long j10;
        m2.e.d(new Callable() { // from class: com.cv.lufick.advancepdfpreview.helper.o4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object E0;
                E0 = u4.this.E0(arrayList);
                return E0;
            }
        });
        to.c.d().p(new com.cv.lufick.common.misc.u());
        if (qVar != null) {
            j10 = qVar.g();
        } else if (eVar != null) {
            j10 = eVar.i();
        } else {
            j10 = 0;
        }
        if (z11) {
            Toast.makeText(this.f12966a, com.cv.lufick.common.helper.q3.e(R.string.convert_pdf_to_image_successfully), 1).show();
        }
        to.c.d().p(new com.cv.lufick.common.misc.h0(j10));
        com.cv.docscanner.intents.b.P(this.f12966a);
        if (z10) {
            x2.v(this.f12966a, arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G0(com.cv.lufick.common.model.q qVar, File file) {
        if (!com.cv.lufick.common.helper.e0.N(this.f12966a) && file.exists() && file.length() > 0) {
            qVar.Q(l4.i.o(file));
            CVDatabaseHandler.c2().c3(qVar, false);
            com.cv.lufick.common.model.q.A.add(Long.valueOf(qVar.A()));
            to.c.d().p(new com.cv.lufick.common.misc.u());
            Toast.makeText(this.f12966a, (int) R.string.save_success, 0).show();
            e2 e2Var = this.f12966a.f12632d;
            e2Var.E = false;
            e2Var.T0();
            to.c.d().p(new com.cv.lufick.common.misc.h0(qVar.g()));
            com.cv.docscanner.intents.b.P(this.f12966a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object H0(boolean z10, long j10) {
        try {
            ArrayList arrayList = new ArrayList();
            if (z10) {
                arrayList.addAll(this.f12968c.n());
            } else {
                arrayList.add(this.f12968c.h());
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                y5.j jVar = (y5.j) it2.next();
                if (com.cv.lufick.common.helper.e0.N(this.f12966a)) {
                    return null;
                }
                long L0 = com.cv.lufick.common.helper.w4.L0();
                String p10 = jVar.p(false);
                File o10 = com.cv.lufick.common.helper.x3.o(this.f12966a);
                File file = new File(o10, L0 + ".pdf");
                com.cv.lufick.common.helper.w4.u(jVar.l(), file);
                com.cv.lufick.common.helper.p0.d(j10, new m4.a(file, p10, L0));
                com.cv.lufick.common.model.q.A.add(Long.valueOf(L0));
            }
            return null;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object I0(long j10, m2.e eVar) {
        if (com.cv.lufick.common.helper.e0.N(this.f12966a)) {
            return null;
        }
        e2 e2Var = this.f12966a.f12632d;
        e2Var.E = false;
        e2Var.T0();
        if (!eVar.m()) {
            Toast.makeText(this.f12966a, (int) R.string.save_success, 0).show();
            to.c.d().p(new com.cv.lufick.common.misc.u());
            to.c.d().p(new com.cv.lufick.common.misc.h0(j10));
            com.cv.docscanner.intents.b.P(this.f12966a);
        } else {
            Toast.makeText(this.f12966a, o6.a.h(eVar.i()), 0).show();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J0(File file) {
        ArrayList<File> arrayList = new ArrayList<>();
        arrayList.add(file);
        this.f12966a.f12633e.y(arrayList, true, true);
        AdvancePDFActivity advancePDFActivity = this.f12966a;
        com.cv.lufick.common.helper.w4.z1(advancePDFActivity, com.cv.lufick.common.helper.q3.e(R.string.pdf_merged_success_msg) + "\n" + com.cv.lufick.common.helper.q3.e(R.string.save_share_msg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K0() {
        ArrayList arrayList = new ArrayList();
        Iterator<y5.j> it2 = this.f12968c.n().iterator();
        while (it2.hasNext()) {
            y5.j next = it2.next();
            if (next.C()) {
                arrayList.add(next.l());
            }
        }
        j2.c(this.f12966a, arrayList, this.f12968c.i(true), new y2() { // from class: com.cv.lufick.advancepdfpreview.helper.n4
            @Override // com.cv.lufick.advancepdfpreview.helper.y2
            public final void a(File file) {
                u4.this.J0(file);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0(ArrayList arrayList, boolean z10) {
        this.f12966a.f12633e.x(arrayList, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M0(ArrayList arrayList, boolean z10) {
        ArrayList<File> arrayList2 = new ArrayList<>();
        this.f12966a.f12633e.x(arrayList, true);
        Iterator<y5.j> it2 = this.f12966a.f12633e.n().iterator();
        while (it2.hasNext()) {
            y5.j next = it2.next();
            if (next.C()) {
                arrayList2.add(next.l());
            }
        }
        Y(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N0() {
        b0(new AdvancePDFActivity.b() { // from class: com.cv.lufick.advancepdfpreview.helper.r3
            @Override // com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity.b
            public final void a(ArrayList arrayList, boolean z10) {
                u4.this.M0(arrayList, z10);
            }
        }, true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P0(DialogInterface dialogInterface, int i10) {
        this.f12966a.f12632d.W2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q0(DialogInterface dialogInterface, int i10) {
        this.f12966a.f12632d.Y2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R0(ArrayList arrayList, boolean z10) {
        this.f12966a.f12633e.x(arrayList, true);
        this.f12966a.f12632d.H0().f55071e = true;
        this.f12966a.f12632d.G0().f55071e = true;
        new bb.b(this.f12966a).i(com.cv.lufick.common.helper.q3.e(R.string.pdf_to_zip_msg)).m(R.string.close, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.advancepdfpreview.helper.a4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                u4.O0(dialogInterface, i10);
            }
        }).k(R.string.save, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.advancepdfpreview.helper.b4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                u4.this.P0(dialogInterface, i10);
            }
        }).p(R.string.share, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.advancepdfpreview.helper.c4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                u4.this.Q0(dialogInterface, i10);
            }
        }).a().show();
    }

    private void S() {
        this.f12966a.f12632d.X2(new y5.i() { // from class: com.cv.lufick.advancepdfpreview.helper.f3
            @Override // y5.i
            public final void success() {
                u4.this.n0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S0() {
        b0(new AdvancePDFActivity.b() { // from class: com.cv.lufick.advancepdfpreview.helper.s3
            @Override // com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity.b
            public final void a(ArrayList arrayList, boolean z10) {
                u4.this.R0(arrayList, z10);
            }
        }, true, false);
    }

    private void T() {
        if (this.f12968c.n().isEmpty()) {
            Toast.makeText(this.f12966a, (int) R.string.open_pdf_first, 1).show();
            return;
        }
        AdvancePDFActivity advancePDFActivity = this.f12966a;
        new p2(advancePDFActivity, advancePDFActivity.getSupportFragmentManager()).l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T0(ArrayList arrayList, boolean z10) {
        if (z10) {
            this.f12966a.f12633e.x(arrayList, false);
            AdvancePDFActivity advancePDFActivity = this.f12966a;
            com.cv.lufick.common.helper.w4.z1(advancePDFActivity, com.cv.lufick.common.helper.q3.e(R.string.remove_pdf_password_msg) + "\n\n" + com.cv.lufick.common.helper.q3.e(R.string.save_share_msg));
            return;
        }
        Toast.makeText(this.f12966a, (int) R.string.file_not_password_protected, 0).show();
    }

    private void U() {
        this.f12966a.f12632d.X2(new y5.i() { // from class: com.cv.lufick.advancepdfpreview.helper.e3
            @Override // y5.i
            public final void success() {
                u4.this.p0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U0() {
        this.f12966a.k0(new AdvancePDFActivity.b() { // from class: com.cv.lufick.advancepdfpreview.helper.u3
            @Override // com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity.b
            public final void a(ArrayList arrayList, boolean z10) {
                u4.this.T0(arrayList, z10);
            }
        }, true, this.f12969d);
    }

    private void V() {
        this.f12966a.f12632d.X2(new y5.i() { // from class: com.cv.lufick.advancepdfpreview.helper.c3
            @Override // y5.i
            public final void success() {
                u4.this.s0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V0(File file, com.cv.lufick.common.model.b0 b0Var) {
        try {
            c1.a f10 = c1.a.f(this.f12966a, b0Var.f13790a);
            if (f10.c()) {
                j8.c(file, f10, this.f12966a, false);
                if (f10.c()) {
                    Toast.makeText(this.f12966a, (int) R.string.saved_successfully, 0).show();
                    return;
                }
                return;
            }
            throw DSException.f(b0Var.f13790a.toString(), false);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void W() {
        this.f12966a.f12632d.X2(new y5.i() { // from class: com.cv.lufick.advancepdfpreview.helper.g3
            @Override // y5.i
            public final void success() {
                u4.this.v0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W0(ArrayList arrayList) {
        this.f12966a.f12633e.e();
        this.f12966a.f12633e.y(arrayList, false, true);
        AdvancePDFActivity advancePDFActivity = this.f12966a;
        com.cv.lufick.common.helper.w4.z1(advancePDFActivity, com.cv.lufick.common.helper.q3.e(R.string.pdf_split_success_msg) + "\n\n" + com.cv.lufick.common.helper.q3.e(R.string.save_share_msg));
    }

    private void X() {
        b0(new AdvancePDFActivity.b() { // from class: com.cv.lufick.advancepdfpreview.helper.d3
            @Override // com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity.b
            public final void a(ArrayList arrayList, boolean z10) {
                u4.this.w0(arrayList, z10);
            }
        }, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X0(ArrayList arrayList, boolean z10) {
        String i10;
        y5.j h10;
        if (!arrayList.isEmpty()) {
            i10 = "";
        } else {
            i10 = this.f12968c.i(true);
        }
        if (arrayList.isEmpty() && (h10 = this.f12968c.h()) != null && h10.C()) {
            arrayList.add(h10.l());
        }
        if (arrayList.isEmpty()) {
            return;
        }
        m5.k(this.f12966a, arrayList, i10, new g5() { // from class: com.cv.lufick.advancepdfpreview.helper.d4
            @Override // com.cv.lufick.advancepdfpreview.helper.g5
            public final void a(ArrayList arrayList2) {
                u4.this.W0(arrayList2);
            }
        });
    }

    private void Y(final ArrayList<File> arrayList) {
        final com.cv.lufick.common.helper.k3 j10 = new com.cv.lufick.common.helper.k3(this.f12966a).j();
        m2.e.d(new Callable() { // from class: com.cv.lufick.advancepdfpreview.helper.g4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String x02;
                x02 = u4.x0(arrayList);
                return x02;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.advancepdfpreview.helper.h4
            @Override // m2.d
            public final Object a(m2.e eVar) {
                String y02;
                y02 = u4.this.y0(j10, eVar);
                return y02;
            }
        }, m2.e.f48664k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y0() {
        b0(new AdvancePDFActivity.b() { // from class: com.cv.lufick.advancepdfpreview.helper.z3
            @Override // com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity.b
            public final void a(ArrayList arrayList, boolean z10) {
                u4.this.X0(arrayList, z10);
            }
        }, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z0() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("text/*");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        this.f12966a.startActivityForResult(intent, 86);
        Toast.makeText(this.f12966a, com.cv.lufick.common.helper.q3.e(R.string.select_text_file), 0).show();
    }

    private void b0(final AdvancePDFActivity.b bVar, final boolean z10, boolean z11) {
        if (this.f12968c.n().isEmpty()) {
            this.f12966a.k0(bVar, z10, this.f12969d);
        } else if (!z11) {
            bVar.a(new ArrayList<>(), false);
        } else {
            new bb.b(this.f12966a).h(R.string.pdf_selection_confirmation).p(R.string.continu, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.advancepdfpreview.helper.v3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    u4.z0(AdvancePDFActivity.b.this, dialogInterface, i10);
                }
            }).m(R.string.select_new_pdf, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.advancepdfpreview.helper.w3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    u4.this.A0(bVar, z10, dialogInterface, i10);
                }
            }).a().show();
        }
    }

    private void c0() {
        b0(new AdvancePDFActivity.b() { // from class: com.cv.lufick.advancepdfpreview.helper.o3
            @Override // com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity.b
            public final void a(ArrayList arrayList, boolean z10) {
                u4.this.B0(arrayList, z10);
            }
        }, false, false);
    }

    private void d0() {
        b0(new AdvancePDFActivity.b() { // from class: com.cv.lufick.advancepdfpreview.helper.k3
            @Override // com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity.b
            public final void a(ArrayList arrayList, boolean z10) {
                u4.this.C0(arrayList, z10);
            }
        }, false, false);
    }

    private void d1() {
        this.f12966a.f12632d.L2(null);
    }

    private void e0() {
        b0(new AdvancePDFActivity.b() { // from class: com.cv.lufick.advancepdfpreview.helper.h3
            @Override // com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity.b
            public final void a(ArrayList arrayList, boolean z10) {
                u4.this.D0(arrayList, z10);
            }
        }, false, false);
    }

    private void e1() {
        this.f12966a.f12632d.X2(new y5.i() { // from class: com.cv.lufick.advancepdfpreview.helper.q4
            @Override // y5.i
            public final void success() {
                u4.this.N0();
            }
        });
    }

    private void f1() {
        this.f12966a.f12632d.X2(new y5.i() { // from class: com.cv.lufick.advancepdfpreview.helper.j3
            @Override // y5.i
            public final void success() {
                u4.this.S0();
            }
        });
    }

    private void g1() {
        this.f12966a.f12632d.X2(new y5.i() { // from class: com.cv.lufick.advancepdfpreview.helper.n3
            @Override // y5.i
            public final void success() {
                u4.this.U0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h1(String str, String str2) {
        try {
            try {
                final File file = new File(new File(com.cv.lufick.common.helper.x3.j(com.cv.lufick.common.helper.c.d())), str + "_1.text");
                FileWriter fileWriter = new FileWriter(file);
                fileWriter.append((CharSequence) str2);
                fileWriter.close();
                this.f12966a.f12636h.q(new j8.c() { // from class: com.cv.lufick.advancepdfpreview.helper.k4
                    @Override // g5.j8.c
                    public final void a(com.cv.lufick.common.model.b0 b0Var) {
                        u4.this.V0(file, b0Var);
                    }
                });
            } catch (Exception e10) {
                o6.a.h(e10);
                Toast.makeText(this.f12966a, e10.getMessage(), 0).show();
            }
        } finally {
            com.cv.lufick.common.helper.w4.q(null);
            com.cv.lufick.common.helper.w4.q(null);
        }
    }

    private void i1(String str) {
        new MaterialDialog.e(this.f12966a).S(R.string.pdf_to_text).k(R.string.do_want_to_copy_text_or_save_as_text_file).f(false).c(false).M(com.cv.lufick.common.helper.q3.e(R.string.save_as_text)).K(new c(str)).F(com.cv.lufick.common.helper.q3.e(R.string.copy_text)).I(new b(str)).P();
    }

    private void j1() {
        this.f12966a.f12632d.X2(new y5.i() { // from class: com.cv.lufick.advancepdfpreview.helper.l3
            @Override // y5.i
            public final void success() {
                u4.this.Y0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0() {
        i5.c.a(this.f12966a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(File file) {
        ArrayList<File> arrayList = new ArrayList<>();
        arrayList.add(file);
        this.f12966a.f12633e.e();
        this.f12966a.f12633e.y(arrayList, false, true);
        AdvancePDFActivity advancePDFActivity = this.f12966a;
        com.cv.lufick.common.helper.w4.z1(advancePDFActivity, com.cv.lufick.common.helper.q3.e(R.string.pdf_merged_success_msg) + "\n" + com.cv.lufick.common.helper.q3.e(R.string.save_share_msg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(ArrayList arrayList, boolean z10) {
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        y5.j h10 = this.f12968c.h();
        if (h10 != null && h10.C()) {
            arrayList2.add(h10.l());
        }
        String name = ((File) arrayList.get(0)).getName();
        if (!arrayList2.isEmpty()) {
            arrayList.addAll(0, arrayList2);
        }
        if (arrayList.size() >= 2) {
            j2.c(this.f12966a, arrayList, name, new y2() { // from class: com.cv.lufick.advancepdfpreview.helper.f4
                @Override // com.cv.lufick.advancepdfpreview.helper.y2
                public final void a(File file) {
                    u4.this.l0(file);
                }
            });
        } else {
            Toast.makeText(this.f12966a, com.cv.lufick.common.helper.q3.e(R.string.select_two_files_to_merge), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0() {
        this.f12966a.k0(new AdvancePDFActivity.b() { // from class: com.cv.lufick.advancepdfpreview.helper.y3
            @Override // com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity.b
            public final void a(ArrayList arrayList, boolean z10) {
                u4.this.m0(arrayList, z10);
            }
        }, true, this.f12969d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(ArrayList arrayList, boolean z10) {
        this.f12966a.f12633e.x(arrayList, false);
        com.cv.lufick.common.helper.f3.f(this.f12966a, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0() {
        b0(new AdvancePDFActivity.b() { // from class: com.cv.lufick.advancepdfpreview.helper.t3
            @Override // com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity.b
            public final void a(ArrayList arrayList, boolean z10) {
                u4.this.o0(arrayList, z10);
            }
        }, true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q0(boolean z10, ArrayList arrayList) {
        com.cv.lufick.common.helper.w4.j1("CompressPDF Tool");
        ArrayList<com.cv.lufick.common.model.q> j10 = x2.j(arrayList);
        if (!j10.isEmpty()) {
            com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(this.f12966a).j(j10).n(false).l(PDFOperation.COMPRESS));
            this.f12966a.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(ArrayList arrayList, boolean z10) {
        this.f12966a.f12633e.x(arrayList, true);
        HashSet<Uri> hashSet = new HashSet<>();
        Iterator<y5.j> it2 = this.f12968c.n().iterator();
        while (it2.hasNext()) {
            y5.j next = it2.next();
            if (next.C()) {
                hashSet.add(Uri.fromFile(next.l()));
            }
        }
        h6 h6Var = new h6();
        h6Var.f43127a = hashSet;
        h6Var.f43130d = this.f12968c.i(false);
        new x2(this.f12966a).k(h6Var, new t7() { // from class: com.cv.lufick.advancepdfpreview.helper.j4
            @Override // g5.t7
            public final void a(boolean z11, ArrayList arrayList2) {
                u4.this.q0(z11, arrayList2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s0() {
        b0(new AdvancePDFActivity.b() { // from class: com.cv.lufick.advancepdfpreview.helper.p3
            @Override // com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity.b
            public final void a(ArrayList arrayList, boolean z10) {
                u4.this.r0(arrayList, z10);
            }
        }, true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(boolean z10, ArrayList arrayList) {
        x2.w(this.f12966a, arrayList, true);
        if (z10) {
            Toast.makeText(this.f12966a, com.cv.lufick.common.helper.q3.e(R.string.convert_pdf_to_image_successfully), 1).show();
            this.f12966a.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0(ArrayList arrayList, boolean z10) {
        HashSet<Uri> hashSet = new HashSet<>();
        this.f12966a.f12633e.x(arrayList, false);
        Iterator<y5.j> it2 = this.f12968c.n().iterator();
        while (it2.hasNext()) {
            y5.j next = it2.next();
            if (next.C()) {
                hashSet.add(Uri.fromFile(next.l()));
            }
        }
        h6 h6Var = new h6();
        h6Var.f43127a = hashSet;
        h6Var.f43130d = this.f12968c.i(false);
        new x2(this.f12966a).k(h6Var, new t7() { // from class: com.cv.lufick.advancepdfpreview.helper.e4
            @Override // g5.t7
            public final void a(boolean z11, ArrayList arrayList2) {
                u4.this.t0(z11, arrayList2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0() {
        b0(new AdvancePDFActivity.b() { // from class: com.cv.lufick.advancepdfpreview.helper.q3
            @Override // com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity.b
            public final void a(ArrayList arrayList, boolean z10) {
                u4.this.u0(arrayList, z10);
            }
        }, true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0(ArrayList arrayList, boolean z10) {
        this.f12966a.f12633e.x(arrayList, false);
        y5.a aVar = new y5.a(this.f12966a);
        aVar.f55067a = FileTypeEnum.IMAGE;
        aVar.f55074h = true;
        aVar.f55072f = false;
        this.f12966a.f12630b.T(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String x0(ArrayList arrayList) {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                File file = (File) arrayList.get(i10);
                if (file.exists()) {
                    com.lowagie.text.pdf.w2 w2Var = new com.lowagie.text.pdf.w2(file.getPath());
                    for (int i11 = 1; i11 <= w2Var.C0(); i11++) {
                        sb2.append(new sf.n(w2Var).c(i11));
                    }
                    if (arrayList.size() > 1 && i10 < arrayList.size() - 1) {
                        sb2.append("==================================================");
                    }
                }
            }
            return sb2.toString();
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String y0(com.cv.lufick.common.helper.k3 k3Var, m2.e eVar) {
        k3Var.e();
        if (eVar.m()) {
            Toast.makeText(this.f12966a, o6.a.h(eVar.i()), 1).show();
            return null;
        }
        String str = (String) eVar.j();
        if (!TextUtils.isEmpty(str)) {
            i1(str);
            return null;
        }
        Toast.makeText(this.f12966a, com.cv.lufick.common.helper.q3.e(R.string.sorry_no_text_to_clipboard), 0).show();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z0(AdvancePDFActivity.b bVar, DialogInterface dialogInterface, int i10) {
        bVar.a(new ArrayList<>(), false);
    }

    public void Q(BSMenu bSMenu) {
        this.f12969d = bSMenu;
        switch (d.f12975a[bSMenu.ordinal()]) {
            case 1:
                b1();
                break;
            case 2:
                a1();
                break;
            case 3:
                S();
                break;
            case 4:
                j1();
                break;
            case 5:
                U();
                break;
            case 6:
                g1();
                break;
            case 7:
                W();
                break;
            case 8:
                this.f12966a.f12632d.X2(new y5.i() { // from class: com.cv.lufick.advancepdfpreview.helper.p4
                    @Override // y5.i
                    public final void success() {
                        u4.this.k0();
                    }
                });
                break;
            case 9:
                X();
                break;
            case 10:
                T();
                break;
            case 11:
                f1();
                break;
            case 12:
                V();
                break;
            case 13:
                k1();
                break;
            case 14:
                e1();
                break;
            case 15:
                c0();
                break;
            case 16:
                e0();
                break;
            case 17:
                d1();
                break;
            case 18:
                d0();
                break;
            case 19:
                if (!this.f12968c.p()) {
                    Toast.makeText(this.f12966a, "Open PDF file first.", 0).show();
                    return;
                } else {
                    i5.c.b(this.f12966a, 101100110);
                    break;
                }
        }
        com.cv.docscanner.views.guide.v.k();
    }

    public com.cv.lufick.common.model.q Z() {
        y5.j h10 = this.f12968c.h();
        if (h10 == null) {
            return null;
        }
        return h10.j();
    }

    public com.cv.lufick.common.model.q a0(y5.j jVar) {
        ArrayList<com.cv.lufick.common.model.q> Y1;
        File h10;
        try {
            String i10 = this.f12968c.i(false);
            if (!TextUtils.isEmpty(i10) && (Y1 = CVDatabaseHandler.c2().Y1(i10)) != null && !Y1.isEmpty()) {
                Iterator<com.cv.lufick.common.model.q> it2 = Y1.iterator();
                while (it2.hasNext()) {
                    com.cv.lufick.common.model.q next = it2.next();
                    if (com.cv.lufick.common.helper.y0.f(next) && (h10 = next.h(com.cv.lufick.common.helper.c.d())) != null) {
                        int o10 = l4.i.o(h10);
                        File l10 = jVar.l();
                        int o11 = l4.i.o(l10);
                        if (h10.length() == l10.length() && o10 == o11 && o10 > 0) {
                            return next;
                        }
                    }
                }
            }
            return null;
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    public void a1() {
        if (this.f12968c.n().size() < 2) {
            Toast.makeText(this.f12966a, com.cv.lufick.common.helper.q3.e(R.string.select_two_files_to_merge), 0).show();
        } else {
            this.f12966a.f12632d.X2(new y5.i() { // from class: com.cv.lufick.advancepdfpreview.helper.i4
                @Override // y5.i
                public final void success() {
                    u4.this.K0();
                }
            });
        }
    }

    public void b1() {
        this.f12966a.k0(new AdvancePDFActivity.b() { // from class: com.cv.lufick.advancepdfpreview.helper.l4
            @Override // com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity.b
            public final void a(ArrayList arrayList, boolean z10) {
                u4.this.L0(arrayList, z10);
            }
        }, true, BSMenu.OPEN_PDF);
    }

    public void c1() {
        new PdfPageAdjustmentDialog().show(this.f12966a.getSupportFragmentManager().q(), "PdfPageAdjustmentDialog");
    }

    public void f0(final com.cv.lufick.common.model.q qVar, boolean z10, final com.cv.lufick.common.model.e eVar, final boolean z11) {
        HashSet<Uri> hashSet = new HashSet<>();
        String i10 = this.f12968c.i(false);
        if (z10) {
            Iterator<y5.j> it2 = this.f12968c.n().iterator();
            while (it2.hasNext()) {
                y5.j next = it2.next();
                if (next.C()) {
                    hashSet.add(Uri.fromFile(next.l()));
                }
            }
        } else {
            y5.j h10 = this.f12968c.h();
            if (h10 != null && h10.C()) {
                hashSet.add(Uri.fromFile(h10.l()));
            } else {
                Toast.makeText(this.f12966a, com.cv.lufick.common.helper.q3.e(R.string.open_pdf_msg), 0).show();
                return;
            }
        }
        h6 h6Var = new h6();
        h6Var.f43127a = hashSet;
        if (qVar != null) {
            qVar.P(com.cv.lufick.common.helper.w4.T());
            h6Var.f43128b = qVar;
            i10 = qVar.D();
        }
        if (eVar != null) {
            h6Var.f43129c = eVar;
        }
        h6Var.f43130d = i10;
        new x2(this.f12966a).k(h6Var, new t7() { // from class: com.cv.lufick.advancepdfpreview.helper.b3
            @Override // g5.t7
            public final void a(boolean z12, ArrayList arrayList) {
                u4.this.F0(qVar, eVar, z11, z12, arrayList);
            }
        });
    }

    public void g0(final com.cv.lufick.common.model.q qVar, boolean z10) {
        File h10 = qVar.h(this.f12966a);
        if (!this.f12968c.n().isEmpty() && h10 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(h10);
            if (z10) {
                Iterator<y5.j> it2 = this.f12968c.n().iterator();
                while (it2.hasNext()) {
                    y5.j next = it2.next();
                    if (next.C()) {
                        arrayList.add(next.l());
                    }
                }
            } else {
                y5.j h11 = this.f12968c.h();
                if (h11 == null) {
                    return;
                }
                arrayList.add(h11.l());
            }
            this.f12966a.f12632d.V2();
            j2.d(this.f12966a, arrayList, "", h10, false, new y2() { // from class: com.cv.lufick.advancepdfpreview.helper.m4
                @Override // com.cv.lufick.advancepdfpreview.helper.y2
                public final void a(File file) {
                    u4.this.G0(qVar, file);
                }
            });
            return;
        }
        Toast.makeText(this.f12966a, com.cv.lufick.common.helper.q3.e(R.string.open_pdf_msg), 0).show();
    }

    public void h0(final long j10, final boolean z10) {
        this.f12966a.f12632d.V2();
        m2.e.d(new Callable() { // from class: com.cv.lufick.advancepdfpreview.helper.m3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object H0;
                H0 = u4.this.H0(z10, j10);
                return H0;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.advancepdfpreview.helper.x3
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object I0;
                I0 = u4.this.I0(j10, eVar);
                return I0;
            }
        }, m2.e.f48664k);
    }

    public com.cv.lufick.common.model.q i0(y5.j jVar) {
        return a0(jVar);
    }

    public boolean j0() {
        com.cv.lufick.common.model.q j10;
        y5.j h10 = this.f12968c.h();
        if (h10 == null || (j10 = h10.j()) == null || j10.B() != 1) {
            return false;
        }
        return true;
    }

    public void k1() {
        this.f12966a.f12632d.X2(new y5.i() { // from class: com.cv.lufick.advancepdfpreview.helper.i3
            @Override // y5.i
            public final void success() {
                u4.this.Z0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PDFToolsController.java */
    /* loaded from: classes2.dex */
    public class a implements com.cv.lufick.common.helper.r3 {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(DialogInterface dialogInterface, int i10) {
            u4.this.f12966a.f12632d.W2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(DialogInterface dialogInterface, int i10) {
            u4.this.f12966a.f12632d.Y2();
        }

        @Override // com.cv.lufick.common.helper.r3
        public void a(String str) {
            u4.this.f12966a.f12632d.H0().f55068b = str;
            u4.this.f12966a.f12632d.G0().f55068b = str;
            new bb.b(u4.this.f12966a).i(com.cv.lufick.common.helper.q3.e(R.string.add_pdf_password_msg)).m(R.string.close, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.advancepdfpreview.helper.r4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    dialogInterface.dismiss();
                }
            }).k(R.string.save, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.advancepdfpreview.helper.s4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    u4.a.this.f(dialogInterface, i10);
                }
            }).p(R.string.share, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.advancepdfpreview.helper.t4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    u4.a.this.g(dialogInterface, i10);
                }
            }).a().show();
        }

        @Override // com.cv.lufick.common.helper.r3
        public void onCancel() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O0(DialogInterface dialogInterface, int i10) {
    }
}
