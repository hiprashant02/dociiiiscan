package com.microsoft.identity.common.internal.platform;

import com.microsoft.identity.common.java.crypto.CryptoSuite;
import com.microsoft.identity.common.java.crypto.IKeyAccessor;
import com.microsoft.identity.common.java.crypto.IKeyStoreKeyManager;
import com.microsoft.identity.common.java.crypto.SecureHardwareState;
import com.microsoft.identity.common.java.exception.ClientException;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableEntryException;
import java.security.cert.Certificate;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidSecretKeyAccessor implements IManagedKeyAccessor<KeyStore.SecretKeyEntry> {
    private static final Charset UTF8 = Charset.forName("UTF-8");
    private final AndroidDeviceKeyManager<KeyStore.SecretKeyEntry> mKeyManager;
    private final CryptoSuite suite;

    /* loaded from: classes4.dex */
    public static class AndroidSecretKeyAccessorBuilder {
        private AndroidDeviceKeyManager<KeyStore.SecretKeyEntry> keyManager;
        private CryptoSuite suite;

        AndroidSecretKeyAccessorBuilder() {
        }

        public AndroidSecretKeyAccessor build() {
            return new AndroidSecretKeyAccessor(this.keyManager, this.suite);
        }

        public AndroidSecretKeyAccessorBuilder keyManager(AndroidDeviceKeyManager<KeyStore.SecretKeyEntry> androidDeviceKeyManager) {
            this.keyManager = androidDeviceKeyManager;
            return this;
        }

        public AndroidSecretKeyAccessorBuilder suite(CryptoSuite cryptoSuite) {
            this.suite = cryptoSuite;
            return this;
        }

        public String toString() {
            return "AndroidSecretKeyAccessor.AndroidSecretKeyAccessorBuilder(keyManager=" + this.keyManager + ", suite=" + this.suite + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AndroidSecretKeyAccessor(AndroidDeviceKeyManager<KeyStore.SecretKeyEntry> androidDeviceKeyManager, CryptoSuite cryptoSuite) {
        this.mKeyManager = androidDeviceKeyManager;
        this.suite = cryptoSuite;
    }

    public static AndroidSecretKeyAccessorBuilder builder() {
        return new AndroidSecretKeyAccessorBuilder();
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    public byte[] decrypt(@NonNull byte[] bArr) {
        String str;
        if (bArr != null) {
            try {
                SecretKey secretKey = this.mKeyManager.getEntry().getSecretKey();
                Cipher cipher = Cipher.getInstance(this.suite.cipher().name());
                cipher.init(2, secretKey, new GCMParameterSpec(128, bArr, 0, 12));
                return cipher.doFinal(Arrays.copyOfRange(bArr, 12, bArr.length));
            } catch (InvalidAlgorithmParameterException e10) {
                e = e10;
                str = ClientException.INVALID_ALG_PARAMETER;
                throw new ClientException(str, e.getMessage(), e);
            } catch (InvalidKeyException e11) {
                e = e11;
                str = ClientException.INVALID_KEY;
                throw new ClientException(str, e.getMessage(), e);
            } catch (KeyStoreException e12) {
                e = e12;
                str = ClientException.KEYSTORE_NOT_INITIALIZED;
                throw new ClientException(str, e.getMessage(), e);
            } catch (NoSuchAlgorithmException e13) {
                e = e13;
                str = "no_such_algorithm";
                throw new ClientException(str, e.getMessage(), e);
            } catch (UnrecoverableEntryException e14) {
                e = e14;
                str = ClientException.INVALID_PROTECTION_PARAMS;
                throw new ClientException(str, e.getMessage(), e);
            } catch (BadPaddingException e15) {
                e = e15;
                str = ClientException.BAD_PADDING;
                throw new ClientException(str, e.getMessage(), e);
            } catch (IllegalBlockSizeException e16) {
                e = e16;
                str = ClientException.INVALID_BLOCK_SIZE;
                throw new ClientException(str, e.getMessage(), e);
            } catch (NoSuchPaddingException e17) {
                e = e17;
                str = ClientException.NO_SUCH_PADDING;
                throw new ClientException(str, e.getMessage(), e);
            }
        }
        throw new NullPointerException("ciphertext is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    public byte[] encrypt(@NonNull byte[] bArr) {
        String str;
        if (bArr != null) {
            try {
                SecretKey secretKey = this.mKeyManager.getEntry().getSecretKey();
                Cipher cipher = Cipher.getInstance(this.suite.cipher().name());
                cipher.init(1, secretKey);
                byte[] iv = cipher.getIV();
                byte[] doFinal = cipher.doFinal(bArr);
                byte[] bArr2 = new byte[iv.length + doFinal.length];
                System.arraycopy(iv, 0, bArr2, 0, iv.length);
                System.arraycopy(doFinal, 0, bArr2, iv.length, doFinal.length);
                return bArr2;
            } catch (InvalidKeyException e10) {
                e = e10;
                str = ClientException.INVALID_KEY;
                throw new ClientException(str, e.getMessage(), e);
            } catch (KeyStoreException e11) {
                e = e11;
                str = ClientException.KEYSTORE_NOT_INITIALIZED;
                throw new ClientException(str, e.getMessage(), e);
            } catch (NoSuchAlgorithmException e12) {
                e = e12;
                str = "no_such_algorithm";
                throw new ClientException(str, e.getMessage(), e);
            } catch (UnrecoverableEntryException e13) {
                e = e13;
                str = ClientException.INVALID_PROTECTION_PARAMS;
                throw new ClientException(str, e.getMessage(), e);
            } catch (BadPaddingException e14) {
                e = e14;
                str = ClientException.BAD_PADDING;
                throw new ClientException(str, e.getMessage(), e);
            } catch (IllegalBlockSizeException e15) {
                e = e15;
                str = ClientException.INVALID_BLOCK_SIZE;
                throw new ClientException(str, e.getMessage(), e);
            } catch (NoSuchPaddingException e16) {
                e = e16;
                str = ClientException.NO_SUCH_PADDING;
                throw new ClientException(str, e.getMessage(), e);
            }
        }
        throw new NullPointerException("plaintext is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    public IKeyAccessor generateDerivedKey(byte[] bArr, byte[] bArr2, CryptoSuite cryptoSuite) {
        throw new UnsupportedOperationException("This operation is not supported by inaccessible keys");
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    public Certificate[] getCertificateChain() {
        return this.mKeyManager.getCertificateChain();
    }

    @Override // com.microsoft.identity.common.internal.platform.IManagedKeyAccessor
    public IKeyStoreKeyManager<KeyStore.SecretKeyEntry> getManager() {
        return this.mKeyManager;
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    public SecureHardwareState getSecureHardwareState() {
        return this.mKeyManager.getSecureHardwareState();
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    public byte[] getThumbprint() {
        return this.mKeyManager.getThumbprint();
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    public byte[] sign(@NonNull byte[] bArr) {
        String str;
        if (bArr != null) {
            try {
                SecretKey secretKey = this.mKeyManager.getEntry().getSecretKey();
                Mac mac = Mac.getInstance(this.suite.macName());
                mac.init(secretKey);
                return mac.doFinal(bArr);
            } catch (InvalidKeyException e10) {
                e = e10;
                str = ClientException.INVALID_KEY;
                throw new ClientException(str, e.getMessage(), e);
            } catch (KeyStoreException e11) {
                e = e11;
                str = ClientException.KEYSTORE_NOT_INITIALIZED;
                throw new ClientException(str, e.getMessage(), e);
            } catch (NoSuchAlgorithmException e12) {
                e = e12;
                str = "no_such_algorithm";
                throw new ClientException(str, e.getMessage(), e);
            } catch (UnrecoverableEntryException e13) {
                e = e13;
                str = ClientException.INVALID_PROTECTION_PARAMS;
                throw new ClientException(str, e.getMessage(), e);
            }
        }
        throw new NullPointerException("text is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    public boolean verify(@NonNull byte[] bArr, @NonNull byte[] bArr2) {
        if (bArr != null) {
            if (bArr2 != null) {
                return Arrays.equals(bArr2, sign(bArr));
            }
            throw new NullPointerException("signature is marked non-null but is null");
        }
        throw new NullPointerException("text is marked non-null but is null");
    }
}
