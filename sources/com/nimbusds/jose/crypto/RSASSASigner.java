package com.nimbusds.jose.crypto;

import com.microsoft.identity.common.java.platform.AbstractDevicePopManager;
import com.nimbusds.jose.ActionRequiredForJWSCompletionException;
import com.nimbusds.jose.CompletableJWSObjectSigning;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.JWSSignerOption;
import com.nimbusds.jose.crypto.impl.RSAKeyUtils;
import com.nimbusds.jose.crypto.impl.RSASSA;
import com.nimbusds.jose.crypto.impl.RSASSAProvider;
import com.nimbusds.jose.crypto.opts.AllowWeakRSAKey;
import com.nimbusds.jose.crypto.opts.OptionUtils;
import com.nimbusds.jose.crypto.opts.UserAuthenticationRequired;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.util.Base64URL;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.util.Collections;
import java.util.Set;
/* loaded from: classes2.dex */
public class RSASSASigner extends RSASSAProvider implements JWSSigner {
    private final Set<JWSSignerOption> opts;
    private final PrivateKey privateKey;

    /* renamed from: com.nimbusds.jose.crypto.RSASSASigner$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    class AnonymousClass1 implements CompletableJWSObjectSigning {
        final /* synthetic */ Signature val$signer;
        final /* synthetic */ byte[] val$signingInput;

        AnonymousClass1(byte[] bArr, Signature signature) {
            this.val$signingInput = bArr;
            this.val$signer = signature;
        }

        @Override // com.nimbusds.jose.CompletableJWSObjectSigning
        public Base64URL complete() {
            return RSASSASigner.this.sign(this.val$signingInput, this.val$signer);
        }
    }

    public RSASSASigner(PrivateKey privateKey) {
        this(privateKey, false);
    }

    private Signature getInitiatedSignature(JWSHeader jWSHeader) {
        Signature signerAndVerifier = RSASSA.getSignerAndVerifier(jWSHeader.getAlgorithm(), getJCAContext().getProvider());
        try {
            signerAndVerifier.initSign(this.privateKey);
            return signerAndVerifier;
        } catch (InvalidKeyException e10) {
            throw new JOSEException("Invalid private RSA key: " + e10.getMessage(), e10);
        }
    }

    public PrivateKey getPrivateKey() {
        return this.privateKey;
    }

    @Override // com.nimbusds.jose.JWSSigner
    public Base64URL sign(JWSHeader jWSHeader, byte[] bArr) {
        Signature initiatedSignature = getInitiatedSignature(jWSHeader);
        if (!OptionUtils.optionIsPresent(this.opts, UserAuthenticationRequired.class)) {
            return sign(bArr, initiatedSignature);
        }
        throw new ActionRequiredForJWSCompletionException("Authenticate user to complete signing", UserAuthenticationRequired.getInstance(), new AnonymousClass1(bArr, initiatedSignature));
    }

    @Deprecated
    public RSASSASigner(PrivateKey privateKey, boolean z10) {
        this(privateKey, z10 ? Collections.singleton(AllowWeakRSAKey.getInstance()) : Collections.emptySet());
    }

    public RSASSASigner(PrivateKey privateKey, Set<JWSSignerOption> set) {
        int keyBitLength;
        if (AbstractDevicePopManager.KeyPairGeneratorAlgorithms.RSA.equalsIgnoreCase(privateKey.getAlgorithm())) {
            this.privateKey = privateKey;
            set = set == null ? Collections.emptySet() : set;
            this.opts = set;
            if (!OptionUtils.optionIsPresent(set, AllowWeakRSAKey.class) && (keyBitLength = RSAKeyUtils.keyBitLength(privateKey)) > 0 && keyBitLength < 2048) {
                throw new IllegalArgumentException("The RSA key size must be at least 2048 bits");
            }
            return;
        }
        throw new IllegalArgumentException("The private key algorithm must be RSA");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Base64URL sign(byte[] bArr, Signature signature) {
        try {
            signature.update(bArr);
            return Base64URL.encode(signature.sign());
        } catch (SignatureException e10) {
            throw new JOSEException("RSA signature exception: " + e10.getMessage(), e10);
        }
    }

    public RSASSASigner(RSAKey rSAKey) {
        this(RSAKeyUtils.toRSAPrivateKey(rSAKey));
    }

    @Deprecated
    public RSASSASigner(RSAKey rSAKey, boolean z10) {
        this(RSAKeyUtils.toRSAPrivateKey(rSAKey), z10);
    }
}
