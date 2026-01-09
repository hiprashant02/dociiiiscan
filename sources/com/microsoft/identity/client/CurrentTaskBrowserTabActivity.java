package com.microsoft.identity.client;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.Toast;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.internal.providers.oauth2.CurrentTaskBrowserAuthorizationFragment;
import com.microsoft.identity.common.internal.util.StringUtil;
import j1.a;
/* loaded from: classes4.dex */
public final class CurrentTaskBrowserTabActivity extends Activity {
    private static final int REDIRECT_RECEIVED_CODE = 2;
    private static final String TAG = "CurrentTaskBrowserTabActivity";
    private BroadcastReceiver mCloseBroadcastReceiver;

    /* renamed from: com.microsoft.identity.client.CurrentTaskBrowserTabActivity$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 extends BroadcastReceiver {
        final /* synthetic */ String val$methodTag;

        AnonymousClass1(String str) {
            this.val$methodTag = str;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
            if (r4.taskAffinity == null) goto L17;
         */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onReceive(android.content.Context r4, android.content.Intent r5) {
            /*
                r3 = this;
                com.microsoft.identity.client.CurrentTaskBrowserTabActivity r4 = com.microsoft.identity.client.CurrentTaskBrowserTabActivity.this
                android.content.Context r4 = r4.getApplicationContext()
                android.content.pm.PackageManager r4 = r4.getPackageManager()
                r5 = 0
                r0 = 0
                com.microsoft.identity.client.CurrentTaskBrowserTabActivity r1 = com.microsoft.identity.client.CurrentTaskBrowserTabActivity.this     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L23
                android.content.ComponentName r1 = r1.getComponentName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L23
                if (r1 == 0) goto L19
                android.content.pm.ActivityInfo r4 = r4.getActivityInfo(r1, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L23
                goto L1a
            L19:
                r4 = r5
            L1a:
                if (r4 == 0) goto L20
                java.lang.String r4 = r4.taskAffinity     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L23
                if (r4 != 0) goto L3f
            L20:
                r4 = 1
                r0 = r4
                goto L3f
            L23:
                java.lang.String r4 = r3.val$methodTag
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "Package name not found for: "
                r1.append(r2)
                com.microsoft.identity.client.CurrentTaskBrowserTabActivity r2 = com.microsoft.identity.client.CurrentTaskBrowserTabActivity.this
                android.content.ComponentName r2 = r2.getComponentName()
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                com.microsoft.identity.common.logging.Logger.warn(r4, r5, r1)
            L3f:
                com.microsoft.identity.client.CurrentTaskBrowserTabActivity r4 = com.microsoft.identity.client.CurrentTaskBrowserTabActivity.this
                r5 = 2
                r4.finishActivity(r5)
                if (r0 == 0) goto L4d
                com.microsoft.identity.client.CurrentTaskBrowserTabActivity r4 = com.microsoft.identity.client.CurrentTaskBrowserTabActivity.this
                r4.finishAndRemoveTask()
                goto L52
            L4d:
                com.microsoft.identity.client.CurrentTaskBrowserTabActivity r4 = com.microsoft.identity.client.CurrentTaskBrowserTabActivity.this
                r4.finish()
            L52:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.microsoft.identity.client.CurrentTaskBrowserTabActivity.AnonymousClass1.onReceive(android.content.Context, android.content.Intent):void");
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        String str = TAG + ":onActivityResult";
        if (i11 == 0) {
            a.b(this).d(new Intent(AuthenticationConstants.AuthorizationIntentAction.REDIRECT_RETURNED_ACTION));
            this.mCloseBroadcastReceiver = new AnonymousClass1(str);
            a.b(this).c(this.mCloseBroadcastReceiver, new IntentFilter(AuthenticationConstants.AuthorizationIntentAction.DESTROY_REDIRECT_RECEIVING_ACTIVITY_ACTION));
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String str = TAG + ":onCreate";
        String dataString = getIntent().getDataString();
        if (bundle == null && getIntent() != null && !StringUtil.isEmpty(getIntent().getDataString())) {
            Intent createCustomTabResponseIntent = CurrentTaskBrowserAuthorizationFragment.createCustomTabResponseIntent(this, dataString);
            if (createCustomTabResponseIntent != null) {
                startActivityForResult(createCustomTabResponseIntent, 2);
                return;
            }
            com.microsoft.identity.common.logging.Logger.warn(str, "Received NULL response intent. Unable to complete authorization.");
            Toast.makeText(getApplicationContext(), "Unable to complete authorization as there is no interactive call in progress. This can be due to closing the app while the authorization was in process.", 1).show();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        a.b(this).e(this.mCloseBroadcastReceiver);
        super.onDestroy();
    }
}
