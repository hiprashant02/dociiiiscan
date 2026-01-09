package com.microsoft.identity.common.java.crypto;

import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.crypto.key.AbstractSecretKeyLoader;
import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import com.microsoft.identity.common.java.logging.Logger;
import gj.a;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import lombok.NonNull;
/* loaded from: classes4.dex */
public abstract class StorageEncryptionManager implements IKeyAccessor {
    private static final String ENCODE_VERSION = "E1";
    public static final int IV_LENGTH = 16;
    public static final int MAC_DIGEST_LENGTH = 32;
    private static final String TAG = StorageEncryptionManager.class.getSimpleName() + "#";
    private final IVGenerator mGenerator;

    /* renamed from: com.microsoft.identity.common.java.crypto.StorageEncryptionManager$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements IVGenerator {
        final SecureRandom mRandom = new SecureRandom();

        AnonymousClass1() {
        }

        @Override // com.microsoft.identity.common.java.crypto.IVGenerator
        public byte[] generate() {
            byte[] bArr = new byte[16];
            this.mRandom.nextBytes(bArr);
            return bArr;
        }
    }

    public StorageEncryptionManager() {
        this.mGenerator = new AnonymousClass1();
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
            throw new ClientException(ClientException.HMAC_MISMATCH);
        }
        throw new ClientException(ClientException.UNEXPECTED_HMAC_LENGTH);
    }

    @NonNull
    private byte[] decryptWithSecretKey(@NonNull byte[] bArr, @NonNull AbstractSecretKeyLoader abstractSecretKeyLoader) {
        String str;
        if (bArr != null) {
            if (abstractSecretKeyLoader != null) {
                try {
                    SecretKey key = abstractSecretKeyLoader.getKey();
                    SecretKey hMacKey = KeyUtil.getHMacKey(key);
                    int length = (bArr.length - 16) - 32;
                    int length2 = bArr.length - 32;
                    int length3 = abstractSecretKeyLoader.getKeyTypeIdentifier().getBytes(AuthenticationConstants.ENCODING_UTF8).length;
                    Cipher cipher = Cipher.getInstance(abstractSecretKeyLoader.getCipherAlgorithm());
                    Mac mac = Mac.getInstance(KeyUtil.HMAC_ALGORITHM);
                    mac.init(hMacKey);
                    mac.update(bArr, 0, length2);
                    assertHMac(bArr, length2, bArr.length, mac.doFinal());
                    cipher.init(2, key, new IvParameterSpec(bArr, length, 16));
                    return cipher.doFinal(bArr, length3, length - length3);
                } catch (IllegalArgumentException e10) {
                    e = e10;
                    str = ClientException.DATA_MALFORMED;
                    throw new ClientException(str, e.getMessage(), e);
                } catch (InvalidAlgorithmParameterException e11) {
                    e = e11;
                    str = ClientException.INVALID_ALG_PARAMETER;
                    throw new ClientException(str, e.getMessage(), e);
                } catch (InvalidKeyException e12) {
                    e = e12;
                    str = ClientException.INVALID_KEY;
                    throw new ClientException(str, e.getMessage(), e);
                } catch (NoSuchAlgorithmException e13) {
                    e = e13;
                    str = "no_such_algorithm";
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
            throw new NullPointerException("keyLoader is marked non-null but is null");
        }
        throw new NullPointerException("encryptedBlobWithoutEncodeVersion is marked non-null but is null");
    }

    private static int getEncodeVersionLengthFromCipherText(@NonNull String str) {
        if (str != null) {
            return str.charAt(0) - 'a';
        }
        throw new NullPointerException("cipherText is marked non-null but is null");
    }

    private char getEncodeVersionLengthPrefix() {
        return (char) 99;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String getKeyIdentifierFromCipherText(@NonNull byte[] bArr) {
        if (bArr != null) {
            try {
                return new String(stripEncodeVersionFromCipherText(bArr), 0, 4, AuthenticationConstants.ENCODING_UTF8);
            } catch (Exception e10) {
                Logger.verbose(TAG + ":getKeyIdentifierFromCipherText", e10.getMessage());
                return "EXCEPTION OCCURRED GETTING KEY IDENTIFIER";
            }
        }
        throw new NullPointerException("cipherText is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean isEncryptedByThisKeyIdentifier(@NonNull byte[] bArr, @NonNull String str) {
        if (bArr != null) {
            if (str != null) {
                try {
                    return str.equalsIgnoreCase(new String(stripEncodeVersionFromCipherText(bArr), 0, str.length(), AuthenticationConstants.ENCODING_UTF8));
                } catch (Exception e10) {
                    Logger.verbose(TAG + ":isEncryptedByThisKeyIdentifier", e10.getMessage());
                    return false;
                }
            }
            throw new NullPointerException("keyIdentifier is marked non-null but is null");
        }
        throw new NullPointerException("cipherText is marked non-null but is null");
    }

    private byte[] prefixWithEncodeVersion(@NonNull byte[] bArr) {
        if (bArr != null) {
            String f10 = a.f(bArr, 2);
            return (getEncodeVersionLengthPrefix() + ENCODE_VERSION + f10).getBytes(AuthenticationConstants.ENCODING_UTF8);
        }
        throw new NullPointerException("encryptedData is marked non-null but is null");
    }

    @NonNull
    private static byte[] stripEncodeVersionFromCipherText(@NonNull byte[] bArr) {
        if (bArr != null) {
            if (bArr.length >= 1) {
                String str = new String(bArr, AuthenticationConstants.ENCODING_UTF8);
                int encodeVersionLengthFromCipherText = getEncodeVersionLengthFromCipherText(str);
                validateEncodeVersion(str, encodeVersionLengthFromCipherText);
                return a.a(str.substring(encodeVersionLengthFromCipherText + 1), 0);
            }
            throw new IllegalArgumentException("Input blob is null or length < 1");
        }
        throw new NullPointerException("cipherText is marked non-null but is null");
    }

    private static void validateEncodeVersion(@NonNull String str, int i10) {
        if (str != null) {
            if (i10 > 0) {
                int i11 = i10 + 1;
                if (i11 <= str.length()) {
                    if (str.substring(1, i11).equals(ENCODE_VERSION)) {
                        return;
                    }
                    throw new ClientException(ClientException.DATA_MALFORMED, String.format("Unsupported encode version received. Encode version supported is: '%s'", ENCODE_VERSION));
                }
                throw new ClientException(ClientException.DATA_MALFORMED, "Length of encode version string (plus the length character) is longer than the CipherString itself. The data is malformed.");
            }
            throw new ClientException(ClientException.DATA_MALFORMED, String.format("Encode version length: '%s' is not valid, it must be greater of equal to 0", Integer.valueOf(i10)));
        }
        throw new NullPointerException("cipherString is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    public byte[] decrypt(byte[] bArr) {
        Logger.verbose(TAG + ":decrypt", "Starting decryption");
        try {
            byte[] stripEncodeVersionFromCipherText = stripEncodeVersionFromCipherText(bArr);
            List<AbstractSecretKeyLoader> keyLoaderForDecryption = getKeyLoaderForDecryption(bArr);
            if (keyLoaderForDecryption != null && keyLoaderForDecryption.size() != 0) {
                ClientException clientException = new ClientException(ErrorStrings.DECRYPTION_FAILED, "Tried all decryption keys and decryption still fails.");
                for (AbstractSecretKeyLoader abstractSecretKeyLoader : keyLoaderForDecryption) {
                    if (abstractSecretKeyLoader != null) {
                        try {
                            byte[] decryptWithSecretKey = decryptWithSecretKey(stripEncodeVersionFromCipherText, abstractSecretKeyLoader);
                            Logger.verbose(TAG + ":decrypt", "Finished decryption with key:" + abstractSecretKeyLoader.getAlias());
                            return decryptWithSecretKey;
                        } catch (ClientException e10) {
                            Logger.warn(TAG + ":decrypt", "Failed to decrypt with key:" + abstractSecretKeyLoader.getAlias() + " thumbprint : " + KeyUtil.getKeyThumbPrint(abstractSecretKeyLoader));
                            handleDecryptionFailure(abstractSecretKeyLoader.getAlias(), e10);
                            clientException.addSuppressedException(e10);
                        }
                    } else {
                        throw new IllegalStateException("KeyLoader must not be null.");
                    }
                }
                Logger.warn(TAG + ":decrypt", clientException.getMessage());
                throw clientException;
            }
            throw new IllegalStateException("KeyLoader list must not be null or empty.");
        } catch (ClientException e11) {
            Logger.verbose(TAG + ":decrypt", "Failed to strip encode version from cipherText, string might not be encrypted. Exception: ", e11.getMessage());
            return bArr;
        }
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    @NonNull
    public byte[] encrypt(@NonNull byte[] bArr) {
        String str;
        if (bArr != null) {
            StringBuilder sb2 = new StringBuilder();
            String str2 = TAG;
            sb2.append(str2);
            sb2.append(":encrypt");
            Logger.verbose(sb2.toString(), "Starting encryption");
            try {
                AbstractSecretKeyLoader keyLoaderForEncryption = getKeyLoaderForEncryption();
                if (keyLoaderForEncryption != null) {
                    SecretKey key = keyLoaderForEncryption.getKey();
                    SecretKey hMacKey = KeyUtil.getHMacKey(key);
                    byte[] bytes = keyLoaderForEncryption.getKeyTypeIdentifier().getBytes(AuthenticationConstants.ENCODING_UTF8);
                    byte[] generate = this.mGenerator.generate();
                    IvParameterSpec ivParameterSpec = new IvParameterSpec(generate);
                    Cipher cipher = Cipher.getInstance(keyLoaderForEncryption.getCipherAlgorithm());
                    Mac mac = Mac.getInstance(KeyUtil.HMAC_ALGORITHM);
                    cipher.init(1, key, ivParameterSpec);
                    byte[] doFinal = cipher.doFinal(bArr);
                    mac.init(hMacKey);
                    mac.update(bytes);
                    mac.update(doFinal);
                    mac.update(generate);
                    byte[] doFinal2 = mac.doFinal();
                    byte[] bArr2 = new byte[bytes.length + doFinal.length + generate.length + doFinal2.length];
                    System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
                    System.arraycopy(doFinal, 0, bArr2, bytes.length, doFinal.length);
                    System.arraycopy(generate, 0, bArr2, bytes.length + doFinal.length, generate.length);
                    System.arraycopy(doFinal2, 0, bArr2, bytes.length + doFinal.length + generate.length, doFinal2.length);
                    Logger.verbose(str2 + ":encrypt", "Finished encryption");
                    return prefixWithEncodeVersion(bArr2);
                }
                throw new IllegalStateException("KeyLoader must not be null.");
            } catch (InvalidAlgorithmParameterException e10) {
                e = e10;
                str = ClientException.INVALID_ALG_PARAMETER;
                throw new ClientException(str, e.getMessage(), e);
            } catch (InvalidKeyException e11) {
                e = e11;
                str = ClientException.INVALID_KEY;
                throw new ClientException(str, e.getMessage(), e);
            } catch (NoSuchAlgorithmException e12) {
                e = e12;
                str = "no_such_algorithm";
                throw new ClientException(str, e.getMessage(), e);
            } catch (BadPaddingException e13) {
                e = e13;
                str = ClientException.BAD_PADDING;
                throw new ClientException(str, e.getMessage(), e);
            } catch (IllegalBlockSizeException e14) {
                e = e14;
                str = ClientException.INVALID_BLOCK_SIZE;
                throw new ClientException(str, e.getMessage(), e);
            } catch (NoSuchPaddingException e15) {
                e = e15;
                str = ClientException.NO_SUCH_PADDING;
                throw new ClientException(str, e.getMessage(), e);
            }
        }
        throw new NullPointerException("plaintext is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    public IKeyAccessor generateDerivedKey(byte[] bArr, byte[] bArr2, CryptoSuite cryptoSuite) {
        throw new UnsupportedOperationException();
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    public Certificate[] getCertificateChain() {
        throw new UnsupportedOperationException();
    }

    @NonNull
    public abstract List<AbstractSecretKeyLoader> getKeyLoaderForDecryption(@NonNull byte[] bArr);

    @NonNull
    public abstract AbstractSecretKeyLoader getKeyLoaderForEncryption();

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    public SecureHardwareState getSecureHardwareState() {
        return SecureHardwareState.FALSE;
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    public byte[] getThumbprint() {
        throw new UnsupportedOperationException();
    }

    protected void handleDecryptionFailure(@NonNull String str, @NonNull Exception exc) {
        if (str != null) {
            if (exc != null) {
                return;
            }
            throw new NullPointerException("exception is marked non-null but is null");
        }
        throw new NullPointerException("keyAlias is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    public byte[] sign(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    @Override // com.microsoft.identity.common.java.crypto.IKeyAccessor
    public boolean verify(byte[] bArr, byte[] bArr2) {
        throw new UnsupportedOperationException();
    }

    StorageEncryptionManager(@NonNull IVGenerator iVGenerator) {
        if (iVGenerator != null) {
            this.mGenerator = iVGenerator;
            return;
        }
        throw new NullPointerException("generator is marked non-null but is null");
    }
}
