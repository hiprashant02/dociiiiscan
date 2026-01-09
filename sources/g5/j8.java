package g5;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.lufick.common.exceptions.DSException;
import g5.y5;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.ArrayList;
/* compiled from: SAFDocHelper.java */
/* loaded from: classes2.dex */
public class j8 {

    /* renamed from: a */
    b f43179a;

    /* renamed from: b */
    androidx.appcompat.app.d f43180b;

    /* renamed from: c */
    e f43181c;

    /* renamed from: d */
    c f43182d;

    /* compiled from: SAFDocHelper.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(com.cv.lufick.common.model.b0 b0Var);
    }

    /* compiled from: SAFDocHelper.java */
    /* loaded from: classes2.dex */
    public interface c {
        void a(com.cv.lufick.common.model.b0 b0Var);
    }

    /* compiled from: SAFDocHelper.java */
    /* loaded from: classes2.dex */
    public interface d {
        void a(File file);
    }

    /* compiled from: SAFDocHelper.java */
    /* loaded from: classes2.dex */
    public interface e {
        void a(Uri uri);
    }

    public j8(androidx.appcompat.app.d dVar) {
        this.f43180b = dVar;
    }

    public static void c(File file, c1.a aVar, Activity activity, boolean z10) {
        d(file, "", aVar, activity, z10, "");
    }

    public static void d(File file, String str, c1.a aVar, Activity activity, boolean z10, String str2) {
        FileInputStream fileInputStream;
        c1.a g10 = g(aVar, file.getName());
        String r02 = com.cv.lufick.common.helper.w4.r0(file.getName());
        if (TextUtils.isEmpty(r02)) {
            r02 = "application/pdf";
        }
        if (TextUtils.isEmpty(str)) {
            str = file.getName();
        }
        c1.a a10 = aVar.a(r02, h(str));
        if (a10 == null && g10 == null) {
            a10 = g(aVar, file.getName());
        }
        if (a10 != null) {
            OutputStream outputStream = null;
            try {
                OutputStream openOutputStream = activity.getContentResolver().openOutputStream(a10.h());
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        ml.a.a(fileInputStream, openOutputStream);
                        com.cv.lufick.common.helper.w4.q(openOutputStream);
                        com.cv.lufick.common.helper.w4.q(fileInputStream);
                        if (z10) {
                            file.delete();
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            Toast.makeText(activity, str2, 0).show();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream = openOutputStream;
                        com.cv.lufick.common.helper.w4.q(outputStream);
                        com.cv.lufick.common.helper.w4.q(fileInputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
            }
        } else {
            throw new DSException("Unable to create file at selected location, Filename: " + h(file.getName()) + ".\nRetry with different name", true);
        }
    }

    public static void e(File file, String str, c1.a aVar, Activity activity, boolean z10) {
        d(file, str, aVar, activity, z10, "");
    }

    private static c1.a g(c1.a aVar, String str) {
        try {
            return aVar.d(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private static String h(String str) {
        try {
            return com.cv.lufick.common.helper.w4.d0(str);
        } catch (Exception unused) {
            return str;
        }
    }

    public static ArrayList<String> i() {
        return com.cv.lufick.common.helper.c.d().f().g("LAST_FOLDER_SELECTED_PATH_KEY");
    }

    public static boolean l() {
        return true;
    }

    public static boolean m() {
        if (Build.VERSION.SDK_INT <= 28) {
            return true;
        }
        return false;
    }

    public static boolean n() {
        if (Build.VERSION.SDK_INT <= 29) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void o(b bVar, File file) {
        bVar.a(new com.cv.lufick.common.model.b0().a(file));
    }

    public static /* synthetic */ void p(c cVar, File file) {
        cVar.a(new com.cv.lufick.common.model.b0().a(file));
    }

    public void f(String str, b bVar) {
        this.f43179a = bVar;
        try {
            if (l()) {
                Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType("application/zip");
                intent.putExtra("android.intent.extra.TITLE", str);
                this.f43180b.startActivityForResult(intent, 134510);
            } else {
                s(new i8(bVar));
            }
        } catch (ActivityNotFoundException unused) {
            com.cv.lufick.common.helper.w4.z1(this.f43180b, com.cv.lufick.common.helper.q3.e(R.string.please_enable_file_manager_to_access_data));
        } catch (Throwable th2) {
            Toast.makeText(this.f43180b, o6.a.h(o6.a.l(th2)), 0).show();
        }
    }

    public void j(int i10, Intent intent) {
        com.cv.lufick.common.model.b0 b0Var = new com.cv.lufick.common.model.b0();
        if (i10 == 134510 && this.f43179a != null && intent != null && intent.getData() != null) {
            b0Var.f13790a = intent.getData();
            this.f43179a.a(b0Var);
        } else if (i10 == 134511 && this.f43181c != null && intent != null && intent.getData() != null) {
            this.f43181c.a(intent.getData());
        } else if (i10 == 134512 && this.f43182d != null && intent != null && intent.getData() != null) {
            try {
                com.cv.lufick.common.helper.c.d().getContentResolver().takePersistableUriPermission(intent.getData(), 3);
                ArrayList<String> i11 = i();
                i11.add(0, intent.getData().toString());
                ArrayList<String> n12 = com.cv.lufick.common.helper.w4.n1(i11);
                if (n12.size() > 3) {
                    n12.remove(n12.size() - 1);
                }
                com.cv.lufick.common.helper.c.d().f().m("LAST_FOLDER_SELECTED_PATH_KEY", n12);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
            b0Var.f13790a = intent.getData();
            this.f43182d.a(b0Var);
        }
    }

    public boolean k(int i10) {
        if (i10 != 134510 && i10 != 134511 && i10 != 134512) {
            return false;
        }
        return true;
    }

    public void q(c cVar) {
        this.f43182d = cVar;
        try {
            if (l()) {
                Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
                intent.putExtra("android.content.extra.SHOW_ADVANCED", true);
                intent.putExtra("android.content.extra.FANCY", true);
                intent.setFlags(67);
                this.f43180b.startActivityForResult(intent, 134512);
            } else {
                s(new h8(cVar));
            }
        } catch (ActivityNotFoundException unused) {
            com.cv.lufick.common.helper.w4.z1(this.f43180b, com.cv.lufick.common.helper.q3.e(R.string.please_enable_file_manager_to_access_data));
        } catch (Throwable th2) {
            Toast.makeText(this.f43180b, o6.a.h(o6.a.l(th2)), 0).show();
        }
    }

    public void r(e eVar) {
        try {
            this.f43181c = eVar;
            if (l()) {
                Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType("application/zip");
                this.f43180b.startActivityForResult(intent, 134511);
            } else {
                Intent intent2 = new Intent();
                intent2.setAction("android.intent.action.GET_CONTENT");
                intent2.setType("application/zip");
                this.f43180b.startActivityForResult(intent2, 134511);
            }
        } catch (ActivityNotFoundException unused) {
            com.cv.lufick.common.helper.w4.z1(this.f43180b, com.cv.lufick.common.helper.q3.e(R.string.please_enable_file_manager_to_access_data));
        } catch (Throwable th2) {
            Toast.makeText(this.f43180b, o6.a.h(o6.a.l(th2)), 0).show();
        }
    }

    public void s(d dVar) {
        y5.e a10 = new y5.e(this.f43180b).a(true, 0);
        a10.d("<--");
        a10.c(R.string.select);
        a10.e(this.f43180b, new a(dVar));
    }

    /* compiled from: SAFDocHelper.java */
    /* loaded from: classes2.dex */
    public class a implements y5.f {

        /* renamed from: a */
        final /* synthetic */ d f43183a;

        a(d dVar) {
            j8.this = r1;
            this.f43183a = dVar;
        }

        @Override // g5.y5.f
        public void b(y5 y5Var, File file) {
            this.f43183a.a(file);
        }

        @Override // g5.y5.f
        public void a(y5 y5Var) {
        }
    }
}
