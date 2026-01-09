package g5;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.common.misc.ExportModeEnum;
import java.util.ArrayList;
import java.util.List;
/* compiled from: SaveQualityHelper.java */
/* loaded from: classes2.dex */
public class o8 {
    public static /* synthetic */ void e(List list, int i10, DialogInterface dialogInterface) {
        if (dialogInterface instanceof MaterialDialog) {
            k(list, i10, (MaterialDialog) dialogInterface);
        }
    }

    public static /* synthetic */ boolean f(List list, MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        k(list, i10, materialDialog);
        return true;
    }

    public static /* synthetic */ void g(List list, Activity activity, com.cv.lufick.common.misc.l lVar, MaterialDialog materialDialog, DialogAction dialogAction) {
        int n10 = materialDialog.n();
        if (list.get(n10) == ExportModeEnum.CUSTOM_Q) {
            new com.cv.lufick.common.misc.g(activity).p(lVar);
            return;
        }
        com.cv.lufick.common.helper.w4.H0(activity).o(com.cv.lufick.common.helper.w4.f13628d, ((ExportModeEnum) list.get(n10)).name());
        if (lVar != null) {
            lVar.a();
        }
    }

    public static /* synthetic */ boolean h(List list, com.cv.lufick.common.misc.l lVar, MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        com.cv.lufick.common.helper.c.d().f().l("AUTO_CAPTURE_TIMER_KEY", ((Integer) list.get(i10)).intValue());
        if (lVar != null) {
            lVar.a();
            return true;
        }
        return true;
    }

    public static void i(Activity activity, com.cv.lufick.common.misc.l lVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ExportModeEnum.ULTRA_Q);
        arrayList.add(ExportModeEnum.HIGH_Q);
        arrayList.add(ExportModeEnum.MEDIUM_Q);
        arrayList.add(ExportModeEnum.LOW_Q);
        arrayList.add(ExportModeEnum.CUSTOM_Q);
        int c10 = com.cv.lufick.common.misc.i.c();
        new MaterialDialog.e(activity).S(R.string.title_pdf_page_quality).y(arrayList).Q(new k8(arrayList, c10)).b().C(c10, new l8(arrayList)).L(R.string.select).K(new m8(arrayList, activity, lVar)).P();
    }

    public static void j(Context context, com.cv.lufick.common.misc.l lVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(5);
        arrayList.add(7);
        arrayList.add(10);
        new MaterialDialog.e(context).S(R.string.auto_captue_timer).y(arrayList).C(arrayList.indexOf(Integer.valueOf(com.cv.lufick.common.helper.c.d().f().f("AUTO_CAPTURE_TIMER_KEY", 2))), new n8(arrayList, lVar)).L(R.string.select).P();
    }

    private static void k(List<ExportModeEnum> list, int i10, MaterialDialog materialDialog) {
        try {
            ExportModeEnum exportModeEnum = list.get(i10);
            AppCompatTextView appCompatTextView = (AppCompatTextView) materialDialog.h();
            if (appCompatTextView == null) {
                return;
            }
            appCompatTextView.setTextSize(2, 12.0f);
            if (exportModeEnum == ExportModeEnum.ULTRA_Q) {
                appCompatTextView.setText(com.cv.lufick.common.helper.q3.e(R.string.ultra_quality_warning));
                appCompatTextView.setVisibility(0);
            } else {
                appCompatTextView.setText("");
                appCompatTextView.setVisibility(8);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
