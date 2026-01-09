package vk;

import jk.p;
import kotlinx.coroutines.channels.BufferOverflow;
import uk.o;
import xj.e0;
/* compiled from: Builders.kt */
/* loaded from: classes5.dex */
class b<T> extends wk.a<T> {

    /* renamed from: d  reason: collision with root package name */
    private final p<o<? super T>, bk.e<? super e0>, Object> f53939d;

    /* JADX WARN: Multi-variable type inference failed */
    public b(p<? super o<? super T>, ? super bk.e<? super e0>, ? extends Object> pVar, bk.i iVar, int i10, BufferOverflow bufferOverflow) {
        super(iVar, i10, bufferOverflow);
        this.f53939d = pVar;
    }

    static /* synthetic */ <T> Object h(b<T> bVar, o<? super T> oVar, bk.e<? super e0> eVar) {
        Object f10;
        Object invoke = ((b) bVar).f53939d.invoke(oVar, eVar);
        f10 = ck.c.f();
        if (invoke == f10) {
            return invoke;
        }
        return e0.f54843a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // wk.a
    public Object d(o<? super T> oVar, bk.e<? super e0> eVar) {
        return h(this, oVar, eVar);
    }

    @Override // wk.a
    public String toString() {
        return "block[" + this.f53939d + "] -> " + super.toString();
    }
}
