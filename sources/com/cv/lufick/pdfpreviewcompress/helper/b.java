package com.cv.lufick.pdfpreviewcompress.helper;

import android.content.Context;
import android.content.Intent;
import com.cv.lufick.common.helper.PDFOperation;
import com.cv.lufick.pdfpreviewcompress.activity.CompressedPDFActivity;
import java.util.ArrayList;
/* compiled from: DocPreview.java */
/* loaded from: classes2.dex */
public class b {
    public static void a(com.cv.lufick.common.model.y yVar) {
        if (yVar.f14018a == null || yVar.a()) {
            return;
        }
        yVar.e();
        Intent intent = new Intent(yVar.f14018a, CompressedPDFActivity.class);
        intent.putExtra("PDF_JPEG_DATA_MODEL_KEY", yVar);
        yVar.f14018a.startActivity(intent);
        yVar.f14018a = null;
    }

    public static void b(Context context, ArrayList<com.cv.lufick.common.model.q> arrayList, PDFOperation pDFOperation) {
        if (arrayList != null && arrayList.size() != 0) {
            a(new com.cv.lufick.common.model.y(context).j(arrayList).l(pDFOperation));
        }
    }

    public static void c(Context context, ArrayList<com.cv.lufick.common.model.q> arrayList, ArrayList<com.cv.lufick.common.model.p> arrayList2, PDFOperation pDFOperation) {
        int i10 = 0;
        if (arrayList != null) {
            i10 = 0 + arrayList.size();
        }
        if (arrayList2 != null) {
            i10 += arrayList2.size();
        }
        if (i10 == 0) {
            return;
        }
        a(new com.cv.lufick.common.model.y(context).j(arrayList).i(arrayList2).l(pDFOperation));
    }
}
