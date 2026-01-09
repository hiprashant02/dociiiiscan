package com.microsoft.identity.common.adal.internal;

import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.adal.internal.util.StringExtensions;
import com.microsoft.identity.common.logging.Logger;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes4.dex */
public enum AuthenticationSettings {
    INSTANCE;
    
    private static final int DEFAULT_EXPIRATION_BUFFER = 300;
    private static final int DEFAULT_READ_CONNECT_TIMEOUT = 30000;
    private static final int SECRET_RAW_KEY_LENGTH = 32;
    private static final String TAG = AuthenticationSettings.class.getSimpleName();
    private String mActivityPackageName;
    private String mSharedPrefPackageName;
    private final Map<String, byte[]> mBrokerSecretKeys = new HashMap(2);
    private AtomicReference<byte[]> mSecretKeyData = new AtomicReference<>();
    private String mBrokerPackageName = AuthenticationConstants.Broker.COMPANY_PORTAL_APP_PACKAGE_NAME;
    private String mBrokerSignature = AuthenticationConstants.Broker.COMPANY_PORTAL_APP_RELEASE_SIGNATURE;
    private boolean mEnableHardwareAcceleration = true;
    private boolean mUseBroker = false;
    private int mExpirationBuffer = 300;
    private int mConnectTimeOut = 30000;
    private int mReadTimeOut = 30000;
    private boolean mIgnoreKeyLoaderNotFoundError = false;

    AuthenticationSettings() {
    }

    public void clearBrokerSecretKeys() {
        this.mBrokerSecretKeys.clear();
    }

    public void clearLegacySecretKeyConfiguration() {
        Logger.info(TAG + ":clearLegacySecretKeyConfiguration", "Clearing legacy secret key configuration.");
        this.mBrokerSecretKeys.clear();
        this.mSecretKeyData.set(null);
    }

    public void clearSecretKeysForTestCases() {
        clearLegacySecretKeyConfiguration();
    }

    public String getActivityPackageName() {
        return this.mActivityPackageName;
    }

    public String getBrokerPackageName() {
        return this.mBrokerPackageName;
    }

    public Map<String, byte[]> getBrokerSecretKeys() {
        return Collections.unmodifiableMap(this.mBrokerSecretKeys);
    }

    public String getBrokerSignature() {
        return this.mBrokerSignature;
    }

    public int getConnectTimeOut() {
        return this.mConnectTimeOut;
    }

    public boolean getDisableWebViewHardwareAcceleration() {
        return this.mEnableHardwareAcceleration;
    }

    public int getExpirationBuffer() {
        return this.mExpirationBuffer;
    }

    public int getReadTimeOut() {
        return this.mReadTimeOut;
    }

    public byte[] getSecretKeyData() {
        return this.mSecretKeyData.get();
    }

    public String getSharedPrefPackageName() {
        return this.mSharedPrefPackageName;
    }

    @Deprecated
    public boolean getSkipBroker() {
        return !this.mUseBroker;
    }

    public boolean getUseBroker() {
        return this.mUseBroker;
    }

    public void setActivityPackageName(String str) {
        if (!StringExtensions.isNullOrBlank(str)) {
            this.mActivityPackageName = str;
            return;
        }
        throw new IllegalArgumentException("activityPackageName cannot be empty or null");
    }

    public void setBrokerPackageName(String str) {
        if (!StringExtensions.isNullOrBlank(str)) {
            this.mBrokerPackageName = str;
            return;
        }
        throw new IllegalArgumentException("packageName cannot be empty or null");
    }

    public void setBrokerSecretKeys(Map<String, byte[]> map) {
        if (map != null) {
            if (map.size() == 2) {
                for (Map.Entry<String, byte[]> entry : map.entrySet()) {
                    if (entry.getValue() != null && entry.getValue().length == 32) {
                        this.mBrokerSecretKeys.put(entry.getKey(), entry.getValue());
                    } else {
                        throw new IllegalArgumentException("Passed in raw key is null or length is not as expected. ");
                    }
                }
                return;
            }
            throw new IllegalArgumentException("Expect two keys are passed in.");
        }
        throw new IllegalArgumentException("The passed in secret key map is null.");
    }

    public void setBrokerSignature(String str) {
        if (!StringExtensions.isNullOrBlank(str)) {
            this.mBrokerSignature = str;
            return;
        }
        throw new IllegalArgumentException("brokerSignature cannot be empty or null");
    }

    public void setConnectTimeOut(int i10) {
        if (i10 >= 0) {
            this.mConnectTimeOut = i10;
            return;
        }
        throw new IllegalArgumentException("Invalid timeOutMillis");
    }

    public void setDisableWebViewHardwareAcceleration(boolean z10) {
        this.mEnableHardwareAcceleration = z10;
    }

    public void setExpirationBuffer(int i10) {
        this.mExpirationBuffer = i10;
    }

    public void setIgnoreKeyLoaderNotFoundError(boolean z10) {
        this.mIgnoreKeyLoaderNotFoundError = z10;
    }

    public void setReadTimeOut(int i10) {
        if (i10 >= 0) {
            this.mReadTimeOut = i10;
            return;
        }
        throw new IllegalArgumentException("Invalid timeOutMillis");
    }

    public void setSecretKey(byte[] bArr) {
        String str = TAG + ":setSecretKey";
        if (bArr != null && bArr.length == 32) {
            Logger.warn(str, "You're using setSecretKey in a version of android that supports keyStore functionality.  Consider not doing this, as it only exists for devices with an SDK lower than 18");
            this.mSecretKeyData.set(bArr);
            return;
        }
        throw new IllegalArgumentException("rawKey");
    }

    public void setSharedPrefPackageName(String str) {
        this.mSharedPrefPackageName = str;
    }

    @Deprecated
    public void setSkipBroker(boolean z10) {
        this.mUseBroker = !z10;
    }

    public void setUseBroker(boolean z10) {
        this.mUseBroker = z10;
    }

    public boolean shouldIgnoreKeyLoaderNotFoundError() {
        return this.mIgnoreKeyLoaderNotFoundError;
    }
}
