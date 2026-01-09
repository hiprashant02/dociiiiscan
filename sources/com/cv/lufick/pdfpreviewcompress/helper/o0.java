package com.cv.lufick.pdfpreviewcompress.helper;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.dropbox.core.util.IOUtil;
import java.io.File;
import java.io.FileOutputStream;
/* compiled from: PdfToImage.java */
/* loaded from: classes2.dex */
public class o0 {
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fa A[Catch: all -> 0x0106, TRY_LEAVE, TryCatch #0 {all -> 0x0106, blocks: (B:15:0x004d, B:18:0x0053, B:19:0x0078, B:21:0x008a, B:23:0x0093, B:25:0x00a1, B:30:0x00b4, B:32:0x00fa, B:29:0x00aa, B:22:0x008f), top: B:41:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fd A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList<android.net.Uri> a(android.net.Uri r24, java.lang.String r25, com.cv.lufick.common.helper.k3 r26, java.lang.String r27, com.cv.lufick.common.misc.ExportModeEnum r28) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.pdfpreviewcompress.helper.o0.a(android.net.Uri, java.lang.String, com.cv.lufick.common.helper.k3, java.lang.String, com.cv.lufick.common.misc.ExportModeEnum):java.util.ArrayList");
    }

    public static int[] b(int i10, int i11, int i12, int i13, boolean z10) {
        if (z10 || Math.max(i10, i11) > Math.max(i12, i13)) {
            float f10 = i10 / i11;
            float f11 = i12;
            float f12 = i13;
            if (f11 / f12 > f10) {
                i12 = (int) (f12 * f10);
            } else {
                i13 = (int) (f11 / f10);
            }
            return new int[]{i12, i13};
        }
        return new int[]{i10, i11};
    }

    public static Uri c(Bitmap bitmap, String str) {
        File file;
        FileOutputStream fileOutputStream;
        if (TextUtils.isEmpty(str)) {
            file = new File(x3.s(), w4.I0());
        } else {
            file = new File(x3.s(), w4.c0(x3.s(), str));
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            bitmap.compress(compressFormat, com.cv.lufick.common.misc.i.i(), fileOutputStream);
            fileOutputStream.flush();
            IOUtil.b(fileOutputStream);
            fileOutputStream2 = compressFormat;
        } catch (Exception e11) {
            e = e11;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            IOUtil.b(fileOutputStream2);
            fileOutputStream2 = fileOutputStream2;
            return Uri.fromFile(file);
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            IOUtil.b(fileOutputStream2);
            throw th;
        }
        return Uri.fromFile(file);
    }
}
