package com.box.androidsdk.content.auth;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.box.sdk.android.R$id;
import com.box.sdk.android.R$layout;
/* loaded from: classes.dex */
public class BlockedIPErrorActivity extends Activity {

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BlockedIPErrorActivity.this.finish();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.blocked_ip_error);
        findViewById(R$id.f9457ok).setOnClickListener(new a());
    }
}
