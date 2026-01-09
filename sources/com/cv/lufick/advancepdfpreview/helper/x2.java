package com.cv.lufick.advancepdfpreview.helper;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.ImageActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.misc.ExportModeEnum;
import com.shockwave.pdfium.PdfPasswordException;
import g5.a8;
import g5.h6;
import g5.p6;
import g5.t7;
import j6.j;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
/* compiled from: PDFJpegImportHelper.java */
/* loaded from: classes2.dex */
public class x2 {

    /* renamed from: a  reason: collision with root package name */
    Activity f13000a;

    /* renamed from: b  reason: collision with root package name */
    public String f13001b = null;

    /* renamed from: c  reason: collision with root package name */
    ArrayList<ArrayList<com.cv.lufick.common.model.e0>> f13002c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    ArrayList<File> f13003d = new ArrayList<>();

    /* renamed from: e  reason: collision with root package name */
    int f13004e = 0;

    /* renamed from: f  reason: collision with root package name */
    ExportModeEnum f13005f = ExportModeEnum.MEDIUM_Q;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PDFJpegImportHelper.java */
    /* loaded from: classes2.dex */
    public class a implements MaterialDialog.k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j.f f13006a;

        a(j.f fVar) {
            this.f13006a = fVar;
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            materialDialog.dismiss();
            this.f13006a.a();
        }
    }

    public x2(Activity activity) {
        this.f13000a = activity;
    }

    private void h(final h6 h6Var, final t7 t7Var) {
        Iterator<Uri> it2;
        View inflate = LayoutInflater.from(this.f13000a).inflate(R.layout.input_pdf_password_dialog, (ViewGroup) null);
        final EditText editText = (EditText) inflate.findViewById(R.id.edittext);
        if (this.f13004e > 0) {
            editText.requestFocus();
            editText.setError(com.cv.lufick.common.helper.q3.e(R.string.wrong_password));
        }
        String e10 = com.cv.lufick.common.helper.q3.e(R.string.enter_password);
        if (h6Var.f43127a.iterator().hasNext()) {
            e10 = e10 + " ( " + a8.c(it2.next(), this.f13000a, false) + " ) ";
        }
        this.f13004e++;
        new MaterialDialog.e(this.f13000a).T(e10).o(inflate, false).f(false).M(com.cv.lufick.common.helper.q3.e(R.string.enter_password)).K(new MaterialDialog.k() { // from class: com.cv.lufick.advancepdfpreview.helper.v2
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                x2.this.l(editText, h6Var, t7Var, materialDialog, dialogAction);
            }
        }).F(com.cv.lufick.common.helper.q3.e(R.string.cancel)).I(new MaterialDialog.k() { // from class: com.cv.lufick.advancepdfpreview.helper.w2
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                x2.this.m(t7Var, materialDialog, dialogAction);
            }
        }).P();
    }

    public static ArrayList<com.cv.lufick.common.model.q> j(ArrayList<ArrayList<com.cv.lufick.common.model.e0>> arrayList) {
        ArrayList<com.cv.lufick.common.model.q> arrayList2 = new ArrayList<>();
        Iterator<ArrayList<com.cv.lufick.common.model.e0>> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ArrayList<com.cv.lufick.common.model.e0> next = it2.next();
            if (next != null && !next.isEmpty()) {
                com.cv.lufick.common.model.q S1 = CVDatabaseHandler.c2().S1(next.get(0).f13845a.z());
                if (S1 != null) {
                    arrayList2.add(S1);
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(EditText editText, h6 h6Var, t7 t7Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        materialDialog.dismiss();
        this.f13001b = editText.getText().toString();
        x(this.f13000a, h6Var, t7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(t7 t7Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        materialDialog.dismiss();
        t7Var.a(false, this.f13002c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(h6 h6Var, t7 t7Var) {
        x(this.f13000a, h6Var, t7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean o(View view, sg.c cVar, s4.o oVar, int i10) {
        this.f13005f = oVar.f52255a;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        s(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ java.lang.Object q(g5.h6 r7, android.app.Activity r8, com.cv.lufick.common.helper.k3 r9) {
        /*
            r6 = this;
            java.util.HashSet<android.net.Uri> r0 = r7.f43127a     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
        L6:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            r2 = 0
            if (r1 == 0) goto L6f
            boolean r1 = com.cv.lufick.common.helper.e0.N(r8)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            if (r1 == 0) goto L14
            return r2
        L14:
            boolean r1 = r9.f13494c     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            if (r1 == 0) goto L19
            goto L6f
        L19:
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            android.net.Uri r1 = (android.net.Uri) r1     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            java.lang.String r3 = r6.f13001b     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            com.cv.lufick.common.misc.ExportModeEnum r4 = r6.f13005f     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            java.util.ArrayList r3 = com.cv.lufick.pdfpreviewcompress.helper.o0.a(r1, r3, r9, r2, r4)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            r6.f13001b = r2     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            r4 = 0
            r6.f13004e = r4     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            boolean r5 = r9.f13494c     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            if (r5 == 0) goto L34
            r6.s(r3)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            goto L6f
        L34:
            boolean r2 = r3.isEmpty()     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            if (r2 != 0) goto L6b
            com.cv.lufick.common.model.c r2 = new com.cv.lufick.common.model.c     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            r2.<init>()     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            r2.f13792d = r3     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            com.cv.lufick.common.model.q r3 = r7.f43128b     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            r2.i(r3)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            com.cv.lufick.common.model.e r3 = r7.f43129c     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            r2.h(r3)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            r2.f13793e = r4     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            java.lang.String r3 = "IMPORT_PDF"
            r2.f13799k = r3     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            java.lang.String r3 = r7.f43130d     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            if (r3 == 0) goto L5e
            java.lang.String r1 = g5.a8.d(r8, r1)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            goto L60
        L5e:
            java.lang.String r1 = r7.f43130d     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
        L60:
            r2.f13804p = r1     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            java.util.ArrayList r1 = com.cv.lufick.common.helper.j.l(r8, r2, r9)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            java.util.ArrayList<java.util.ArrayList<com.cv.lufick.common.model.e0>> r2 = r6.f13002c     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            r2.add(r1)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
        L6b:
            r0.remove()     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L76
            goto L6
        L6f:
            return r2
        L70:
            r7 = move-exception
            com.cv.lufick.common.exceptions.DSException r7 = o6.a.l(r7)
            throw r7
        L76:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.advancepdfpreview.helper.x2.q(g5.h6, android.app.Activity, com.cv.lufick.common.helper.k3):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r(Activity activity, com.cv.lufick.common.helper.k3 k3Var, t7 t7Var, h6 h6Var, m2.e eVar) {
        String h10;
        if (com.cv.lufick.common.helper.e0.N(activity)) {
            return null;
        }
        k3Var.e();
        if (k3Var.f13494c) {
            Toast.makeText(activity, com.cv.lufick.common.helper.q3.e(R.string.progress_has_been_cancelled), 0).show();
            t7Var.a(false, this.f13002c);
        } else if (eVar.m()) {
            if (!(eVar.i() instanceof PdfPasswordException) && !(eVar.i().getCause() instanceof PdfPasswordException)) {
                if (eVar.i() instanceof FileNotFoundException) {
                    h10 = o6.a.h(DSException.g(eVar.i()).x(false));
                } else {
                    h10 = o6.a.h(eVar.i());
                }
                Toast.makeText(activity, h10, 1).show();
                t7Var.a(false, this.f13002c);
            } else {
                if (this.f13004e > 0) {
                    Toast.makeText(activity, com.cv.lufick.common.helper.q3.e(R.string.incorrect_password), 1).show();
                }
                h(h6Var, t7Var);
            }
        } else {
            com.cv.lufick.common.helper.w4.j1("Import PDF");
            t7Var.a(true, this.f13002c);
        }
        return null;
    }

    private void s(ArrayList<Uri> arrayList) {
        Iterator<Uri> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            File file = new File(it2.next().getPath());
            if (file.exists()) {
                file.delete();
            }
        }
        arrayList.clear();
    }

    private void u(j.f fVar) {
        View inflate = this.f13000a.getLayoutInflater().inflate(R.layout.pdf_quality_dialog_inflater, (ViewGroup) null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new s4.o(ExportModeEnum.HIGH_Q));
        arrayList.add(new s4.o(ExportModeEnum.MEDIUM_Q));
        ((s4.o) arrayList.get(1)).withSetSelected(true);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.quality_option_RV);
        recyclerView.setLayoutManager(new GridLayoutManager(this.f13000a, 2));
        ug.a aVar = new ug.a();
        aVar.z0(true);
        aVar.m0(false);
        aVar.y0(true);
        recyclerView.setAdapter(aVar);
        aVar.C0(arrayList);
        aVar.q0(new xg.h() { // from class: com.cv.lufick.advancepdfpreview.helper.r2
            @Override // xg.h
            public final boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
                boolean o10;
                o10 = x2.this.o(view, cVar, (s4.o) lVar, i10);
                return o10;
            }
        });
        new MaterialDialog.e(this.f13000a).o(inflate, false).S(R.string.import_pdf_quality_info).f(false).L(R.string.f11025ok).K(new a(fVar)).E(R.string.cancel).I(new MaterialDialog.k() { // from class: com.cv.lufick.advancepdfpreview.helper.s2
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                materialDialog.dismiss();
            }
        }).P();
    }

    public static void v(Activity activity, ArrayList<ArrayList<com.cv.lufick.common.model.e0>> arrayList) {
        ArrayList<com.cv.lufick.common.model.e0> arrayList2;
        if (arrayList.size() > 0 && (arrayList2 = arrayList.get(0)) != null && arrayList2.size() > 0) {
            long z10 = arrayList2.get(0).f13845a.z();
            com.cv.lufick.common.model.c cVar = new com.cv.lufick.common.model.c();
            cVar.i(CVDatabaseHandler.c2().S1(z10));
            cVar.j(arrayList2.get(0).f13845a);
            p6.a(activity, cVar);
        }
    }

    public static void w(Activity activity, ArrayList<ArrayList<com.cv.lufick.common.model.e0>> arrayList, boolean z10) {
        if (!arrayList.isEmpty()) {
            Iterator<ArrayList<com.cv.lufick.common.model.e0>> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ArrayList<com.cv.lufick.common.model.e0> next = it2.next();
                if (next != null && !next.isEmpty()) {
                    com.cv.lufick.common.helper.a1.c(CVDatabaseHandler.c2().s1(next.get(0).f13845a.z()), activity);
                }
            }
            if (arrayList.size() == 1) {
                long z11 = arrayList.get(0).get(0).f13845a.z();
                Intent intent = new Intent(activity, ImageActivity.class);
                intent.putExtra("folderDataModalKey", CVDatabaseHandler.c2().S1(z11));
                intent.putExtra("IMPORT_IMAGE_TOOLTIP", z10);
                activity.startActivity(intent);
            }
        }
    }

    private void x(final Activity activity, final h6 h6Var, final t7 t7Var) {
        final com.cv.lufick.common.helper.k3 k3Var = new com.cv.lufick.common.helper.k3(activity);
        k3Var.f13493b = true;
        k3Var.f13499h = true;
        k3Var.j();
        m2.e.d(new Callable() { // from class: com.cv.lufick.advancepdfpreview.helper.t2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object q10;
                q10 = x2.this.q(h6Var, activity, k3Var);
                return q10;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.advancepdfpreview.helper.u2
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object r10;
                r10 = x2.this.r(activity, k3Var, t7Var, h6Var, eVar);
                return r10;
            }
        }, m2.e.f48664k);
    }

    public static void y(ArrayList<ArrayList<com.cv.lufick.common.model.e0>> arrayList, Activity activity) {
        ArrayList<com.cv.lufick.common.model.e0> arrayList2;
        if (!arrayList.isEmpty() && (arrayList2 = arrayList.get(0)) != null && !arrayList2.isEmpty()) {
            com.cv.lufick.common.helper.a1.c(CVDatabaseHandler.c2().s1(arrayList2.get(0).f13845a.z()), activity);
        }
    }

    public void i(Activity activity, Uri uri, com.cv.lufick.common.model.q qVar) {
        try {
            ArrayList<Uri> a10 = com.cv.lufick.pdfpreviewcompress.helper.o0.a(uri, this.f13001b, null, null, this.f13005f);
            if (!a10.isEmpty()) {
                com.cv.lufick.common.model.c cVar = new com.cv.lufick.common.model.c();
                cVar.f13792d = a10;
                cVar.i(qVar);
                cVar.f13799k = "IMPORT_PDF";
                cVar.f13793e = true;
                com.cv.lufick.common.helper.j.l(activity, cVar, null);
                com.cv.lufick.common.helper.e0.c(com.cv.lufick.common.helper.x3.s());
            }
        } catch (Throwable unused) {
        }
    }

    public void k(final h6 h6Var, final t7 t7Var) {
        if (h6Var.f43127a.isEmpty()) {
            Toast.makeText(this.f13000a, com.cv.lufick.common.helper.q3.e(R.string.file_not_found), 0).show();
            t7Var.a(false, this.f13002c);
        } else if (d5.d.t() > 3.0d) {
            u(new j.f() { // from class: com.cv.lufick.advancepdfpreview.helper.q2
                @Override // j6.j.f
                public final void a() {
                    x2.this.n(h6Var, t7Var);
                }
            });
        } else {
            x(this.f13000a, h6Var, t7Var);
        }
    }

    public void t(j.f fVar) {
        if (d5.d.t() > 3.0d) {
            u(fVar);
        } else {
            fVar.a();
        }
    }
}
