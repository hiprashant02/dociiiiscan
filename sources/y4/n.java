package y4;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity;
import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.x3;
import g5.a8;
import java.io.File;
import java.util.ArrayList;
/* compiled from: FileConversionHelper.java */
/* loaded from: classes2.dex */
public class n {

    /* compiled from: FileConversionHelper.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(ArrayList<File> arrayList);
    }

    public static void c(Activity activity, ArrayList<Uri> arrayList, a aVar) {
        m2.e.d(new l(arrayList, activity)).g(new m(new k3(activity).j(), activity, aVar), m2.e.f48664k);
    }

    public static void d(Activity activity, String str, boolean z10, AdvancePDFActivity.b bVar) {
        if (TextUtils.equals(str, BSMenu.DOCX_TO_PDF.name())) {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
            activity.startActivityForResult(intent, 80);
        } else if (TextUtils.equals(str, BSMenu.DOC_TO_PDF.name())) {
            Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
            intent2.setType("application/msword");
            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
            activity.startActivityForResult(intent2, 80);
        } else if (TextUtils.equals(str, BSMenu.PPTX_TO_PDF.name())) {
            Intent intent3 = new Intent("android.intent.action.GET_CONTENT");
            intent3.setType("application/vnd.openxmlformats-officedocument.presentationml.presentation");
            intent3.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
            activity.startActivityForResult(intent3, 80);
        } else if (TextUtils.equals(str, BSMenu.XLSX_TO_PDF.name())) {
            Intent intent4 = new Intent("android.intent.action.GET_CONTENT");
            intent4.setType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
            activity.startActivityForResult(intent4, 80);
        } else {
            Intent intent5 = new Intent("android.intent.action.GET_CONTENT");
            intent5.setType("application/pdf");
            intent5.putExtra("android.intent.extra.ALLOW_MULTIPLE", z10);
            if (bVar != null) {
                activity.startActivityForResult(intent5, 79);
            } else {
                activity.startActivityForResult(intent5, 80);
            }
        }
    }

    public static /* synthetic */ ArrayList e(ArrayList arrayList, Activity activity) {
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            try {
                Uri uri = (Uri) arrayList.get(i10);
                File file = new File(x3.j(activity), a8.c(uri, activity, false));
                a8.b(uri, file);
                arrayList2.add(file);
            } catch (Exception e10) {
                throw e10;
            } catch (Throwable th2) {
                throw o6.a.l(th2);
            }
        }
        return arrayList2;
    }

    public static /* synthetic */ Void f(k3 k3Var, Activity activity, a aVar, m2.e eVar) {
        k3Var.e();
        if (eVar.m()) {
            Toast.makeText(activity, o6.a.h(eVar.i()), 1).show();
            return null;
        }
        aVar.a((ArrayList) eVar.j());
        return null;
    }
}
