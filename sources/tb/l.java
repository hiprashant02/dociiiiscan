package tb;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.review.ReviewException;
import ub.t;
import ub.v;
/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes3.dex */
public final class l {

    /* renamed from: c  reason: collision with root package name */
    private static final ub.i f52986c = new ub.i("ReviewService");

    /* renamed from: a  reason: collision with root package name */
    t f52987a;

    /* renamed from: b  reason: collision with root package name */
    private final String f52988b;

    public l(Context context) {
        this.f52988b = context.getPackageName();
        if (v.a(context)) {
            this.f52987a = new t(context, f52986c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), h.f52979a, null, null);
        }
    }

    public final Task a() {
        ub.i iVar = f52986c;
        iVar.d("requestInAppReview (%s)", this.f52988b);
        if (this.f52987a == null) {
            iVar.b("Play Store app is either not installed or not the official version", new Object[0]);
            return Tasks.forException(new ReviewException(-1));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f52987a.p(new i(this, taskCompletionSource, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
