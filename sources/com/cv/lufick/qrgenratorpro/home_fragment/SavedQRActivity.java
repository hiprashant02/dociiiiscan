package com.cv.lufick.qrgenratorpro.home_fragment;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.f0;
import com.cv.docscanner.R;
import com.cv.lufick.qrgenratorpro.history_fragment.HistoryFragment;
/* loaded from: classes2.dex */
public class SavedQRActivity extends com.cv.lufick.common.activity.b {
    Toolbar toolbar;

    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_saved_qr);
        Toolbar toolbar = (Toolbar) findViewById(R.id.my_qr_toolbar);
        this.toolbar = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().s(true);
        this.toolbar.setNavigationOnClickListener(new f(this));
        this.toolbar.setTitle("My QR Code");
        f0 q10 = getSupportFragmentManager().q();
        q10.b(R.id.history_screen, new HistoryFragment());
        q10.i();
    }
}
