package com.nimbusds.jose.crypto;

import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import com.nimbusds.jose.CriticalHeaderParamsAware;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.JWEDecrypter;
import com.nimbusds.jose.JWEHeader;
import com.nimbusds.jose.crypto.impl.AESCryptoProvider;
import com.nimbusds.jose.crypto.impl.AESGCMKW;
import com.nimbusds.jose.crypto.impl.AESKW;
import com.nimbusds.jose.crypto.impl.AlgorithmSupportMessage;
import com.nimbusds.jose.crypto.impl.AuthenticatedCipherText;
import com.nimbusds.jose.crypto.impl.ContentCryptoProvider;
import com.nimbusds.jose.crypto.impl.CriticalHeaderParamsDeferral;
import com.nimbusds.jose.jwk.OctetSequenceKey;
import com.nimbusds.jose.util.Base64URL;
import java.util.Set;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
/* loaded from: classes2.dex */
public class AESDecrypter extends AESCryptoProvider implements JWEDecrypter, CriticalHeaderParamsAware {
    private final CriticalHeaderParamsDeferral critPolicy;

    public AESDecrypter(SecretKey secretKey) {
        this(secretKey, null);
    }

    @Override // com.nimbusds.jose.JWEDecrypter
    public byte[] decrypt(JWEHeader jWEHeader, Base64URL base64URL, Base64URL base64URL2, Base64URL base64URL3, Base64URL base64URL4) {
        SecretKey unwrapCEK;
        if (base64URL != null) {
            if (base64URL2 != null) {
                if (base64URL4 != null) {
                    this.critPolicy.ensureHeaderPasses(jWEHeader);
                    JWEAlgorithm algorithm = jWEHeader.getAlgorithm();
                    int cekBitLength = jWEHeader.getEncryptionMethod().cekBitLength();
                    if (!algorithm.equals(JWEAlgorithm.A128KW) && !algorithm.equals(JWEAlgorithm.A192KW) && !algorithm.equals(JWEAlgorithm.A256KW)) {
                        if (!algorithm.equals(JWEAlgorithm.A128GCMKW) && !algorithm.equals(JWEAlgorithm.A192GCMKW) && !algorithm.equals(JWEAlgorithm.A256GCMKW)) {
                            throw new JOSEException(AlgorithmSupportMessage.unsupportedJWEAlgorithm(algorithm, AESCryptoProvider.SUPPORTED_ALGORITHMS));
                        }
                        if (jWEHeader.getIV() != null) {
                            byte[] decode = jWEHeader.getIV().decode();
                            if (jWEHeader.getAuthTag() != null) {
                                unwrapCEK = AESGCMKW.decryptCEK(getKey(), decode, new AuthenticatedCipherText(base64URL.decode(), jWEHeader.getAuthTag().decode()), cekBitLength, getJCAContext().getKeyEncryptionProvider());
                            } else {
                                throw new JOSEException("Missing JWE \"tag\" header parameter");
                            }
                        } else {
                            throw new JOSEException("Missing JWE \"iv\" header parameter");
                        }
                    } else {
                        unwrapCEK = AESKW.unwrapCEK(getKey(), base64URL.decode(), getJCAContext().getKeyEncryptionProvider());
                    }
                    return ContentCryptoProvider.decrypt(jWEHeader, base64URL, base64URL2, base64URL3, base64URL4, unwrapCEK, getJCAContext());
                }
                throw new JOSEException("Missing JWE authentication tag");
            }
            throw new JOSEException("Missing JWE initialization vector (IV)");
        }
        throw new JOSEException("Missing JWE encrypted key");
    }

    @Override // com.nimbusds.jose.CriticalHeaderParamsAware
    public Set<String> getDeferredCriticalHeaderParams() {
        return this.critPolicy.getProcessedCriticalHeaderParams();
    }

    @Override // com.nimbusds.jose.CriticalHeaderParamsAware
    public Set<String> getProcessedCriticalHeaderParams() {
        return this.critPolicy.getProcessedCriticalHeaderParams();
    }

    public AESDecrypter(byte[] bArr) {
        this(new SecretKeySpec(bArr, AES256KeyLoader.AES_ALGORITHM));
    }

    public AESDecrypter(OctetSequenceKey octetSequenceKey) {
        this(octetSequenceKey.toSecretKey(AES256KeyLoader.AES_ALGORITHM));
    }

    public AESDecrypter(SecretKey secretKey, Set<String> set) {
        super(secretKey);
        CriticalHeaderParamsDeferral criticalHeaderParamsDeferral = new CriticalHeaderParamsDeferral();
        this.critPolicy = criticalHeaderParamsDeferral;
        criticalHeaderParamsDeferral.setDeferredCriticalHeaderParams(set);
    }
}
