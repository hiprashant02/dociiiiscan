package com.nimbusds.jose.jwk.gen;

import com.nimbusds.jose.jwk.OctetSequenceKey;
import com.nimbusds.jose.util.Base64URL;
import java.security.SecureRandom;
/* loaded from: classes2.dex */
public class OctetSequenceKeyGenerator extends JWKGenerator<OctetSequenceKey> {
    public static final int MIN_KEY_SIZE_BITS = 112;
    private SecureRandom secureRandom;
    private final int size;

    public OctetSequenceKeyGenerator(int i10) {
        if (i10 >= 112) {
            if (i10 % 8 == 0) {
                this.size = i10;
                return;
            }
            throw new IllegalArgumentException("The key size in bits must be divisible by 8");
        }
        throw new IllegalArgumentException("The key size must be at least 112 bits");
    }

    public OctetSequenceKeyGenerator secureRandom(SecureRandom secureRandom) {
        this.secureRandom = secureRandom;
        return this;
    }

    @Override // com.nimbusds.jose.jwk.gen.JWKGenerator
    public OctetSequenceKey generate() {
        byte[] bArr = new byte[this.size / 8];
        SecureRandom secureRandom = this.secureRandom;
        if (secureRandom != null) {
            secureRandom.nextBytes(bArr);
        } else {
            new SecureRandom().nextBytes(bArr);
        }
        OctetSequenceKey.Builder keyStore = new OctetSequenceKey.Builder(Base64URL.encode(bArr)).keyUse(this.use).keyOperations(this.ops).algorithm(this.alg).keyStore(this.keyStore);
        if (this.x5tKid) {
            keyStore.keyIDFromThumbprint();
        } else {
            keyStore.keyID(this.kid);
        }
        return keyStore.build();
    }
}
