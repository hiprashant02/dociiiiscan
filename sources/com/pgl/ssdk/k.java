package com.pgl.ssdk;

import com.pgl.ssdk.c;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.io.ByteArrayInputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public class k {
    public static List<e> a(o oVar, c.a aVar) {
        return b(f.a(oVar, aVar, 1896449818).f40512a);
    }

    public static List<e> b(ByteBuffer byteBuffer) {
        try {
            ByteBuffer a10 = f.a(byteBuffer);
            if (!a10.hasRemaining()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            while (a10.hasRemaining()) {
                try {
                    arrayList.add(a(f.a(a10)));
                } catch (a | BufferUnderflowException unused) {
                    return null;
                } catch (NoSuchAlgorithmException | CertificateException unused2) {
                }
            }
            return arrayList;
        } catch (a unused3) {
            return null;
        }
    }

    @DungeonFlag
    private static e a(ByteBuffer byteBuffer) {
        ByteBuffer a10 = f.a(byteBuffer);
        a10.get(new byte[a10.remaining()]);
        a10.flip();
        a10.position(0);
        f.a(a10);
        byte[] b10 = f.b(f.a(a10));
        try {
            Certificate generateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(b10));
            if (generateCertificate instanceof X509Certificate) {
                return new e(String.valueOf(((X509Certificate) generateCertificate).getSubjectDN()), b10);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
