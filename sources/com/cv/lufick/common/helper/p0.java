package com.cv.lufick.common.helper;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.cv.docscanner.DocumentSubTypeEnum;
import com.cv.docscanner.R;
import com.cv.docscanner.model.SuccessInfoModel;
import com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.exceptions.DSException;
import com.google.api.client.util.IOUtils;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import g5.a8;
import g5.z7;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: DMDocOperationHelper.java */
/* loaded from: classes2.dex */
public class p0 {

    /* renamed from: a  reason: collision with root package name */
    Activity f13558a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DMDocOperationHelper.java */
    /* loaded from: classes2.dex */
    public class a implements z7.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f13559a;

        a(long j10) {
            this.f13559a = j10;
        }

        @Override // g5.z7.a
        public void a(m4.a aVar, boolean z10) {
            com.cv.lufick.common.model.q.A.add(Long.valueOf(p0.d(this.f13559a, aVar)));
        }

        @Override // g5.z7.a
        public void b(ArrayList<m4.a> arrayList, boolean z10) {
            to.c.d().p(new com.cv.lufick.common.misc.r0());
            to.c.d().p(new com.cv.lufick.common.misc.u());
        }
    }

    public p0(Activity activity) {
        this.f13558a = activity;
    }

    public static File c(Uri uri, File file) {
        FileOutputStream fileOutputStream;
        InputStream inputStream = null;
        try {
            InputStream openInputStream = c.d().getContentResolver().openInputStream(uri);
            try {
                fileOutputStream = new FileOutputStream(file);
                if (openInputStream == null) {
                    w4.q(openInputStream);
                    w4.q(fileOutputStream);
                    return null;
                }
                try {
                    IOUtils.copy(openInputStream, fileOutputStream);
                    fileOutputStream.flush();
                    if (file.length() != 0) {
                        w4.q(openInputStream);
                        w4.q(fileOutputStream);
                        return file;
                    }
                    w4.q(fileOutputStream);
                    e0.f(file);
                    throw new DSException(q3.e(R.string.empty_file_import_error), false);
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = openInputStream;
                    w4.q(inputStream);
                    w4.q(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public static long d(long j10, m4.a aVar) {
        File file = aVar.f48739a;
        String str = aVar.f48740b;
        long j11 = aVar.f48741c;
        if (j11 <= 0) {
            return -1L;
        }
        if (file.exists()) {
            String name = file.getName();
            com.cv.lufick.common.model.q qVar = new com.cv.lufick.common.model.q();
            qVar.Y(j11);
            qVar.R(DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY);
            if (name.toLowerCase().endsWith(".pdf")) {
                qVar.S(DocumentSubTypeEnum.PDF);
            } else if (name.toLowerCase().endsWith(".docx")) {
                qVar.S(DocumentSubTypeEnum.DOCX);
            } else if (name.toLowerCase().endsWith(".pptx")) {
                qVar.S(DocumentSubTypeEnum.PPTX);
            } else if (name.toLowerCase().endsWith(".xlsx")) {
                qVar.S(DocumentSubTypeEnum.XLSX);
            } else if (name.toLowerCase().endsWith(".doc")) {
                qVar.S(DocumentSubTypeEnum.DOC);
            } else if (name.toLowerCase().endsWith(".ppt")) {
                qVar.S(DocumentSubTypeEnum.PPT);
            } else if (name.toLowerCase().endsWith(".xls")) {
                qVar.S(DocumentSubTypeEnum.XLS);
            } else if (name.toLowerCase().endsWith(".txt")) {
                qVar.S(DocumentSubTypeEnum.TXT);
            } else if (name.toLowerCase().endsWith(".odt")) {
                qVar.S(DocumentSubTypeEnum.ODT);
            }
            qVar.g0(l1.m(w4.d0(str), j10));
            qVar.M(j10);
            qVar.P(w4.T());
            qVar.f0(w4.T());
            qVar.Q(l4.i.i(file));
            qVar.h0(1);
            if (file.length() > 524288000) {
                qVar.d0(true);
            }
            CVDatabaseHandler.c2().f(qVar);
            s6.a.b(qVar);
            a1.a(qVar.A());
            if (com.cv.lufick.cloudsystem.sync.r0.E() && com.cv.lufick.cloudsystem.sync.r0.A()) {
                com.cv.lufick.cloudsystem.sync.a.d(c.d(), false);
            }
            return j11;
        }
        return 0L;
    }

    public static String[] e() {
        try {
            return new String[]{"application/pdf", "application/vnd.ms-powerpoint", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "application/vnd.ms-excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.oasis.opendocument.text", "text/plain"};
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object f(HashSet hashSet, Activity activity, long j10, AtomicInteger atomicInteger) {
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            Uri uri = (Uri) it2.next();
            try {
                String c10 = a8.c(uri, activity, true);
                String a02 = w4.a0(c10);
                if (!TextUtils.isEmpty(a02)) {
                    File o10 = x3.o(activity);
                    long L0 = w4.L0();
                    File file = new File(o10, L0 + "." + a02);
                    if (!file.exists()) {
                        File c11 = c(uri, file);
                        if (c11 != null && c11.exists() && c11.length() > 0) {
                            com.cv.lufick.common.model.q.A.add(Long.valueOf(d(j10, new m4.a(c11, c10, L0))));
                            atomicInteger.getAndIncrement();
                        } else {
                            throw new RuntimeException(q3.e(R.string.unable_to_create_file_at_destination));
                        }
                    } else {
                        throw new RuntimeException(q3.e(R.string.file_already_exists));
                    }
                } else {
                    throw new RuntimeException(q3.e(R.string.file_extension_not_supported));
                }
            } catch (Exception e10) {
                if (0 != 0) {
                    e0.f(null);
                }
                throw e10;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object g(k3 k3Var, AtomicInteger atomicInteger, Activity activity, HashSet hashSet, long j10, m2.e eVar) {
        String str;
        k3Var.e();
        if (eVar.m()) {
            if (atomicInteger.get() > 0) {
                str = q3.e(R.string.imported) + TokenAuthenticationScheme.SCHEME_DELIMITER + atomicInteger.get() + q3.e(R.string.successfully_but_not_completed) + "\n\n";
            } else {
                str = "";
            }
            w4.z1(activity, str + o6.a.h(eVar.i()));
            return null;
        } else if (!hashSet.isEmpty()) {
            o(activity, hashSet, j10);
            return null;
        } else {
            to.c.d().p(new com.cv.lufick.common.misc.r0());
            to.c.d().p(new com.cv.lufick.common.misc.u());
            return null;
        }
    }

    public static void j(Activity activity, com.cv.lufick.common.model.q qVar, PDFOperation pDFOperation) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(qVar);
        k(activity, arrayList, pDFOperation);
    }

    public static void k(Activity activity, ArrayList<com.cv.lufick.common.model.q> arrayList, PDFOperation pDFOperation) {
        if (!arrayList.isEmpty()) {
            com.cv.lufick.common.model.a aVar = new com.cv.lufick.common.model.a();
            aVar.a(e0.E(arrayList));
            if (pDFOperation != null) {
                aVar.g(pDFOperation);
            }
            Intent intent = new Intent(activity, AdvancePDFActivity.class);
            intent.putExtra("PDF_TOOL_LIST_DATA", aVar);
            activity.startActivity(intent);
        }
    }

    public static void l(Activity activity, ArrayList<com.cv.lufick.common.model.q> arrayList, ArrayList<File> arrayList2, PDFOperation pDFOperation) {
        com.cv.lufick.common.model.a aVar = new com.cv.lufick.common.model.a();
        aVar.f(arrayList2);
        aVar.a(e0.E(arrayList));
        if (pDFOperation != null) {
            aVar.g(pDFOperation);
        }
        Intent intent = new Intent(activity, AdvancePDFActivity.class);
        intent.putExtra("PDF_TOOL_LIST_DATA", aVar);
        activity.startActivity(intent);
    }

    public static void m(final Activity activity, final HashSet<Uri> hashSet, final HashSet<Uri> hashSet2, final long j10) {
        if (!hashSet.isEmpty()) {
            final k3 j11 = new k3(activity).j();
            final AtomicInteger atomicInteger = new AtomicInteger();
            m2.e.d(new Callable() { // from class: com.cv.lufick.common.helper.n0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Object f10;
                    f10 = p0.f(hashSet, activity, j10, atomicInteger);
                    return f10;
                }
            }).g(new m2.d() { // from class: com.cv.lufick.common.helper.o0
                @Override // m2.d
                public final Object a(m2.e eVar) {
                    Object g10;
                    g10 = p0.g(k3.this, atomicInteger, activity, hashSet2, j10, eVar);
                    return g10;
                }
            }, m2.e.f48664k);
        }
    }

    public static void n(List<Uri> list, Activity activity, long j10) {
        if (list != null && !list.isEmpty()) {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            for (int i10 = 0; i10 < list.size(); i10++) {
                Uri uri = list.get(i10);
                if (TextUtils.equals(activity.getContentResolver().getType(uri), "application/pdf")) {
                    hashSet.add(uri);
                } else {
                    hashSet2.add(uri);
                }
            }
            if (!hashSet2.isEmpty()) {
                m(activity, hashSet2, hashSet, j10);
            } else if (!hashSet.isEmpty()) {
                o(activity, hashSet, j10);
            } else {
                Toast.makeText(activity, (int) R.string.no_files_found, 0).show();
            }
        }
    }

    public static void o(Activity activity, HashSet<Uri> hashSet, long j10) {
        new z7(activity, hashSet, new a(j10)).f(x3.o(activity), true, "");
    }

    public static void p(Activity activity, ArrayList<File> arrayList, String[] strArr) {
        SuccessInfoModel successInfoModel = new SuccessInfoModel(q3.e(R.string.shared_successfully));
        successInfoModel.setFileName(arrayList.get(0).getName());
        successInfoModel.setThumbFile(arrayList.get(0).getAbsolutePath());
        o4.h(activity, arrayList, strArr, successInfoModel);
    }

    public void h(androidx.activity.result.c<String[]> cVar) {
        String[] e10 = e();
        if (e10 != null && e10.length > 0) {
            cVar.a(e10);
        }
    }

    public void i(androidx.activity.result.c<String[]> cVar) {
        cVar.a(new String[]{"application/pdf"});
    }
}
