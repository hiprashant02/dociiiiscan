package g5;

import android.app.Activity;
import android.net.Uri;
import android.widget.Toast;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.activity.ImageActivity;
import com.cv.lufick.advancepdfpreview.helper.u4;
import com.cv.lufick.common.app_enums.TRANSFER_TYPE;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.exceptions.DSException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: DuplicateFilesHelper.java */
/* loaded from: classes2.dex */
public class g5 {
    public static /* synthetic */ void A(AppMainActivity appMainActivity, ArrayList arrayList, boolean z10, com.cv.lufick.common.helper.k3 k3Var, ArrayList arrayList2) {
        m2.e.d(new v4(arrayList2, appMainActivity, arrayList, z10)).g(new w4(k3Var, appMainActivity), m2.e.f48664k);
    }

    public static /* synthetic */ void B(ArrayList arrayList, AppMainActivity appMainActivity, MaterialDialog materialDialog, DialogAction dialogAction) {
        if (com.cv.lufick.common.helper.y0.c(arrayList)) {
            G(appMainActivity, arrayList, materialDialog.s());
        } else if (com.cv.lufick.common.helper.y0.d(arrayList)) {
            D(appMainActivity, arrayList, materialDialog.s());
        } else {
            E(appMainActivity, arrayList, materialDialog.s());
        }
        materialDialog.dismiss();
    }

    private static void D(AppMainActivity appMainActivity, ArrayList<com.cv.lufick.common.model.q> arrayList, boolean z10) {
        if (arrayList.size() < 2) {
            return;
        }
        m2.e.d(new d5(arrayList, z10, appMainActivity)).g(new e5(new com.cv.lufick.common.helper.k3(appMainActivity).j(), appMainActivity), m2.e.f48664k);
    }

    private static void E(AppMainActivity appMainActivity, ArrayList<com.cv.lufick.common.model.q> arrayList, boolean z10) {
        if (arrayList.size() < 2) {
            return;
        }
        com.cv.lufick.advancepdfpreview.helper.x2 x2Var = new com.cv.lufick.advancepdfpreview.helper.x2(appMainActivity);
        x2Var.t(new c5(arrayList, appMainActivity, x2Var, z10));
    }

    public static void F(AppMainActivity appMainActivity, ArrayList<com.cv.lufick.common.model.q> arrayList, boolean z10, u4.e eVar) {
        if (arrayList.size() < 2) {
            return;
        }
        com.cv.lufick.common.helper.k3 k3Var = new com.cv.lufick.common.helper.k3(appMainActivity);
        if (z10) {
            k3Var.j();
        }
        m2.e.d(new a5(arrayList, appMainActivity)).g(new b5(eVar, appMainActivity, z10, k3Var), m2.e.f48664k);
    }

    private static void G(AppMainActivity appMainActivity, ArrayList<com.cv.lufick.common.model.q> arrayList, boolean z10) {
        F(appMainActivity, arrayList, false, new f5(appMainActivity, arrayList, z10, new com.cv.lufick.common.helper.k3(appMainActivity).j()));
    }

    public static void H(AppMainActivity appMainActivity, ArrayList<com.cv.lufick.common.model.q> arrayList) {
        new MaterialDialog.e(appMainActivity).T(com.cv.lufick.common.helper.q3.e(R.string.merge_document_into_one_document)).m(com.cv.lufick.common.helper.q3.e(R.string.click_ok_to_merge_selected_document)).f(false).M(com.cv.lufick.common.helper.q3.e(R.string.f11025ok)).K(new y4(arrayList, appMainActivity)).F(com.cv.lufick.common.helper.q3.e(R.string.close)).I(new z4()).h(com.cv.lufick.common.helper.q3.e(R.string.do_you_want_to_keep_original_document), true, null).P();
    }

    public static void o(Activity activity, com.cv.lufick.common.model.q qVar, ArrayList<com.cv.lufick.common.model.p> arrayList, TRANSFER_TYPE transfer_type) {
        m2.e.d(new s4(qVar, arrayList, transfer_type)).g(new x4(new com.cv.lufick.common.helper.k3(activity).j(), activity, transfer_type), m2.e.f48664k);
    }

    public static /* synthetic */ Object p(com.cv.lufick.common.model.q qVar, ArrayList arrayList, TRANSFER_TYPE transfer_type) {
        try {
            Thread.sleep(1000L);
            e7.j(qVar, arrayList, transfer_type);
            return null;
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public static /* synthetic */ Object q(com.cv.lufick.common.helper.k3 k3Var, Activity activity, TRANSFER_TYPE transfer_type, m2.e eVar) {
        k3Var.e();
        if (!eVar.m()) {
            if (activity instanceof ImageActivity) {
                ((ImageActivity) activity).B0();
            }
            r0.w1(activity);
            Toast.makeText(activity, transfer_type.getSuccessMSG(), 0).show();
            return null;
        }
        Toast.makeText(activity, o6.a.h(eVar.i()), 0).show();
        return null;
    }

    public static /* synthetic */ Object r(ArrayList arrayList, boolean z10, AppMainActivity appMainActivity) {
        try {
            com.cv.lufick.common.model.q b10 = e7.b((com.cv.lufick.common.model.q) arrayList.get(0), ((com.cv.lufick.common.model.q) arrayList.get(0)).D(), ((com.cv.lufick.common.model.q) arrayList.get(0)).g(), com.cv.lufick.common.helper.w4.T());
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                e7.j(b10, CVDatabaseHandler.c2().u1(new com.cv.lufick.common.db.a(((com.cv.lufick.common.model.q) it2.next()).A(), com.cv.lufick.common.db.a.f13248h)), TRANSFER_TYPE.COPY);
            }
            if (!z10) {
                com.cv.lufick.common.helper.m0.c(appMainActivity, arrayList);
                return null;
            }
            return null;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public static /* synthetic */ Object s(com.cv.lufick.common.helper.k3 k3Var, AppMainActivity appMainActivity, m2.e eVar) {
        k3Var.e();
        if (!eVar.m()) {
            Toast.makeText(appMainActivity, com.cv.lufick.common.helper.q3.e(R.string.document_merge_completed), 0).show();
            to.c.d().p(new com.cv.lufick.common.misc.r0());
            to.c.d().p(new com.cv.lufick.common.misc.u());
            to.c.d().p(new com.cv.lufick.common.misc.n0());
            return null;
        }
        Toast.makeText(appMainActivity, o6.a.h(eVar.i()), 0).show();
        return null;
    }

    public static /* synthetic */ Object t(AppMainActivity appMainActivity, com.cv.lufick.common.helper.k3 k3Var, m2.e eVar) {
        String h10;
        if (com.cv.lufick.common.helper.e0.N(appMainActivity)) {
            return null;
        }
        k3Var.e();
        if (eVar.m()) {
            if (eVar.i() instanceof FileNotFoundException) {
                h10 = o6.a.h(DSException.g(eVar.i()).x(false));
            } else {
                h10 = o6.a.h(eVar.i());
            }
            Toast.makeText(appMainActivity, h10, 1).show();
        } else {
            Toast.makeText(appMainActivity, com.cv.lufick.common.helper.q3.e(R.string.document_merge_completed), 0).show();
            to.c.d().p(new com.cv.lufick.common.misc.r0());
            to.c.d().p(new com.cv.lufick.common.misc.u());
            to.c.d().p(new com.cv.lufick.common.misc.n0());
        }
        return null;
    }

    public static /* synthetic */ void u(ArrayList arrayList, AppMainActivity appMainActivity, com.cv.lufick.advancepdfpreview.helper.x2 x2Var, boolean z10) {
        com.cv.lufick.common.model.q qVar = (com.cv.lufick.common.model.q) arrayList.get(0);
        com.cv.lufick.common.model.q b10 = e7.b(null, qVar.D(), qVar.g(), com.cv.lufick.common.helper.w4.T());
        com.cv.lufick.common.helper.k3 k3Var = new com.cv.lufick.common.helper.k3(appMainActivity);
        k3Var.j();
        m2.e.d(new t4(arrayList, appMainActivity, x2Var, b10, z10)).g(new u4(appMainActivity, k3Var), m2.e.f48664k);
    }

    public static /* synthetic */ Object v(ArrayList arrayList, AppMainActivity appMainActivity, com.cv.lufick.advancepdfpreview.helper.x2 x2Var, com.cv.lufick.common.model.q qVar, boolean z10) {
        try {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                com.cv.lufick.common.model.q qVar2 = (com.cv.lufick.common.model.q) it2.next();
                if (com.cv.lufick.common.helper.e0.N(appMainActivity)) {
                    return null;
                }
                if (com.cv.lufick.common.helper.y0.g(qVar2)) {
                    x2Var.i(appMainActivity, Uri.fromFile(qVar2.h(appMainActivity)), qVar);
                } else {
                    e7.j(qVar, CVDatabaseHandler.c2().u1(new com.cv.lufick.common.db.a(qVar2.A(), com.cv.lufick.common.db.a.f13248h)), TRANSFER_TYPE.COPY);
                }
            }
            if (!z10) {
                com.cv.lufick.common.helper.m0.c(appMainActivity, arrayList);
            }
            return null;
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public static /* synthetic */ File w(ArrayList arrayList, AppMainActivity appMainActivity) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            File h10 = ((com.cv.lufick.common.model.q) it2.next()).h(appMainActivity);
            if (h10.exists()) {
                arrayList2.add(h10);
            }
        }
        if (arrayList2.size() >= 2) {
            try {
                try {
                    String j10 = com.cv.lufick.common.helper.x3.j(appMainActivity);
                    File file = new File(j10, com.cv.lufick.common.helper.w4.c0(j10, ((com.cv.lufick.common.model.q) arrayList.get(0)).D() + ".pdf"));
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        com.cv.lufick.advancepdfpreview.helper.j2.g(arrayList2, fileOutputStream);
                        com.cv.lufick.common.helper.w4.q(fileOutputStream);
                        return file;
                    } catch (Exception e10) {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        throw o6.a.l(th);
                    }
                } catch (Throwable th3) {
                    com.cv.lufick.common.helper.w4.q(null);
                    throw th3;
                }
            } catch (Exception e11) {
                throw e11;
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            throw new DSException("Unable to find files to merge.", true);
        }
    }

    public static /* synthetic */ Object x(u4.e eVar, AppMainActivity appMainActivity, boolean z10, com.cv.lufick.common.helper.k3 k3Var, m2.e eVar2) {
        if (!eVar2.m()) {
            ArrayList<File> arrayList = new ArrayList<>();
            arrayList.add((File) eVar2.j());
            eVar.a(arrayList);
        } else {
            Toast.makeText(appMainActivity, o6.a.h(eVar2.i()), 1).show();
            eVar.a(null);
        }
        if (z10) {
            k3Var.e();
        }
        return null;
    }

    public static /* synthetic */ Object y(ArrayList arrayList, AppMainActivity appMainActivity, ArrayList arrayList2, boolean z10) {
        try {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                File file = (File) it2.next();
                long L0 = com.cv.lufick.common.helper.w4.L0();
                String name = file.getName();
                File o10 = com.cv.lufick.common.helper.x3.o(appMainActivity);
                File file2 = new File(o10, L0 + ".pdf");
                com.cv.lufick.common.helper.w4.u(file, file2);
                if (file.exists()) {
                    file.delete();
                }
                com.cv.lufick.common.helper.p0.d(((com.cv.lufick.common.model.q) arrayList2.get(0)).g(), new m4.a(file2, name, L0));
                com.cv.lufick.common.model.q.A.add(Long.valueOf(L0));
            }
            if (!z10) {
                com.cv.lufick.common.helper.m0.c(appMainActivity, arrayList2);
                return null;
            }
            return null;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public static /* synthetic */ Object z(com.cv.lufick.common.helper.k3 k3Var, AppMainActivity appMainActivity, m2.e eVar) {
        k3Var.e();
        if (!eVar.m()) {
            Toast.makeText(appMainActivity, com.cv.lufick.common.helper.q3.e(R.string.document_merge_completed), 0).show();
            to.c.d().p(new com.cv.lufick.common.misc.r0());
            to.c.d().p(new com.cv.lufick.common.misc.u());
            to.c.d().p(new com.cv.lufick.common.misc.n0());
            return null;
        }
        Toast.makeText(appMainActivity, o6.a.h(eVar.i()), 0).show();
        return null;
    }
}
