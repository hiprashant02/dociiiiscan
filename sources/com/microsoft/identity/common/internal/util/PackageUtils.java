package com.microsoft.identity.common.internal.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Base64;
import com.microsoft.identity.common.internal.broker.PackageHelper;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.cert.CertPathValidator;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public final class PackageUtils {
    private static final Pattern HEX_PATTERN = Pattern.compile("([A-Fa-f0-9]{2}:)*[A-Fa-f0-9]{2}");

    private PackageUtils() {
    }

    public static String convertToBase64(String str) {
        String[] split = str.split(":");
        byte[] bArr = new byte[split.length];
        int length = split.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            bArr[i11] = (byte) (Long.parseLong(split[i10], 16) & 255);
            i10++;
            i11++;
        }
        return Base64.encodeToString(bArr, 2);
    }

    public static final X509Certificate getSelfSignedCert(List<X509Certificate> list) {
        int i10 = 0;
        X509Certificate x509Certificate = null;
        for (X509Certificate x509Certificate2 : list) {
            if (x509Certificate2.getSubjectDN().equals(x509Certificate2.getIssuerDN())) {
                i10++;
                x509Certificate = x509Certificate2;
            }
        }
        if (i10 <= 1 && x509Certificate != null) {
            return x509Certificate;
        }
        throw new ClientException(ErrorStrings.BROKER_APP_VERIFICATION_FAILED, "Multiple self signed certs found or no self signed cert existed.");
    }

    public static final List<X509Certificate> readCertDataForApp(String str, Context context) {
        PackageInfo packageInfo = PackageHelper.getPackageInfo(context.getPackageManager(), str);
        if (packageInfo != null) {
            Signature[] signatures = PackageHelper.getSignatures(packageInfo);
            if (signatures != null && signatures.length != 0) {
                ArrayList arrayList = new ArrayList(signatures.length);
                for (Signature signature : signatures) {
                    try {
                        arrayList.add((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signature.toByteArray())));
                    } catch (CertificateException unused) {
                        throw new ClientException(ErrorStrings.BROKER_APP_VERIFICATION_FAILED);
                    }
                }
                return arrayList;
            }
            throw new ClientException(ErrorStrings.BROKER_APP_VERIFICATION_FAILED, "No signature associated with the broker package.");
        }
        throw new ClientException(ErrorStrings.APP_PACKAGE_NAME_NOT_FOUND, "No broker package existed.");
    }

    public static final void verifyCertificateChain(List<X509Certificate> list) {
        PKIXParameters pKIXParameters = new PKIXParameters(Collections.singleton(new TrustAnchor(getSelfSignedCert(list), null)));
        pKIXParameters.setRevocationEnabled(false);
        CertPathValidator.getInstance("PKIX").validate(CertificateFactory.getInstance("X.509").generateCertPath(list), pKIXParameters);
    }

    public static final String verifySignatureHash(List<X509Certificate> list, Iterator<String> it2) {
        StringBuilder sb2 = new StringBuilder();
        for (X509Certificate x509Certificate : list) {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA");
            messageDigest.update(x509Certificate.getEncoded());
            String encodeToString = Base64.encodeToString(messageDigest.digest(), 2);
            sb2.append(encodeToString);
            sb2.append(',');
            while (it2.hasNext()) {
                String next = it2.next();
                if (HEX_PATTERN.matcher(next).matches()) {
                    next = convertToBase64(next);
                }
                if (!TextUtils.isEmpty(next) && next.equals(encodeToString)) {
                    return encodeToString;
                }
            }
        }
        throw new ClientException(ClientException.BROKER_VERIFICATION_FAILED_ERROR, "Calling app could not be verifiedSignatureHashes: " + sb2.toString());
    }
}
