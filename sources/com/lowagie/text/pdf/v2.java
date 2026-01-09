package com.lowagie.text.pdf;

import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.AlgorithmParameterGenerator;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
/* compiled from: PdfPublicKeySecurityHandler.java */
/* loaded from: classes4.dex */
public class v2 {

    /* renamed from: a  reason: collision with root package name */
    private final List<u2> f30001a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f30002b;

    public v2() {
        this.f30002b = new byte[20];
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(AES256KeyLoader.AES_ALGORITHM);
            keyGenerator.init(192, new SecureRandom());
            System.arraycopy(keyGenerator.generateKey().getEncoded(), 0, this.f30002b, 0, 20);
        } catch (NoSuchAlgorithmException unused) {
            this.f30002b = SecureRandom.getSeed(20);
        }
        this.f30001a = new ArrayList();
    }

    private rl.j a(X509Certificate x509Certificate, byte[] bArr) {
        km.w i10 = km.w.i(new org.bouncycastle.asn1.l(new ByteArrayInputStream(x509Certificate.getTBSCertificate())).t());
        km.a h10 = i10.l().h();
        rl.e eVar = new rl.e(i10.j(), i10.k().v());
        Cipher cipher = Cipher.getInstance(h10.h().w());
        cipher.init(1, x509Certificate);
        return new rl.j(new rl.r(eVar), h10, new org.bouncycastle.asn1.k1(cipher.doFinal(bArr)));
    }

    private org.bouncycastle.asn1.t b(byte[] bArr, X509Certificate x509Certificate) {
        AlgorithmParameters generateParameters = AlgorithmParameterGenerator.getInstance("1.2.840.113549.3.2").generateParameters();
        org.bouncycastle.asn1.t t10 = new org.bouncycastle.asn1.l(new ByteArrayInputStream(generateParameters.getEncoded("ASN.1"))).t();
        KeyGenerator keyGenerator = KeyGenerator.getInstance("1.2.840.113549.3.2");
        keyGenerator.init(128);
        SecretKey generateKey = keyGenerator.generateKey();
        Cipher cipher = Cipher.getInstance("1.2.840.113549.3.2");
        cipher.init(1, generateKey, generateParameters);
        org.bouncycastle.asn1.k1 k1Var = new org.bouncycastle.asn1.k1(cipher.doFinal(bArr));
        return new rl.b(em.e.V, new rl.d(null, new org.bouncycastle.asn1.p1(new rl.s(a(x509Certificate, generateKey.getEncoded()))), new rl.c(em.e.T, new km.a(new org.bouncycastle.asn1.q("1.2.840.113549.3.2"), t10), k1Var), null)).d();
    }

    public byte[] c(int i10) {
        u2 u2Var = this.f30001a.get(i10);
        byte[] b10 = u2Var.b();
        if (b10 != null) {
            return b10;
        }
        Certificate a10 = u2Var.a();
        int c10 = ((u2Var.c() | (-3904)) & (-4)) + 1;
        byte[] bArr = new byte[24];
        System.arraycopy(this.f30002b, 0, bArr, 0, 20);
        bArr[20] = (byte) (c10 >> 24);
        bArr[21] = (byte) (c10 >> 16);
        bArr[22] = (byte) (c10 >> 8);
        bArr[23] = (byte) c10;
        org.bouncycastle.asn1.t b11 = b(bArr, (X509Certificate) a10);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        org.bouncycastle.asn1.s.b(byteArrayOutputStream, "DER").u(b11);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        u2Var.d(byteArray);
        return byteArray;
    }

    public p0 d() {
        p0 p0Var = new p0();
        for (int i10 = 0; i10 < this.f30001a.size(); i10++) {
            try {
                p0Var.s(new y1(w0.J(c(i10))));
            } catch (IOException | GeneralSecurityException unused) {
                return null;
            }
        }
        return p0Var;
    }

    public int e() {
        return this.f30001a.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public byte[] f() {
        return (byte[]) this.f30002b.clone();
    }
}
