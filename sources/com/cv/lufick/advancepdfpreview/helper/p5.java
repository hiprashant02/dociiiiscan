package com.cv.lufick.advancepdfpreview.helper;

import android.app.Activity;
import android.net.Uri;
import android.widget.Toast;
import com.cv.lufick.common.exceptions.DSException;
import com.lowagie.text.PageSize;
import g5.a8;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: TextFileToPDFConverter.java */
/* loaded from: classes2.dex */
public class p5 {

    /* compiled from: TextFileToPDFConverter.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(ArrayList<File> arrayList);
    }

    public static void c(final Activity activity, final ArrayList<Uri> arrayList, final a aVar) {
        final com.cv.lufick.common.helper.k3 j10 = new com.cv.lufick.common.helper.k3(activity).j();
        m2.e.d(new Callable() { // from class: com.cv.lufick.advancepdfpreview.helper.n5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ArrayList d10;
                d10 = p5.d(arrayList, activity);
                return d10;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.advancepdfpreview.helper.o5
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Void e10;
                e10 = p5.e(com.cv.lufick.common.helper.k3.this, activity, aVar, eVar);
                return e10;
            }
        }, m2.e.f48664k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ArrayList d(ArrayList arrayList, Activity activity) {
        com.lowagie.text.pdf.q3 q3Var;
        com.lowagie.text.i iVar;
        com.lowagie.text.l lVar = new com.lowagie.text.l(com.lowagie.text.pdf.c.e("Courier", "Cp1252", true));
        ArrayList arrayList2 = new ArrayList();
        int i10 = 0;
        while (true) {
            try {
                try {
                    BufferedReader bufferedReader = null;
                    if (i10 >= arrayList.size()) {
                        break;
                    }
                    Uri uri = (Uri) arrayList.get(i10);
                    String c10 = a8.c(uri, activity, false);
                    File file = new File(com.cv.lufick.common.helper.x3.j(activity), c10 + ".txt");
                    a8.b(uri, file);
                    File file2 = new File(com.cv.lufick.common.helper.x3.j(activity), com.cv.lufick.common.helper.w4.d0(c10) + ".pdf");
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    if (file.exists()) {
                        try {
                            iVar = new com.lowagie.text.i(PageSize.A4);
                            try {
                                q3Var = com.lowagie.text.pdf.q3.X(iVar, fileOutputStream);
                                try {
                                    iVar.b();
                                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                                    while (true) {
                                        try {
                                            String readLine = bufferedReader2.readLine();
                                            if (readLine == null) {
                                                break;
                                            }
                                            iVar.f(new com.lowagie.text.c0(readLine + "\n", lVar));
                                        } catch (Throwable th2) {
                                            th = th2;
                                            bufferedReader = bufferedReader2;
                                            com.cv.lufick.common.helper.w4.q(bufferedReader);
                                            try {
                                                q3Var.close();
                                            } catch (Exception unused) {
                                            }
                                            try {
                                                iVar.close();
                                            } catch (Exception unused2) {
                                            }
                                            throw th;
                                        }
                                    }
                                    iVar.close();
                                    com.cv.lufick.common.helper.w4.q(bufferedReader2);
                                    try {
                                        q3Var.close();
                                    } catch (Exception unused3) {
                                    }
                                    try {
                                        iVar.close();
                                    } catch (Exception unused4) {
                                    }
                                    if (file2.exists() && file2.length() > 0) {
                                        arrayList2.add(file2);
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                q3Var = null;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            q3Var = null;
                            iVar = null;
                        }
                    }
                    i10++;
                } catch (Exception e10) {
                    throw e10;
                }
            } catch (Throwable th6) {
                throw o6.a.l(th6);
            }
        }
        if (arrayList2.size() > 0) {
            return arrayList2;
        }
        throw DSException.F(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void e(com.cv.lufick.common.helper.k3 k3Var, Activity activity, a aVar, m2.e eVar) {
        k3Var.e();
        if (eVar.m()) {
            Toast.makeText(activity, o6.a.h(eVar.i()), 1).show();
            return null;
        }
        aVar.a((ArrayList) eVar.j());
        return null;
    }
}
