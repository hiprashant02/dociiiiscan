package com.microsoft.identity.common.internal.platform;

import android.content.Context;
import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import com.microsoft.identity.common.adal.internal.cache.StorageHelper;
import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import com.microsoft.identity.common.java.crypto.IKeyStoreKeyManager;
import com.microsoft.identity.common.java.crypto.SecureHardwareState;
import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import com.microsoft.identity.common.java.platform.AbstractDevicePopManager;
import com.microsoft.identity.common.java.util.ported.DateUtilities;
import com.microsoft.identity.common.logging.Logger;
import com.nimbusds.jose.crypto.impl.RSAKeyUtils;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.ProviderException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import javax.security.auth.x500.X500Principal;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidDevicePopManager extends AbstractDevicePopManager {
    private static final String ANDROID_KEYSTORE = "AndroidKeyStore";
    public static final String FAILED_TO_GENERATE_ATTESTATION_CERTIFICATE_CHAIN = "Failed to generate attestation certificate chain";
    private static final int RSA_KEY_SIZE = 2048;
    public static final String STRONG_BOX_UNAVAILABLE_EXCEPTION = "StrongBoxUnavailableException";
    private static final String TAG = "AndroidDevicePopManager";
    private final Context mContext;

    public AndroidDevicePopManager(@NonNull Context context) {
        this(context, AbstractDevicePopManager.DEFAULT_KEYSTORE_ENTRY_ALIAS);
        if (context == null) {
            throw new NullPointerException("context is marked non-null but is null");
        }
    }

    private static KeyGenParameterSpec.Builder applyHardwareIsolation(KeyGenParameterSpec.Builder builder) {
        KeyGenParameterSpec.Builder isStrongBoxBacked;
        isStrongBoxBacked = builder.setIsStrongBoxBacked(true);
        return isStrongBoxBacked;
    }

    private static IKeyStoreKeyManager<KeyStore.PrivateKeyEntry> createKeyStoreKeyManager(@NonNull String str) {
        if (str != null) {
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEYSTORE);
            keyStore.load(null);
            return AndroidDeviceKeyManager.builder().keyAlias(str).keyStore(keyStore).build();
        }
        throw new NullPointerException("alias is marked non-null but is null");
    }

    private KeyPair generateNewKeyPair(Context context, boolean z10, boolean z11, boolean z12) {
        Object obj;
        KeyPair generateKeyPair;
        if (DateUtilities.isLocaleCalendarNonGregorian(Locale.getDefault())) {
            obj = DateUtilities.LOCALE_CHANGE_LOCK;
        } else {
            obj = new Object();
        }
        synchronized (obj) {
            Locale locale = Locale.getDefault();
            StorageHelper.applyKeyStoreLocaleWorkarounds(locale);
            generateKeyPair = getInitializedRsaKeyPairGenerator(context, 2048, z10, z11, z12).generateKeyPair();
            Locale.setDefault(locale);
        }
        return generateKeyPair;
    }

    private KeyPairGenerator getInitializedRsaKeyPairGenerator(Context context, int i10, boolean z10, boolean z11, boolean z12) {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(AbstractDevicePopManager.KeyPairGeneratorAlgorithms.RSA, ANDROID_KEYSTORE);
        initialize(context, keyPairGenerator, i10, z10, z11, z12);
        return keyPairGenerator;
    }

    private void initialize(Context context, KeyPairGenerator keyPairGenerator, int i10, boolean z10, boolean z11, boolean z12) {
        if (Build.VERSION.SDK_INT < 28) {
            initialize23(keyPairGenerator, i10, z10, z12);
        } else {
            initialize28(keyPairGenerator, i10, z10, z11, z12);
        }
    }

    private void initialize23(KeyPairGenerator keyPairGenerator, int i10, boolean z10, boolean z11) {
        KeyGenParameterSpec.Builder encryptionPaddings = new KeyGenParameterSpec.Builder(this.mKeyManager.getKeyAlias(), 15).setKeySize(i10).setSignaturePaddings("PKCS1").setDigests("NONE", IDevicePopManager.SHA_1, KeyUtil.HMAC_KEY_HASH_ALGORITHM).setEncryptionPaddings("OAEPPadding", "PKCS1Padding");
        if (z11) {
            encryptionPaddings = setAttestationChallenge(encryptionPaddings);
        }
        if (Build.VERSION.SDK_INT >= 28 && z10) {
            Logger.verbose(TAG, "Attempting to apply StrongBox isolation.");
            encryptionPaddings = applyHardwareIsolation(encryptionPaddings);
        }
        keyPairGenerator.initialize(encryptionPaddings.build());
    }

    private void initialize28(KeyPairGenerator keyPairGenerator, int i10, boolean z10, boolean z11, boolean z12) {
        int i11;
        if (z11 && Build.VERSION.SDK_INT >= 28) {
            i11 = 47;
        } else {
            i11 = 15;
        }
        KeyGenParameterSpec.Builder encryptionPaddings = new KeyGenParameterSpec.Builder(this.mKeyManager.getKeyAlias(), i11).setKeySize(i10).setSignaturePaddings("PKCS1").setDigests("NONE", IDevicePopManager.SHA_1, KeyUtil.HMAC_KEY_HASH_ALGORITHM).setEncryptionPaddings("OAEPPadding", "PKCS1Padding");
        if (z12) {
            encryptionPaddings = setAttestationChallenge(encryptionPaddings);
        }
        if (Build.VERSION.SDK_INT >= 28 && z10) {
            Logger.verbose(TAG, "Attempting to apply StrongBox isolation.");
            encryptionPaddings = applyHardwareIsolation(encryptionPaddings);
        }
        keyPairGenerator.initialize(encryptionPaddings.build());
    }

    private void initializePre23(Context context, KeyPairGenerator keyPairGenerator, int i10) {
        Calendar calendar = Calendar.getInstance();
        Date now = AbstractDevicePopManager.getNow(calendar);
        calendar.add(1, 99);
        KeyPairGeneratorSpec.Builder subject = new KeyPairGeneratorSpec.Builder(context).setAlias(this.mKeyManager.getKeyAlias()).setStartDate(now).setEndDate(calendar.getTime()).setSerialNumber(AbstractDevicePopManager.CertificateProperties.SERIAL_NUMBER).setSubject(new X500Principal(AbstractDevicePopManager.CertificateProperties.COMMON_NAME));
        subject.setAlgorithmParameterSpec(new RSAKeyGenParameterSpec(i10, RSAKeyGenParameterSpec.F4));
        keyPairGenerator.initialize(subject.build());
    }

    private static boolean isStrongBoxUnavailableException(Throwable th2) {
        boolean equals = th2.getClass().getSimpleName().equals("StrongBoxUnavailableException");
        if (equals) {
            Logger.error(TAG + ":isStrongBoxUnavailableException", "StrongBox not supported.", th2);
        }
        return equals;
    }

    private KeyGenParameterSpec.Builder setAttestationChallenge(KeyGenParameterSpec.Builder builder) {
        return builder.setAttestationChallenge(null);
    }

    @Override // com.microsoft.identity.common.java.platform.AbstractDevicePopManager
    public KeyPair generateNewRsaKeyPair(int i10) {
        return generateNewRsaKeyPair(this.mContext, i10);
    }

    @Override // com.microsoft.identity.common.java.platform.AbstractDevicePopManager
    protected SecureHardwareState getSecureHardwareState(@NonNull KeyPair keyPair) {
        if (keyPair != null) {
            String str = TAG + ":getSecureHardwareState";
            try {
                PrivateKey privateKey = keyPair.getPrivate();
                boolean isInsideSecureHardware = ((KeyInfo) KeyFactory.getInstance(privateKey.getAlgorithm(), ANDROID_KEYSTORE).getKeySpec(privateKey, KeyInfo.class)).isInsideSecureHardware();
                Logger.info(str, "SecretKey is secure hardware backed? " + isInsideSecureHardware);
                if (isInsideSecureHardware) {
                    return SecureHardwareState.TRUE_UNATTESTED;
                }
                return SecureHardwareState.FALSE;
            } catch (NoSuchAlgorithmException | NoSuchProviderException | InvalidKeySpecException e10) {
                Logger.error(str, "Failed to query secure hardware state.", e10);
                return SecureHardwareState.UNKNOWN_QUERY_ERROR;
            }
        }
        throw new NullPointerException("kp is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.platform.AbstractDevicePopManager
    protected void performCleanupIfMintShrFails(@NonNull Exception exc) {
        if (exc != null) {
            if (exc.getCause() instanceof KeyPermanentlyInvalidatedException) {
                Logger.warn(TAG, "Unable to access asymmetric key - clearing.");
                clearAsymmetricKey();
                return;
            }
            return;
        }
        throw new NullPointerException("e is marked non-null but is null");
    }

    private KeyPair generateNewRsaKeyPair(Context context, int i10) {
        for (int i11 = 0; i11 < 4; i11++) {
            KeyPair keyPair = null;
            boolean z10 = false;
            boolean z11 = true;
            boolean z12 = true;
            boolean z13 = true;
            while (!z10) {
                try {
                    keyPair = generateNewKeyPair(context, z11, z12, z13);
                    z10 = true;
                } catch (ProviderException e10) {
                    if (z11 && isStrongBoxUnavailableException(e10)) {
                        z11 = false;
                    } else if (z12 && e10.getClass().getSimpleName().equals("SecureKeyImportUnavailableException")) {
                        Logger.error(TAG, "Import unsupported - skipping import flags.", e10);
                        if (z11 && e10.getCause() != null && isStrongBoxUnavailableException(e10.getCause())) {
                            z11 = false;
                        }
                        z12 = false;
                    } else if (z13 && FAILED_TO_GENERATE_ATTESTATION_CERTIFICATE_CHAIN.equalsIgnoreCase(e10.getMessage())) {
                        Logger.error(TAG, "Failed to generate attestation cert - skipping flag.", e10);
                        z13 = false;
                    } else {
                        clearAsymmetricKey();
                        throw e10;
                    }
                }
            }
            int keyBitLength = RSAKeyUtils.keyBitLength(keyPair.getPrivate());
            if (keyBitLength >= i10 || keyBitLength < 0) {
                getSecureHardwareState(keyPair);
                return keyPair;
            }
        }
        clearAsymmetricKey();
        throw new UnsupportedOperationException("Failed to generate valid KeyPair. Attempted 4 times.");
    }

    public AndroidDevicePopManager(@NonNull Context context, @NonNull String str) {
        super(createKeyStoreKeyManager(str));
        if (context == null) {
            throw new NullPointerException("context is marked non-null but is null");
        }
        if (str != null) {
            this.mContext = context;
            return;
        }
        throw new NullPointerException("alias is marked non-null but is null");
    }
}
