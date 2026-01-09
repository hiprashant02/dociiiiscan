package com.microsoft.identity.common.java.crypto;

import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.opentelemetry.CryptoFactoryTelemetryHelper;
import com.microsoft.identity.common.java.opentelemetry.CryptoObjectName;
import com.microsoft.identity.common.java.opentelemetry.ICryptoOperation;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class BasicDecryptor implements IDecryptor {
    private final ICryptoFactory mCryptoFactory;

    /* renamed from: com.microsoft.identity.common.java.crypto.BasicDecryptor$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements ICryptoOperation<byte[]> {
        final /* synthetic */ byte[] val$dataToBeDecrypted;
        final /* synthetic */ String val$decryptAlgorithm;
        final /* synthetic */ byte[] val$iv;
        final /* synthetic */ Key val$key;

        AnonymousClass1(Key key, String str, byte[] bArr, byte[] bArr2) {
            this.val$key = key;
            this.val$decryptAlgorithm = str;
            this.val$iv = bArr;
            this.val$dataToBeDecrypted = bArr2;
        }

        @Override // com.microsoft.identity.common.java.opentelemetry.ICryptoOperation
        public byte[] perform() {
            return BasicDecryptor.this.decryptWithIvInternal(this.val$key, this.val$decryptAlgorithm, this.val$iv, this.val$dataToBeDecrypted);
        }
    }

    /* renamed from: com.microsoft.identity.common.java.crypto.BasicDecryptor$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements ICryptoOperation<byte[]> {
        final /* synthetic */ byte[] val$aad;
        final /* synthetic */ byte[] val$dataToBeDecrypted;
        final /* synthetic */ String val$decryptAlgorithm;
        final /* synthetic */ byte[] val$iv;
        final /* synthetic */ Key val$key;
        final /* synthetic */ int val$tagLength;

        AnonymousClass2(Key key, String str, byte[] bArr, byte[] bArr2, int i10, byte[] bArr3) {
            this.val$key = key;
            this.val$decryptAlgorithm = str;
            this.val$iv = bArr;
            this.val$dataToBeDecrypted = bArr2;
            this.val$tagLength = i10;
            this.val$aad = bArr3;
        }

        @Override // com.microsoft.identity.common.java.opentelemetry.ICryptoOperation
        public byte[] perform() {
            return BasicDecryptor.this.decryptWithGcmInternal(this.val$key, this.val$decryptAlgorithm, this.val$iv, this.val$dataToBeDecrypted, this.val$tagLength, this.val$aad);
        }
    }

    public BasicDecryptor(ICryptoFactory iCryptoFactory) {
        this.mCryptoFactory = iCryptoFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] decryptWithGcmInternal(@NonNull Key key, @NonNull String str, byte[] bArr, byte[] bArr2, int i10, byte[] bArr3) {
        if (key != null) {
            if (str != null) {
                Cipher cipher = this.mCryptoFactory.getCipher(str);
                try {
                    cipher.init(2, key, new GCMParameterSpec(i10 * 8, bArr));
                    if (bArr3 != null) {
                        cipher.updateAAD(bArr3);
                    }
                    return cipher.doFinal(bArr2);
                } catch (InvalidAlgorithmParameterException e10) {
                    throw new ClientException(ClientException.INVALID_ALG_PARAMETER, e10.getMessage(), e10);
                } catch (InvalidKeyException e11) {
                    throw new ClientException(ClientException.INVALID_KEY, e11.getMessage(), e11);
                } catch (BadPaddingException e12) {
                    throw new ClientException(ClientException.BAD_PADDING, e12.getMessage(), e12);
                } catch (IllegalBlockSizeException e13) {
                    throw new ClientException(ClientException.INVALID_BLOCK_SIZE, e13.getMessage(), e13);
                }
            }
            throw new NullPointerException("decryptAlgorithm is marked non-null but is null");
        }
        throw new NullPointerException("key is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] decryptWithIvInternal(@NonNull Key key, @NonNull String str, byte[] bArr, byte[] bArr2) {
        if (key != null) {
            if (str != null) {
                Cipher cipher = this.mCryptoFactory.getCipher(str);
                if (bArr != null) {
                    try {
                        if (bArr.length > 0) {
                            cipher.init(2, key, new IvParameterSpec(bArr));
                            return cipher.doFinal(bArr2);
                        }
                    } catch (InvalidAlgorithmParameterException e10) {
                        throw new ClientException(ClientException.INVALID_ALG_PARAMETER, e10.getMessage(), e10);
                    } catch (InvalidKeyException e11) {
                        throw new ClientException(ClientException.INVALID_KEY, e11.getMessage(), e11);
                    } catch (BadPaddingException e12) {
                        throw new ClientException(ClientException.BAD_PADDING, e12.getMessage(), e12);
                    } catch (IllegalBlockSizeException e13) {
                        throw new ClientException(ClientException.INVALID_BLOCK_SIZE, e13.getMessage(), e13);
                    }
                }
                cipher.init(2, key);
                return cipher.doFinal(bArr2);
            }
            throw new NullPointerException("decryptAlgorithm is marked non-null but is null");
        }
        throw new NullPointerException("key is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDecryptor
    public byte[] decryptWithGcm(@NonNull Key key, @NonNull String str, byte[] bArr, byte[] bArr2, int i10, byte[] bArr3) {
        if (key != null) {
            if (str != null) {
                return (byte[]) CryptoFactoryTelemetryHelper.performCryptoOperationAndUploadTelemetry(CryptoObjectName.Cipher, str, this.mCryptoFactory, new AnonymousClass2(key, str, bArr, bArr2, i10, bArr3));
            }
            throw new NullPointerException("decryptAlgorithm is marked non-null but is null");
        }
        throw new NullPointerException("key is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDecryptor
    public byte[] decryptWithIv(@NonNull Key key, @NonNull String str, byte[] bArr, byte[] bArr2) {
        if (key != null) {
            if (str != null) {
                return (byte[]) CryptoFactoryTelemetryHelper.performCryptoOperationAndUploadTelemetry(CryptoObjectName.Cipher, str, this.mCryptoFactory, new AnonymousClass1(key, str, bArr, bArr2));
            }
            throw new NullPointerException("decryptAlgorithm is marked non-null but is null");
        }
        throw new NullPointerException("key is marked non-null but is null");
    }
}
