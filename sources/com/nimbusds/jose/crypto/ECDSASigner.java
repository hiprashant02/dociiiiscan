package com.nimbusds.jose.crypto;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.crypto.impl.AlgorithmSupportMessage;
import com.nimbusds.jose.crypto.impl.ECDSA;
import com.nimbusds.jose.crypto.impl.ECDSAProvider;
import com.nimbusds.jose.jwk.Curve;
import com.nimbusds.jose.jwk.ECKey;
import com.nimbusds.jose.util.Base64URL;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.ECPrivateKey;
/* loaded from: classes2.dex */
public class ECDSASigner extends ECDSAProvider implements JWSSigner {
    private final PrivateKey privateKey;

    public ECDSASigner(ECPrivateKey eCPrivateKey) {
        super(ECDSA.resolveAlgorithm(eCPrivateKey));
        this.privateKey = eCPrivateKey;
    }

    public PrivateKey getPrivateKey() {
        return this.privateKey;
    }

    @Override // com.nimbusds.jose.JWSSigner
    public Base64URL sign(JWSHeader jWSHeader, byte[] bArr) {
        JWSAlgorithm algorithm = jWSHeader.getAlgorithm();
        if (supportedJWSAlgorithms().contains(algorithm)) {
            try {
                Signature signerAndVerifier = ECDSA.getSignerAndVerifier(algorithm, getJCAContext().getProvider());
                signerAndVerifier.initSign(this.privateKey, getJCAContext().getSecureRandom());
                signerAndVerifier.update(bArr);
                return Base64URL.encode(ECDSA.transcodeSignatureToConcat(signerAndVerifier.sign(), ECDSA.getSignatureByteArrayLength(jWSHeader.getAlgorithm())));
            } catch (InvalidKeyException | SignatureException e10) {
                throw new JOSEException(e10.getMessage(), e10);
            }
        }
        throw new JOSEException(AlgorithmSupportMessage.unsupportedJWSAlgorithm(algorithm, supportedJWSAlgorithms()));
    }

    public ECDSASigner(PrivateKey privateKey, Curve curve) {
        super(ECDSA.resolveAlgorithm(curve));
        if ("EC".equalsIgnoreCase(privateKey.getAlgorithm())) {
            this.privateKey = privateKey;
            return;
        }
        throw new IllegalArgumentException("The private key algorithm must be EC");
    }

    public ECDSASigner(ECKey eCKey) {
        super(ECDSA.resolveAlgorithm(eCKey.getCurve()));
        if (eCKey.isPrivate()) {
            this.privateKey = eCKey.toPrivateKey();
            return;
        }
        throw new JOSEException("The EC JWK doesn't contain a private part");
    }
}
