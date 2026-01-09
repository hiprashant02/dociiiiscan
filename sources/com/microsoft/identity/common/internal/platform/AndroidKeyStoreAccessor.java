package com.microsoft.identity.common.internal.platform;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import com.microsoft.identity.common.components.AndroidPlatformComponentsFactory;
import com.microsoft.identity.common.java.crypto.CryptoSuite;
import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import com.microsoft.identity.common.java.crypto.IKeyAccessor;
import com.microsoft.identity.common.java.crypto.IKeyStoreKeyManager;
import com.microsoft.identity.common.java.crypto.RawKeyAccessor;
import com.microsoft.identity.common.java.crypto.SecureHardwareState;
import com.microsoft.identity.common.java.crypto.SigningAlgorithm;
import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import java.nio.charset.Charset;
import java.security.KeyStore;
import java.security.ProviderException;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.util.UUID;
import javax.crypto.KeyGenerator;
/* loaded from: classes4.dex */
public class AndroidKeyStoreAccessor {
    private static final String ANDROID_KEYSTORE = "AndroidKeyStore";
    private static final int KEY_PURPOSES = 7;
    public static final Charset UTF8 = Charset.forName("UTF-8");

    /* renamed from: com.microsoft.identity.common.internal.platform.AndroidKeyStoreAccessor$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 extends AndroidSecretKeyAccessor {
        AnonymousClass1(AndroidDeviceKeyManager androidDeviceKeyManager, CryptoSuite cryptoSuite) {
            super(androidDeviceKeyManager, cryptoSuite);
        }

        @Override // com.microsoft.identity.common.internal.platform.AndroidSecretKeyAccessor, com.microsoft.identity.common.java.crypto.IKeyAccessor
        public byte[] sign(byte[] bArr) {
            throw new UnsupportedOperationException("This key instance does not support signing");
        }

        @Override // com.microsoft.identity.common.internal.platform.AndroidSecretKeyAccessor, com.microsoft.identity.common.java.crypto.IKeyAccessor
        public boolean verify(byte[] bArr, byte[] bArr2) {
            throw new UnsupportedOperationException("This key instance does not support verification");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.platform.AndroidKeyStoreAccessor$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements AsymmetricKeyAccessor {
        final /* synthetic */ IDevicePopManager.Cipher val$cipher;
        final /* synthetic */ IDevicePopManager val$popManager;
        final /* synthetic */ SigningAlgorithm val$signingAlg;

        AnonymousClass2(IDevicePopManager iDevicePopManager, IDevicePopManager.Cipher cipher, SigningAlgorithm signingAlgorithm) {
            this.val$popManager = iDevicePopManager;
            this.val$cipher = cipher;
            this.val$signingAlg = signingAlgorithm;
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public byte[] decrypt(byte[] bArr) {
            return this.val$popManager.decrypt(this.val$cipher, bArr);
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public byte[] encrypt(byte[] bArr) {
            return this.val$popManager.encrypt(this.val$cipher, bArr);
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public IKeyAccessor generateDerivedKey(byte[] bArr, byte[] bArr2, CryptoSuite cryptoSuite) {
            throw new UnsupportedOperationException("This operation is not supported by asymmetric keys");
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public Certificate[] getCertificateChain() {
            return this.val$popManager.getCertificateChain();
        }

        @Override // com.microsoft.identity.common.internal.platform.IManagedKeyAccessor
        public IKeyStoreKeyManager<KeyStore.PrivateKeyEntry> getManager() {
            return this.val$popManager.getKeyManager();
        }

        @Override // com.microsoft.identity.common.internal.platform.AsymmetricKeyAccessor
        public String getPublicKey(IDevicePopManager.PublicKeyFormat publicKeyFormat) {
            return this.val$popManager.getPublicKey(publicKeyFormat);
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public SecureHardwareState getSecureHardwareState() {
            return this.val$popManager.getSecureHardwareState();
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public byte[] getThumbprint() {
            return this.val$popManager.getAsymmetricKeyThumbprint().getBytes(AndroidKeyStoreAccessor.UTF8);
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public byte[] sign(byte[] bArr) {
            return this.val$popManager.sign(this.val$signingAlg, bArr);
        }

        @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
        public boolean verify(byte[] bArr, byte[] bArr2) {
            return this.val$popManager.verify(this.val$signingAlg, bArr, bArr2);
        }

        @Override // com.microsoft.identity.common.internal.platform.AsymmetricKeyAccessor
        public PublicKey getPublicKey() {
            return this.val$popManager.getPublicKey();
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.platform.AndroidKeyStoreAccessor$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass3 extends AndroidSecretKeyAccessor {
        AnonymousClass3(AndroidDeviceKeyManager androidDeviceKeyManager, CryptoSuite cryptoSuite) {
            super(androidDeviceKeyManager, cryptoSuite);
        }

        @Override // com.microsoft.identity.common.internal.platform.AndroidSecretKeyAccessor, com.microsoft.identity.common.java.crypto.IKeyAccessor
        public byte[] sign(byte[] bArr) {
            throw new UnsupportedOperationException("This key instance does not support signing");
        }

        @Override // com.microsoft.identity.common.internal.platform.AndroidSecretKeyAccessor, com.microsoft.identity.common.java.crypto.IKeyAccessor
        public boolean verify(byte[] bArr, byte[] bArr2) {
            throw new UnsupportedOperationException("This key instance does not support verification");
        }
    }

    public static IKeyAccessor forAlias(Context context, String str, CryptoSuite cryptoSuite) {
        IDevicePopManager devicePopManager = AndroidPlatformComponentsFactory.createFromContext(context).getDevicePopManager(str);
        if (cryptoSuite.cipher() instanceof IDevicePopManager.Cipher) {
            if (!devicePopManager.asymmetricKeyExists()) {
                devicePopManager.generateAsymmetricKey();
            }
            return getKeyAccessor((IDevicePopManager.Cipher) cryptoSuite.cipher(), cryptoSuite.signingAlgorithm(), devicePopManager);
        }
        return new AnonymousClass1(new AndroidDeviceKeyManager(KeyStore.getInstance(ANDROID_KEYSTORE), str), cryptoSuite);
    }

    private static final IKeyAccessor getKeyAccessor(IDevicePopManager.Cipher cipher, SigningAlgorithm signingAlgorithm, IDevicePopManager iDevicePopManager) {
        return new AnonymousClass2(iDevicePopManager, cipher, signingAlgorithm);
    }

    public static IKeyAccessor importSymmetricKey(Context context, SymmetricCipher symmetricCipher, String str, String str2, IKeyAccessor iKeyAccessor) {
        throw new UnsupportedOperationException("This operation is not yet supported");
    }

    public static IKeyAccessor newInstance(Context context, IDevicePopManager.Cipher cipher, SigningAlgorithm signingAlgorithm) {
        IDevicePopManager devicePopManager = AndroidPlatformComponentsFactory.createFromContext(context).getDevicePopManager(UUID.randomUUID().toString());
        devicePopManager.generateAsymmetricKey();
        return getKeyAccessor(cipher, signingAlgorithm, devicePopManager);
    }

    public static IKeyAccessor newInstance(SymmetricCipher symmetricCipher, boolean z10) {
        KeyGenParameterSpec build;
        KeyGenParameterSpec.Builder isStrongBoxBacked;
        String uuid = UUID.randomUUID().toString();
        int i10 = Build.VERSION.SDK_INT;
        if (!z10) {
            KeyStore keyStore = KeyStore.getInstance(ANDROID_KEYSTORE);
            KeyGenParameterSpec keyGenParameterSpec = null;
            keyStore.load(null);
            String[] split = symmetricCipher.cipher().name().split("/");
            KeyGenerator keyGenerator = KeyGenerator.getInstance(split[0], ANDROID_KEYSTORE);
            try {
                if (i10 >= 28) {
                    isStrongBoxBacked = new KeyGenParameterSpec.Builder(uuid, 7).setIsStrongBoxBacked(true);
                    build = isStrongBoxBacked.setKeySize(symmetricCipher.keySize()).setBlockModes(split[1]).setEncryptionPaddings(split[2]).setKeySize(symmetricCipher.keySize()).build();
                } else {
                    build = new KeyGenParameterSpec.Builder(uuid, 7).setKeySize(symmetricCipher.keySize()).setBlockModes(split[1]).setEncryptionPaddings(split[2]).setKeySize(symmetricCipher.keySize()).build();
                }
                keyGenerator.init(build);
                keyGenerator.generateKey();
                keyGenParameterSpec = build;
            } catch (ProviderException e10) {
                if (!e10.getClass().getSimpleName().equals("StrongBoxUnavailableException")) {
                    throw e10;
                }
            }
            if (keyGenParameterSpec == null) {
                keyGenerator.init(new KeyGenParameterSpec.Builder(uuid, 7).setKeySize(symmetricCipher.keySize()).setBlockModes(split[1]).setEncryptionPaddings(split[2]).setKeySize(symmetricCipher.keySize()).build());
                keyGenerator.generateKey();
            }
            return new AnonymousClass3(new AndroidDeviceKeyManager(keyStore, uuid), symmetricCipher);
        }
        KeyGenerator keyGenerator2 = KeyGenerator.getInstance(AES256KeyLoader.AES_ALGORITHM);
        keyGenerator2.init(symmetricCipher.mKeySize);
        return RawKeyAccessor.builder().suite(symmetricCipher).key(keyGenerator2.generateKey().getEncoded()).alias(uuid).build();
    }
}
