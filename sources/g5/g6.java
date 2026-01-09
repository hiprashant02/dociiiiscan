package g5;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.ImageActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.FileTypeEnum;
import java.util.ArrayList;
import java.util.List;
/* compiled from: ImageToPdfHelper.java */
/* loaded from: classes2.dex */
public class g6 {
    public static com.cv.lufick.common.model.c c(ArrayList<Uri> arrayList, boolean z10, String str) {
        com.cv.lufick.common.model.c cVar = new com.cv.lufick.common.model.c();
        cVar.f13792d = arrayList;
        cVar.f13793e = z10;
        cVar.f13799k = str;
        return cVar;
    }

    public static void d(Activity activity, com.cv.lufick.common.model.c cVar, com.cv.lufick.advancepdfpreview.helper.g2 g2Var) {
        List<Uri> list = cVar.f13792d;
        if (list != null && !list.isEmpty()) {
            com.cv.lufick.common.helper.k3 k3Var = new com.cv.lufick.common.helper.k3(activity);
            k3Var.f13499h = true;
            k3Var.j();
            m2.e.d(new e6(activity, k3Var, cVar)).g(new f6(activity, k3Var, g2Var), m2.e.f48664k);
        }
    }

    public static /* synthetic */ ArrayList e(Activity activity, com.cv.lufick.common.helper.k3 k3Var, com.cv.lufick.common.model.c cVar) {
        try {
            if (com.cv.lufick.common.helper.e0.N(activity)) {
                return null;
            }
            k3Var.k(com.cv.lufick.common.helper.q3.e(R.string.please_do_not_minimize_or_close_the_app_while_processing), false);
            return com.cv.lufick.common.helper.j.l(activity, cVar, k3Var);
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public static /* synthetic */ Object f(Activity activity, com.cv.lufick.common.helper.k3 k3Var, com.cv.lufick.advancepdfpreview.helper.g2 g2Var, m2.e eVar) {
        if (com.cv.lufick.common.helper.e0.N(activity)) {
            return null;
        }
        k3Var.e();
        if (eVar.m()) {
            Toast.makeText(activity, o6.a.h(eVar.i()), 1).show();
            g2Var.a(new ArrayList<>());
        } else {
            g2Var.a((ArrayList) eVar.j());
        }
        return null;
    }

    public static void g(Activity activity, ArrayList<com.cv.lufick.common.model.e0> arrayList, FileTypeEnum fileTypeEnum) {
        if (arrayList != null && arrayList.size() > 0) {
            com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(activity).j(com.cv.lufick.common.helper.e0.z(CVDatabaseHandler.c2().S1(arrayList.get(0).f13845a.z()))).n(true).m(fileTypeEnum));
            Toast.makeText(activity, com.cv.lufick.common.helper.q3.e(R.string.pdf_created_msg), 1).show();
        }
    }

    public static void h(Activity activity, ArrayList<com.cv.lufick.common.model.e0> arrayList) {
        if (arrayList.size() > 0 && arrayList.size() > 0) {
            long z10 = arrayList.get(0).f13845a.z();
            Intent intent = new Intent(activity, ImageActivity.class);
            intent.putExtra("folderDataModalKey", CVDatabaseHandler.c2().S1(z10));
            intent.putExtra("IMPORT_SHARE_TYPE", FileTypeEnum.PDF.name());
            activity.startActivity(intent);
        }
    }
}
