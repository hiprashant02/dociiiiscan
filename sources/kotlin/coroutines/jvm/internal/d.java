package kotlin.coroutines.jvm.internal;

import bk.i;
import kotlin.jvm.internal.r;
/* compiled from: ContinuationImpl.kt */
/* loaded from: classes5.dex */
public abstract class d extends a {
    private final bk.i _context;
    private transient bk.e<Object> intercepted;

    public d(bk.e<Object> eVar, bk.i iVar) {
        super(eVar);
        this._context = iVar;
    }

    @Override // bk.e
    public bk.i getContext() {
        bk.i iVar = this._context;
        r.d(iVar);
        return iVar;
    }

    public final bk.e<Object> intercepted() {
        bk.e<Object> eVar = this.intercepted;
        if (eVar == null) {
            bk.f fVar = (bk.f) getContext().c(bk.f.V0);
            if (fVar == null || (eVar = fVar.V(this)) == null) {
                eVar = this;
            }
            this.intercepted = eVar;
        }
        return eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    protected void releaseIntercepted() {
        bk.e<?> eVar = this.intercepted;
        if (eVar != null && eVar != this) {
            i.b c10 = getContext().c(bk.f.V0);
            r.d(c10);
            ((bk.f) c10).r(eVar);
        }
        this.intercepted = c.f48028a;
    }

    public d(bk.e<Object> eVar) {
        this(eVar, eVar != null ? eVar.getContext() : null);
    }
}
