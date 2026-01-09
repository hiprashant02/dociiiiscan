package g5;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.model.BreadCrumbModal;
import com.cv.lufick.common.db.CVDatabaseHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: BreadcrumbsHelper.java */
/* loaded from: classes2.dex */
public class p2 {

    /* renamed from: a  reason: collision with root package name */
    AppMainActivity f43298a;

    /* renamed from: b  reason: collision with root package name */
    View f43299b;

    /* renamed from: c  reason: collision with root package name */
    RecyclerView f43300c;

    /* renamed from: d  reason: collision with root package name */
    ArrayList<BreadCrumbModal> f43301d;

    /* renamed from: e  reason: collision with root package name */
    ug.a f43302e;

    public p2(AppMainActivity appMainActivity) {
        try {
            this.f43298a = appMainActivity;
            this.f43301d = new ArrayList<>();
            this.f43299b = appMainActivity.findViewById(R.id.breadcrumb_container);
            this.f43300c = (RecyclerView) appMainActivity.findViewById(R.id.breadcrumb_recyclerview);
            ug.a aVar = new ug.a();
            this.f43302e = aVar;
            this.f43300c.setAdapter(aVar);
            this.f43300c.setLayoutManager(new LinearLayoutManager(com.cv.lufick.common.helper.c.d(), 0, false));
            this.f43302e.q0(new o2(this, appMainActivity));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static boolean b() {
        return com.cv.lufick.common.helper.c.d().f().d("BREADCRUMB_IS_ENABLE_KEY", com.cv.lufick.common.helper.q3.a(R.bool.show_breadcrumb_visibility_dv).booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean c(AppMainActivity appMainActivity, View view, sg.c cVar, sg.l lVar, int i10) {
        if (com.cv.lufick.common.helper.w4.S0(this.f43301d, i10)) {
            appMainActivity.i0(this.f43301d.get(i10).bucketId, false);
        }
        return false;
    }

    private void d(long j10) {
        com.cv.lufick.common.model.e F1;
        this.f43301d.clear();
        this.f43302e.E0();
        while (j10 != 0 && (F1 = CVDatabaseHandler.c2().F1(j10)) != null) {
            this.f43301d.add(new BreadCrumbModal(F1.i(), F1.n()));
            j10 = F1.o();
        }
        Collections.reverse(this.f43301d);
        this.f43301d.add(0, new BreadCrumbModal(0L, com.cv.lufick.common.helper.q3.e(R.string.home)));
        List I0 = this.f43302e.I0();
        if (I0.size() > this.f43301d.size()) {
            this.f43302e.N0(this.f43301d.size(), I0.size() - this.f43301d.size());
        }
        List I02 = this.f43302e.I0();
        for (int i10 = 0; i10 < this.f43301d.size(); i10++) {
            BreadCrumbModal breadCrumbModal = this.f43301d.get(i10);
            if (i10 >= I02.size()) {
                this.f43302e.D0(breadCrumbModal);
            } else if (!breadCrumbModal.equals((com.mikepenz.fastadapter.items.a) I02.get(i10))) {
                this.f43302e.O0(i10, breadCrumbModal);
            }
        }
        f();
    }

    private void f() {
        try {
            List I0 = this.f43302e.I0();
            for (int i10 = 0; i10 < I0.size(); i10++) {
                if (I0.get(i10) instanceof BreadCrumbModal) {
                    BreadCrumbModal breadCrumbModal = (BreadCrumbModal) I0.get(i10);
                    boolean z10 = true;
                    if (i10 != I0.size() - 1) {
                        z10 = false;
                    }
                    if (breadCrumbModal.currentOpenBucket != z10) {
                        breadCrumbModal.currentOpenBucket = z10;
                        this.f43302e.notifyItemChanged(i10);
                    }
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void e(long j10) {
        int i10;
        try {
            if (b() && j10 != 0) {
                this.f43299b.setVisibility(0);
                if (i10 == 0) {
                    this.f43299b.setVisibility(8);
                    return;
                }
                this.f43299b.setVisibility(0);
                d(j10);
                this.f43300c.t1(this.f43301d.size() - 1);
                return;
            }
            this.f43299b.setVisibility(8);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
