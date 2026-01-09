package com.cv.lufick.common.helper;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.f;
import androidx.work.m;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.enums.COLUMN_OCR_MODE;
import com.cv.lufick.common.enums.OCREngine;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes2.dex */
public class AutoOCRWorker extends Worker {
    public AutoOCRWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    private void b() {
        try {
            ArrayList<Long> s02 = LocalDatabase.I0().s0();
            r2.j("Auto OCR Started, Size:" + s02.size(), 3);
            Iterator<Long> it2 = s02.iterator();
            int i10 = 1;
            while (it2.hasNext()) {
                long longValue = it2.next().longValue();
                if (isStopped()) {
                    return;
                }
                if (h.b()) {
                    com.cv.lufick.common.model.p O1 = CVDatabaseHandler.c2().O1(longValue, false);
                    if (O1 != null) {
                        a(i10, s02.size(), O1.K());
                        File Q = O1.Q();
                        if (Q.exists()) {
                            w2.k(O1, z3.d(Q.getPath(), COLUMN_OCR_MODE.SINGLE_COLUMN, OCREngine.GOOGLE), false);
                        }
                        LocalDatabase.I0().v(longValue);
                    }
                }
                i10++;
            }
            r2.j("Auto OCR Completed, Size:" + s02.size(), 3);
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    public void a(int i10, int i11, String str) {
        setProgressAsync(new f.a().f("OCR_PROGRES", i10).f("OCR_PROGRESS_MAX", i11).h("OCR_PROGRESS_MSG", str).a());
    }

    @Override // androidx.work.Worker
    public m.a doWork() {
        try {
            b();
            return m.a.c();
        } catch (Throwable th2) {
            r2.j("Ocr Error:" + th2.getMessage(), 1);
            return m.a.c();
        }
    }
}
