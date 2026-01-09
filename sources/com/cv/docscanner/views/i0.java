package com.cv.docscanner.views;

import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.box.androidsdk.content.models.BoxFolder;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.ImageActivity;
import com.cv.lufick.cloudsystem.sync.CloudSyncWorker;
import com.cv.lufick.cloudsystem.sync.m0;
import com.cv.lufick.cloudsystem.sync.r0;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.helper.x3;
import com.google.android.material.card.MaterialCardView;
import g5.d7;
import g5.j8;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: SyncWarningUIHelper.java */
/* loaded from: classes2.dex */
public class i0 {

    /* renamed from: a  reason: collision with root package name */
    ImageActivity f12573a;

    /* renamed from: b  reason: collision with root package name */
    MaterialCardView f12574b;

    /* renamed from: c  reason: collision with root package name */
    TextView f12575c;

    /* renamed from: d  reason: collision with root package name */
    public j8 f12576d;

    public i0(ImageActivity imageActivity) {
        this.f12573a = imageActivity;
        this.f12576d = new j8(imageActivity);
        this.f12574b = (MaterialCardView) this.f12573a.findViewById(R.id.sync_warning_card);
        this.f12575c = (TextView) this.f12573a.findViewById(R.id.sync_warning_msg);
    }

    public static String a(com.cv.lufick.common.model.p pVar) {
        String str;
        if (pVar != null) {
            str = pVar.I().toString();
        } else {
            str = "";
        }
        return str + ("|hasIncompatibleIssue-" + r0.x()) + b();
    }

    private static String b() {
        try {
            String i10 = x3.i(com.cv.lufick.common.helper.c.d());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("|BASE_SCAN_PATHS-");
            sb2.append(x3.d().toString());
            String i11 = x3.i(com.cv.lufick.common.helper.c.d());
            sb2.append("|CURRENT_PATH_INFO-");
            sb2.append(i11);
            sb2.append("--Writable-");
            sb2.append(new File(i11).canWrite());
            sb2.append("|FIND_PATHS-");
            sb2.append(x3.c(i10).toString());
            sb2.append("|BASE_DIR_CREATE_LIST-");
            sb2.append(x3.h().toString());
            return sb2.toString();
        } catch (Exception e10) {
            o6.a.h(e10);
            return "";
        }
    }

    private static SpannableStringBuilder c(com.cv.lufick.common.model.q qVar, List<com.cv.lufick.common.model.p> list, AtomicBoolean atomicBoolean) {
        Iterator<com.cv.lufick.common.model.p> it2 = list.iterator();
        m0 m0Var = null;
        while (it2.hasNext()) {
            m0Var = LocalDatabase.I0().X0("image_items", it2.next().B() + "");
            if (m0Var != null && !m0Var.f13143c) {
                break;
            }
        }
        if (m0Var != null) {
            atomicBoolean.set(m0Var.f13143c);
        }
        return d7.a(qVar, d7.b(m0Var));
    }

    public void d() {
        try {
            if (this.f12574b.getVisibility() == 0) {
                this.f12574b.setVisibility(8);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void e(com.cv.lufick.common.model.q qVar, com.cv.lufick.common.model.p pVar, List<com.cv.lufick.common.model.p> list) {
        if (qVar == null) {
            return;
        }
        if (CloudSyncWorker.f13077c) {
            this.f12574b.setVisibility(0);
            this.f12575c.setText(R.string.files_sync_processing_msg);
        } else if (LocalDatabase.I0().a1(qVar.A())) {
            this.f12574b.setVisibility(0);
            this.f12575c.setText(R.string.files_last_sync_erro_msg);
        } else if (CVDatabaseHandler.c2().t2(BoxFolder.TYPE, qVar.A())) {
            this.f12574b.setVisibility(0);
            this.f12575c.setText(R.string.sync_old_deleted_warning);
        } else if (r0.E()) {
            if (r0.D()) {
                this.f12574b.setVisibility(0);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                this.f12575c.setText(c(qVar, list, atomicBoolean));
                o6.a.h(new Exception("Files missing error, IsFileExistsInServer:" + atomicBoolean + " | info-" + a(pVar)));
                return;
            }
            this.f12574b.setVisibility(0);
            this.f12575c.setText(R.string.files_last_sync_erro_msg);
        } else {
            this.f12574b.setVisibility(0);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            this.f12575c.setText(c(qVar, list, atomicBoolean2));
            o6.a.h(new Exception("Offline files missing error, IsFileExistsInServer:" + atomicBoolean2 + " | info-" + a(pVar)));
        }
    }
}
