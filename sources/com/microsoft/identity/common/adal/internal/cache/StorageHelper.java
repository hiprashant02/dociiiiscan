package com.microsoft.identity.common.adal.internal.cache;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.security.KeyPairGeneratorSpec;
import android.util.Base64;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.adal.internal.AuthenticationSettings;
import com.microsoft.identity.common.adal.internal.util.StringExtensions;
import com.microsoft.identity.common.internal.util.ProcessUtil;
import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import com.microsoft.identity.common.java.platform.AbstractDevicePopManager;
import com.microsoft.identity.common.java.telemetry.ITelemetryCallback;
import com.microsoft.identity.common.java.util.ported.DateUtilities;
import com.microsoft.identity.common.logging.Logger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.DigestException;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;
@Deprecated
/* loaded from: classes4.dex */
public class StorageHelper implements IStorageHelper {
    private static final String ADALKS = "adalks";
    private static final String ANDROID_KEY_STORE = "AndroidKeyStore";
    private static final String CIPHER_ALGORITHM = "AES/CBC/PKCS5Padding";
    private static final String CURRENT_ACTIVE_BROKER = "current_active_broker";
    public static final int DATA_KEY_LENGTH = 16;
    private static final String ENCODE_VERSION = "E1";
    private static final String HMAC_ALGORITHM = "HmacSHA256";
    private static final String HMAC_KEY_HASH_ALGORITHM = "SHA256";
    public static final int HMAC_LENGTH = 32;
    private static final String KEYSPEC_ALGORITHM = "AES";
    private static final int KEY_FILE_SIZE = 1024;
    private static final int KEY_SIZE = 256;
    private static final String KEY_STORE_CERT_ALIAS = "AdalKey";
    private static final int KEY_VERSION_BLOB_LENGTH = 4;
    private static final String TAG = "StorageHelper";
    public static final String VERSION_ANDROID_KEY_STORE = "A001";
    public static final String VERSION_USER_DEFINED = "U001";
    private static final String WRAP_ALGORITHM = "RSA/ECB/PKCS1Padding";
    public static final boolean sShouldEncryptWithKeyStoreKey = false;
    private String mBlobVersion;
    private SecretKey mCachedKeyStoreEncryptedKey;
    private final Context mContext;
    private SecretKey mEncryptionHMACKey;
    private SecretKey mEncryptionKey;
    private KeyPair mKeyPair;
    private final SecureRandom mRandom;
    private ITelemetryCallback mTelemetryCallback;
    public static final AtomicReference<String> LAST_KNOWN_THUMBPRINT = new AtomicReference<>("");
    private static final AtomicBoolean FIRST_TIME = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.adal.internal.cache.StorageHelper$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$microsoft$identity$common$adal$internal$cache$StorageHelper$KeyType;

        static {
            int[] iArr = new int[KeyType.values().length];
            $SwitchMap$com$microsoft$identity$common$adal$internal$cache$StorageHelper$KeyType = iArr;
            try {
                iArr[KeyType.LEGACY_AUTHENTICATOR_APP_KEY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$adal$internal$cache$StorageHelper$KeyType[KeyType.LEGACY_COMPANY_PORTAL_KEY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$adal$internal$cache$StorageHelper$KeyType[KeyType.ADAL_USER_DEFINED_KEY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$adal$internal$cache$StorageHelper$KeyType[KeyType.KEYSTORE_ENCRYPTED_KEY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public enum EncryptionType {
        USER_DEFINED,
        ANDROID_KEY_STORE,
        UNENCRYPTED
    }

    /* loaded from: classes4.dex */
    public enum KeyType {
        LEGACY_AUTHENTICATOR_APP_KEY,
        LEGACY_COMPANY_PORTAL_KEY,
        ADAL_USER_DEFINED_KEY,
        KEYSTORE_ENCRYPTED_KEY
    }

    public StorageHelper(Context context) {
        this(context, null);
    }

    public static synchronized void applyKeyStoreLocaleWorkarounds(Locale locale) {
        synchronized (StorageHelper.class) {
        }
    }

    private void assertHMac(byte[] bArr, int i10, int i11, byte[] bArr2) {
        if (bArr2.length == i11 - i10) {
            byte b10 = 0;
            for (int i12 = i10; i12 < i11; i12++) {
                b10 = (byte) (b10 | (bArr2[i12 - i10] ^ bArr[i12]));
            }
            if (b10 == 0) {
                return;
            }
            throw new DigestException();
        }
        throw new IllegalArgumentException("Unexpected HMAC length");
    }

    private String decryptWithSecretKey(byte[] bArr, SecretKey secretKey) {
        SecretKey hMacKey = getHMacKey(secretKey);
        int length = (bArr.length - 16) - 32;
        int length2 = bArr.length - 32;
        int i10 = length - 4;
        if (length >= 0 && length2 >= 0 && i10 >= 0) {
            Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(hMacKey);
            mac.update(bArr, 0, length2);
            byte[] doFinal = mac.doFinal();
            logIfKeyHasChanged(hMacKey);
            assertHMac(bArr, length2, bArr.length, doFinal);
            cipher.init(2, secretKey, new IvParameterSpec(bArr, length, 16));
            return new String(cipher.doFinal(bArr, 4, i10), AuthenticationConstants.CHARSET_UTF8);
        }
        throw new IOException("Invalid byte array input for decryption.");
    }

    private void emitDecryptionFailureTelemetryIfNeeded(KeyType keyType, Exception exc) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.mContext);
        String string = defaultSharedPreferences.getString(CURRENT_ACTIVE_BROKER, "");
        String packageName = this.mContext.getPackageName();
        if (!string.equalsIgnoreCase(packageName)) {
            String str = "Decryption failed with key: " + keyType.name() + " Active broker: " + packageName + " Exception: " + exc.toString();
            Logger.info("StorageHelper:emitDecryptionFailureTelemetryIfNeeded", str);
            ITelemetryCallback iTelemetryCallback = this.mTelemetryCallback;
            if (iTelemetryCallback != null) {
                iTelemetryCallback.logEvent(AuthenticationConstants.TelemetryEvents.DECRYPTION_ERROR, Boolean.TRUE, str);
            }
            defaultSharedPreferences.edit().putString(CURRENT_ACTIVE_BROKER, packageName).apply();
        }
    }

    private synchronized KeyPair generateKeyPairFromAndroidKeyStore() {
        Object obj;
        if (DateUtilities.isLocaleCalendarNonGregorian(Locale.getDefault())) {
            obj = DateUtilities.LOCALE_CHANGE_LOCK;
        } else {
            obj = new Object();
        }
        synchronized (obj) {
            Locale locale = Locale.getDefault();
            applyKeyStoreLocaleWorkarounds(locale);
            KeyPair readKeyPair = readKeyPair();
            if (readKeyPair != null) {
                Logger.verbose("StorageHelper:generateKeyPairFromAndroidKeyStore", "Existing keypair was found.  Returning existing key rather than generating new one.");
                return readKeyPair;
            }
            try {
                logFlowStart("StorageHelper:generateKeyPairFromAndroidKeyStore", AuthenticationConstants.TelemetryEvents.KEYSTORE_WRITE_START);
                KeyStore.getInstance(ANDROID_KEY_STORE).load(null);
                Logger.verbose("StorageHelper:generateKeyPairFromAndroidKeyStore", "Generate KeyPair from AndroidKeyStore");
                Calendar calendar = Calendar.getInstance();
                Calendar calendar2 = Calendar.getInstance();
                calendar2.add(1, 100);
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(AbstractDevicePopManager.KeyPairGeneratorAlgorithms.RSA, ANDROID_KEY_STORE);
                keyPairGenerator.initialize(getKeyPairGeneratorSpec(this.mContext, calendar.getTime(), calendar2.getTime()));
                KeyPair generateKeyPair = keyPairGenerator.generateKeyPair();
                logFlowSuccess("StorageHelper:generateKeyPairFromAndroidKeyStore", AuthenticationConstants.TelemetryEvents.KEYSTORE_WRITE_END, "");
                Locale.setDefault(locale);
                return generateKeyPair;
            } catch (IOException e10) {
                e = e10;
                logFlowError("StorageHelper:generateKeyPairFromAndroidKeyStore", AuthenticationConstants.TelemetryEvents.KEYSTORE_WRITE_END, e.toString(), e);
                throw e;
            } catch (IllegalStateException e11) {
                logFlowError("StorageHelper:generateKeyPairFromAndroidKeyStore", AuthenticationConstants.TelemetryEvents.KEYSTORE_WRITE_END, e11.toString(), e11);
                throw new KeyStoreException(e11);
            } catch (GeneralSecurityException e12) {
                e = e12;
                logFlowError("StorageHelper:generateKeyPairFromAndroidKeyStore", AuthenticationConstants.TelemetryEvents.KEYSTORE_WRITE_END, e.toString(), e);
                throw e;
            }
        }
    }

    private byte[] getByteArrayFromEncryptedBlob(String str) {
        int charAt = str.charAt(0) - 'a';
        validateEncodeVersion(str, charAt);
        return Base64.decode(str.substring(charAt + 1), 0);
    }

    private char getEncodeVersionLengthPrefix() {
        return (char) 99;
    }

    private SecretKey getHMacKey(SecretKey secretKey) {
        byte[] encoded = secretKey.getEncoded();
        if (encoded != null) {
            return new SecretKeySpec(MessageDigest.getInstance(HMAC_KEY_HASH_ALGORITHM).digest(encoded), "AES");
        }
        return secretKey;
    }

    private AlgorithmParameterSpec getKeyPairGeneratorSpec(Context context, Date date, Date date2) {
        return new KeyPairGeneratorSpec.Builder(context).setAlias(KEY_STORE_CERT_ALIAS).setSubject(new X500Principal(String.format(Locale.ROOT, "CN=%s, OU=%s", KEY_STORE_CERT_ALIAS, getPackageName()))).setSerialNumber(BigInteger.ONE).setStartDate(date).setEndDate(date2).build();
    }

    private static SecretKey getSecretKey(byte[] bArr) {
        if (bArr != null) {
            return new SecretKeySpec(bArr, "AES");
        }
        throw new IllegalArgumentException("rawBytes");
    }

    private synchronized SecretKey getUnwrappedSecretKey() {
        Logger.verbose("StorageHelper:getUnwrappedSecretKey", "Reading SecretKey");
        byte[] readKeyData = readKeyData();
        if (readKeyData == null) {
            Logger.verbose("StorageHelper:getUnwrappedSecretKey", "Key data is null");
            return null;
        }
        KeyPair readKeyPair = readKeyPair();
        this.mKeyPair = readKeyPair;
        if (readKeyPair == null) {
            return null;
        }
        SecretKey unwrap = unwrap(readKeyData);
        Logger.verbose("StorageHelper:getUnwrappedSecretKey", "Finished reading SecretKey");
        return unwrap;
    }

    private synchronized SecretKey loadKeyStoreEncryptedKey() {
        SecretKey secretKey = this.mCachedKeyStoreEncryptedKey;
        if (secretKey != null) {
            return secretKey;
        }
        try {
            SecretKey unwrappedSecretKey = getUnwrappedSecretKey();
            this.mCachedKeyStoreEncryptedKey = unwrappedSecretKey;
            return unwrappedSecretKey;
        } catch (IOException | GeneralSecurityException e10) {
            Logger.error("StorageHelper:loadKeyStoreEncryptedKey", ErrorStrings.ANDROIDKEYSTORE_FAILED, e10);
            this.mKeyPair = null;
            this.mCachedKeyStoreEncryptedKey = null;
            deleteKeyFile();
            resetKeyPairFromAndroidKeyStore();
            throw e10;
        }
    }

    private void logEvent(String str, String str2, boolean z10, String str3) {
        Logger.verbose(str, str2 + ": " + str3);
        ITelemetryCallback iTelemetryCallback = this.mTelemetryCallback;
        if (iTelemetryCallback != null) {
            iTelemetryCallback.logEvent(str2, Boolean.valueOf(z10), str3);
        }
    }

    private void logFlowError(String str, String str2, String str3, Exception exc) {
        Logger.error(str, str2 + " failed: " + str3, exc);
        ITelemetryCallback iTelemetryCallback = this.mTelemetryCallback;
        if (iTelemetryCallback != null) {
            iTelemetryCallback.logEvent(str2, Boolean.TRUE, str3);
        }
    }

    private void logFlowStart(String str, String str2) {
        Logger.verbose(str, str2 + " started.");
        ITelemetryCallback iTelemetryCallback = this.mTelemetryCallback;
        if (iTelemetryCallback != null) {
            iTelemetryCallback.logEvent(str2, Boolean.FALSE, "");
        }
    }

    private void logFlowSuccess(String str, String str2, String str3) {
        Logger.verbose(str, str2 + " successfully finished: " + str3);
        ITelemetryCallback iTelemetryCallback = this.mTelemetryCallback;
        if (iTelemetryCallback != null) {
            iTelemetryCallback.logEvent(str2, Boolean.FALSE, str3);
        }
    }

    private boolean logIfKeyHasChanged(SecretKey secretKey) {
        String keyThumbPrintFromHmacKey = KeyUtil.getKeyThumbPrintFromHmacKey(secretKey);
        AtomicReference<String> atomicReference = LAST_KNOWN_THUMBPRINT;
        if (!atomicReference.get().equals(keyThumbPrintFromHmacKey)) {
            atomicReference.set(keyThumbPrintFromHmacKey);
            if (!FIRST_TIME.compareAndSet(false, true)) {
                Logger.info("StorageHelper:logIfKeyHasChanged", "Using key with thumbprint that has changed " + keyThumbPrintFromHmacKey);
                return true;
            }
        }
        return false;
    }

    private byte[] readKeyData() {
        File file = new File(this.mContext.getDir(getPackageName(), 0), ADALKS);
        if (!file.exists()) {
            return null;
        }
        Logger.verbose("StorageHelper:readKeyData", "Reading key data from a file");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } finally {
            fileInputStream.close();
        }
    }

    private synchronized KeyPair readKeyPair() {
        Logger.verbose("StorageHelper:readKeyPair", "Reading Key entry");
        try {
            logFlowStart("StorageHelper:readKeyPair", AuthenticationConstants.TelemetryEvents.KEYSTORE_READ_START);
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEY_STORE);
            keyStore.load(null);
            Certificate certificate = keyStore.getCertificate(KEY_STORE_CERT_ALIAS);
            Key key = keyStore.getKey(KEY_STORE_CERT_ALIAS, null);
            if (certificate != null && key != null) {
                KeyPair keyPair = new KeyPair(certificate.getPublicKey(), (PrivateKey) key);
                logFlowSuccess("StorageHelper:readKeyPair", AuthenticationConstants.TelemetryEvents.KEYSTORE_READ_END, "KeyStore KeyPair is loaded.");
                return keyPair;
            }
            logFlowSuccess("StorageHelper:readKeyPair", AuthenticationConstants.TelemetryEvents.KEYSTORE_READ_END, "KeyStore is empty.");
            Logger.verbose("StorageHelper:readKeyPair", "Key entry doesn't exist.");
            return null;
        } catch (IOException e10) {
            e = e10;
            logFlowError("StorageHelper:readKeyPair", AuthenticationConstants.TelemetryEvents.KEYSTORE_READ_END, e.toString(), e);
            throw e;
        } catch (RuntimeException e11) {
            logFlowError("StorageHelper:readKeyPair", AuthenticationConstants.TelemetryEvents.KEYSTORE_READ_END, e11.toString(), e11);
            throw new KeyStoreException(e11);
        } catch (GeneralSecurityException e12) {
            e = e12;
            logFlowError("StorageHelper:readKeyPair", AuthenticationConstants.TelemetryEvents.KEYSTORE_READ_END, e.toString(), e);
            throw e;
        }
    }

    private synchronized SecretKey unwrap(byte[] bArr) {
        Cipher cipher;
        cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(4, this.mKeyPair.getPrivate());
        try {
        } catch (IllegalArgumentException e10) {
            throw new KeyStoreException(e10);
        }
        return (SecretKey) cipher.unwrap(bArr, "AES", 3);
    }

    private void validateEncodeVersion(String str, int i10) {
        if (i10 > 0) {
            if (str.substring(1, i10 + 1).equals(ENCODE_VERSION)) {
                return;
            }
            throw new IllegalArgumentException(String.format("Unsupported encode version received. Encode version supported is: '%s'", ENCODE_VERSION));
        }
        throw new IllegalArgumentException(String.format("Encode version length: '%s' is not valid, it must be greater of equal to 0", Integer.valueOf(i10)));
    }

    private synchronized byte[] wrap(SecretKey secretKey) {
        Cipher cipher;
        Logger.verbose("StorageHelper:wrap", "Wrap secret key.");
        cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(3, this.mKeyPair.getPublic());
        return cipher.wrap(secretKey);
    }

    private void writeKeyData(byte[] bArr) {
        Logger.verbose("StorageHelper:writeKeyData", "Writing key data to a file");
        FileOutputStream fileOutputStream = new FileOutputStream(new File(this.mContext.getDir(getPackageName(), 0), ADALKS));
        try {
            fileOutputStream.write(bArr);
        } finally {
            fileOutputStream.close();
        }
    }

    @Override // com.microsoft.identity.common.adal.internal.cache.IStorageHelper
    public String decrypt(String str) {
        SecretKey loadSecretKey;
        Logger.verbose("StorageHelper:decrypt", "Starting decryption");
        if (!StringExtensions.isNullOrBlank(str)) {
            if (getEncryptionType(str) == EncryptionType.UNENCRYPTED) {
                Logger.warn("StorageHelper:decrypt", "This string is not encrypted. Finished decryption.");
                return str;
            }
            if (this.mTelemetryCallback != null) {
                try {
                    if (loadSecretKey(KeyType.KEYSTORE_ENCRYPTED_KEY) == null) {
                        this.mTelemetryCallback.logEvent("StorageHelper:decrypt", Boolean.FALSE, "KEY_DECRYPTION_KEYSTORE_KEY_NOT_INITIALIZED");
                    }
                } catch (Exception unused) {
                    this.mTelemetryCallback.logEvent("StorageHelper:decrypt", Boolean.FALSE, "KEY_DECRYPTION_KEYSTORE_KEY_FAILED_TO_LOAD");
                }
            }
            List<KeyType> keysForDecryptionType = getKeysForDecryptionType(str, getPackageName());
            byte[] byteArrayFromEncryptedBlob = getByteArrayFromEncryptedBlob(str);
            for (KeyType keyType : keysForDecryptionType) {
                try {
                    loadSecretKey = loadSecretKey(keyType);
                } catch (IOException | GeneralSecurityException e10) {
                    emitDecryptionFailureTelemetryIfNeeded(keyType, e10);
                }
                if (loadSecretKey != null) {
                    String decryptWithSecretKey = decryptWithSecretKey(byteArrayFromEncryptedBlob, loadSecretKey);
                    Logger.verbose("StorageHelper:decrypt", "Finished decryption with keyType:" + keyType.name());
                    return decryptWithSecretKey;
                }
            }
            Logger.info("StorageHelper:decrypt", "Tried all decryption keys and decryption still fails. Throw an exception.");
            throw new GeneralSecurityException(ErrorStrings.DECRYPTION_FAILED);
        }
        throw new IllegalArgumentException("Input is empty or null");
    }

    public void deleteKeyFile() {
        File file = new File(this.mContext.getDir(getPackageName(), 0), ADALKS);
        if (file.exists()) {
            Logger.verbose("StorageHelper:deleteKeyFile", "Delete KeyFile");
            if (!file.delete()) {
                Logger.verbose("StorageHelper:deleteKeyFile", "Delete KeyFile failed");
            }
        }
    }

    public SecretKey deserializeSecretKey(String str) {
        return getSecretKey(Base64.decode(str, 0));
    }

    @Override // com.microsoft.identity.common.adal.internal.cache.IStorageHelper
    public String encrypt(String str) {
        if (!StringExtensions.isNullOrBlank(str)) {
            Logger.verbose("StorageHelper:encrypt", "Starting encryption");
            SecretKey loadSecretKeyForEncryption = loadSecretKeyForEncryption();
            this.mEncryptionKey = loadSecretKeyForEncryption;
            SecretKey hMacKey = getHMacKey(loadSecretKeyForEncryption);
            this.mEncryptionHMACKey = hMacKey;
            logIfKeyHasChanged(hMacKey);
            Logger.verbose("StorageHelper:encrypt", "Encrypt version:" + this.mBlobVersion);
            String str2 = this.mBlobVersion;
            Charset charset = AuthenticationConstants.CHARSET_UTF8;
            byte[] bytes = str2.getBytes(charset);
            byte[] bytes2 = str.getBytes(charset);
            byte[] bArr = new byte[16];
            this.mRandom.nextBytes(bArr);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
            Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
            Mac mac = Mac.getInstance("HmacSHA256");
            cipher.init(1, this.mEncryptionKey, ivParameterSpec);
            byte[] doFinal = cipher.doFinal(bytes2);
            mac.init(this.mEncryptionHMACKey);
            mac.update(bytes);
            mac.update(doFinal);
            mac.update(bArr);
            byte[] doFinal2 = mac.doFinal();
            byte[] bArr2 = new byte[bytes.length + doFinal.length + 16 + doFinal2.length];
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            System.arraycopy(doFinal, 0, bArr2, bytes.length, doFinal.length);
            System.arraycopy(bArr, 0, bArr2, bytes.length + doFinal.length, 16);
            System.arraycopy(doFinal2, 0, bArr2, bytes.length + doFinal.length + 16, doFinal2.length);
            String str3 = new String(Base64.encode(bArr2, 2), charset);
            Logger.verbose("StorageHelper:encrypt", "Finished encryption");
            return getEncodeVersionLengthPrefix() + ENCODE_VERSION + str3;
        }
        throw new IllegalArgumentException("Input is empty or null");
    }

    public synchronized SecretKey generateKeyStoreEncryptedKey() {
        SecretKey generateSecretKey = generateSecretKey();
        this.mCachedKeyStoreEncryptedKey = generateSecretKey;
        saveKeyStoreEncryptedKey(generateSecretKey);
        logEvent("StorageHelper:generateKeyStoreEncryptedKey", AuthenticationConstants.TelemetryEvents.KEY_CREATED, false, "New key is generated.");
        return this.mCachedKeyStoreEncryptedKey;
    }

    protected SecretKey generateSecretKey() {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(256, this.mRandom);
        return keyGenerator.generateKey();
    }

    public EncryptionType getEncryptionType(String str) {
        try {
            String str2 = new String(getByteArrayFromEncryptedBlob(str), 0, 4, AuthenticationConstants.CHARSET_UTF8);
            if ("U001".equalsIgnoreCase(str2)) {
                return EncryptionType.USER_DEFINED;
            }
            if ("A001".equalsIgnoreCase(str2)) {
                return EncryptionType.ANDROID_KEY_STORE;
            }
            return EncryptionType.UNENCRYPTED;
        } catch (Exception unused) {
            return EncryptionType.UNENCRYPTED;
        }
    }

    public List<KeyType> getKeysForDecryptionType(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        EncryptionType encryptionType = getEncryptionType(str);
        if (encryptionType == EncryptionType.USER_DEFINED) {
            if (isBrokerProcess()) {
                if (!AuthenticationConstants.Broker.COMPANY_PORTAL_APP_PACKAGE_NAME.equalsIgnoreCase(str2) && !AuthenticationConstants.Broker.BROKER_HOST_APP_PACKAGE_NAME.equalsIgnoreCase(str2)) {
                    if (AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_PACKAGE_NAME.equalsIgnoreCase(str2)) {
                        arrayList.add(KeyType.LEGACY_AUTHENTICATOR_APP_KEY);
                        arrayList.add(KeyType.LEGACY_COMPANY_PORTAL_KEY);
                    } else {
                        throw new IllegalStateException("Unexpected Broker package name.");
                    }
                } else {
                    arrayList.add(KeyType.LEGACY_COMPANY_PORTAL_KEY);
                    arrayList.add(KeyType.LEGACY_AUTHENTICATOR_APP_KEY);
                }
            } else {
                arrayList.add(KeyType.ADAL_USER_DEFINED_KEY);
            }
        } else if (encryptionType == EncryptionType.ANDROID_KEY_STORE) {
            arrayList.add(KeyType.KEYSTORE_ENCRYPTED_KEY);
        }
        return arrayList;
    }

    protected String getPackageName() {
        return this.mContext.getPackageName();
    }

    protected boolean isBrokerProcess() {
        return ProcessUtil.isBrokerProcess(this.mContext);
    }

    public SecretKey loadSecretKey(KeyType keyType) {
        int i10 = AnonymousClass1.$SwitchMap$com$microsoft$identity$common$adal$internal$cache$StorageHelper$KeyType[keyType.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return loadKeyStoreEncryptedKey();
                    }
                    Logger.verbose("StorageHelper:loadSecretKey", "Unknown KeyType. This code should never be reached.");
                    throw new GeneralSecurityException("unknown_error");
                }
                return getSecretKey(AuthenticationSettings.INSTANCE.getSecretKeyData());
            }
            return getSecretKey(AuthenticationSettings.INSTANCE.getBrokerSecretKeys().get(AuthenticationConstants.Broker.COMPANY_PORTAL_APP_PACKAGE_NAME));
        }
        return getSecretKey(AuthenticationSettings.INSTANCE.getBrokerSecretKeys().get(AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_PACKAGE_NAME));
    }

    @Override // com.microsoft.identity.common.adal.internal.cache.IStorageHelper
    public synchronized SecretKey loadSecretKeyForEncryption() {
        SecretKey secretKey = this.mEncryptionKey;
        if (secretKey != null && this.mEncryptionHMACKey != null) {
            return secretKey;
        }
        if (isBrokerProcess()) {
            if (this.mTelemetryCallback != null) {
                try {
                    if (loadSecretKey(KeyType.KEYSTORE_ENCRYPTED_KEY) == null) {
                        this.mTelemetryCallback.logEvent("StorageHelper:loadSecretKeyForEncryption", Boolean.FALSE, "KEY_ENCRYPTION_KEYSTORE_KEY_NOT_INITIALIZED");
                    }
                } catch (Exception unused) {
                    this.mTelemetryCallback.logEvent("StorageHelper:loadSecretKeyForEncryption", Boolean.FALSE, "KEY_ENCRYPTION_KEYSTORE_KEY_FAILED_TO_LOAD");
                }
            }
            setBlobVersion("U001");
            if (AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_PACKAGE_NAME.equalsIgnoreCase(getPackageName())) {
                return loadSecretKey(KeyType.LEGACY_AUTHENTICATOR_APP_KEY);
            }
            return loadSecretKey(KeyType.LEGACY_COMPANY_PORTAL_KEY);
        } else if (AuthenticationSettings.INSTANCE.getSecretKeyData() != null) {
            setBlobVersion("U001");
            return loadSecretKey(KeyType.ADAL_USER_DEFINED_KEY);
        } else {
            setBlobVersion("A001");
            try {
                SecretKey loadSecretKey = loadSecretKey(KeyType.KEYSTORE_ENCRYPTED_KEY);
                if (loadSecretKey != null) {
                    return loadSecretKey;
                }
            } catch (IOException | GeneralSecurityException unused2) {
            }
            Logger.verbose("StorageHelper:loadSecretKeyForEncryption", "Keystore-encrypted key does not exist, try to generate new keys.");
            return generateKeyStoreEncryptedKey();
        }
    }

    protected synchronized void resetKeyPairFromAndroidKeyStore() {
        KeyStore keyStore = KeyStore.getInstance(ANDROID_KEY_STORE);
        keyStore.load(null);
        keyStore.deleteEntry(KEY_STORE_CERT_ALIAS);
    }

    public synchronized void saveKeyStoreEncryptedKey(SecretKey secretKey) {
        if (this.mKeyPair == null) {
            this.mKeyPair = generateKeyPairFromAndroidKeyStore();
        }
        writeKeyData(wrap(secretKey));
    }

    public String serializeSecretKey(SecretKey secretKey) {
        return Base64.encodeToString(secretKey.getEncoded(), 0);
    }

    protected void setBlobVersion(String str) {
        this.mBlobVersion = str;
    }

    public boolean testKeyChange() {
        return logIfKeyHasChanged(getHMacKey(loadSecretKeyForEncryption()));
    }

    public String testThumbprint() {
        return KeyUtil.getKeyThumbPrint(loadSecretKeyForEncryption());
    }

    public StorageHelper(Context context, ITelemetryCallback iTelemetryCallback) {
        this.mEncryptionKey = null;
        this.mEncryptionHMACKey = null;
        this.mCachedKeyStoreEncryptedKey = null;
        this.mContext = context.getApplicationContext();
        this.mRandom = new SecureRandom();
        this.mTelemetryCallback = iTelemetryCallback;
    }
}
