package com.microsoft.identity.common.java.crypto;

import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.opentelemetry.CryptoFactoryTelemetryHelper;
import com.microsoft.identity.common.java.opentelemetry.CryptoObjectName;
import com.microsoft.identity.common.java.opentelemetry.ICryptoOperation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
/* loaded from: classes4.dex */
public class SP800108KeyGen {
    static final byte[] BIG_ENDIAN_INT_256 = ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(256).array();
    private static final String HMAC_ALGORITHM = "HMacSHA256";
    private final ICryptoFactory mCryptoFactory;

    /* renamed from: com.microsoft.identity.common.java.crypto.SP800108KeyGen$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements ICryptoOperation<byte[]> {
        final /* synthetic */ byte[] val$key;
        final /* synthetic */ ByteArrayOutputStream val$stream;

        AnonymousClass1(byte[] bArr, ByteArrayOutputStream byteArrayOutputStream) {
            this.val$key = bArr;
            this.val$stream = byteArrayOutputStream;
        }

        @Override // com.microsoft.identity.common.java.opentelemetry.ICryptoOperation
        public byte[] perform() {
            try {
                return SP800108KeyGen.this.constructNewKey(this.val$key, this.val$stream.toByteArray());
            } catch (IOException e10) {
                throw new ClientException("io_error", e10.getMessage(), e10);
            } catch (InvalidKeyException e11) {
                throw new ClientException(ClientException.INVALID_KEY, e11.getMessage(), e11);
            }
        }
    }

    public SP800108KeyGen(ICryptoFactory iCryptoFactory) {
        this.mCryptoFactory = iCryptoFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] constructNewKey(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[32];
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, KeyUtil.HMAC_ALGORITHM);
        Mac mac = this.mCryptoFactory.getMac(KeyUtil.HMAC_ALGORITHM);
        byte[] updateDataInput = updateDataInput((byte) 1, bArr2);
        mac.init(secretKeySpec);
        mac.update(updateDataInput);
        System.arraycopy(mac.doFinal(), 0, bArr3, 0, 32);
        mac.reset();
        return bArr3;
    }

    private static byte[] updateDataInput(byte b10, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length + 4);
        byteArrayOutputStream.write(b10 >>> 24);
        byteArrayOutputStream.write(b10 >>> 16);
        byteArrayOutputStream.write(b10 >>> 8);
        byteArrayOutputStream.write(b10);
        byteArrayOutputStream.write(bArr);
        return byteArrayOutputStream.toByteArray();
    }

    public byte[] generateDerivedKey(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(bArr2);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(bArr3);
        byteArrayOutputStream.write(BIG_ENDIAN_INT_256);
        return Arrays.copyOf((byte[]) CryptoFactoryTelemetryHelper.performCryptoOperationAndUploadTelemetry(CryptoObjectName.Mac, HMAC_ALGORITHM, this.mCryptoFactory, new AnonymousClass1(bArr, byteArrayOutputStream)), 32);
    }
}
