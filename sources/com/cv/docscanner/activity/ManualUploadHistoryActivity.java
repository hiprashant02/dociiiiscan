package com.cv.docscanner.activity;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import androidx.work.f;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.model.ManualUploadHistoryViewModal;
import com.cv.lufick.cloudsystem.sync.CloudSyncWorker;
import com.cv.lufick.cloudsystem.sync.l0;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.enums.UploadStatusEnum;
import com.cv.lufick.common.helper.d0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.v;
import com.cv.lufick.common.model.i;
import com.cv.lufick.common.model.t;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m2.e;
import org.greenrobot.eventbus.ThreadMode;
import r4.k1;
import r4.l1;
import r4.m1;
import r4.n1;
import r4.o1;
import r4.p1;
import r4.q1;
import to.l;
/* loaded from: classes.dex */
public class ManualUploadHistoryActivity extends com.cv.lufick.common.activity.b {

    /* renamed from: j */
    public static String f11219j = "UPLOAD_HISTORY_DIALOG_INFORMATION_KEY";

    /* renamed from: a */
    Toolbar f11220a;

    /* renamed from: b */
    RecyclerView f11221b;

    /* renamed from: c */
    Activity f11222c;

    /* renamed from: d */
    ug.a<com.mikepenz.fastadapter.items.a> f11223d;

    /* renamed from: e */
    ProgressBar f11224e;

    /* renamed from: f */
    LinearLayout f11225f;

    /* renamed from: g */
    boolean f11226g = false;

    /* renamed from: h */
    boolean f11227h = true;

    /* renamed from: i */
    boolean f11228i = true;

    private void T() {
        e.d(new p1(LocalDatabase.I0().i0())).g(new q1(this, w4.B1(this.f11222c)), e.f48664k);
    }

    private ArrayList<com.mikepenz.fastadapter.items.a> U() {
        ArrayList<t> i02 = LocalDatabase.I0().i0();
        List<i> a12 = CVDatabaseHandler.c2().a1();
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList<>();
        Iterator<t> it2 = i02.iterator();
        while (it2.hasNext()) {
            arrayList.add(new ManualUploadHistoryViewModal(it2.next(), a12));
        }
        return arrayList;
    }

    private int V(long j10) {
        if (j10 > 0) {
            List<com.mikepenz.fastadapter.items.a> I0 = this.f11223d.I0();
            for (int i10 = 0; i10 < I0.size(); i10++) {
                com.mikepenz.fastadapter.items.a aVar = I0.get(i10);
                if ((aVar instanceof ManualUploadHistoryViewModal) && ((ManualUploadHistoryViewModal) aVar).manualCloudUpload.f13983a == j10) {
                    return i10;
                }
            }
            return -1;
        }
        return -1;
    }

    private UploadStatusEnum W(String str) {
        try {
            return UploadStatusEnum.valueOf(str);
        } catch (Exception unused) {
            return UploadStatusEnum.WAITING;
        }
    }

    private void X(Bundle bundle) {
        if (bundle != null) {
            this.f11226g = bundle.getBoolean("SHOW_INFO_DIALOG", false);
        } else if (getIntent() != null) {
            this.f11226g = getIntent().getBooleanExtra("SHOW_INFO_DIALOG", false);
        }
    }

    public static /* synthetic */ Object Y(ArrayList arrayList) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            t tVar = (t) arrayList.get(i10);
            UploadStatusEnum uploadStatusEnum = tVar.f13989g;
            if (uploadStatusEnum == UploadStatusEnum.COMPLETE || uploadStatusEnum == UploadStatusEnum.FAILED || uploadStatusEnum == UploadStatusEnum.WAITING) {
                LocalDatabase.I0().x(tVar.f13983a);
                if (!TextUtils.isEmpty(tVar.f13986d)) {
                    File file = new File(tVar.f13986d);
                    if (file.exists()) {
                        file.delete();
                    }
                }
            }
        }
        return null;
    }

    public /* synthetic */ Object Z(MaterialDialog materialDialog, e eVar) {
        w4.k(materialDialog);
        if (eVar.m()) {
            Toast.makeText(this.f11222c, o6.a.h(eVar.i()), 0).show();
        }
        g0();
        p0();
        return null;
    }

    public /* synthetic */ void a0(List list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    f a10 = ((WorkInfo) list.get(0)).a();
                    int h10 = a10.h("MANUAL_AUTO_CLOUD_PROGRESS_MAX", 0);
                    int h11 = a10.h("MANUAL_AUTO_CLOUD_PROGRESS", 0);
                    String k10 = a10.k("MANUAL_AUTO_CLOUD_PROGRESS_MSG");
                    long j10 = a10.j("MANUAL_AUTO_UPLOAD_CLOUD_ID", 0L);
                    if (((WorkInfo) list.get(0)).b() == WorkInfo.State.RUNNING) {
                        k0(h10, h11, true);
                        m0();
                        f0(j10, W(k10));
                    } else {
                        k0(h10, h11, false);
                        g0();
                    }
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public /* synthetic */ void b0(MaterialDialog materialDialog, DialogAction dialogAction) {
        materialDialog.dismiss();
        T();
    }

    public /* synthetic */ void d0(MaterialDialog materialDialog, DialogAction dialogAction) {
        w4.G0().k(f11219j, materialDialog.s());
        materialDialog.dismiss();
        finish();
    }

    public /* synthetic */ void e0(View view) {
        q0();
    }

    private void f0(long j10, UploadStatusEnum uploadStatusEnum) {
        try {
            int V = V(j10);
            if (V >= 0) {
                com.mikepenz.fastadapter.items.a G0 = this.f11223d.G0(V);
                if (G0 instanceof ManualUploadHistoryViewModal) {
                    ((ManualUploadHistoryViewModal) G0).manualCloudUpload.f13989g = uploadStatusEnum;
                    this.f11223d.U(V);
                    if (this.f11228i) {
                        this.f11228i = false;
                        this.f11221b.C1(V);
                    }
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void g0() {
        this.f11223d.E0();
        this.f11223d.C0(U());
    }

    private void h0() {
        this.f11222c = this;
        this.f11221b = (RecyclerView) findViewById(R.id.recycler_view);
        this.f11225f = (LinearLayout) findViewById(R.id.upload_cloud_empty_view);
        this.f11220a = (Toolbar) findViewById(R.id.toolbar);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.progress_infinite);
        this.f11224e = progressBar;
        progressBar.setIndeterminate(true);
        this.f11224e.setVisibility(8);
    }

    private void i0() {
        ug.a<com.mikepenz.fastadapter.items.a> aVar = new ug.a<>();
        this.f11223d = aVar;
        aVar.C0(U());
        this.f11221b.setAdapter(this.f11223d);
        this.f11221b.setLayoutManager(new LinearLayoutManager(com.cv.lufick.common.helper.c.d(), 1, false));
        this.f11223d.y0(true);
    }

    private void l0() {
        try {
            this.f11220a.setTitle(R.string.upload_history);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void m0() {
        if (CloudSyncWorker.f13077c && this.f11227h) {
            Toast.makeText(this.f11222c, q3.e(R.string.waiting_for_cloud_sync_to_finish), 1).show();
            this.f11227h = false;
        }
    }

    private void n0() {
        new MaterialDialog.e(this.f11222c).T(q3.e(R.string.confirmation)).m(q3.e(R.string.clear_histor_confirm)).f(false).M(q3.e(R.string.action_clear)).K(new m1(this)).F(q3.e(R.string.cancel)).I(new n1()).P();
    }

    private void p0() {
        if (U().size() == 0) {
            this.f11225f.setVisibility(0);
            this.f11221b.setVisibility(8);
            return;
        }
        this.f11225f.setVisibility(8);
        this.f11221b.setVisibility(0);
    }

    private void q0() {
        if (this.f11226g && !o0()) {
            new MaterialDialog.e(this.f11222c).T(q3.e(R.string.information)).m(q3.e(R.string.you_can_access_upload_history_from_cloud_sync_setting)).f(true).M(q3.e(R.string.f11025ok)).K(new k1(this)).h(q3.e(R.string.dont_show_this_dialog_again), o0(), null).P();
        } else {
            finish();
        }
    }

    private void r0() {
        this.f11220a.setTitle("");
        setSupportActionBar(this.f11220a);
        getSupportActionBar().s(true);
        l0();
        this.f11220a.setNavigationOnClickListener(new l1(this));
    }

    public void j0() {
        try {
            WorkManager.h(com.cv.lufick.common.helper.c.d()).i("MANUAL_CLOUD_UPLOAD_WORKER_ID").i(this, new o1(this));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void k0(int i10, int i11, boolean z10) {
        try {
            ProgressBar progressBar = this.f11224e;
            if (progressBar != null) {
                if (i10 > 0 && i11 > 0) {
                    progressBar.setIndeterminate(false);
                    this.f11224e.setMax(i10);
                    this.f11224e.setProgress(i11);
                } else {
                    progressBar.setIndeterminate(true);
                }
                if (z10) {
                    this.f11224e.setVisibility(0);
                } else {
                    this.f11224e.setVisibility(8);
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public boolean o0() {
        return w4.G0().d(f11219j, false);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        q0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_cloud_history);
        h0();
        r0();
        X(bundle);
        p0();
        i0();
        j0();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ih.b.a(getMenuInflater(), this, R.menu.auto_upload_history_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(v vVar) {
        to.c.d().u(vVar);
        l0.l(vVar.f13756a, this, vVar.f13757b);
        g0();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.sync_menu) {
            d0.e();
            return true;
        } else if (itemId == R.id.clear_menu) {
            n0();
            return true;
        } else {
            return super.onOptionsItemSelected(menuItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("SHOW_INFO_DIALOG", this.f11226g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        super.onStart();
        to.c.d().r(this);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStop() {
        super.onStop();
        to.c.d().w(this);
    }
}
