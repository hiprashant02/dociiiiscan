package g5;

import android.app.Activity;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.common.exceptions.DSException;
import com.lowagie.text.exceptions.BadPasswordException;
import com.shockwave.pdfium.PdfPasswordException;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PDFPwdHandler.java */
/* loaded from: classes2.dex */
public class z7 {

    /* renamed from: a */
    Activity f43663a;

    /* renamed from: c */
    String f43665c;

    /* renamed from: e */
    public a f43667e;

    /* renamed from: f */
    HashSet<Uri> f43668f;

    /* renamed from: b */
    public ArrayList<m4.a> f43664b = new ArrayList<>();

    /* renamed from: d */
    public boolean f43666d = false;

    /* renamed from: g */
    int f43669g = 0;

    /* renamed from: h */
    public boolean f43670h = false;

    /* compiled from: PDFPwdHandler.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(m4.a aVar, boolean z10);

        void b(ArrayList<m4.a> arrayList, boolean z10);
    }

    public z7(Activity activity, HashSet<Uri> hashSet, a aVar) {
        this.f43663a = activity;
        this.f43667e = aVar;
        this.f43668f = hashSet;
    }

    public static boolean h(Exception exc) {
        if (!(exc instanceof PdfPasswordException) && !(exc.getCause() instanceof PdfPasswordException) && !(exc instanceof BadPasswordException)) {
            return com.cv.lufick.common.helper.w4.s(o6.a.d(exc), "Bad user password");
        }
        return true;
    }

    public /* synthetic */ void i(boolean z10, AtomicBoolean atomicBoolean, com.cv.lufick.common.helper.k3 k3Var) {
        if (!com.cv.lufick.common.helper.e0.N(this.f43663a) && z10 && !atomicBoolean.get()) {
            k3Var.j();
        }
    }

    public /* synthetic */ ArrayList j(String str, File file) {
        Uri uri = null;
        try {
            Iterator<Uri> it2 = this.f43668f.iterator();
            Uri uri2 = null;
            while (it2.hasNext()) {
                try {
                    if (com.cv.lufick.common.helper.e0.N(this.f43663a)) {
                        return null;
                    }
                    Uri next = it2.next();
                    long L0 = com.cv.lufick.common.helper.w4.L0();
                    String str2 = L0 + ".pdf";
                    String c10 = a8.c(next, this.f43663a, false);
                    if (!com.cv.lufick.common.helper.w4.J(c10, ".pdf")) {
                        c10 = c10 + ".pdf";
                    }
                    if (this.f43670h) {
                        str2 = c10;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        c10 = str + ".pdf";
                    }
                    File file2 = new File(file, str2);
                    try {
                        a8.a(next, file2, this.f43665c);
                        if (file2.exists() && file2.length() > 0) {
                            m4.a aVar = new m4.a(file2, c10, L0);
                            this.f43664b.add(aVar);
                            a aVar2 = this.f43667e;
                            if (aVar2 != null) {
                                aVar2.a(aVar, this.f43666d);
                            }
                            it2.remove();
                            this.f43665c = null;
                            this.f43669g = 0;
                            uri2 = next;
                        } else {
                            throw new DSException(com.cv.lufick.common.helper.q3.e(R.string.unable_to_decode_pdf_file), true);
                        }
                    } catch (Exception e10) {
                        e = e10;
                        uri = next;
                        o6.a.g("pdf opening", uri);
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        uri = next;
                        o6.a.g("pdf opening", uri);
                        throw o6.a.l(th);
                    }
                } catch (Exception e11) {
                    e = e11;
                    uri = uri2;
                } catch (Throwable th3) {
                    th = th3;
                    uri = uri2;
                }
            }
            return this.f43664b;
        } catch (Exception e12) {
            e = e12;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public /* synthetic */ Object k(boolean z10, com.cv.lufick.common.helper.k3 k3Var, AtomicBoolean atomicBoolean, File file, m2.e eVar) {
        String h10;
        String str;
        if (com.cv.lufick.common.helper.e0.N(this.f43663a)) {
            return null;
        }
        if (z10) {
            k3Var.e();
            atomicBoolean.set(true);
        }
        if (eVar.m()) {
            if (h(eVar.i())) {
                if (this.f43669g > 0) {
                    Toast.makeText(this.f43663a, com.cv.lufick.common.helper.q3.e(R.string.incorrect_password), 1).show();
                }
                n(file, z10);
            } else {
                if (eVar.i() instanceof FileNotFoundException) {
                    h10 = o6.a.h(DSException.g(eVar.i()).x(false));
                } else {
                    h10 = o6.a.h(eVar.i());
                }
                a aVar = this.f43667e;
                if (aVar != null) {
                    aVar.b(this.f43664b, this.f43666d);
                }
                if (!this.f43664b.isEmpty()) {
                    str = com.cv.lufick.common.helper.q3.e(R.string.some_files_failed_import);
                } else {
                    str = null;
                }
                com.cv.lufick.common.helper.w4.A1(this.f43663a, str, h10);
            }
        } else {
            a aVar2 = this.f43667e;
            if (aVar2 != null) {
                aVar2.b(this.f43664b, this.f43666d);
            }
        }
        return null;
    }

    public /* synthetic */ void l(EditText editText, File file, boolean z10, MaterialDialog materialDialog, DialogAction dialogAction) {
        this.f43665c = editText.getText().toString();
        f(file, z10, "");
    }

    public void f(File file, boolean z10, String str) {
        com.cv.lufick.common.helper.k3 k3Var = new com.cv.lufick.common.helper.k3(this.f43663a);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        new Handler().postDelayed(new u7(this, z10, atomicBoolean, k3Var), 700L);
        m2.e.d(new v7(this, str, file)).g(new w7(this, z10, k3Var, atomicBoolean, file), m2.e.f48664k);
    }

    public void g(boolean z10) {
        f(new File(com.cv.lufick.common.helper.x3.j(com.cv.lufick.common.helper.c.d())), z10, "");
    }

    public void n(File file, boolean z10) {
        Iterator<Uri> it2;
        this.f43666d = true;
        View inflate = LayoutInflater.from(this.f43663a).inflate(R.layout.input_pdf_password_dialog, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.edittext);
        if (this.f43669g > 0) {
            editText.requestFocus();
            editText.setError(com.cv.lufick.common.helper.q3.e(R.string.wrong_password));
        }
        String e10 = com.cv.lufick.common.helper.q3.e(R.string.enter_password);
        if (this.f43668f.iterator().hasNext()) {
            e10 = e10 + " ( " + a8.c(it2.next(), this.f43663a, false) + " ) ";
        }
        this.f43669g++;
        new MaterialDialog.e(this.f43663a).T(e10).o(inflate, false).f(false).M(com.cv.lufick.common.helper.q3.e(R.string.enter_password)).K(new x7(this, editText, file, z10)).F(com.cv.lufick.common.helper.q3.e(R.string.cancel)).I(new y7()).P();
    }
}
