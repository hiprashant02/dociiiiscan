package g5;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.docscanner.helper.CircularIndicatorHelper;
import com.cv.docscanner.model.PremiumDialogModal;
import com.cv.docscanner.proApp.InAppActivity;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
/* compiled from: PremiumDialogHelper.java */
/* loaded from: classes2.dex */
public class e8 {

    /* renamed from: a */
    public static int f43010a = 7;

    /* renamed from: b */
    public static int f43011b = 15;

    /* renamed from: c */
    public static int f43012c = 5;

    private static boolean c(long j10) {
        long h10 = com.cv.lufick.common.helper.c.d().f().h("LAST_PREMIUM_REQUEST_DIALOG_SHOW_DATE_KEY", 0L);
        if (h10 == 0 && j10 == 0) {
            com.cv.lufick.common.helper.c.d().f().n("LAST_PREMIUM_REQUEST_DIALOG_SHOW_DATE_KEY", System.currentTimeMillis() - TimeUnit.DAYS.toMillis(f43010a - 1));
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long days = TimeUnit.MILLISECONDS.toDays(currentTimeMillis - h10);
        int i10 = f43010a;
        if (j10 >= f43012c) {
            i10 = f43011b;
        }
        if (days < i10) {
            return false;
        }
        com.cv.lufick.common.helper.c.d().f().n("LAST_PREMIUM_REQUEST_DIALOG_SHOW_DATE_KEY", currentTimeMillis);
        return true;
    }

    private static ArrayList<s4.p> d() {
        ArrayList<s4.p> arrayList = new ArrayList<>();
        arrayList.add(new s4.p(new PremiumDialogModal(R.drawable.ic_premium_svg, com.cv.lufick.common.helper.q3.e(R.string.premium_features), R.color.green_500)));
        arrayList.add(new s4.p(new PremiumDialogModal(R.drawable.ic_ads_svg, com.cv.lufick.common.helper.q3.e(R.string.remove_ads), R.color.blue_500)));
        arrayList.add(new s4.p(new PremiumDialogModal(R.drawable.ic_color_scheme_svg, com.cv.lufick.common.helper.q3.e(R.string.premium_theme), R.color.cyan_500)));
        arrayList.add(new s4.p(new PremiumDialogModal(R.drawable.ic_cloud_storage_svg, com.cv.lufick.common.helper.q3.e(R.string.upload_to_drive), R.color.teal_500)));
        arrayList.add(new s4.p(new PremiumDialogModal(R.drawable.ic_signature_svg, com.cv.lufick.common.helper.q3.e(R.string.original_signature), R.color.orange_500)));
        arrayList.add(new s4.p(new PremiumDialogModal(R.drawable.ic_customer_support_svg, com.cv.lufick.common.helper.q3.e(R.string.vip_support), R.color.purple_500)));
        return arrayList;
    }

    public static /* synthetic */ void f(androidx.appcompat.app.c cVar, Activity activity, View view) {
        cVar.dismiss();
        activity.startActivity(new Intent(activity, InAppActivity.class));
    }

    public static void g(Activity activity) {
        try {
            if (!com.cv.lufick.common.helper.c.d().f().d("INTERNAL_SHOW_PREMIUM_DIALOG_ALWAYS", false)) {
                if (l5.c.b()) {
                    return;
                }
                long h10 = com.cv.lufick.common.helper.c.d().f().h("PREMIUM_REQUEST_DIALOG_VISIBLE_COUNT_KEY", 0L);
                if (!c(h10)) {
                    return;
                }
                com.cv.lufick.common.helper.c.d().f().n("PREMIUM_REQUEST_DIALOG_VISIBLE_COUNT_KEY", h10 + 1);
            }
            View inflate = activity.getLayoutInflater().inflate(R.layout.inflate_premium_layout, (ViewGroup) null);
            RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.premium_dialog_recycler_view);
            ug.a aVar = new ug.a();
            aVar.C0(d());
            recyclerView.setAdapter(aVar);
            aVar.z0(false);
            aVar.p0(false);
            recyclerView.setLayoutManager(new LinearLayoutManager(activity, 0, false));
            CircularIndicatorHelper circularIndicatorHelper = (CircularIndicatorHelper) inflate.findViewById(R.id.indicator);
            circularIndicatorHelper.d(recyclerView);
            circularIndicatorHelper.setSelectedDotColor(com.cv.lufick.common.helper.q3.b(R.color.prem_orange_new));
            circularIndicatorHelper.setCurrentPosition(1);
            androidx.appcompat.app.c w10 = new bb.b(activity).v(inflate).d(false).w();
            ((IconicsImageView) inflate.findViewById(R.id.close_img)).setOnClickListener(new c8(w10));
            ((TextView) inflate.findViewById(R.id.premium_btn)).setOnClickListener(new d8(w10, activity));
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }
}
