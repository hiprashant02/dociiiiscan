package g5;

import android.app.Activity;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.TimeUnit;
/* compiled from: InAppReviewHelper.java */
/* loaded from: classes2.dex */
public class k6 {

    /* renamed from: c */
    public static int f43200c = 3;

    /* renamed from: a */
    Activity f43201a;

    /* renamed from: b */
    tb.a f43202b;

    public k6(Activity activity) {
        this.f43201a = activity;
        d();
    }

    private tb.b c() {
        return tb.c.a(this.f43201a);
    }

    public /* synthetic */ void e(Task task) {
        if (task.isSuccessful()) {
            this.f43202b = (tb.a) task.getResult();
        }
    }

    public /* synthetic */ void f(Void r42) {
        com.cv.lufick.common.helper.c.d().f().n("IN_APP_REVIEW_DATE_KEY", System.currentTimeMillis());
        com.cv.lufick.common.helper.r2.j("Rating: launchReviewFlow() success ", 3);
        this.f43202b = null;
    }

    public void d() {
        try {
            if (TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - com.cv.lufick.common.helper.c.d().f().h("IN_APP_REVIEW_DATE_KEY", 0L)) >= 30) {
                c().a().addOnCompleteListener(new i6(this));
            }
        } catch (Throwable th2) {
            String h10 = o6.a.h(th2);
            com.cv.lufick.common.helper.w4.v("InAppReviewHelper init = " + h10);
        }
    }

    public void g() {
        if (this.f43202b == null) {
            return;
        }
        try {
            int f10 = com.cv.lufick.common.helper.c.d().f().f("IN_APP_REVIEW_DELAY_COUNT_KEY", 1);
            if (f10 <= f43200c) {
                com.cv.lufick.common.helper.c.d().f().l("IN_APP_REVIEW_DELAY_COUNT_KEY", f10 + 1);
            } else {
                c().b(this.f43201a, this.f43202b).addOnSuccessListener(new j6(this));
            }
        } catch (Throwable th2) {
            String h10 = o6.a.h(th2);
            com.cv.lufick.common.helper.w4.v("InAppReview RateNow = " + h10);
        }
    }
}
