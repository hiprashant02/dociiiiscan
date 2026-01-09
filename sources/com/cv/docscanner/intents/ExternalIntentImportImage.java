package com.cv.docscanner.intents;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.docscanner.intents.SavePathDialogFragment;
import com.cv.docscanner.intents.b;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.h0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.y0;
import com.cv.lufick.common.misc.r0;
import com.cv.lufick.common.misc.u;
import com.cv.lufick.common.model.c;
import com.cv.lufick.common.model.q;
import g5.g6;
import h5.d;
import h5.e;
import java.util.ArrayList;
/* loaded from: classes2.dex */
public class ExternalIntentImportImage extends b implements e {

    /* renamed from: a */
    Intent f12182a;

    /* renamed from: b */
    String f12183b;

    /* renamed from: c */
    q f12184c;

    /* renamed from: d */
    com.cv.lufick.common.model.e f12185d;

    /* loaded from: classes2.dex */
    public class a implements b.InterfaceC0274b {
        a() {
            ExternalIntentImportImage.this = r1;
        }

        @Override // com.cv.docscanner.intents.b.InterfaceC0274b
        public void a(b.a aVar) {
            if (ExternalIntentImportImage.this.isDestroyed()) {
                return;
            }
            ArrayList<Uri> arrayList = aVar.f12219a;
            String a10 = aVar.a();
            if (arrayList != null && !arrayList.isEmpty()) {
                if (!TextUtils.isEmpty(a10)) {
                    Toast.makeText(ExternalIntentImportImage.this, a10, 1).show();
                }
                if (!y0.g(ExternalIntentImportImage.this.f12184c)) {
                    ExternalIntentImportImage.this.b0(arrayList);
                    return;
                }
                ExternalIntentImportImage externalIntentImportImage = ExternalIntentImportImage.this;
                h0.k(externalIntentImportImage, arrayList, externalIntentImportImage.f12184c);
                return;
            }
            ExternalIntentImportImage externalIntentImportImage2 = ExternalIntentImportImage.this;
            externalIntentImportImage2.Y(externalIntentImportImage2, a10);
        }

        @Override // com.cv.docscanner.intents.b.InterfaceC0274b
        public void onError(Exception exc) {
            if (ExternalIntentImportImage.this.isDestroyed()) {
                return;
            }
            Toast.makeText(ExternalIntentImportImage.this, o6.a.h(exc), 1).show();
            ExternalIntentImportImage.this.finish();
        }
    }

    public void b0(ArrayList<Uri> arrayList) {
        if (S(this.f12183b)) {
            if (arrayList != null) {
                try {
                    if (!arrayList.isEmpty()) {
                        c c10 = g6.c(arrayList, false, "ExternalIntentImportImage");
                        q qVar = this.f12184c;
                        if (qVar != null) {
                            c10.i(qVar);
                        }
                        com.cv.lufick.common.model.e eVar = this.f12185d;
                        if (eVar != null) {
                            c10.h(eVar);
                        }
                        g6.d(this, c10, new d(this));
                        return;
                    }
                } catch (Throwable th2) {
                    o6.a.h(th2);
                    X(this);
                    return;
                }
            }
            X(this);
            return;
        }
        X(this);
    }

    public /* synthetic */ void c0(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            g6.h(this, arrayList);
            to.c.d().p(new r0());
            to.c.d().p(new u());
            com.cv.lufick.common.helper.c.d().f().k("EXTERNAL_INTENT_BACK_ACTIVITY", true);
            finish();
            return;
        }
        X(this);
    }

    private void e0() {
        b.R(this, this.f12182a, new a());
    }

    @Override // h5.e
    public void B(long j10, boolean z10, boolean z11, boolean z12) {
        this.f12185d = CVDatabaseHandler.c2().F1(j10);
        e0();
    }

    public void d0() {
        SavePathDialogFragment savePathDialogFragment = new SavePathDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("ENABLE_DOCS", SavePathDialogFragment.EnableDocs.IMAGE_AND_PDF_ENABLE.name());
        bundle.putString("DISABLED_CLICK_MSG", q3.e(R.string.can_not_save_here));
        savePathDialogFragment.setArguments(bundle);
        savePathDialogFragment.show(getSupportFragmentManager().q(), "ExternalIntentPdfToImage");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // h5.e
    public void onCancel() {
        finish();
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.pes_activity_permisson);
        Intent intent = getIntent();
        this.f12182a = intent;
        if (intent == null) {
            finish();
            return;
        }
        this.f12183b = intent.getAction();
        if (T(this.f12182a)) {
            return;
        }
        d0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // h5.e
    public void r(q qVar, boolean z10, boolean z11, boolean z12) {
        if (qVar != null) {
            this.f12184c = qVar;
            e0();
        }
    }
}
