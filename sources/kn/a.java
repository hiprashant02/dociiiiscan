package kn;

import java.util.Enumeration;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.e0;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private w f48000a;

    /* renamed from: b  reason: collision with root package name */
    private w f48001b;

    /* renamed from: c  reason: collision with root package name */
    private String f48002c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(byte[] bArr) {
        Enumeration w10 = w.t(bArr).w();
        while (w10.hasMoreElements()) {
            ol.c cVar = (ol.c) w10.nextElement();
            if (cVar instanceof w) {
                this.f48000a = w.t(cVar);
            } else if (cVar instanceof b0) {
                this.f48001b = w.u((b0) cVar, false);
            } else if (cVar instanceof e0) {
                this.f48002c = e0.s(cVar).e();
            }
        }
    }
}
