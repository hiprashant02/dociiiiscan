package com.microsoft.services.msa;

import android.net.Uri;
import android.text.TextUtils;
import com.microsoft.identity.common.java.util.BrokerProtocolVersionUtil;
/* loaded from: classes4.dex */
enum Config {
    INSTANCE;
    
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private Uri apiUri = Uri.parse("https://apis.live.net/v5.0");
    private String apiVersion = BrokerProtocolVersionUtil.MSAL_TO_BROKER_PROTOCOL_COMPRESSION_CHANGES_MINIMUM_VERSION;

    Config() {
    }

    public Uri getApiUri() {
        return this.apiUri;
    }

    public String getApiVersion() {
        return this.apiVersion;
    }

    public void setApiUri(Uri uri) {
        this.apiUri = uri;
    }

    public void setApiVersion(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.apiVersion = str;
            return;
        }
        throw new AssertionError();
    }
}
