package com.cv.lufick.common.helper;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.PDFPageOrientationEnum;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.pdfpreviewcompress.helper.WatermarkUIHandler;
import com.lowagie.text.PageSize;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: CommonPDFCreator.java */
/* loaded from: classes2.dex */
public class h0 {

    /* renamed from: a  reason: collision with root package name */
    public static String f13406a = null;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f13407b = false;

    /* renamed from: c  reason: collision with root package name */
    static Throwable f13408c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonPDFCreator.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f13409a;

        static {
            int[] iArr = new int[ScaleTypeOptions.values().length];
            f13409a = iArr;
            try {
                iArr[ScaleTypeOptions.SCALE_TYPE_FULL_PAGE_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13409a[ScaleTypeOptions.SCALE_TYPE_STRETCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13409a[ScaleTypeOptions.SCALE_TYPE_SMALL_SIZE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static synchronized String c(Activity activity, ArrayList<Uri> arrayList, com.cv.lufick.common.model.q qVar) {
        synchronized (h0.class) {
            if (!y0.g(qVar)) {
                return null;
            }
            File h10 = qVar.h(activity);
            if (h10 != null && h10.exists()) {
                String e10 = e(activity, arrayList, h10.getPath());
                String g10 = g(h(), w4.L0() + "");
                FileOutputStream fileOutputStream = new FileOutputStream(g10);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(h10);
                File file = new File(e10);
                if (file.exists()) {
                    arrayList2.add(file);
                }
                com.cv.lufick.advancepdfpreview.helper.j2.g(arrayList2, fileOutputStream);
                if (file.exists()) {
                    file.delete();
                }
                return g10;
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12 */
    public static synchronized String d(y2 y2Var) {
        long currentTimeMillis;
        PageLayoutManager pageLayoutManager;
        c d10;
        u4 f10;
        com.lowagie.text.i iVar;
        com.lowagie.text.i iVar2;
        int i10;
        FileOutputStream fileOutputStream;
        String str;
        String str2;
        long j10;
        u4 u4Var;
        String str3;
        synchronized (h0.class) {
            String str4 = 0;
            try {
                currentTimeMillis = System.currentTimeMillis();
                f13408c = null;
                pageLayoutManager = new PageLayoutManager(y2Var, WatermarkUIHandler.PDFType.IMAGE_PDF);
                pageLayoutManager.D(y2Var.f13663b.size());
                d10 = c.d();
                f10 = c.d().f();
                if (f10.d("pdf_margin", q3.a(R.bool.pdf_margin_visibility_dv).booleanValue())) {
                    try {
                        if (y2Var.f13669h) {
                            iVar = new com.lowagie.text.i(b3.c(), pageLayoutManager.f13279a, pageLayoutManager.f13280b, pageLayoutManager.f13281c, pageLayoutManager.f13282d);
                        } else {
                            iVar = new com.lowagie.text.i(b3.c(), 24.0f, 24.0f, 24.0f, 24.0f);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        w4.q(str4);
                        throw th;
                    }
                } else {
                    iVar = new com.lowagie.text.i(b3.c(), 0.0f, 0.0f, 0.0f, 0.0f);
                }
                iVar2 = iVar;
                i10 = 1;
                try {
                    str = g(y2Var.f13662a, y2Var.f13664c);
                    fileOutputStream = new FileOutputStream(str);
                } catch (FileNotFoundException unused) {
                    File file = new File(str);
                    f(file);
                    file.createNewFile();
                    w4.q(null);
                    fileOutputStream = new FileOutputStream(file);
                }
            } catch (Throwable th3) {
                th = th3;
                str4 = null;
            }
            try {
                com.lowagie.text.pdf.q3 X = com.lowagie.text.pdf.q3.X(iVar2, fileOutputStream);
                if (y2Var.f13669h || y2Var.f13667f) {
                    X.x0(pageLayoutManager);
                }
                X.b();
                iVar2.b();
                int i11 = 0;
                while (i11 < y2Var.f13663b.size()) {
                    try {
                        k3 k3Var = y2Var.f13666e;
                        if (k3Var != null) {
                            try {
                                k3Var.f(i10);
                            } catch (Throwable th4) {
                                th = th4;
                                j10 = currentTimeMillis;
                                u4Var = f10;
                                str3 = str;
                                f13408c = j(th, str4);
                                i11++;
                                str = str3;
                                f10 = u4Var;
                                currentTimeMillis = j10;
                                str4 = 0;
                                i10 = 1;
                            }
                        }
                        str4 = y2Var.f13663b.get(i11).getPath();
                        com.lowagie.text.o q02 = com.lowagie.text.o.q0(File.separator + str4);
                        try {
                            float b10 = p1.b(str4);
                            if (b10 != 0.0f) {
                                q02.Y0(-b10);
                            }
                        } catch (Exception e10) {
                            o6.a.h(e10);
                        }
                        float w02 = q02.w0();
                        str3 = str;
                        try {
                            if (TextUtils.equals(f10.j("pdf_page_size", "A4"), "Auto size")) {
                                com.lowagie.text.e0 e0Var = PageSize.A4;
                                float H = e0Var.H();
                                u4Var = f10;
                                try {
                                    j10 = currentTimeMillis;
                                } catch (Throwable th5) {
                                    th = th5;
                                    j10 = currentTimeMillis;
                                    f13408c = j(th, str4);
                                    i11++;
                                    str = str3;
                                    f10 = u4Var;
                                    currentTimeMillis = j10;
                                    str4 = 0;
                                    i10 = 1;
                                }
                                try {
                                    float min = Math.min(Math.max(q02.v0() * (H / q02.w0()), e0Var.y() * 0.25f), e0Var.y() * 2.0f);
                                    float o02 = iVar2.o0() * 2.0f;
                                    iVar2.c(new com.lowagie.text.e0(H + o02, min + o02));
                                } catch (Throwable th6) {
                                    th = th6;
                                    f13408c = j(th, str4);
                                    i11++;
                                    str = str3;
                                    f10 = u4Var;
                                    currentTimeMillis = j10;
                                    str4 = 0;
                                    i10 = 1;
                                }
                            } else {
                                j10 = currentTimeMillis;
                                u4Var = f10;
                                if (w4.o0() == PDFPageOrientationEnum.AUTO) {
                                    if (q02.w0() > q02.v0()) {
                                        iVar2.c(n(iVar2.x()));
                                    } else {
                                        iVar2.c(o(iVar2.x()));
                                    }
                                } else if (w4.o0() == PDFPageOrientationEnum.LANDSCAPE) {
                                    iVar2.c(n(iVar2.x()));
                                } else {
                                    iVar2.c(o(iVar2.x()));
                                }
                            }
                            iVar2.d();
                            pageLayoutManager.w(i11 + 1);
                            com.lowagie.text.o p10 = p(new com.lowagie.text.e0(iVar2.c0(), iVar2.t() + pageLayoutManager.o(iVar2, true, true), iVar2.q0(), iVar2.C0() - pageLayoutManager.p(iVar2)), iVar2, q02, d10, y2Var.f13665d);
                            PageLayoutManager.y(X, iVar2);
                            iVar2.f(p10);
                            if (y2Var.f13668g) {
                                boolean n10 = w2.n(X, p10, iVar2, str4, w02);
                                k3 k3Var2 = y2Var.f13666e;
                                if (k3Var2 != null && n10) {
                                    k3Var2.k(q3.e(R.string.recognizing_text), true);
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            j10 = currentTimeMillis;
                            u4Var = f10;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        j10 = currentTimeMillis;
                        u4Var = f10;
                        str3 = str;
                        str4 = null;
                    }
                    i11++;
                    str = str3;
                    f10 = u4Var;
                    currentTimeMillis = j10;
                    str4 = 0;
                    i10 = 1;
                }
                long j11 = currentTimeMillis;
                str2 = str;
                try {
                    iVar2.close();
                    try {
                        X.close();
                    } catch (Exception e11) {
                        o6.a.h(e11);
                    }
                    w4.q(fileOutputStream);
                    Throwable th9 = f13408c;
                    if (th9 != null) {
                        to.c.d().m(new com.cv.lufick.common.misc.z0(q3.e(R.string.error), o6.a.h(th9)));
                    }
                    w4.v("PDF_CREATION_TIME: " + (System.currentTimeMillis() - j11) + " | " + e0.h(str2));
                    w4.q(fileOutputStream);
                } catch (Exception e12) {
                    if (f13408c == null) {
                        if (w4.s(e12.getMessage(), "The document has no pages")) {
                            throw new DSException(q3.e(R.string.document_has_no_pages), false);
                        }
                        throw e12;
                    }
                    throw f13408c;
                }
            } catch (Throwable th10) {
                th = th10;
                str4 = fileOutputStream;
                w4.q(str4);
                throw th;
            }
        }
        return str2;
    }

    private static String e(Activity activity, ArrayList<Uri> arrayList, String str) {
        com.lowagie.text.i iVar;
        String sb2;
        FileOutputStream fileOutputStream;
        String str2 = "";
        com.lowagie.text.pdf.w2 w2Var = new com.lowagie.text.pdf.w2(str);
        float H = w2Var.e1(w2Var.C0()).H();
        float y10 = w2Var.e1(w2Var.C0()).y();
        if (c.d().f().d("pdf_margin", q3.a(R.bool.pdf_margin_visibility_dv).booleanValue())) {
            iVar = new com.lowagie.text.i(new com.lowagie.text.e0(H, y10), 24.0f, 24.0f, 24.0f, 24.0f);
        } else {
            iVar = new com.lowagie.text.i(new com.lowagie.text.e0(H, y10), 0.0f, 0.0f, 0.0f, 0.0f);
        }
        try {
            try {
                str2 = g(h(), w4.L0() + "");
                fileOutputStream = new FileOutputStream(str2);
            } finally {
                DSException dSException = new DSException(q3.e(R.string.unable_to_create_pdf_file_error) + "\n" + str2, th, true);
            }
        } catch (FileNotFoundException unused) {
            File file = new File(str2);
            file.createNewFile();
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th2) {
            throw new DSException(sb2, th2, r6);
        }
        com.lowagie.text.pdf.q3 X = com.lowagie.text.pdf.q3.X(iVar, fileOutputStream);
        iVar.b();
        X.b();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            String str3 = null;
            try {
                File q10 = e0.q(arrayList.get(i10));
                if (q10 != null && q10.exists() && q10.length() != 0) {
                    str3 = q10.getPath();
                    com.lowagie.text.o q02 = com.lowagie.text.o.q0(File.separator + str3);
                    try {
                        float b10 = p1.b(str3);
                        if (b10 != 0.0f) {
                            q02.Y0(-b10);
                        }
                    } catch (Exception e10) {
                        o6.a.h(e10);
                    }
                    iVar.d();
                    p(new com.lowagie.text.e0(iVar.c0(), iVar.t(), iVar.q0(), iVar.C0()), iVar, q02, activity, ScaleTypeOptions.SCALE_TYPE_DEFAULT);
                    iVar.f(q02);
                }
            } catch (Throwable th3) {
                throw j(th3, str3);
            }
        }
        try {
            iVar.close();
        } catch (Throwable unused2) {
        }
        try {
            w2Var.close();
        } catch (Exception e11) {
            o6.a.h(e11);
        }
        try {
            X.close();
        } catch (Exception e12) {
            o6.a.h(e12);
        }
        w4.q(fileOutputStream);
        return str2;
    }

    public static void f(File file) {
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private static String g(String str, String str2) {
        vf.c.k(str);
        File file = new File(str, w4.y0(str2) + ".pdf");
        if (file.exists()) {
            file.delete();
        }
        return file.getPath();
    }

    public static String h() {
        String str = x3.j(c.d()) + File.separator + "PDF_TEMP";
        vf.c.k(str);
        return str;
    }

    public static String i() {
        String str = x3.j(c.d()) + File.separator + "PDF_TEMP_EDITED";
        vf.c.k(str);
        return str;
    }

    private static Throwable j(Throwable th2, String str) {
        if (!w4.s(th2.getMessage(), "No space left on device")) {
            if (th2 instanceof FileNotFoundException) {
                return DSException.h(th2, q3.e(R.string.file_not_found) + "\n\n" + str, false);
            } else if ((th2 instanceof IOException) && w4.s(th2.getMessage(), "not a recognized imageformat")) {
                return new DSException(q3.e(R.string.not_recognize_as_image) + "\n\n" + str, th2, false);
            } else {
                throw th2;
            }
        }
        throw DSException.l(th2);
    }

    public static void k(final Activity activity, final ArrayList<Uri> arrayList, final com.cv.lufick.common.model.q qVar) {
        final k3 k3Var = new k3(activity);
        k3Var.f13499h = true;
        k3Var.j();
        m2.e.d(new Callable() { // from class: com.cv.lufick.common.helper.f0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object l10;
                l10 = h0.l(activity, arrayList, qVar);
                return l10;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.common.helper.g0
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object m10;
                m10 = h0.m(k3.this, activity, eVar);
                return m10;
            }
        }, m2.e.f48664k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object l(Activity activity, ArrayList arrayList, com.cv.lufick.common.model.q qVar) {
        try {
            File file = new File(c(activity, arrayList, qVar));
            if (file.exists() && file.length() > 0) {
                File h10 = qVar.h(activity);
                w4.u(file, h10);
                qVar.Q(l4.i.i(h10));
                CVDatabaseHandler.c2().c3(qVar, false);
                file.delete();
                return null;
            }
            return null;
        } catch (Throwable th2) {
            throw new RuntimeException(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object m(k3 k3Var, Activity activity, m2.e eVar) {
        k3Var.e();
        if (eVar.m()) {
            Toast.makeText(activity, o6.a.h(eVar.i()), 1).show();
            return null;
        }
        to.c.d().p(new com.cv.lufick.common.misc.u());
        activity.startActivity(new Intent(activity, AppMainActivity.class));
        activity.finish();
        return null;
    }

    public static com.lowagie.text.e0 n(com.lowagie.text.e0 e0Var) {
        if (e0Var.D() == 0) {
            return e0Var.N();
        }
        return e0Var;
    }

    public static com.lowagie.text.e0 o(com.lowagie.text.e0 e0Var) {
        if (e0Var.D() == 90) {
            return e0Var.N().N().N();
        }
        return e0Var;
    }

    public static com.lowagie.text.o p(com.lowagie.text.e0 e0Var, com.lowagie.text.i iVar, com.lowagie.text.o oVar, Context context, ScaleTypeOptions scaleTypeOptions) {
        try {
            float H = e0Var.H();
            float y10 = e0Var.y();
            int i10 = a.f13409a[scaleTypeOptions.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        oVar.U0(e0Var.H(), e0Var.y());
                    } else if (scaleTypeOptions.getProgressValue() != 0.0f) {
                        oVar.U0(H * (scaleTypeOptions.getProgressValue() / 10.0f), y10 * (scaleTypeOptions.getProgressValue() / 10.0f));
                    }
                } else {
                    oVar.R0(H, y10);
                }
            } else {
                float H2 = oVar.H();
                float y11 = oVar.y();
                float max = Math.max(H / H2, y10 / y11);
                oVar.S0(100.0f * max);
                oVar.U0(H2 * max, max * y11);
            }
            oVar.V0(((e0Var.H() - oVar.w0()) / 2.0f) + e0Var.z(), ((e0Var.y() - oVar.v0()) / 2.0f) + e0Var.w());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return oVar;
    }
}
