package com.cv.lufick.common.helper;

import android.app.Activity;
import android.os.Environment;
import android.widget.Toast;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import java.io.File;
import java.util.concurrent.Callable;
/* compiled from: ScopeDataMigration.java */
/* loaded from: classes2.dex */
public class c4 {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f13351a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static String f13352b;

    public static int c(File file, File file2, boolean z10) {
        File[] listFiles;
        if (!file.exists() || file.listFiles() == null) {
            return 0;
        }
        int i10 = 0;
        for (File file3 : file.listFiles()) {
            File file4 = new File(file2, file3.getName());
            w4.u(file3, file4);
            i10++;
            if (file3.length() == file4.length()) {
                file3.delete();
            }
            if (z10) {
                t4.a(file4.getName());
            }
        }
        File[] listFiles2 = file.listFiles();
        if (listFiles2 != null && listFiles2.length == 0) {
            file.delete();
        }
        return i10;
    }

    private static void d(File file) {
        try {
            if (!k()) {
                x1.b(file);
                file.delete();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static File e(File file) {
        return new File(file, ".Backup");
    }

    public static File f() {
        return new File(v(), "CvDocScanner");
    }

    public static File g(File file) {
        return new File(file, ".Copied");
    }

    public static File h(File file) {
        return new File(file, ".ScannedImages");
    }

    public static File i(File file) {
        return new File(file, ".Signature");
    }

    public static File j(File file) {
        return new File(file, "tessdata");
    }

    public static boolean k() {
        try {
            File f10 = f();
            if (f10.exists()) {
                File e10 = e(f10);
                if (e10.exists() && e10.listFiles() != null && e10.listFiles().length > 0) {
                    return true;
                }
                File h10 = h(f10);
                if (h10.exists() && h10.listFiles() != null) {
                    if (h10.listFiles().length > 0) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        } catch (Throwable th2) {
            o6.a.h(th2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer l(boolean z10) {
        try {
            return Integer.valueOf(p(z10));
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object m(MaterialDialog materialDialog, boolean z10, Activity activity, m2.e eVar) {
        u(true);
        to.c.d().p(new com.cv.lufick.common.misc.r0().a());
        to.c.d().p(new com.cv.lufick.common.misc.y0());
        w4.k(materialDialog);
        if (!eVar.m() && eVar.j() != null) {
            if (z10) {
                w4.j1("MISSING_FILES_IMPORT_ACTION");
                if (((Integer) eVar.j()).intValue() > 0) {
                    w4.j1("MISSING_FILES_IMPORT_SUCCESS");
                    Toast.makeText(activity, "Restored Successfully", 1).show();
                    return null;
                }
                Toast.makeText(activity, q3.e(R.string.no_files_found), 1).show();
                return null;
            }
            return null;
        } else if (eVar.i() != null) {
            w4.z1(activity, o6.a.h(eVar.i()));
            if (z10) {
                w4.j1("MISSING_FILES_IMPORT_FAILED");
                return null;
            }
            return null;
        } else {
            return null;
        }
    }

    public static void n(final Activity activity, final boolean z10) {
        String str;
        if (z10) {
            str = "Please wait. \nRestoring data form storage";
        } else {
            str = "Please wait. \nMigrating data for new Android Version";
        }
        final MaterialDialog C1 = w4.C1(activity, str);
        m2.e.d(new Callable() { // from class: com.cv.lufick.common.helper.a4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer l10;
                l10 = c4.l(z10);
                return l10;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.common.helper.b4
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object m10;
                m10 = c4.m(MaterialDialog.this, z10, activity, eVar);
                return m10;
            }
        }, m2.e.f48664k);
    }

    public static void o(Activity activity) {
        if (t()) {
            return;
        }
        if (!k()) {
            u(true);
        } else {
            n(activity, false);
        }
    }

    private static int p(boolean z10) {
        int c10;
        synchronized (f13351a) {
            File f10 = f();
            c10 = c(e(f10), x3.g(c.d()), z10) + 0 + c(h(f10), x3.v(c.d()), z10);
            r(f10);
            q(f10);
            s(f10);
            d(f10);
        }
        return c10;
    }

    public static void q(File file) {
        try {
            c(g(file), x3.k(c.d()), false);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void r(File file) {
        try {
            c(i(file), x3.D(c.d()), false);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void s(File file) {
        try {
            c(j(file), x3.G(c.d()), false);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static boolean t() {
        return c.d().f().d("DATA_MIGRATION_KEY", false);
    }

    public static void u(boolean z10) {
        c.d().f().k("DATA_MIGRATION_KEY", z10);
    }

    public static String v() {
        if (f13352b == null) {
            f13352b = Environment.getExternalStorageDirectory().getPath();
        }
        return f13352b;
    }
}
