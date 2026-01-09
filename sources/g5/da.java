package g5;

import android.widget.LinearLayout;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.SuccessActivity;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: SuccessActivitySBHelper.java */
/* loaded from: classes2.dex */
public class da {

    /* renamed from: a  reason: collision with root package name */
    SuccessActivity f42985a;

    /* renamed from: b  reason: collision with root package name */
    LinearLayout f42986b;

    /* renamed from: c  reason: collision with root package name */
    LinearLayout f42987c;

    /* renamed from: d  reason: collision with root package name */
    ArrayList<r5.t> f42988d = new ArrayList<>();

    public da(SuccessActivity successActivity) {
        this.f42985a = successActivity;
        this.f42986b = (LinearLayout) successActivity.findViewById(R.id.serverBannerLayoutOne);
        this.f42987c = (LinearLayout) successActivity.findViewById(R.id.serverBannerLayoutTwo);
    }

    public void a() {
        this.f42988d.clear();
        e(this.f42986b, "SUCCESS_ACTIVITY_ANDROID_BANNER_ONE");
        e(this.f42987c, "SUCCESS_ACTIVITY_ANDROID_BANNER_TWO");
    }

    public void b() {
        a();
    }

    public void c() {
        try {
            Iterator<r5.t> it2 = this.f42988d.iterator();
            while (it2.hasNext()) {
                it2.next().onPause();
            }
        } catch (Exception unused) {
        }
    }

    public void d() {
        try {
            Iterator<r5.t> it2 = this.f42988d.iterator();
            while (it2.hasNext()) {
                it2.next().onResume();
            }
        } catch (Exception unused) {
        }
    }

    void e(LinearLayout linearLayout, String str) {
        boolean z10;
        r5.l lVar;
        if (linearLayout == null) {
            return;
        }
        try {
            if (this.f42985a.getResources().getConfiguration().orientation == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            r5.t.f51780j = z10;
            linearLayout.removeAllViews();
            try {
                lVar = (r5.l) new Gson().o(com.google.firebase.remoteconfig.a.j().l(str), r5.l.class);
            } catch (Exception unused) {
                lVar = new r5.l();
            }
            if (r5.t.O(lVar)) {
                r5.t tVar = new r5.t(this.f42985a, null, 0, lVar);
                this.f42988d.add(tVar);
                linearLayout.addView(tVar);
                return;
            }
            linearLayout.setVisibility(8);
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }
}
