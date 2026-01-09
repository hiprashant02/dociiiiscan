package com.nimbusds.jose.util;

import java.io.File;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import kn.e;
import mm.d;
/* loaded from: classes2.dex */
public class X509CertChainUtils {
    private X509CertChainUtils() {
    }

    public static List<X509Certificate> parse(List<Base64> list) {
        if (list == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10) != null) {
                X509Certificate parse = X509CertUtils.parse(list.get(i10).decode());
                if (parse != null) {
                    linkedList.add(parse);
                } else {
                    throw new ParseException("Invalid X.509 certificate at position " + i10, 0);
                }
            }
        }
        return linkedList;
    }

    public static List<UUID> store(KeyStore keyStore, List<X509Certificate> list) {
        LinkedList linkedList = new LinkedList();
        for (X509Certificate x509Certificate : list) {
            UUID randomUUID = UUID.randomUUID();
            keyStore.setCertificateEntry(randomUUID.toString(), x509Certificate);
            linkedList.add(randomUUID);
        }
        return linkedList;
    }

    public static List<Base64> toBase64List(List<Object> list) {
        if (list == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Object obj = list.get(i10);
            if (obj != null) {
                if (obj instanceof String) {
                    linkedList.add(new Base64((String) obj));
                } else {
                    throw new ParseException("The X.509 certificate at position " + i10 + " must be encoded as a Base64 string", 0);
                }
            } else {
                throw new ParseException("The X.509 certificate at position " + i10 + " must not be null", 0);
            }
        }
        return linkedList;
    }

    public static List<X509Certificate> parse(File file) {
        Path path;
        byte[] readAllBytes;
        path = file.toPath();
        readAllBytes = Files.readAllBytes(path);
        return parse(new String(readAllBytes, StandardCharsets.UTF_8));
    }

    public static List<X509Certificate> parse(String str) {
        Object readObject;
        e eVar = new e(new StringReader(str));
        LinkedList linkedList = new LinkedList();
        do {
            readObject = eVar.readObject();
            if (readObject instanceof d) {
                linkedList.add(X509CertUtils.parseWithException(((d) readObject).getEncoded()));
                continue;
            }
        } while (readObject != null);
        return linkedList;
    }
}
