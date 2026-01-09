package com.microsoft.identity.common.java.crypto;

import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import com.microsoft.identity.common.java.opentelemetry.CryptoFactoryTelemetryHelper;
import com.microsoft.identity.common.java.opentelemetry.CryptoObjectName;
import com.microsoft.identity.common.java.opentelemetry.ICryptoOperation;
import java.security.InvalidKeyException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class BasicHMacSigner implements IHMacSigner {
    private final ICryptoFactory mCryptoFactory;

    /* renamed from: com.microsoft.identity.common.java.crypto.BasicHMacSigner$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements ICryptoOperation<byte[]> {
        final /* synthetic */ byte[] val$dataToBeSigned;
        final /* synthetic */ String val$hmacAlgorithm;
        final /* synthetic */ byte[] val$keyData;

        AnonymousClass1(byte[] bArr, String str, byte[] bArr2) {
            this.val$keyData = bArr;
            this.val$hmacAlgorithm = str;
            this.val$dataToBeSigned = bArr2;
        }

        @Override // com.microsoft.identity.common.java.opentelemetry.ICryptoOperation
        public byte[] perform() {
            return BasicHMacSigner.this.signWithMac(this.val$keyData, this.val$hmacAlgorithm, this.val$dataToBeSigned);
        }
    }

    public BasicHMacSigner(ICryptoFactory iCryptoFactory) {
        this.mCryptoFactory = iCryptoFactory;
    }

    @Override // com.microsoft.identity.common.java.crypto.IHMacSigner
    public byte[] sign(byte[] bArr, @NonNull String str, byte[] bArr2) {
        if (str != null) {
            return (byte[]) CryptoFactoryTelemetryHelper.performCryptoOperationAndUploadTelemetry(CryptoObjectName.Mac, str, this.mCryptoFactory, new AnonymousClass1(bArr, str, bArr2));
        }
        throw new NullPointerException("hmacAlgorithm is marked non-null but is null");
    }

    public byte[] signWithMac(byte[] bArr, @NonNull String str, byte[] bArr2) {
        if (str != null) {
            try {
                Mac mac = this.mCryptoFactory.getMac(str);
                mac.init(new SecretKeySpec(bArr, str));
                return mac.doFinal(bArr2);
            } catch (IllegalStateException e10) {
                throw new ClientException(ErrorStrings.ENCRYPTION_ERROR, e10.getMessage(), e10);
            } catch (InvalidKeyException e11) {
                throw new ClientException(ClientException.INVALID_KEY, e11.getMessage(), e11);
            }
        }
        throw new NullPointerException("hmacAlgorithm is marked non-null but is null");
    }
}
