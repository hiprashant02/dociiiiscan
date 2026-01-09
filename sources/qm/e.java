package qm;

import java.io.InputStream;
import java.security.PrivateKey;
import javax.crypto.Cipher;
import pm.c0;
/* loaded from: classes5.dex */
public class e extends f {

    /* loaded from: classes5.dex */
    class a implements mn.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ km.a f51187a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Cipher f51188b;

        a(km.a aVar, Cipher cipher) {
            this.f51187a = aVar;
            this.f51188b = cipher;
        }

        @Override // mn.e
        public InputStream a(InputStream inputStream) {
            return new ym.a(inputStream, this.f51188b);
        }
    }

    public e(PrivateKey privateKey) {
        super(privateKey);
    }

    @Override // pm.q
    public c0 a(km.a aVar, km.a aVar2, byte[] bArr) {
        return new c0(new a(aVar2, this.f51192c.d(g(aVar, aVar2, bArr), aVar2)));
    }
}
