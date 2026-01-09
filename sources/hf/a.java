package hf;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.pdf.h2;
import com.lowagie.text.pdf.p0;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.Iterator;
import java.util.List;
import mm.d;
import pm.a0;
import pm.c;
import qm.e;
/* compiled from: BouncyCastleHelper.java */
/* loaded from: classes4.dex */
public class a {
    public static void a(Certificate certificate) {
        try {
            new d(certificate.getEncoded());
        } catch (IOException | CertificateEncodingException e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public static byte[] b(p0 p0Var, List<h2> list, Certificate certificate, Key key, String str) {
        byte[] bArr = null;
        for (h2 h2Var : p0Var.D()) {
            list.remove(h2Var);
            try {
                Iterator<a0> it2 = new c(h2Var.d()).a().a().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        a0 next = it2.next();
                        if (next.c().n(certificate)) {
                            bArr = next.a(new e((PrivateKey) key).h(str));
                            break;
                        }
                    }
                }
            } catch (Exception e10) {
                throw new ExceptionConverter(e10);
            }
        }
        return bArr;
    }
}
