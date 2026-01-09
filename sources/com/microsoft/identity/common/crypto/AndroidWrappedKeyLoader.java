package com.microsoft.identity.common.crypto;

import android.content.Context;
import android.security.KeyPairGeneratorSpec;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.internal.util.AndroidKeyStoreUtil;
import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.telemetry.ITelemetryCallback;
import com.microsoft.identity.common.java.util.CachedData;
import com.microsoft.identity.common.java.util.FileUtil;
import com.microsoft.identity.common.logging.Logger;
import java.io.File;
import java.math.BigInteger;
import java.security.KeyPair;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Calendar;
import java.util.Locale;
import javax.crypto.SecretKey;
import javax.security.auth.x500.X500Principal;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidWrappedKeyLoader extends AES256KeyLoader {
    static final String KEYSTORE_KEY_ALIAS = "KEYSTORE_KEY";
    static final String KEY_FILE_PATH = "adalks";
    static final int KEY_FILE_SIZE = 1024;
    public static final String KEY_IDENTIFIER = "A001";
    private static final String WRAP_ALGORITHM = "RSA/ECB/PKCS1Padding";
    private static final String WRAP_KEY_ALGORITHM = "RSA";
    private final String mAlias;
    private final Context mContext;
    private final CachedData<SecretKey> mKeyCache = new AnonymousClass1();
    private final ITelemetryCallback mTelemetryCallback;
    private static final String TAG = AndroidWrappedKeyLoader.class.getSimpleName() + "#";
    public static boolean sSkipKeyInvalidationCheck = false;

    /* renamed from: com.microsoft.identity.common.crypto.AndroidWrappedKeyLoader$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 extends CachedData<SecretKey> {
        AnonymousClass1() {
        }

        @Override // com.microsoft.identity.common.java.util.CachedData
        public SecretKey getData() {
            if (!AndroidWrappedKeyLoader.sSkipKeyInvalidationCheck && (!AndroidKeyStoreUtil.canLoadKey(AndroidWrappedKeyLoader.this.mAlias) || !AndroidWrappedKeyLoader.this.getKeyFile().exists())) {
                clear();
            }
            return (SecretKey) super.getData();
        }
    }

    public AndroidWrappedKeyLoader(@NonNull String str, @NonNull Context context, ITelemetryCallback iTelemetryCallback) {
        if (str != null) {
            if (context != null) {
                this.mAlias = str;
                this.mContext = context;
                this.mTelemetryCallback = iTelemetryCallback;
                return;
            }
            throw new NullPointerException("context is marked non-null but is null");
        }
        throw new NullPointerException("alias is marked non-null but is null");
    }

    private void deleteSecretKeyFromStorage() {
        AndroidKeyStoreUtil.deleteKey(this.mAlias);
        FileUtil.deleteFile(getKeyFile());
        this.mKeyCache.clear();
    }

    @NonNull
    private synchronized KeyPair generateKeyStoreKeyPair() {
        KeyPair generateKeyPair;
        String str = TAG + ":generateKeyStoreKeyPair";
        try {
            logFlowStart(str, AuthenticationConstants.TelemetryEvents.KEYSTORE_WRITE_START);
            generateKeyPair = AndroidKeyStoreUtil.generateKeyPair("RSA", getSpecForKeyStoreKey(this.mContext, this.mAlias));
            logFlowSuccess(str, AuthenticationConstants.TelemetryEvents.KEYSTORE_WRITE_END, "");
        } catch (ClientException e10) {
            logFlowError(str, AuthenticationConstants.TelemetryEvents.KEYSTORE_WRITE_END, e10.toString(), e10);
            throw e10;
        }
        return generateKeyPair;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File getKeyFile() {
        Context context = this.mContext;
        return new File(context.getDir(context.getPackageName(), 0), KEY_FILE_PATH);
    }

    private static AlgorithmParameterSpec getSpecForKeyStoreKey(@NonNull Context context, @NonNull String str) {
        if (context != null) {
            if (str != null) {
                String format = String.format(Locale.ROOT, "CN=%s, OU=%s", str, context.getPackageName());
                Calendar calendar = Calendar.getInstance();
                Calendar calendar2 = Calendar.getInstance();
                calendar2.add(1, 100);
                return new KeyPairGeneratorSpec.Builder(context).setAlias(str).setSubject(new X500Principal(format)).setSerialNumber(BigInteger.ONE).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
            }
            throw new NullPointerException("alias is marked non-null but is null");
        }
        throw new NullPointerException("context is marked non-null but is null");
    }

    private void logEvent(@NonNull String str, @NonNull String str2, boolean z10, @NonNull String str3) {
        if (str != null) {
            if (str2 != null) {
                if (str3 != null) {
                    Logger.verbose(str, str2 + ": " + str3);
                    ITelemetryCallback iTelemetryCallback = this.mTelemetryCallback;
                    if (iTelemetryCallback != null) {
                        iTelemetryCallback.logEvent(str2, Boolean.valueOf(z10), str3);
                        return;
                    }
                    return;
                }
                throw new NullPointerException("reason is marked non-null but is null");
            }
            throw new NullPointerException("operationName is marked non-null but is null");
        }
        throw new NullPointerException("methodTag is marked non-null but is null");
    }

    private void logFlowError(@NonNull String str, @NonNull String str2, @NonNull String str3, Exception exc) {
        if (str != null) {
            if (str2 != null) {
                if (str3 != null) {
                    Logger.error(str, str2 + " failed: " + str3, exc);
                    ITelemetryCallback iTelemetryCallback = this.mTelemetryCallback;
                    if (iTelemetryCallback != null) {
                        iTelemetryCallback.logEvent(str2, Boolean.TRUE, str3);
                        return;
                    }
                    return;
                }
                throw new NullPointerException("reason is marked non-null but is null");
            }
            throw new NullPointerException("operationName is marked non-null but is null");
        }
        throw new NullPointerException("methodTag is marked non-null but is null");
    }

    private void logFlowStart(@NonNull String str, @NonNull String str2) {
        if (str != null) {
            if (str2 != null) {
                Logger.verbose(str, str2 + " started.");
                ITelemetryCallback iTelemetryCallback = this.mTelemetryCallback;
                if (iTelemetryCallback != null) {
                    iTelemetryCallback.logEvent(str2, Boolean.FALSE, "");
                    return;
                }
                return;
            }
            throw new NullPointerException("operationName is marked non-null but is null");
        }
        throw new NullPointerException("methodTag is marked non-null but is null");
    }

    private void logFlowSuccess(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        if (str != null) {
            if (str2 != null) {
                if (str3 != null) {
                    Logger.verbose(str, str2 + " successfully finished: " + str3);
                    ITelemetryCallback iTelemetryCallback = this.mTelemetryCallback;
                    if (iTelemetryCallback != null) {
                        iTelemetryCallback.logEvent(str2, Boolean.FALSE, str3);
                        return;
                    }
                    return;
                }
                throw new NullPointerException("reason is marked non-null but is null");
            }
            throw new NullPointerException("operationName is marked non-null but is null");
        }
        throw new NullPointerException("methodTag is marked non-null but is null");
    }

    private synchronized KeyPair readKeyStoreKeyPair() {
        KeyPair readKey;
        String str = TAG + ":readKeyStoreKeyPair";
        try {
            logFlowStart(str, AuthenticationConstants.TelemetryEvents.KEYSTORE_READ_START);
            readKey = AndroidKeyStoreUtil.readKey(this.mAlias);
            if (readKey == null) {
                logFlowSuccess(str, AuthenticationConstants.TelemetryEvents.KEYSTORE_READ_END, "KeyStore is empty.");
            }
            logFlowSuccess(str, AuthenticationConstants.TelemetryEvents.KEYSTORE_READ_END, "KeyStore KeyPair is loaded.");
        } catch (ClientException e10) {
            logFlowError(str, AuthenticationConstants.TelemetryEvents.KEYSTORE_READ_END, e10.toString(), e10);
            throw e10;
        }
        return readKey;
    }

    private void saveSecretKeyToStorage(@NonNull SecretKey secretKey) {
        if (secretKey != null) {
            String str = TAG + ":saveSecretKeyToStorage";
            KeyPair readKeyStoreKeyPair = readKeyStoreKeyPair();
            if (readKeyStoreKeyPair == null) {
                Logger.info(str, "No existing keypair. Generating a new one.");
                readKeyStoreKeyPair = generateKeyStoreKeyPair();
            }
            FileUtil.writeDataToFile(AndroidKeyStoreUtil.wrap(secretKey, readKeyStoreKeyPair, "RSA/ECB/PKCS1Padding"), getKeyFile());
            return;
        }
        throw new NullPointerException("unencryptedKey is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.microsoft.identity.common.java.crypto.key.AbstractSecretKeyLoader
    public SecretKey generateRandomKey() {
        String str = TAG + ":generateRandomKey";
        SecretKey generateRandomKey = super.generateRandomKey();
        saveSecretKeyToStorage(generateRandomKey);
        logEvent(str, AuthenticationConstants.TelemetryEvents.KEY_CREATED, false, "New key is generated.");
        Logger.info(str, "New key is generated with thumbprint: " + KeyUtil.getKeyThumbPrint(generateRandomKey));
        return generateRandomKey;
    }

    @Override // com.microsoft.identity.common.java.crypto.key.AbstractSecretKeyLoader
    @NonNull
    public String getAlias() {
        return KEYSTORE_KEY_ALIAS;
    }

    @Override // com.microsoft.identity.common.java.crypto.key.AbstractSecretKeyLoader
    @NonNull
    public synchronized SecretKey getKey() {
        SecretKey data;
        data = this.mKeyCache.getData();
        if (data == null) {
            data = readSecretKeyFromStorage();
        }
        if (data == null) {
            data = generateRandomKey();
        }
        this.mKeyCache.setData(data);
        return data;
    }

    @NonNull
    CachedData<SecretKey> getKeyCache() {
        return this.mKeyCache;
    }

    @Override // com.microsoft.identity.common.java.crypto.key.AbstractSecretKeyLoader
    @NonNull
    public String getKeyTypeIdentifier() {
        return "A001";
    }

    SecretKey readSecretKeyFromStorage() {
        String str = TAG + ":readSecretKeyFromStorage";
        try {
            KeyPair readKeyStoreKeyPair = readKeyStoreKeyPair();
            if (readKeyStoreKeyPair == null) {
                Logger.info(str, "key does not exist in keystore");
                deleteSecretKeyFromStorage();
                return null;
            }
            byte[] readFromFile = FileUtil.readFromFile(getKeyFile(), 1024);
            if (readFromFile == null) {
                Logger.warn(str, "Key file is empty");
                FileUtil.deleteFile(getKeyFile());
                this.mKeyCache.clear();
                return null;
            }
            SecretKey unwrap = AndroidKeyStoreUtil.unwrap(readFromFile, getKeySpecAlgorithm(), readKeyStoreKeyPair, "RSA/ECB/PKCS1Padding");
            Logger.info(str, "New key is generated with thumbprint: " + KeyUtil.getKeyThumbPrint(unwrap));
            return unwrap;
        } catch (ClientException e10) {
            Logger.warn(str, "Error when loading key from Storage, wipe all existing key data ");
            deleteSecretKeyFromStorage();
            throw e10;
        }
    }
}
