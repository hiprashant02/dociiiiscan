package com.microsoft.identity.common.crypto;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.adal.internal.AuthenticationSettings;
import com.microsoft.identity.common.java.crypto.StorageEncryptionManager;
import com.microsoft.identity.common.java.crypto.key.AbstractSecretKeyLoader;
import com.microsoft.identity.common.java.crypto.key.PredefinedKeyLoader;
import com.microsoft.identity.common.java.telemetry.ITelemetryCallback;
import com.microsoft.identity.common.logging.Logger;
import java.util.ArrayList;
import java.util.List;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidBrokerStorageEncryptionManager extends StorageEncryptionManager {
    private static final String CURRENT_ACTIVE_BROKER_SHARED_PREF_KEY = "current_active_broker";
    static final String KEY_STORE_ALIAS = "AdalKey";
    private static final String TAG = "AndroidBrokerStorageEncryptionManager";
    protected final String LEGACY_AUTHENTICATOR_APP_KEY_ALIAS = "LEGACY_AUTHENTICATOR_APP_KEY";
    protected final String LEGACY_COMPANY_PORTAL_KEY_ALIAS = "LEGACY_COMPANY_PORTAL_KEY";
    private final Context mContext;
    private final AndroidWrappedKeyLoader mKeyStoreKeyLoader;
    private final PredefinedKeyLoader mLegacyAuthAppKeyLoader;
    private final PredefinedKeyLoader mLegacyCPKeyLoader;
    private final ITelemetryCallback mTelemetryCallback;

    public AndroidBrokerStorageEncryptionManager(@NonNull Context context, ITelemetryCallback iTelemetryCallback) {
        if (context != null) {
            this.mContext = context;
            this.mTelemetryCallback = iTelemetryCallback;
            AuthenticationSettings authenticationSettings = AuthenticationSettings.INSTANCE;
            this.mLegacyAuthAppKeyLoader = new PredefinedKeyLoader("LEGACY_AUTHENTICATOR_APP_KEY", authenticationSettings.getBrokerSecretKeys().get(AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_PACKAGE_NAME));
            this.mLegacyCPKeyLoader = new PredefinedKeyLoader("LEGACY_COMPANY_PORTAL_KEY", authenticationSettings.getBrokerSecretKeys().get(AuthenticationConstants.Broker.COMPANY_PORTAL_APP_PACKAGE_NAME));
            this.mKeyStoreKeyLoader = new AndroidWrappedKeyLoader(KEY_STORE_ALIAS, context, iTelemetryCallback);
            return;
        }
        throw new NullPointerException("context is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.StorageEncryptionManager
    @NonNull
    public List<AbstractSecretKeyLoader> getKeyLoaderForDecryption(@NonNull byte[] bArr) {
        if (bArr != null) {
            String str = TAG + ":getKeyLoaderForDecryption";
            String packageName = getPackageName();
            ArrayList arrayList = new ArrayList();
            if (StorageEncryptionManager.isEncryptedByThisKeyIdentifier(bArr, "U001")) {
                if (!AuthenticationConstants.Broker.COMPANY_PORTAL_APP_PACKAGE_NAME.equalsIgnoreCase(packageName) && !AuthenticationConstants.Broker.BROKER_HOST_APP_PACKAGE_NAME.equalsIgnoreCase(packageName)) {
                    if (AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_PACKAGE_NAME.equalsIgnoreCase(packageName)) {
                        arrayList.add(this.mLegacyAuthAppKeyLoader);
                        arrayList.add(this.mLegacyCPKeyLoader);
                        return arrayList;
                    }
                    Logger.warn(str, "Unexpected Broker package name. Cannot load key.");
                    throw new IllegalStateException("Unexpected Broker package name. Cannot load key.");
                }
                arrayList.add(this.mLegacyCPKeyLoader);
                arrayList.add(this.mLegacyAuthAppKeyLoader);
                return arrayList;
            } else if (StorageEncryptionManager.isEncryptedByThisKeyIdentifier(bArr, "A001")) {
                arrayList.add(this.mKeyStoreKeyLoader);
                return arrayList;
            } else {
                Logger.warn(str, "Cannot find a matching key to decrypt the given blob");
                return arrayList;
            }
        }
        throw new NullPointerException("cipherText is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.StorageEncryptionManager
    @NonNull
    public AbstractSecretKeyLoader getKeyLoaderForEncryption() {
        String packageName = getPackageName();
        if (AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_PACKAGE_NAME.equalsIgnoreCase(packageName)) {
            return this.mLegacyAuthAppKeyLoader;
        }
        if (!AuthenticationConstants.Broker.COMPANY_PORTAL_APP_PACKAGE_NAME.equalsIgnoreCase(packageName) && !AuthenticationConstants.Broker.BROKER_HOST_APP_PACKAGE_NAME.equalsIgnoreCase(packageName)) {
            throw new IllegalStateException("Matching encryption key not found, package name in use was " + packageName);
        }
        return this.mLegacyCPKeyLoader;
    }

    protected String getPackageName() {
        return this.mContext.getPackageName();
    }

    @Override // com.microsoft.identity.common.java.crypto.StorageEncryptionManager
    protected void handleDecryptionFailure(@NonNull String str, @NonNull Exception exc) {
        if (str != null) {
            if (exc != null) {
                String str2 = TAG + ":handleDecryptionFailure";
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.mContext);
                String string = defaultSharedPreferences.getString(CURRENT_ACTIVE_BROKER_SHARED_PREF_KEY, "");
                String packageName = this.mContext.getPackageName();
                if (!string.equalsIgnoreCase(packageName)) {
                    String str3 = "Decryption failed with key: " + str + " Active broker: " + packageName + " Exception: " + exc.toString();
                    Logger.info(str2, str3);
                    ITelemetryCallback iTelemetryCallback = this.mTelemetryCallback;
                    if (iTelemetryCallback != null) {
                        iTelemetryCallback.logEvent(AuthenticationConstants.TelemetryEvents.DECRYPTION_ERROR, Boolean.TRUE, str3);
                    }
                    defaultSharedPreferences.edit().putString(CURRENT_ACTIVE_BROKER_SHARED_PREF_KEY, packageName).apply();
                    return;
                }
                return;
            }
            throw new NullPointerException("exception is marked non-null but is null");
        }
        throw new NullPointerException("keyAlias is marked non-null but is null");
    }
}
