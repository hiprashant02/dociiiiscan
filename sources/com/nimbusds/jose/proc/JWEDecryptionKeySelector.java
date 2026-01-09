package com.nimbusds.jose.proc;

import com.nimbusds.jose.EncryptionMethod;
import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.JWEHeader;
import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.JWKMatcher;
import com.nimbusds.jose.jwk.JWKSelector;
import com.nimbusds.jose.jwk.KeyConverter;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import java.security.Key;
import java.security.PrivateKey;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import javax.crypto.SecretKey;
/* loaded from: classes2.dex */
public class JWEDecryptionKeySelector<C extends SecurityContext> extends AbstractJWKSelectorWithSource<C> implements JWEKeySelector<C> {
    private final JWEAlgorithm jweAlg;
    private final EncryptionMethod jweEnc;

    public JWEDecryptionKeySelector(JWEAlgorithm jWEAlgorithm, EncryptionMethod encryptionMethod, JWKSource<C> jWKSource) {
        super(jWKSource);
        if (jWEAlgorithm != null) {
            this.jweAlg = jWEAlgorithm;
            if (encryptionMethod != null) {
                this.jweEnc = encryptionMethod;
                return;
            }
            throw new IllegalArgumentException("The JWE encryption method must not be null");
        }
        throw new IllegalArgumentException("The JWE algorithm must not be null");
    }

    protected JWKMatcher createJWKMatcher(JWEHeader jWEHeader) {
        if (!getExpectedJWEAlgorithm().equals(jWEHeader.getAlgorithm()) || !getExpectedJWEEncryptionMethod().equals(jWEHeader.getEncryptionMethod())) {
            return null;
        }
        return JWKMatcher.forJWEHeader(jWEHeader);
    }

    public JWEAlgorithm getExpectedJWEAlgorithm() {
        return this.jweAlg;
    }

    public EncryptionMethod getExpectedJWEEncryptionMethod() {
        return this.jweEnc;
    }

    @Override // com.nimbusds.jose.proc.AbstractJWKSelectorWithSource
    public /* bridge */ /* synthetic */ JWKSource getJWKSource() {
        return super.getJWKSource();
    }

    @Override // com.nimbusds.jose.proc.JWEKeySelector
    public List<Key> selectJWEKeys(JWEHeader jWEHeader, C c10) {
        if (this.jweAlg.equals(jWEHeader.getAlgorithm()) && this.jweEnc.equals(jWEHeader.getEncryptionMethod())) {
            List<JWK> list = getJWKSource().get(new JWKSelector(createJWKMatcher(jWEHeader)), c10);
            LinkedList linkedList = new LinkedList();
            for (Key key : KeyConverter.toJavaKeys(list)) {
                if ((key instanceof PrivateKey) || (key instanceof SecretKey)) {
                    linkedList.add(key);
                }
            }
            return linkedList;
        }
        return Collections.emptyList();
    }
}
