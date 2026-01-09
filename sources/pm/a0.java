package pm;

import java.io.IOException;
import org.bouncycastle.cms.CMSException;
/* loaded from: classes5.dex */
public abstract class a0 {

    /* renamed from: a  reason: collision with root package name */
    protected z f50399a;

    /* renamed from: b  reason: collision with root package name */
    protected km.a f50400b;

    /* renamed from: c  reason: collision with root package name */
    protected km.a f50401c;

    /* renamed from: d  reason: collision with root package name */
    protected h f50402d;

    /* renamed from: e  reason: collision with root package name */
    private c0 f50403e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(km.a aVar, km.a aVar2, h hVar, a aVar3) {
        this.f50400b = aVar;
        this.f50401c = aVar2;
        this.f50402d = hVar;
    }

    public byte[] a(y yVar) {
        try {
            return j.c(b(yVar).a());
        } catch (IOException e10) {
            throw new CMSException("unable to parse internal stream: " + e10.getMessage(), e10);
        }
    }

    public i b(y yVar) {
        this.f50403e = d(yVar);
        return new i(this.f50402d.getContentType(), this.f50403e.a(this.f50402d.getInputStream()));
    }

    public z c() {
        return this.f50399a;
    }

    protected abstract c0 d(y yVar);
}
