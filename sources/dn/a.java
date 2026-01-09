package dn;

import java.security.AlgorithmParameters;
/* loaded from: classes5.dex */
public class a {
    public static void a(AlgorithmParameters algorithmParameters, ol.c cVar) {
        try {
            algorithmParameters.init(cVar.d().getEncoded(), "ASN.1");
        } catch (Exception unused) {
            algorithmParameters.init(cVar.d().getEncoded());
        }
    }
}
