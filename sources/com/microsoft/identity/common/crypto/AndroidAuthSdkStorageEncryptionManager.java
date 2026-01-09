package com.microsoft.identity.common.crypto;

import android.content.Context;
import com.microsoft.identity.common.adal.internal.AuthenticationSettings;
import com.microsoft.identity.common.java.crypto.StorageEncryptionManager;
import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import com.microsoft.identity.common.java.crypto.key.AbstractSecretKeyLoader;
import com.microsoft.identity.common.java.crypto.key.PredefinedKeyLoader;
import com.microsoft.identity.common.java.telemetry.ITelemetryCallback;
import com.microsoft.identity.common.logging.Logger;
import java.util.Collections;
import java.util.List;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidAuthSdkStorageEncryptionManager extends StorageEncryptionManager {
    static final String KEY_STORE_ALIAS = "AdalKey";
    private static final String TAG = "AndroidAuthSdkStorageEncryptionManager";
    private final AndroidWrappedKeyLoader mKeyStoreKeyLoader;
    private final PredefinedKeyLoader mPredefinedKeyLoader;

    public AndroidAuthSdkStorageEncryptionManager(@NonNull Context context, ITelemetryCallback iTelemetryCallback) {
        if (context != null) {
            AuthenticationSettings authenticationSettings = AuthenticationSettings.INSTANCE;
            if (authenticationSettings.getSecretKeyData() == null) {
                this.mPredefinedKeyLoader = null;
            } else {
                this.mPredefinedKeyLoader = new PredefinedKeyLoader("USER_DEFINED_KEY", authenticationSettings.getSecretKeyData());
            }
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
            String keyIdentifierFromCipherText = StorageEncryptionManager.getKeyIdentifierFromCipherText(bArr);
            if ("U001".equalsIgnoreCase(keyIdentifierFromCipherText)) {
                PredefinedKeyLoader predefinedKeyLoader = this.mPredefinedKeyLoader;
                if (predefinedKeyLoader != null) {
                    return Collections.singletonList(predefinedKeyLoader);
                }
                throw new IllegalStateException("Cipher Text is encrypted by USER_PROVIDED_KEY_IDENTIFIER, but mPredefinedKeyLoader is null.");
            } else if ("A001".equalsIgnoreCase(keyIdentifierFromCipherText)) {
                return Collections.singletonList(this.mKeyStoreKeyLoader);
            } else {
                Logger.warn(str, "Cannot find a matching key to decrypt the given blob");
                return Collections.emptyList();
            }
        }
        throw new NullPointerException("cipherText is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.StorageEncryptionManager
    @NonNull
    public AES256KeyLoader getKeyLoaderForEncryption() {
        PredefinedKeyLoader predefinedKeyLoader = this.mPredefinedKeyLoader;
        return predefinedKeyLoader != null ? predefinedKeyLoader : this.mKeyStoreKeyLoader;
    }
}
