package com.cv.lufick.common.helper;

import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkManager;
import androidx.work.p;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.LocalDatabase;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: AutoOCRHelper.java */
/* loaded from: classes2.dex */
public class h {
    public static void a(ArrayList<com.cv.lufick.common.model.p> arrayList, boolean z10) {
        if (b() && arrayList != null) {
            Iterator<com.cv.lufick.common.model.p> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                LocalDatabase.I0().f(it2.next().B());
            }
            if (z10) {
                c();
            }
        }
    }

    public static boolean b() {
        return c.d().f().d("fast_ocr_key", q3.a(R.bool.auto_ocr_recognize_text_visibility_dv).booleanValue());
    }

    public static void c() {
        try {
            if (b()) {
                WorkManager.h(c.d()).f("AUTO_OCR_WORKER_ID", ExistingWorkPolicy.KEEP, new p.a(AutoOCRWorker.class).b());
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
