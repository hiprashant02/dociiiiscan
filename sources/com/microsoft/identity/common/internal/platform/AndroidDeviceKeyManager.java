package com.microsoft.identity.common.internal.platform;

import android.security.keystore.KeyInfo;
import com.microsoft.identity.common.java.crypto.SecureHardwareState;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.platform.AbstractKeyStoreKeyManager;
import com.microsoft.identity.common.logging.Logger;
import java.security.KeyFactory;
import java.security.KeyStore;
import java.security.KeyStore.Entry;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.UnrecoverableEntryException;
import java.security.cert.Certificate;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidDeviceKeyManager<K extends KeyStore.Entry> extends AbstractKeyStoreKeyManager<K> {
    private static final String TAG = "AndroidDeviceKeyManager";

    /* loaded from: classes4.dex */
    public static class AndroidDeviceKeyManagerBuilder<K extends KeyStore.Entry> {
        private String keyAlias;
        private KeyStore keyStore;

        AndroidDeviceKeyManagerBuilder() {
        }

        public AndroidDeviceKeyManager<K> build() {
            return new AndroidDeviceKeyManager<>(this.keyStore, this.keyAlias);
        }

        public AndroidDeviceKeyManagerBuilder<K> keyAlias(@NonNull String str) {
            if (str != null) {
                this.keyAlias = str;
                return this;
            }
            throw new NullPointerException("keyAlias is marked non-null but is null");
        }

        public AndroidDeviceKeyManagerBuilder<K> keyStore(@NonNull KeyStore keyStore) {
            if (keyStore != null) {
                this.keyStore = keyStore;
                return this;
            }
            throw new NullPointerException("keyStore is marked non-null but is null");
        }

        public String toString() {
            return "AndroidDeviceKeyManager.AndroidDeviceKeyManagerBuilder(keyStore=" + this.keyStore + ", keyAlias=" + this.keyAlias + ")";
        }
    }

    public AndroidDeviceKeyManager(@NonNull KeyStore keyStore, @NonNull String str) {
        super(keyStore, str, null);
        if (keyStore != null) {
            if (str != null) {
                return;
            }
            throw new NullPointerException("keyAlias is marked non-null but is null");
        }
        throw new NullPointerException("keyStore is marked non-null but is null");
    }

    public static <K extends KeyStore.Entry> AndroidDeviceKeyManagerBuilder<K> builder() {
        return new AndroidDeviceKeyManagerBuilder<>();
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyStoreKeyManager
    public SecureHardwareState getSecureHardwareState() {
        String str;
        String str2 = TAG + ":getSecureHardwareState";
        try {
            try {
                K entry = getEntry();
                if (entry instanceof KeyStore.PrivateKeyEntry) {
                    try {
                        PrivateKey privateKey = ((KeyStore.PrivateKeyEntry) entry).getPrivateKey();
                        boolean isInsideSecureHardware = ((KeyInfo) KeyFactory.getInstance(privateKey.getAlgorithm(), this.mKeyStore.getProvider()).getKeySpec(privateKey, KeyInfo.class)).isInsideSecureHardware();
                        Logger.info(str2, "PrivateKey is secure hardware backed? " + isInsideSecureHardware);
                        if (isInsideSecureHardware) {
                            return SecureHardwareState.TRUE_UNATTESTED;
                        }
                        return SecureHardwareState.FALSE;
                    } catch (NoSuchAlgorithmException | InvalidKeySpecException e10) {
                        Logger.error(str2, "Failed to query secure hardware state.", e10);
                        return SecureHardwareState.UNKNOWN_QUERY_ERROR;
                    }
                } else if (entry instanceof KeyStore.SecretKeyEntry) {
                    try {
                        SecretKey secretKey = ((KeyStore.SecretKeyEntry) entry).getSecretKey();
                        boolean isInsideSecureHardware2 = ((KeyInfo) SecretKeyFactory.getInstance(secretKey.getAlgorithm(), this.mKeyStore.getProvider()).getKeySpec(secretKey, KeyInfo.class)).isInsideSecureHardware();
                        Logger.info(str2, "SecretKey is secure hardware backed? " + isInsideSecureHardware2);
                        if (isInsideSecureHardware2) {
                            return SecureHardwareState.TRUE_UNATTESTED;
                        }
                        return SecureHardwareState.FALSE;
                    } catch (NoSuchAlgorithmException | InvalidKeySpecException e11) {
                        Logger.error(str2, "Failed to query secure hardware state.", e11);
                        return SecureHardwareState.UNKNOWN_QUERY_ERROR;
                    }
                } else {
                    throw new ClientException("unknown_error", "Cannot handle entries of type " + entry.getClass().getCanonicalName());
                }
            } catch (NoSuchAlgorithmException e12) {
                e = e12;
                str = "no_such_algorithm";
                ClientException clientException = new ClientException(str, e.getMessage(), e);
                Logger.error(str2, str, e);
                throw clientException;
            }
        } catch (KeyStoreException e13) {
            e = e13;
            str = ClientException.KEYSTORE_NOT_INITIALIZED;
            ClientException clientException2 = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, str, e);
            throw clientException2;
        } catch (UnrecoverableEntryException e14) {
            e = e14;
            str = ClientException.INVALID_PROTECTION_PARAMS;
            ClientException clientException22 = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, str, e);
            throw clientException22;
        }
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyStoreKeyManager
    public void storeAsymmetricKey(@NonNull PrivateKey privateKey, @NonNull Certificate[] certificateArr) {
        if (privateKey != null) {
            if (certificateArr == null) {
                throw new NullPointerException("certChain is marked non-null but is null");
            }
            throw new UnsupportedOperationException("This is not currently supported");
        }
        throw new NullPointerException("privateKey is marked non-null but is null");
    }
}
