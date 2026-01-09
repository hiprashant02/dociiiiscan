package com.cv.lufick.common.helper;

import android.app.Activity;
import com.cv.docscanner.DocumentSubTypeEnum;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.enums.UploadFormatEnum;
import com.cv.lufick.common.enums.UploadStatusEnum;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
/* compiled from: DocumentActionManager.java */
/* loaded from: classes2.dex */
public class a1 {
    public static void a(long j10) {
        com.cv.lufick.common.model.i a10;
        DocumentSubTypeEnum n10;
        String name;
        if (j10 == 0) {
            return;
        }
        try {
            if (!d0.c() || (a10 = d0.a(false)) == null) {
                return;
            }
            com.cv.lufick.common.model.q S1 = CVDatabaseHandler.c2().S1(j10);
            com.cv.lufick.common.model.t tVar = new com.cv.lufick.common.model.t();
            tVar.f13983a = w4.L0();
            tVar.f13984b = S1.A();
            tVar.f13987e = w4.p0();
            tVar.f13988f = String.valueOf(System.currentTimeMillis());
            tVar.f13989g = UploadStatusEnum.WAITING;
            tVar.f13985c = a10.e();
            if (S1.m() == DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY) {
                if (!d0.b()) {
                    return;
                }
                tVar.f13987e = UploadFormatEnum.FILE;
                File h10 = S1.h(c.d());
                if (h10 != null) {
                    try {
                        if (h10.exists()) {
                            if (S1.n() != null) {
                                name = S1.D() + "." + n10.extension;
                            } else {
                                name = h10.getName();
                            }
                            File file = new File(x3.t(), String.valueOf(w4.L0()));
                            if (!file.exists()) {
                                file.mkdir();
                            }
                            File file2 = new File(file, name);
                            w4.u(h10, file2);
                            if (file2.exists()) {
                                tVar.f13986d = file2.getPath();
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            LocalDatabase.I0().d(tVar);
            d0.e();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void b(List<com.cv.lufick.common.model.p> list) {
        if (list.isEmpty()) {
            return;
        }
        a(list.get(0).z());
    }

    public static void c(ArrayList<com.cv.lufick.common.model.p> arrayList, Activity activity) {
        if (arrayList != null && !arrayList.isEmpty() && arrayList.get(0).B() != 0 && arrayList.get(0).B() != -1) {
            to.c.d().p(new com.cv.lufick.common.misc.u());
            h.a(arrayList, true);
            w3.i(arrayList, activity);
            b(arrayList);
        }
    }
}
