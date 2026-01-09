package com.nimbusds.jose.jwk;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.util.Base64URL;
import com.nimbusds.jose.util.DefaultResourceRetriever;
import com.nimbusds.jose.util.IOUtils;
import com.nimbusds.jose.util.JSONArrayUtils;
import com.nimbusds.jose.util.JSONObjectUtils;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.text.ParseException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public class JWKSet implements Serializable {
    public static final String MIME_TYPE = "application/jwk-set+json; charset=UTF-8";
    private static final long serialVersionUID = 1;
    private final Map<String, Object> customMembers;
    private final List<JWK> keys;

    public JWKSet() {
        this(Collections.emptyList());
    }

    public static JWKSet load(InputStream inputStream) {
        return parse(IOUtils.readInputStreamToString(inputStream, StandardCharsets.UTF_8));
    }

    public static JWKSet parse(String str) {
        return parse(JSONObjectUtils.parse(str));
    }

    public boolean containsJWK(JWK jwk) {
        Base64URL computeThumbprint = jwk.computeThumbprint();
        for (JWK jwk2 : getKeys()) {
            if (computeThumbprint.equals(jwk2.computeThumbprint())) {
                return true;
            }
        }
        return false;
    }

    public Map<String, Object> getAdditionalMembers() {
        return this.customMembers;
    }

    public JWK getKeyByKeyId(String str) {
        for (JWK jwk : getKeys()) {
            if (jwk.getKeyID() != null && jwk.getKeyID().equals(str)) {
                return jwk;
            }
        }
        return null;
    }

    public List<JWK> getKeys() {
        return this.keys;
    }

    public Map<String, Object> toJSONObject() {
        return toJSONObject(true);
    }

    public JWKSet toPublicJWKSet() {
        LinkedList linkedList = new LinkedList();
        for (JWK jwk : this.keys) {
            JWK publicJWK = jwk.toPublicJWK();
            if (publicJWK != null) {
                linkedList.add(publicJWK);
            }
        }
        return new JWKSet(linkedList, this.customMembers);
    }

    public String toString(boolean z10) {
        return JSONObjectUtils.toJSONString(toJSONObject(z10));
    }

    public JWKSet(JWK jwk) {
        this(Collections.singletonList(jwk));
        if (jwk == null) {
            throw new IllegalArgumentException("The JWK must not be null");
        }
    }

    public static JWKSet load(File file) {
        return parse(IOUtils.readFileToString(file, StandardCharsets.UTF_8));
    }

    public static JWKSet parse(Map<String, Object> map) {
        List<Object> jSONArray = JSONObjectUtils.getJSONArray(map, UserMetadata.KEYDATA_FILENAME);
        if (jSONArray != null) {
            LinkedList linkedList = new LinkedList();
            for (int i10 = 0; i10 < jSONArray.size(); i10++) {
                try {
                    linkedList.add(JWK.parse((Map) jSONArray.get(i10)));
                } catch (ClassCastException unused) {
                    throw new ParseException("The \"keys\" JSON array must contain JSON objects only", 0);
                } catch (ParseException e10) {
                    if (e10.getMessage() == null || !e10.getMessage().startsWith("Unsupported key type")) {
                        throw new ParseException("Invalid JWK at position " + i10 + ": " + e10.getMessage(), 0);
                    }
                }
            }
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getKey() != null && !entry.getKey().equals(UserMetadata.KEYDATA_FILENAME)) {
                    hashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return new JWKSet(linkedList, hashMap);
        }
        throw new ParseException("Missing required \"keys\" member", 0);
    }

    public Map<String, Object> toJSONObject(boolean z10) {
        Map<String, Object> newJSONObject = JSONObjectUtils.newJSONObject();
        newJSONObject.putAll(this.customMembers);
        List<Object> newJSONArray = JSONArrayUtils.newJSONArray();
        for (JWK jwk : this.keys) {
            if (z10) {
                JWK publicJWK = jwk.toPublicJWK();
                if (publicJWK != null) {
                    newJSONArray.add(publicJWK.toJSONObject());
                }
            } else {
                newJSONArray.add(jwk.toJSONObject());
            }
        }
        newJSONObject.put(UserMetadata.KEYDATA_FILENAME, newJSONArray);
        return newJSONObject;
    }

    public String toString() {
        return toString(true);
    }

    public static JWKSet load(URL url, int i10, int i11, int i12) {
        return load(url, i10, i11, i12, null);
    }

    public JWKSet(List<JWK> list) {
        this(list, Collections.emptyMap());
    }

    public static JWKSet load(URL url, int i10, int i11, int i12, Proxy proxy) {
        DefaultResourceRetriever defaultResourceRetriever = new DefaultResourceRetriever(i10, i11, i12);
        defaultResourceRetriever.setProxy(proxy);
        return parse(defaultResourceRetriever.retrieveResource(url).getContent());
    }

    public JWKSet(List<JWK> list, Map<String, Object> map) {
        if (list != null) {
            this.keys = Collections.unmodifiableList(list);
            this.customMembers = Collections.unmodifiableMap(map);
            return;
        }
        throw new IllegalArgumentException("The JWK list must not be null");
    }

    public static JWKSet load(URL url) {
        return load(url, 0, 0, 0);
    }

    public static JWKSet load(KeyStore keyStore, PasswordLookup passwordLookup) {
        ECKey load;
        LinkedList linkedList = new LinkedList();
        Enumeration<String> aliases = keyStore.aliases();
        while (aliases.hasMoreElements()) {
            String nextElement = aliases.nextElement();
            char[] charArray = passwordLookup == null ? "".toCharArray() : passwordLookup.lookupPassword(nextElement);
            Certificate certificate = keyStore.getCertificate(nextElement);
            if (certificate != null) {
                if (certificate.getPublicKey() instanceof RSAPublicKey) {
                    try {
                        RSAKey load2 = RSAKey.load(keyStore, nextElement, charArray);
                        if (load2 != null) {
                            linkedList.add(load2);
                        }
                    } catch (JOSEException unused) {
                    }
                } else if ((certificate.getPublicKey() instanceof ECPublicKey) && (load = ECKey.load(keyStore, nextElement, charArray)) != null) {
                    linkedList.add(load);
                }
            }
        }
        Enumeration<String> aliases2 = keyStore.aliases();
        while (aliases2.hasMoreElements()) {
            String nextElement2 = aliases2.nextElement();
            try {
                OctetSequenceKey load3 = OctetSequenceKey.load(keyStore, nextElement2, passwordLookup == null ? "".toCharArray() : passwordLookup.lookupPassword(nextElement2));
                if (load3 != null) {
                    linkedList.add(load3);
                }
            } catch (JOSEException unused2) {
            }
        }
        return new JWKSet(linkedList);
    }
}
