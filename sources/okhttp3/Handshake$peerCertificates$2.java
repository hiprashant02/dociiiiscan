package okhttp3;

import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.s;
import yj.r;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Handshake.kt */
/* loaded from: classes5.dex */
public final class Handshake$peerCertificates$2 extends s implements jk.a<List<? extends Certificate>> {
    final /* synthetic */ jk.a<List<Certificate>> $peerCertificatesFn;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Handshake$peerCertificates$2(jk.a<? extends List<? extends Certificate>> aVar) {
        super(0);
        this.$peerCertificatesFn = aVar;
    }

    @Override // jk.a
    public final List<? extends Certificate> invoke() {
        List<? extends Certificate> j10;
        try {
            return this.$peerCertificatesFn.invoke();
        } catch (SSLPeerUnverifiedException unused) {
            j10 = r.j();
            return j10;
        }
    }
}
