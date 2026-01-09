package pm;

import org.bouncycastle.cms.CMSException;
import pm.e;
/* loaded from: classes5.dex */
public class c implements oo.c {

    /* renamed from: a  reason: collision with root package name */
    b0 f50443a;

    /* renamed from: b  reason: collision with root package name */
    rl.b f50444b;

    /* renamed from: c  reason: collision with root package name */
    private km.a f50445c;

    /* renamed from: d  reason: collision with root package name */
    private org.bouncycastle.asn1.x f50446d;

    /* renamed from: e  reason: collision with root package name */
    private u f50447e;

    public c(rl.b bVar) {
        this.f50444b = bVar;
        try {
            rl.d j10 = rl.d.j(bVar.h());
            if (j10.k() != null) {
                this.f50447e = new u(j10.k());
            }
            org.bouncycastle.asn1.x l10 = j10.l();
            rl.c i10 = j10.i();
            this.f50445c = i10.h();
            this.f50443a = e.a(l10, this.f50445c, new e.a(this.f50445c, i10.i(), new f(i10.j().u())));
            this.f50446d = j10.m();
        } catch (ClassCastException e10) {
            throw new CMSException("Malformed content.", e10);
        } catch (IllegalArgumentException e11) {
            throw new CMSException("Malformed content.", e11);
        }
    }

    public b0 a() {
        return this.f50443a;
    }

    @Override // oo.c
    public byte[] getEncoded() {
        return this.f50444b.getEncoded();
    }

    public c(byte[] bArr) {
        this(j.b(bArr));
    }
}
