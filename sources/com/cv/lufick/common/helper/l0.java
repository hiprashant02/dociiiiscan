package com.cv.lufick.common.helper;

import android.app.Activity;
import android.net.Uri;
import com.cv.docscanner.DocumentSubTypeEnum;
import com.cv.docscanner.R;
import com.cv.docscanner.model.SuccessInfoModel;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.exceptions.DSException;
import g5.j8;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
/* compiled from: ConvertAllDocIntoPdf.java */
/* loaded from: classes2.dex */
public class l0 {
    private static String c(String str) {
        File file = new File(str, "DocScanner");
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.exists()) {
            return file.getPath();
        }
        throw new DSException(q3.e(R.string.unable_to_create_image_file), true);
    }

    private static void d(File file, c1.a aVar, com.cv.lufick.common.model.b0 b0Var, Activity activity, boolean z10, long[] jArr, String str) {
        try {
            jArr[0] = jArr[0] + file.length();
            if (aVar != null) {
                j8.e(file, str, aVar, activity, z10);
            } else {
                String c02 = w4.c0(c(b0Var.f13791b.getPath()), str);
                w4.a(activity, new File(w4.d0(c02) + ".pdf"));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private static int e(List<com.cv.lufick.common.model.q> list, boolean z10) {
        if (z10) {
            return list.size();
        }
        int i10 = 0;
        for (com.cv.lufick.common.model.q qVar : list) {
            if (qVar.n() != null && qVar.m() == DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY && qVar.n() == DocumentSubTypeEnum.PDF) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer f(File file, com.cv.lufick.common.model.b0 b0Var, Activity activity, boolean z10, k3 k3Var, long[] jArr) {
        c1.a aVar;
        String str;
        int i10;
        try {
            try {
                x1.a(file);
                Uri uri = b0Var.f13790a;
                if (uri != null) {
                    aVar = c1.a.f(activity, uri);
                    str = file.getPath();
                } else {
                    File file2 = b0Var.f13791b;
                    if (file2 != null) {
                        str = c(file2.getPath());
                        aVar = null;
                    } else {
                        aVar = null;
                        str = null;
                    }
                }
                int i11 = 0;
                ArrayList<com.cv.lufick.common.model.q> t12 = CVDatabaseHandler.c2().t1(new n6.c(-1L, 0).a(true));
                k3Var.a(e(t12, z10));
                for (com.cv.lufick.common.model.q qVar : t12) {
                    if (qVar.n() != null && qVar.m() == DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY) {
                        if (z10 || qVar.n() == DocumentSubTypeEnum.PDF) {
                            File h10 = qVar.h(activity);
                            if (h10 != null && h10.exists()) {
                                i10 = i11 + 1;
                                d(h10, aVar, b0Var, activity, false, jArr, qVar.D());
                                i11 = i10;
                            }
                            k3Var.k(q3.e(R.string.please_wait), true);
                        }
                    } else if (z10) {
                        ArrayList<com.cv.lufick.common.model.p> s12 = CVDatabaseHandler.c2().s1(qVar.A());
                        ArrayList arrayList = new ArrayList();
                        Iterator<com.cv.lufick.common.model.p> it2 = s12.iterator();
                        while (it2.hasNext()) {
                            File Q = it2.next().Q();
                            if (Q.exists()) {
                                arrayList.add(Q);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            i10 = i11 + 1;
                            y2 y2Var = new y2(str, arrayList, w4.d0(w4.c0(str, qVar.D() + ".pdf")));
                            y2Var.f13666e = k3Var;
                            d(new File(h0.d(y2Var)), aVar, b0Var, activity, true, jArr, qVar.D());
                            i11 = i10;
                        }
                        k3Var.k(q3.e(R.string.please_wait), true);
                    }
                }
                Integer valueOf = Integer.valueOf(i11);
                x1.a(file);
                return valueOf;
            } catch (Exception e10) {
                throw e10;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object g(k3 k3Var, boolean z10, long[] jArr, com.cv.lufick.common.model.b0 b0Var, Activity activity, m2.e eVar) {
        String str;
        SuccessInfoModel.THUMB_TYPE thumb_type;
        k3Var.e();
        if (!eVar.m()) {
            SuccessInfoModel successInfoModel = new SuccessInfoModel(q3.e(R.string.files_saved_successfully));
            if (z10) {
                str = " files saved";
            } else {
                str = " PDF files saved";
            }
            successInfoModel.setFileName(eVar.j() + str);
            if (z10) {
                thumb_type = SuccessInfoModel.THUMB_TYPE.EXPORT;
            } else {
                thumb_type = SuccessInfoModel.THUMB_TYPE.EXPORT_PDF;
            }
            successInfoModel.setThumbType(thumb_type);
            successInfoModel.setFilesCount(((Integer) eVar.j()).intValue());
            successInfoModel.setTotalSize(jArr[0]);
            Uri uri = b0Var.f13790a;
            if (uri != null) {
                successInfoModel.setFilesLocationUrl(uri.getPath());
            } else {
                File file = b0Var.f13791b;
                if (file != null) {
                    successInfoModel.setFilesLocationUrl(file.getPath());
                }
            }
            o4.l(activity, successInfoModel);
            return null;
        }
        w4.z1(activity, o6.a.h(eVar.i()));
        return null;
    }

    public static void h(final com.cv.lufick.common.model.b0 b0Var, final Activity activity, final boolean z10) {
        final k3 k3Var = new k3(activity);
        k3Var.f13499h = true;
        k3Var.j();
        final File q10 = x3.q(activity);
        final long[] jArr = {0};
        m2.e.d(new Callable() { // from class: com.cv.lufick.common.helper.j0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer f10;
                f10 = l0.f(q10, b0Var, activity, z10, k3Var, jArr);
                return f10;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.common.helper.k0
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object g10;
                g10 = l0.g(k3.this, z10, jArr, b0Var, activity, eVar);
                return g10;
            }
        }, m2.e.f48664k);
    }
}
