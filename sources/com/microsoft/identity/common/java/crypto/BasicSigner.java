package com.microsoft.identity.common.java.crypto;

import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.opentelemetry.CryptoFactoryTelemetryHelper;
import com.microsoft.identity.common.java.opentelemetry.CryptoObjectName;
import com.microsoft.identity.common.java.opentelemetry.ICryptoOperation;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class BasicSigner implements ISigner {
    private final ICryptoFactory mCryptoFactory;

    /* renamed from: com.microsoft.identity.common.java.crypto.BasicSigner$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements ICryptoOperation<byte[]> {
        final /* synthetic */ byte[] val$dataToBeSigned;
        final /* synthetic */ PrivateKey val$key;
        final /* synthetic */ String val$signingAlgorithm;

        AnonymousClass1(PrivateKey privateKey, String str, byte[] bArr) {
            this.val$key = privateKey;
            this.val$signingAlgorithm = str;
            this.val$dataToBeSigned = bArr;
        }

        @Override // com.microsoft.identity.common.java.opentelemetry.ICryptoOperation
        public byte[] perform() {
            return BasicSigner.this.signWithSignature(this.val$key, this.val$signingAlgorithm, this.val$dataToBeSigned);
        }
    }

    public BasicSigner(ICryptoFactory iCryptoFactory) {
        this.mCryptoFactory = iCryptoFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] signWithSignature(@NonNull PrivateKey privateKey, @NonNull String str, byte[] bArr) {
        if (privateKey != null) {
            if (str != null) {
                try {
                    Signature signature = this.mCryptoFactory.getSignature(str);
                    signature.initSign(privateKey);
                    signature.update(bArr);
                    return signature.sign();
                } catch (InvalidKeyException e10) {
                    throw new ClientException(ClientException.INVALID_KEY, e10.getMessage(), e10);
                } catch (SignatureException e11) {
                    throw new ClientException(ClientException.SIGNING_FAILURE, e11.getMessage(), e11);
                }
            }
            throw new NullPointerException("signingAlgorithm is marked non-null but is null");
        }
        throw new NullPointerException("key is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.ISigner
    public byte[] sign(@NonNull PrivateKey privateKey, @NonNull String str, byte[] bArr) {
        if (privateKey != null) {
            if (str != null) {
                return (byte[]) CryptoFactoryTelemetryHelper.performCryptoOperationAndUploadTelemetry(CryptoObjectName.Signature, str, this.mCryptoFactory, new AnonymousClass1(privateKey, str, bArr));
            }
            throw new NullPointerException("signingAlgorithm is marked non-null but is null");
        }
        throw new NullPointerException("key is marked non-null but is null");
    }
}
