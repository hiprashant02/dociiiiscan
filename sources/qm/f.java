package qm;

import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.operator.OperatorException;
import pm.q;
/* loaded from: classes5.dex */
public abstract class f implements q {

    /* renamed from: a  reason: collision with root package name */
    private PrivateKey f51190a;

    /* renamed from: b  reason: collision with root package name */
    protected c f51191b;

    /* renamed from: c  reason: collision with root package name */
    protected c f51192c;

    /* renamed from: d  reason: collision with root package name */
    protected Map f51193d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f51194e;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f51195f;

    public f(PrivateKey privateKey) {
        c cVar = new c(new b());
        this.f51191b = cVar;
        this.f51192c = cVar;
        this.f51193d = new HashMap();
        this.f51194e = false;
        this.f51190a = a.a(privateKey);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Key g(km.a aVar, km.a aVar2, byte[] bArr) {
        if (a.b(aVar.h())) {
            try {
                sl.c h10 = sl.c.h(bArr);
                sl.d j10 = h10.j();
                PublicKey generatePublic = this.f51191b.f(aVar.h()).generatePublic(new X509EncodedKeySpec(j10.i().getEncoded()));
                KeyAgreement e10 = this.f51191b.e(aVar.h());
                e10.init(this.f51190a, new cn.b(j10.k()));
                e10.doPhase(generatePublic, true);
                org.bouncycastle.asn1.q qVar = sl.a.f52625e;
                SecretKey generateSecret = e10.generateSecret(qVar.w());
                Cipher c10 = this.f51191b.c(qVar);
                c10.init(4, generateSecret, new cn.a(j10.h(), j10.k()));
                sl.b i10 = h10.i();
                return c10.unwrap(oo.a.i(i10.h(), i10.j()), this.f51191b.h(aVar2.h()), 3);
            } catch (Exception e11) {
                throw new CMSException("exception unwrapping key: " + e11.getMessage(), e11);
            }
        }
        nn.a d10 = this.f51191b.b(aVar, this.f51190a).d(this.f51195f);
        if (!this.f51193d.isEmpty()) {
            for (org.bouncycastle.asn1.q qVar2 : this.f51193d.keySet()) {
                d10.c(qVar2, (String) this.f51193d.get(qVar2));
            }
        }
        try {
            Key i11 = this.f51191b.i(aVar2.h(), d10.b(aVar2, bArr));
            if (this.f51194e) {
                this.f51191b.j(aVar2, i11);
            }
            return i11;
        } catch (OperatorException e12) {
            throw new CMSException("exception unwrapping key: " + e12.getMessage(), e12);
        }
    }

    public f h(String str) {
        c cVar = new c(new g(str));
        this.f51191b = cVar;
        this.f51192c = cVar;
        return this;
    }
}
