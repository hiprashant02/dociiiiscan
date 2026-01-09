package com.cv.lufick.common.helper;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.exceptions.DSException;
import com.dropbox.core.util.IOUtil;
import com.google.api.client.util.IOUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: BatchEditorHelper.java */
/* loaded from: classes2.dex */
public class j {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BatchEditorHelper.java */
    /* loaded from: classes2.dex */
    public class a implements Callable<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.d f13439a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m2.f f13440b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ com.cv.lufick.common.model.c f13441c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ k3 f13442d;

        a(androidx.appcompat.app.d dVar, m2.f fVar, com.cv.lufick.common.model.c cVar, k3 k3Var) {
            this.f13439a = dVar;
            this.f13440b = fVar;
            this.f13441c = cVar;
            this.f13442d = k3Var;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            try {
            } catch (Throwable th2) {
                if (th2 instanceof DSException) {
                    this.f13440b.c(th2);
                } else {
                    this.f13440b.c(new RuntimeException(th2));
                }
            }
            if (e0.N(this.f13439a)) {
                return null;
            }
            this.f13440b.d(j.l(this.f13439a, this.f13441c, this.f13442d));
            return null;
        }
    }

    private static void a(long j10, ArrayList<com.cv.lufick.common.model.e0> arrayList) {
        arrayList.addAll(j(j10));
    }

    public static File b(Uri uri, long j10, long j11) {
        File o10 = e0.o(j10, j11);
        g(uri, o10);
        if (o10.exists() && o10.length() > 0) {
            return o10;
        }
        throw new RuntimeException("Unable to copy file into backup :fn:addImageToBackUp");
    }

    public static File c(File file, long j10, long j11) {
        File o10 = e0.o(j10, j11);
        f(file, o10);
        if (o10.exists() && o10.length() > 0) {
            return o10;
        }
        throw new RuntimeException("Unable to copy file into backup :fn:addImageToBackUp");
    }

    public static File d(File file, long j10, long j11) {
        File F = e0.F(j10, j11);
        f(file, F);
        if (F.exists() && F.length() > 0) {
            return F;
        }
        throw new RuntimeException("Unable to copy file into backup :fn:addImageToBackUp");
    }

    private static void e(File file, File file2) {
        Bitmap bitmap;
        FileOutputStream fileOutputStream = null;
        try {
            bitmap = k.d(file.getPath(), com.cv.lufick.common.misc.i.b());
            try {
                r2.j("Import: Import Img compressing:" + bitmap.getWidth() + "|" + bitmap.getHeight(), 3);
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, com.cv.lufick.common.misc.i.i(), fileOutputStream2);
                    w4.q(fileOutputStream2);
                    e0.T(bitmap);
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    w4.q(fileOutputStream);
                    e0.T(bitmap);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            bitmap = null;
        }
    }

    public static void f(File file, File file2) {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    IOUtils.copy(fileInputStream2, fileOutputStream);
                    IOUtil.b(fileInputStream2);
                    IOUtil.b(fileOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    IOUtil.b(fileInputStream);
                    IOUtil.b(fileOutputStream);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.io.OutputStream, java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r10v21, types: [java.io.OutputStream, java.io.Closeable, java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v10 */
    public static void g(Uri uri, File file) {
        Closeable closeable;
        ?? r12;
        Closeable closeable2;
        InputStream inputStream;
        ?? r10;
        InputStream inputStream2;
        Closeable closeable3;
        InputStream inputStream3 = null;
        try {
            String a10 = m2.a(uri);
            InputStream openInputStream = c.d().getContentResolver().openInputStream(uri);
            try {
                if (openInputStream != null) {
                    r2.j("Import: Import Image start, mimeType" + a10, 3);
                    try {
                        if (!w4.L(a10, "image/png") && !w4.L(a10, "image/gif")) {
                            if (w4.L(a10, "image/jpeg")) {
                                ?? fileOutputStream = new FileOutputStream(file);
                                IOUtils.copy(openInputStream, fileOutputStream);
                                w4.q(fileOutputStream);
                                if (file.length() > com.cv.lufick.common.misc.i.e()) {
                                    e(file, file);
                                    inputStream2 = fileOutputStream;
                                } else {
                                    r2.j("Import: Import Img skip compressing", 3);
                                    inputStream2 = fileOutputStream;
                                }
                                inputStream3 = inputStream2;
                                closeable3 = null;
                                r10 = closeable3;
                                IOUtil.b(openInputStream);
                                IOUtil.b(inputStream3);
                                e0.f(r10);
                            }
                            ?? file2 = new File(x3.s(), "import_temp.jpeg");
                            try {
                                FileOutputStream fileOutputStream2 = new FileOutputStream((File) file2);
                                IOUtils.copy(openInputStream, fileOutputStream2);
                                w4.q(fileOutputStream2);
                                e(file2, file);
                                r10 = file2;
                                IOUtil.b(openInputStream);
                                IOUtil.b(inputStream3);
                                e0.f(r10);
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream = file2;
                                closeable2 = null;
                                inputStream3 = openInputStream;
                                r12 = inputStream;
                                closeable = closeable2;
                                IOUtil.b(inputStream3);
                                IOUtil.b(closeable);
                                e0.f(r12);
                                throw th;
                            }
                        }
                        ?? fileOutputStream3 = new FileOutputStream(file);
                        IOUtils.copy(openInputStream, fileOutputStream3);
                        e(file, file);
                        r2.j("Import: Import Img skip compressing", 3);
                        inputStream2 = fileOutputStream3;
                        inputStream3 = inputStream2;
                        closeable3 = null;
                        r10 = closeable3;
                        IOUtil.b(openInputStream);
                        IOUtil.b(inputStream3);
                        e0.f(r10);
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = inputStream3;
                        closeable2 = closeable3;
                    }
                } else {
                    throw new FileNotFoundException(uri.toString());
                }
            } catch (Throwable th4) {
                th = th4;
                closeable2 = null;
                inputStream = null;
            }
        } catch (Throwable th5) {
            th = th5;
            closeable = null;
            r12 = 0;
        }
    }

    public static com.cv.lufick.common.model.q h(long j10, long j11, int i10, String str) {
        if (j10 <= 0) {
            j10 = w4.L0();
        }
        if (TextUtils.isEmpty(str)) {
            str = l1.m(w4.m0(c.d()), j11);
        }
        if (TextUtils.isEmpty(str)) {
            str = w4.m0(c.d());
        }
        com.cv.lufick.common.model.q f10 = h6.a.f();
        f10.Y(j10);
        f10.g0(str);
        f10.P(w4.T());
        f10.M(j11);
        f10.e0(0);
        f10.m0(i10);
        f10.f0(w4.T());
        f10.U(0);
        f10.R(DocumentCategoryEnum.SCANNED_DOCUMENT_CATEGORY);
        CVDatabaseHandler.c2().f(f10);
        s6.a.b(f10);
        com.cv.lufick.common.model.q.A.add(Long.valueOf(f10.A()));
        return f10;
    }

    public static com.cv.lufick.common.model.p i(String str, long j10, long j11, int i10) {
        com.cv.lufick.common.model.p d10 = h6.a.d();
        d10.j0(j11);
        d10.v0("");
        d10.b0(w4.T());
        d10.g0(j10);
        d10.n0(0);
        d10.Y(0);
        d10.Z(0L);
        d10.m0(str);
        CVDatabaseHandler.c2().d(d10, i10);
        return d10;
    }

    public static ArrayList<com.cv.lufick.common.model.e0> j(long j10) {
        ArrayList<com.cv.lufick.common.model.e0> arrayList = new ArrayList<>();
        for (com.cv.lufick.common.model.p pVar : CVDatabaseHandler.c2().s1(j10)) {
            if (pVar != null) {
                arrayList.add(new com.cv.lufick.common.model.e0(pVar));
            }
        }
        return arrayList;
    }

    public static boolean k(String str) {
        if (str == null) {
            return false;
        }
        if (!str.equals("FOLDER_CAMERA") && !str.equals("FOLDER_CAMERA") && !str.equals("IMAGE_PICKER") && !str.equals("IMAGE_PICKER")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x005f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList<com.cv.lufick.common.model.e0> l(android.app.Activity r19, com.cv.lufick.common.model.c r20, com.cv.lufick.common.helper.l3 r21) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.common.helper.j.l(android.app.Activity, com.cv.lufick.common.model.c, com.cv.lufick.common.helper.l3):java.util.ArrayList");
    }

    public static m2.e<ArrayList<com.cv.lufick.common.model.e0>> m(androidx.appcompat.app.d dVar, com.cv.lufick.common.model.c cVar, k3 k3Var) {
        m2.f fVar = new m2.f();
        m2.e.d(new a(dVar, fVar, cVar, k3Var));
        return fVar.a();
    }

    public static File n(Context context, Bitmap bitmap, boolean z10, long j10, long j11) {
        com.cv.lufick.common.model.p O1 = CVDatabaseHandler.c2().O1(j11, false);
        if (O1 != null) {
            File O = O1.O();
            FileOutputStream fileOutputStream = null;
            try {
                long currentTimeMillis = System.currentTimeMillis();
                FileOutputStream fileOutputStream2 = new FileOutputStream(O);
                try {
                    if (z10) {
                        bitmap.compress(Bitmap.CompressFormat.PNG, com.cv.lufick.common.misc.i.i(), fileOutputStream2);
                    } else {
                        i0.d(bitmap, com.facebook.spectrum.a.c(fileOutputStream2));
                    }
                    r2.o("gulshan", "Bitmap save time:" + (System.currentTimeMillis() - currentTimeMillis));
                    try {
                        fileOutputStream2.flush();
                    } catch (Exception unused) {
                    }
                    IOUtil.b(fileOutputStream2);
                    CVDatabaseHandler.c2().i3(O1.B(), 0);
                    return O;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.flush();
                        } catch (Exception unused2) {
                        }
                    }
                    IOUtil.b(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            throw new DSException("Unable to save image", new RuntimeException("Unable to save image"), true);
        }
    }

    private static void o() {
        if (c.d().f().d("FIRST_INSTALL_KEY_V1", true)) {
            w4.f13629e = true;
        }
    }
}
