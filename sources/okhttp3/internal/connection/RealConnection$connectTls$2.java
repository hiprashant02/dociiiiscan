package okhttp3.internal.connection;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import jk.a;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import okhttp3.Handshake;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RealConnection.kt */
/* loaded from: classes5.dex */
public final class RealConnection$connectTls$2 extends s implements a<List<? extends X509Certificate>> {
    final /* synthetic */ RealConnection this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealConnection$connectTls$2(RealConnection realConnection) {
        super(0);
        this.this$0 = realConnection;
    }

    @Override // jk.a
    public final List<? extends X509Certificate> invoke() {
        Handshake handshake;
        int t10;
        handshake = this.this$0.handshake;
        r.d(handshake);
        List<Certificate> peerCertificates = handshake.peerCertificates();
        t10 = yj.s.t(peerCertificates, 10);
        ArrayList arrayList = new ArrayList(t10);
        for (Certificate certificate : peerCertificates) {
            r.e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            arrayList.add((X509Certificate) certificate);
        }
        return arrayList;
    }
}
