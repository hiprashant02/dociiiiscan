package g5;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder;
import com.google.api.client.util.IOUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
/* compiled from: PDFToolsHelper.java */
/* loaded from: classes2.dex */
public class a8 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v10, types: [com.lowagie.text.pdf.w2] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.Closeable] */
    public static void a(Uri uri, File file, String str) {
        File file2;
        FileOutputStream fileOutputStream;
        ?? r22;
        FileOutputStream fileOutputStream2;
        Exception e10;
        FileOutputStream fileOutputStream3 = null;
        try {
            try {
                file2 = com.cv.lufick.common.helper.e0.r(uri);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                r22 = TextUtils.isEmpty(str);
            } catch (Exception e11) {
                fileOutputStream2 = null;
                e10 = e11;
                r22 = 0;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
                try {
                    com.cv.lufick.common.helper.w4.q(fileOutputStream3);
                    com.cv.lufick.common.helper.w4.q(fileOutputStream);
                    throw th;
                } finally {
                }
            }
        } catch (Exception e12) {
            r22 = 0;
            fileOutputStream2 = null;
            e10 = e12;
            file2 = null;
        } catch (Throwable th4) {
            th = th4;
            file2 = null;
            fileOutputStream = null;
        }
        try {
            if (r22 == 0) {
                r22 = new com.lowagie.text.pdf.w2(file2.getPath(), str.getBytes());
                fileOutputStream2 = new FileOutputStream(file);
                try {
                    new com.lowagie.text.pdf.f3(r22, fileOutputStream2).a();
                    fileOutputStream3 = fileOutputStream2;
                    r22 = r22;
                } catch (Exception e13) {
                    e10 = e13;
                    if (!z7.h(e10)) {
                        if (str == null && com.cv.lufick.common.helper.e0.Q(file2) && f(uri)) {
                            com.cv.lufick.common.helper.w4.q(fileOutputStream2);
                            com.cv.lufick.common.helper.w4.u(file2, file);
                            o6.a.h(new DSException("PDF Processed by PDFCore, But got error:" + e10.getMessage(), e10, true));
                            try {
                                com.cv.lufick.common.helper.w4.q(r22);
                                com.cv.lufick.common.helper.w4.q(fileOutputStream2);
                            } finally {
                            }
                        }
                        throw e10;
                    }
                    throw e10;
                }
            } else {
                com.lowagie.text.pdf.w2 w2Var = new com.lowagie.text.pdf.w2(file2.getPath());
                com.cv.lufick.common.helper.w4.q(w2Var);
                com.cv.lufick.common.helper.w4.u(file2, file);
                r22 = w2Var;
            }
            try {
                com.cv.lufick.common.helper.w4.q(r22);
                com.cv.lufick.common.helper.w4.q(fileOutputStream3);
            } finally {
            }
        } catch (Exception e14) {
            fileOutputStream2 = fileOutputStream3;
            e10 = e14;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = fileOutputStream3;
            fileOutputStream3 = r22;
            com.cv.lufick.common.helper.w4.q(fileOutputStream3);
            com.cv.lufick.common.helper.w4.q(fileOutputStream);
            throw th;
        }
    }

    public static void b(Uri uri, File file) {
        InputStream openInputStream = MainAbstractDecoder.f().openInputStream(uri);
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                IOUtils.copy(openInputStream, fileOutputStream2);
                com.cv.lufick.common.helper.w4.q(openInputStream);
                com.cv.lufick.common.helper.w4.q(fileOutputStream2);
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                com.cv.lufick.common.helper.w4.q(openInputStream);
                com.cv.lufick.common.helper.w4.q(fileOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String c(Uri uri, Activity activity, boolean z10) {
        String str;
        try {
            str = e(uri, activity);
            if (TextUtils.isEmpty(str)) {
                str = com.cv.lufick.common.helper.w4.K0();
            }
            if (!z10) {
                str = com.cv.lufick.common.helper.w4.F1(str);
            }
        } catch (Throwable th2) {
            o6.a.h(th2);
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return com.cv.lufick.common.helper.w4.K0();
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String d(android.app.Activity r0, android.net.Uri r1) {
        /*
            java.lang.String r0 = e(r1, r0)     // Catch: java.lang.Throwable -> Lb
            java.lang.String r0 = com.cv.lufick.common.helper.w4.F1(r0)     // Catch: java.lang.Throwable -> L9
            goto L10
        L9:
            r1 = move-exception
            goto Ld
        Lb:
            r1 = move-exception
            r0 = 0
        Ld:
            o6.a.h(r1)
        L10:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L1a
            java.lang.String r0 = com.cv.lufick.common.helper.p3.e()
        L1a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g5.a8.d(android.app.Activity, android.net.Uri):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
        if (r1 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
        if (android.text.TextUtils.isEmpty(r7) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
        r9 = c1.a.e(r9, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
        if (r9 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
        r7 = r9.g();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String e(android.net.Uri r8, android.app.Activity r9) {
        /*
            java.lang.String r0 = "_display_name"
            android.content.ContentResolver r1 = r9.getContentResolver()
            java.lang.String r2 = r8.getScheme()
            java.lang.String r3 = "content"
            boolean r2 = r3.equalsIgnoreCase(r2)
            r7 = 0
            if (r2 == 0) goto L67
            java.lang.String[] r3 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L3b
            r4 = 0
            r5 = 0
            r6 = 0
            r2 = r8
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L35
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L33
            if (r2 == 0) goto L35
            int r0 = r1.getColumnIndex(r0)     // Catch: java.lang.Throwable -> L33
            if (r0 < 0) goto L35
            java.lang.String r0 = r1.getString(r0)     // Catch: java.lang.Throwable -> L33
            r7 = r0
            goto L35
        L33:
            r0 = move-exception
            goto L3d
        L35:
            if (r1 == 0) goto L43
        L37:
            r1.close()
            goto L43
        L3b:
            r0 = move-exception
            r1 = r7
        L3d:
            o6.a.h(r0)     // Catch: java.lang.Throwable -> L60
            if (r1 == 0) goto L43
            goto L37
        L43:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L54
            c1.a r9 = c1.a.e(r9, r8)     // Catch: java.lang.Throwable -> L54
            if (r9 == 0) goto L54
            java.lang.String r9 = r9.g()     // Catch: java.lang.Throwable -> L54
            r7 = r9
        L54:
            boolean r9 = android.text.TextUtils.isEmpty(r7)
            if (r9 == 0) goto L9a
            java.lang.String r8 = r8.getLastPathSegment()
            r7 = r8
            goto L9a
        L60:
            r8 = move-exception
            if (r1 == 0) goto L66
            r1.close()
        L66:
            throw r8
        L67:
            java.lang.String r9 = "file"
            java.lang.String r0 = r8.getScheme()
            boolean r9 = r9.equalsIgnoreCase(r0)
            if (r9 == 0) goto L87
            java.lang.String r8 = r8.getPath()
            boolean r9 = android.text.TextUtils.isEmpty(r8)
            if (r9 != 0) goto L9a
            java.io.File r9 = new java.io.File
            r9.<init>(r8)
            java.lang.String r7 = r9.getName()
            goto L9a
        L87:
            java.lang.String r8 = r8.getPath()
            boolean r9 = android.text.TextUtils.isEmpty(r8)
            if (r9 != 0) goto L9a
            java.io.File r9 = new java.io.File
            r9.<init>(r8)
            java.lang.String r7 = r9.getName()
        L9a:
            java.lang.String r8 = com.cv.lufick.common.helper.w4.y0(r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: g5.a8.e(android.net.Uri, android.app.Activity):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean f(android.net.Uri r14) {
        /*
            r0 = 0
            r1 = 0
            com.shockwave.pdfium.PdfiumCore r11 = new com.shockwave.pdfium.PdfiumCore     // Catch: java.lang.Throwable -> L56
            com.cv.lufick.common.helper.c r2 = com.cv.lufick.common.helper.c.d()     // Catch: java.lang.Throwable -> L56
            r11.<init>(r2)     // Catch: java.lang.Throwable -> L56
            android.content.ContentResolver r2 = com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder.f()     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = "r"
            android.os.ParcelFileDescriptor r14 = r2.openFileDescriptor(r14, r3)     // Catch: java.lang.Throwable -> L51
            com.shockwave.pdfium.PdfDocument r12 = r11.newDocument(r14)     // Catch: java.lang.Throwable -> L4f
            r11.openPage(r12, r0)     // Catch: java.lang.Throwable -> L4d
            int r2 = r11.getPageWidthPoint(r12, r0)     // Catch: java.lang.Throwable -> L4d
            int r3 = r11.getPageHeightPoint(r12, r0)     // Catch: java.lang.Throwable -> L4d
            r4 = 50
            int[] r2 = com.cv.lufick.pdfpreviewcompress.helper.o0.b(r2, r3, r4, r4, r0)     // Catch: java.lang.Throwable -> L4d
            r8 = r2[r0]     // Catch: java.lang.Throwable -> L4d
            r13 = 1
            r9 = r2[r13]     // Catch: java.lang.Throwable -> L4d
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.Throwable -> L4d
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r8, r9, r2)     // Catch: java.lang.Throwable -> L4d
            r5 = 0
            r6 = 0
            r7 = 0
            r10 = 1
            r2 = r11
            r3 = r12
            r4 = r1
            r2.renderPageBitmap(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L4d
            if (r12 == 0) goto L44
            r11.closeDocument(r12)     // Catch: java.lang.Exception -> L44
        L44:
            if (r14 == 0) goto L49
            r14.close()     // Catch: java.lang.Exception -> L49
        L49:
            com.cv.lufick.common.helper.e0.T(r1)
            return r13
        L4d:
            r2 = r1
            goto L54
        L4f:
            r2 = r1
            goto L53
        L51:
            r14 = r1
            r2 = r14
        L53:
            r12 = r2
        L54:
            r1 = r11
            goto L59
        L56:
            r14 = r1
            r2 = r14
            r12 = r2
        L59:
            if (r1 == 0) goto L60
            if (r12 == 0) goto L60
            r1.closeDocument(r12)     // Catch: java.lang.Exception -> L60
        L60:
            if (r14 == 0) goto L65
            r14.close()     // Catch: java.lang.Exception -> L65
        L65:
            com.cv.lufick.common.helper.e0.T(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g5.a8.f(android.net.Uri):boolean");
    }
}
