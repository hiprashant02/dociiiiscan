package com.cv.lufick.common.helper;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.cv.lufick.common.enums.COLUMN_OCR_MODE;
import com.cv.lufick.common.enums.OCREngine;
import com.cv.lufick.common.exceptions.DSException;
import com.google.android.gms.tasks.Tasks;
import com.googlecode.tesseract.android.ResultIterator;
import com.googlecode.tesseract.android.TessBaseAPI;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import zd.a;
/* compiled from: ScanOcrText.java */
/* loaded from: classes2.dex */
public class z3 {
    public static com.cv.lufick.common.model.w b(Bitmap bitmap, COLUMN_OCR_MODE column_ocr_mode) {
        com.cv.lufick.common.model.w wVar = new com.cv.lufick.common.model.w();
        wVar.f14012c = bitmap.getWidth();
        wVar.f14013d = bitmap.getHeight();
        xd.a a10 = xd.a.a(bitmap, 0);
        zd.a aVar = (zd.a) Tasks.await(zd.b.a(be.a.f7658c).a(a10));
        if (aVar != null) {
            i(aVar, wVar);
            wVar.f14015f = f(aVar, bitmap.getWidth(), column_ocr_mode).toString();
        }
        wVar.f14012c = a10.l();
        wVar.f14013d = a10.h();
        return wVar;
    }

    public static com.cv.lufick.common.model.w c(Bitmap bitmap, COLUMN_OCR_MODE column_ocr_mode) {
        com.cv.lufick.common.model.w wVar = new com.cv.lufick.common.model.w();
        wVar.f14012c = bitmap.getWidth();
        wVar.f14013d = bitmap.getHeight();
        TessBaseAPI tessBaseAPI = new TessBaseAPI();
        tessBaseAPI.h(false);
        tessBaseAPI.d(x3.i(c.d()), g());
        tessBaseAPI.j(1);
        tessBaseAPI.i(bitmap);
        tessBaseAPI.a(0);
        ResultIterator b10 = tessBaseAPI.b();
        b10.a();
        do {
            wVar.f14010a.add(b10.c(3));
            wVar.f14011b.add(b10.f(3));
        } while (b10.d(3));
        b10.e();
        wVar.f14015f = tessBaseAPI.c();
        tessBaseAPI.k();
        return wVar;
    }

    public static com.cv.lufick.common.model.w d(String str, COLUMN_OCR_MODE column_ocr_mode, OCREngine oCREngine) {
        Bitmap bitmap;
        try {
            bitmap = q1.c(str, IronSourceConstants.RV_OPERATIONAL_LOAD_AD, false, true);
            try {
                if (bitmap != null) {
                    com.cv.lufick.common.model.w e10 = e(bitmap, column_ocr_mode, oCREngine);
                    e0.T(bitmap);
                    return e10;
                }
                throw new DSException("Unable to decode bitmap", false);
            } catch (Throwable th2) {
                th = th2;
                e0.T(bitmap);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            bitmap = null;
        }
    }

    public static com.cv.lufick.common.model.w e(Bitmap bitmap, COLUMN_OCR_MODE column_ocr_mode, OCREngine oCREngine) {
        if (oCREngine == OCREngine.GOOGLE) {
            return b(bitmap, column_ocr_mode);
        }
        if (oCREngine == OCREngine.TESSERACT) {
            return c(bitmap, column_ocr_mode);
        }
        if (c.d().f().j("CURRENT_OCR_MODE", "google").contains("google")) {
            return b(bitmap, column_ocr_mode);
        }
        return c(bitmap, column_ocr_mode);
    }

    public static StringBuilder f(zd.a aVar, int i10, COLUMN_OCR_MODE column_ocr_mode) {
        System.out.print(aVar.a());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i11 = i10 / 2;
        for (a.e eVar : aVar.b()) {
            if (column_ocr_mode == COLUMN_OCR_MODE.TWO_COLUMN) {
                if (eVar.a().left <= i11) {
                    arrayList.add(eVar);
                } else {
                    arrayList2.add(eVar);
                }
            } else {
                arrayList.add(eVar);
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.cv.lufick.common.helper.y3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int h10;
                h10 = z3.h((a.e) obj, (a.e) obj2);
                return h10;
            }
        });
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            a.e eVar2 = (a.e) it2.next();
            if (eVar2 != null) {
                String replaceAll = eVar2.e().replaceAll("\\n", TokenAuthenticationScheme.SCHEME_DELIMITER);
                sb2.append(replaceAll + "\n\n");
            }
        }
        if (column_ocr_mode == COLUMN_OCR_MODE.TWO_COLUMN && arrayList2.size() > 0) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                a.e eVar3 = (a.e) it3.next();
                if (eVar3 != null) {
                    String replaceAll2 = eVar3.e().replaceAll("\\n", TokenAuthenticationScheme.SCHEME_DELIMITER);
                    sb2.append(replaceAll2 + "\n\n");
                }
            }
        }
        return sb2;
    }

    private static String g() {
        return new File(w4.U()).getName().split("\\.")[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int h(a.e eVar, a.e eVar2) {
        int i10 = eVar.a().top - eVar2.a().top;
        int i11 = eVar.a().left - eVar2.a().left;
        if (i10 != 0) {
            return i10;
        }
        return i11;
    }

    private static void i(zd.a aVar, com.cv.lufick.common.model.w wVar) {
        ArrayList arrayList = new ArrayList();
        for (a.e eVar : aVar.b()) {
            arrayList.add(eVar);
            for (a.b bVar : eVar.d()) {
                for (a.C0766a c0766a : bVar.d()) {
                    wVar.f14010a.add(c0766a.a());
                    wVar.f14011b.add(c0766a.d());
                }
                wVar.f14010a.add(new Rect());
                wVar.f14011b.add("<br>");
            }
        }
    }
}
