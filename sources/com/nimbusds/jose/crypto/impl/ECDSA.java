package com.nimbusds.jose.crypto.impl;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.jwk.Curve;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.ECKey;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes2.dex */
public class ECDSA {
    private ECDSA() {
    }

    public static int getSignatureByteArrayLength(JWSAlgorithm jWSAlgorithm) {
        if (jWSAlgorithm.equals(JWSAlgorithm.ES256) || jWSAlgorithm.equals(JWSAlgorithm.ES256K)) {
            return 64;
        }
        if (jWSAlgorithm.equals(JWSAlgorithm.ES384)) {
            return 96;
        }
        if (jWSAlgorithm.equals(JWSAlgorithm.ES512)) {
            return Sdk$SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE;
        }
        throw new JOSEException(AlgorithmSupportMessage.unsupportedJWSAlgorithm(jWSAlgorithm, ECDSAProvider.SUPPORTED_ALGORITHMS));
    }

    public static Signature getSignerAndVerifier(JWSAlgorithm jWSAlgorithm, Provider provider) {
        String str = "SHA256withECDSA";
        if (!jWSAlgorithm.equals(JWSAlgorithm.ES256) && !jWSAlgorithm.equals(JWSAlgorithm.ES256K)) {
            if (jWSAlgorithm.equals(JWSAlgorithm.ES384)) {
                str = "SHA384withECDSA";
            } else if (jWSAlgorithm.equals(JWSAlgorithm.ES512)) {
                str = "SHA512withECDSA";
            } else {
                throw new JOSEException(AlgorithmSupportMessage.unsupportedJWSAlgorithm(jWSAlgorithm, ECDSAProvider.SUPPORTED_ALGORITHMS));
            }
        }
        try {
            if (provider != null) {
                return Signature.getInstance(str, provider);
            }
            return Signature.getInstance(str);
        } catch (NoSuchAlgorithmException e10) {
            throw new JOSEException("Unsupported ECDSA algorithm: " + e10.getMessage(), e10);
        }
    }

    public static JWSAlgorithm resolveAlgorithm(ECKey eCKey) {
        return resolveAlgorithm(Curve.forECParameterSpec(eCKey.getParams()));
    }

    public static byte[] transcodeSignatureToConcat(byte[] bArr, int i10) {
        int i11;
        if (bArr.length >= 8 && bArr[0] == 48) {
            byte b10 = bArr[1];
            if (b10 > 0) {
                i11 = 2;
            } else if (b10 == -127) {
                i11 = 3;
            } else {
                throw new JOSEException("Invalid ECDSA signature format");
            }
            int i12 = bArr[i11 + 1];
            int i13 = i12;
            while (i13 > 0 && bArr[((i11 + 2) + i12) - i13] == 0) {
                i13--;
            }
            int i14 = i11 + 2 + i12;
            int i15 = bArr[i14 + 1];
            int i16 = i15;
            while (i16 > 0 && bArr[((i14 + 2) + i15) - i16] == 0) {
                i16--;
            }
            int max = Math.max(Math.max(i13, i16), i10 / 2);
            int i17 = bArr[i11 - 1];
            if ((i17 & LoaderCallbackInterface.INIT_FAILED) == bArr.length - i11 && (i17 & LoaderCallbackInterface.INIT_FAILED) == i12 + 2 + 2 + i15 && bArr[i11] == 2 && bArr[i14] == 2) {
                int i18 = max * 2;
                byte[] bArr2 = new byte[i18];
                System.arraycopy(bArr, i14 - i13, bArr2, max - i13, i13);
                System.arraycopy(bArr, ((i14 + 2) + i15) - i16, bArr2, i18 - i16, i16);
                return bArr2;
            }
            throw new JOSEException("Invalid ECDSA signature format");
        }
        throw new JOSEException("Invalid ECDSA signature format");
    }

    public static byte[] transcodeSignatureToDER(byte[] bArr) {
        int i10;
        int i11;
        byte[] bArr2;
        int length = bArr.length / 2;
        int i12 = length;
        while (i12 > 0 && bArr[length - i12] == 0) {
            i12--;
        }
        int i13 = length - i12;
        if (bArr[i13] < 0) {
            i10 = i12 + 1;
        } else {
            i10 = i12;
        }
        int i14 = length;
        while (i14 > 0 && bArr[(length * 2) - i14] == 0) {
            i14--;
        }
        int i15 = (length * 2) - i14;
        if (bArr[i15] < 0) {
            i11 = i14 + 1;
        } else {
            i11 = i14;
        }
        int i16 = i10 + 2 + 2 + i11;
        if (i16 <= 255) {
            int i17 = 1;
            if (i16 < 128) {
                bArr2 = new byte[i10 + 4 + 2 + i11];
            } else {
                bArr2 = new byte[i10 + 5 + 2 + i11];
                bArr2[1] = -127;
                i17 = 2;
            }
            bArr2[0] = 48;
            int i18 = i17 + 1;
            bArr2[i17] = (byte) i16;
            int i19 = i18 + 1;
            bArr2[i18] = 2;
            bArr2[i19] = (byte) i10;
            int i20 = i19 + 1 + i10;
            System.arraycopy(bArr, i13, bArr2, i20 - i12, i12);
            int i21 = i20 + 1;
            bArr2[i20] = 2;
            bArr2[i21] = (byte) i11;
            System.arraycopy(bArr, i15, bArr2, ((i21 + 1) + i11) - i14, i14);
            return bArr2;
        }
        throw new JOSEException("Invalid ECDSA signature format");
    }

    public static JWSAlgorithm resolveAlgorithm(Curve curve) {
        if (curve != null) {
            if (Curve.P_256.equals(curve)) {
                return JWSAlgorithm.ES256;
            }
            if (Curve.SECP256K1.equals(curve)) {
                return JWSAlgorithm.ES256K;
            }
            if (Curve.P_384.equals(curve)) {
                return JWSAlgorithm.ES384;
            }
            if (Curve.P_521.equals(curve)) {
                return JWSAlgorithm.ES512;
            }
            throw new JOSEException("Unexpected curve: " + curve);
        }
        throw new JOSEException("The EC key curve is not supported, must be P-256, P-384 or P-521");
    }
}
