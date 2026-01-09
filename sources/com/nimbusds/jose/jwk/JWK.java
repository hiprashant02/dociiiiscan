package com.nimbusds.jose.jwk;

import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import com.microsoft.identity.common.java.jwt.AbstractJwtRequest;
import com.nimbusds.jose.Algorithm;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.jwk.ECKey;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.util.Base64;
import com.nimbusds.jose.util.Base64URL;
import com.nimbusds.jose.util.JSONArrayUtils;
import com.nimbusds.jose.util.JSONObjectUtils;
import com.nimbusds.jose.util.X509CertChainUtils;
import com.nimbusds.jose.util.X509CertUtils;
import java.io.Serializable;
import java.net.URI;
import java.security.KeyPair;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECParameterSpec;
import java.text.ParseException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
/* loaded from: classes2.dex */
public abstract class JWK implements Serializable {
    public static final String MIME_TYPE = "application/jwk+json; charset=UTF-8";
    private static final long serialVersionUID = 1;
    private final Algorithm alg;
    private final KeyStore keyStore;
    private final String kid;
    private final KeyType kty;
    private final Set<KeyOperation> ops;
    private final List<X509Certificate> parsedX5c;
    private final KeyUse use;
    private final List<Base64> x5c;
    @Deprecated
    private final Base64URL x5t;
    private final Base64URL x5t256;
    private final URI x5u;

    /* JADX INFO: Access modifiers changed from: protected */
    public JWK(KeyType keyType, KeyUse keyUse, Set<KeyOperation> set, Algorithm algorithm, String str, URI uri, Base64URL base64URL, Base64URL base64URL2, List<Base64> list, KeyStore keyStore) {
        if (keyType != null) {
            this.kty = keyType;
            if (KeyUseAndOpsConsistency.areConsistent(keyUse, set)) {
                this.use = keyUse;
                this.ops = set;
                this.alg = algorithm;
                this.kid = str;
                this.x5u = uri;
                this.x5t = base64URL;
                this.x5t256 = base64URL2;
                if (list != null && list.isEmpty()) {
                    throw new IllegalArgumentException("The X.509 certificate chain \"x5c\" must not be empty");
                }
                this.x5c = list;
                try {
                    this.parsedX5c = X509CertChainUtils.parse(list);
                    this.keyStore = keyStore;
                    return;
                } catch (ParseException e10) {
                    throw new IllegalArgumentException("Invalid X.509 certificate chain \"x5c\": " + e10.getMessage(), e10);
                }
            }
            throw new IllegalArgumentException("The key use \"use\" and key options \"key_opts\" parameters are not consistent, see RFC 7517, section 4.3");
        }
        throw new IllegalArgumentException("The key type \"kty\" parameter must not be null");
    }

    public static JWK load(KeyStore keyStore, String str, char[] cArr) {
        Certificate certificate = keyStore.getCertificate(str);
        if (certificate == null) {
            return OctetSequenceKey.load(keyStore, str, cArr);
        }
        if (certificate.getPublicKey() instanceof RSAPublicKey) {
            return RSAKey.load(keyStore, str, cArr);
        }
        if (certificate.getPublicKey() instanceof ECPublicKey) {
            return ECKey.load(keyStore, str, cArr);
        }
        throw new JOSEException("Unsupported public key algorithm: " + certificate.getPublicKey().getAlgorithm());
    }

    private static KeyPair mergeKeyPairs(List<KeyPair> list) {
        if (list.size() == 1) {
            return list.get(0);
        }
        if (list.size() == 2) {
            return twoKeysToKeyPair(list);
        }
        throw new JOSEException("Expected key or pair of PEM-encoded keys");
    }

    public static JWK parse(String str) {
        return parse(JSONObjectUtils.parse(str));
    }

    public static JWK parseFromPEMEncodedObjects(String str) {
        List<KeyPair> parseKeys = PEMEncodedKeyParser.parseKeys(str);
        if (!parseKeys.isEmpty()) {
            KeyPair mergeKeyPairs = mergeKeyPairs(parseKeys);
            PublicKey publicKey = mergeKeyPairs.getPublic();
            PrivateKey privateKey = mergeKeyPairs.getPrivate();
            if (publicKey != null) {
                if (publicKey instanceof ECPublicKey) {
                    ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
                    ECParameterSpec params = eCPublicKey.getParams();
                    if (privateKey instanceof ECPrivateKey) {
                        validateEcCurves(eCPublicKey, (ECPrivateKey) privateKey);
                    }
                    if (privateKey != null && !(privateKey instanceof ECPrivateKey)) {
                        throw new JOSEException("Unsupported EC private key type: " + privateKey);
                    }
                    ECKey.Builder builder = new ECKey.Builder(Curve.forECParameterSpec(params), eCPublicKey);
                    if (privateKey != null) {
                        builder.privateKey((ECPrivateKey) privateKey);
                    }
                    return builder.build();
                } else if (publicKey instanceof RSAPublicKey) {
                    RSAKey.Builder builder2 = new RSAKey.Builder((RSAPublicKey) publicKey);
                    if (privateKey instanceof RSAPrivateKey) {
                        builder2.privateKey((RSAPrivateKey) privateKey);
                    } else if (privateKey != null) {
                        throw new JOSEException("Unsupported RSA private key type: " + privateKey);
                    }
                    return builder2.build();
                } else {
                    throw new JOSEException("Unsupported algorithm of PEM-encoded key: " + publicKey.getAlgorithm());
                }
            }
            throw new JOSEException("Missing PEM-encoded public key to construct JWK");
        }
        throw new JOSEException("No PEM-encoded keys found");
    }

    public static JWK parseFromPEMEncodedX509Cert(String str) {
        X509Certificate parse = X509CertUtils.parse(str);
        if (parse != null) {
            return parse(parse);
        }
        throw new JOSEException("Couldn't parse PEM-encoded X.509 certificate");
    }

    private static KeyPair twoKeysToKeyPair(List<? extends KeyPair> list) {
        KeyPair keyPair = list.get(0);
        KeyPair keyPair2 = list.get(1);
        if (keyPair.getPublic() != null && keyPair2.getPrivate() != null) {
            return new KeyPair(keyPair.getPublic(), keyPair2.getPrivate());
        }
        if (keyPair.getPrivate() != null && keyPair2.getPublic() != null) {
            return new KeyPair(keyPair2.getPublic(), keyPair.getPrivate());
        }
        throw new JOSEException("Not a public/private key pair");
    }

    private static void validateEcCurves(ECPublicKey eCPublicKey, ECPrivateKey eCPrivateKey) {
        ECParameterSpec params = eCPublicKey.getParams();
        ECParameterSpec params2 = eCPrivateKey.getParams();
        if (params.getCurve().equals(params2.getCurve())) {
            if (params.getCofactor() == params2.getCofactor()) {
                if (params.getGenerator().equals(params2.getGenerator())) {
                    if (params.getOrder().equals(params2.getOrder())) {
                        return;
                    }
                    throw new JOSEException("Public/private EC key order mismatch: " + eCPublicKey);
                }
                throw new JOSEException("Public/private EC key generator mismatch: " + eCPublicKey);
            }
            throw new JOSEException("Public/private EC key cofactor mismatch: " + eCPublicKey);
        }
        throw new JOSEException("Public/private EC key curve mismatch: " + eCPublicKey);
    }

    public Base64URL computeThumbprint() {
        return computeThumbprint(KeyUtil.HMAC_KEY_HASH_ALGORITHM);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JWK)) {
            return false;
        }
        JWK jwk = (JWK) obj;
        if (Objects.equals(this.kty, jwk.kty) && Objects.equals(this.use, jwk.use) && Objects.equals(this.ops, jwk.ops) && Objects.equals(this.alg, jwk.alg) && Objects.equals(this.kid, jwk.kid) && Objects.equals(this.x5u, jwk.x5u) && Objects.equals(this.x5t, jwk.x5t) && Objects.equals(this.x5t256, jwk.x5t256) && Objects.equals(this.x5c, jwk.x5c) && Objects.equals(this.keyStore, jwk.keyStore)) {
            return true;
        }
        return false;
    }

    public Algorithm getAlgorithm() {
        return this.alg;
    }

    public String getKeyID() {
        return this.kid;
    }

    public Set<KeyOperation> getKeyOperations() {
        return this.ops;
    }

    public KeyStore getKeyStore() {
        return this.keyStore;
    }

    public KeyType getKeyType() {
        return this.kty;
    }

    public KeyUse getKeyUse() {
        return this.use;
    }

    public List<X509Certificate> getParsedX509CertChain() {
        List<X509Certificate> list = this.parsedX5c;
        if (list == null) {
            return null;
        }
        return Collections.unmodifiableList(list);
    }

    public abstract LinkedHashMap<String, ?> getRequiredParams();

    public List<Base64> getX509CertChain() {
        List<Base64> list = this.x5c;
        if (list == null) {
            return null;
        }
        return Collections.unmodifiableList(list);
    }

    public Base64URL getX509CertSHA256Thumbprint() {
        return this.x5t256;
    }

    @Deprecated
    public Base64URL getX509CertThumbprint() {
        return this.x5t;
    }

    public URI getX509CertURL() {
        return this.x5u;
    }

    public int hashCode() {
        return Objects.hash(this.kty, this.use, this.ops, this.alg, this.kid, this.x5u, this.x5t, this.x5t256, this.x5c, this.keyStore);
    }

    public abstract boolean isPrivate();

    public abstract int size();

    public ECKey toECKey() {
        return (ECKey) this;
    }

    public Map<String, Object> toJSONObject() {
        Map<String, Object> newJSONObject = JSONObjectUtils.newJSONObject();
        newJSONObject.put("kty", this.kty.getValue());
        KeyUse keyUse = this.use;
        if (keyUse != null) {
            newJSONObject.put(AbstractJwtRequest.ClaimNames.USE, keyUse.identifier());
        }
        if (this.ops != null) {
            List<Object> newJSONArray = JSONArrayUtils.newJSONArray();
            for (KeyOperation keyOperation : this.ops) {
                newJSONArray.add(keyOperation.identifier());
            }
            newJSONObject.put("key_ops", newJSONArray);
        }
        Algorithm algorithm = this.alg;
        if (algorithm != null) {
            newJSONObject.put(AbstractJwtRequest.ClaimNames.ALG, algorithm.getName());
        }
        String str = this.kid;
        if (str != null) {
            newJSONObject.put("kid", str);
        }
        URI uri = this.x5u;
        if (uri != null) {
            newJSONObject.put("x5u", uri.toString());
        }
        Base64URL base64URL = this.x5t;
        if (base64URL != null) {
            newJSONObject.put("x5t", base64URL.toString());
        }
        Base64URL base64URL2 = this.x5t256;
        if (base64URL2 != null) {
            newJSONObject.put("x5t#S256", base64URL2.toString());
        }
        if (this.x5c != null) {
            List<Object> newJSONArray2 = JSONArrayUtils.newJSONArray();
            for (Base64 base64 : this.x5c) {
                newJSONArray2.add(base64.toString());
            }
            newJSONObject.put(AbstractJwtRequest.ClaimNames.X5C, newJSONArray2);
        }
        return newJSONObject;
    }

    public String toJSONString() {
        return JSONObjectUtils.toJSONString(toJSONObject());
    }

    public OctetKeyPair toOctetKeyPair() {
        return (OctetKeyPair) this;
    }

    public OctetSequenceKey toOctetSequenceKey() {
        return (OctetSequenceKey) this;
    }

    public abstract JWK toPublicJWK();

    public RSAKey toRSAKey() {
        return (RSAKey) this;
    }

    public String toString() {
        return JSONObjectUtils.toJSONString(toJSONObject());
    }

    public static JWK parse(Map<String, Object> map) {
        String string = JSONObjectUtils.getString(map, "kty");
        if (string != null) {
            KeyType parse = KeyType.parse(string);
            if (parse == KeyType.EC) {
                return ECKey.parse(map);
            }
            if (parse == KeyType.RSA) {
                return RSAKey.parse(map);
            }
            if (parse == KeyType.OCT) {
                return OctetSequenceKey.parse(map);
            }
            if (parse == KeyType.OKP) {
                return OctetKeyPair.parse(map);
            }
            throw new ParseException("Unsupported key type \"kty\" parameter: " + parse, 0);
        }
        throw new ParseException("Missing key type \"kty\" parameter", 0);
    }

    public Base64URL computeThumbprint(String str) {
        return ThumbprintUtils.compute(str, this);
    }

    public static JWK parse(X509Certificate x509Certificate) {
        if (x509Certificate.getPublicKey() instanceof RSAPublicKey) {
            return RSAKey.parse(x509Certificate);
        }
        if (x509Certificate.getPublicKey() instanceof ECPublicKey) {
            return ECKey.parse(x509Certificate);
        }
        throw new JOSEException("Unsupported public key algorithm: " + x509Certificate.getPublicKey().getAlgorithm());
    }
}
