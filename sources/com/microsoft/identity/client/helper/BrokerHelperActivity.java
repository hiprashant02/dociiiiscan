package com.microsoft.identity.client.helper;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import com.microsoft.identity.common.internal.broker.BrokerValidator;
import com.microsoft.identity.common.internal.broker.PackageHelper;
import com.microsoft.identity.msal.R;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
/* loaded from: classes4.dex */
public class BrokerHelperActivity extends Activity {
    private final String MANIFEST_TEMPLATE = "<activity android:name=\"com.microsoft.identity.client.BrowserTabActivity\">\n    <intent-filter>\n        <action android:name=\"android.intent.action.VIEW\" />\n        <category android:name=\"android.intent.category.DEFAULT\" />\n        <category android:name=\"android.intent.category.BROWSABLE\" />\n        <data\n            android:host=\"%s\"\n            android:path=\"/%s\"\n            android:scheme=\"msauth\" />\n    </intent-filter>\n</activity>";
    TextView mManifest;
    TextView mPackageName;
    TextView mRedirect;
    TextView mSignature;

    public static Intent createStartIntent(Context context) {
        return new Intent(context, BrokerHelperActivity.class);
    }

    private String getSignature(boolean z10) {
        String currentSignatureForPackage = new PackageHelper(getApplicationContext().getPackageManager()).getCurrentSignatureForPackage(getPackageName());
        if (z10) {
            try {
                return URLEncoder.encode(currentSignatureForPackage, "UTF-8");
            } catch (UnsupportedEncodingException e10) {
                Log.e("getSignature", "Character encoding UTF-8 is not supported.", e10);
                throw new RuntimeException("Unexpected: Unable to get the signature for this application package.");
            }
        }
        return currentSignatureForPackage;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.broker_helper);
        this.mPackageName = (TextView) findViewById(R.id.txtPackageName);
        this.mSignature = (TextView) findViewById(R.id.txtSignature);
        this.mRedirect = (TextView) findViewById(R.id.txtRedirect);
        this.mManifest = (TextView) findViewById(R.id.txtManifest);
        this.mSignature.append(getSignature(false));
        this.mRedirect.append(BrokerValidator.getBrokerRedirectUri(getApplicationContext(), getPackageName()));
        this.mManifest.append(String.format("<activity android:name=\"com.microsoft.identity.client.BrowserTabActivity\">\n    <intent-filter>\n        <action android:name=\"android.intent.action.VIEW\" />\n        <category android:name=\"android.intent.category.DEFAULT\" />\n        <category android:name=\"android.intent.category.BROWSABLE\" />\n        <data\n            android:host=\"%s\"\n            android:path=\"/%s\"\n            android:scheme=\"msauth\" />\n    </intent-filter>\n</activity>", getPackageName(), getSignature(false)));
        this.mPackageName.append(getPackageName());
    }
}
