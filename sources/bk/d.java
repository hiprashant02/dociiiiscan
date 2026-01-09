package bk;

import bk.i;
import java.io.Serializable;
import jk.p;
import kotlin.jvm.internal.r;
/* compiled from: CoroutineContextImpl.kt */
/* loaded from: classes5.dex */
public final class d implements i, Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final i f7722a;

    /* renamed from: b  reason: collision with root package name */
    private final i.b f7723b;

    public d(i left, i.b element) {
        r.g(left, "left");
        r.g(element, "element");
        this.f7722a = left;
        this.f7723b = element;
    }

    private final boolean e(i.b bVar) {
        return r.b(c(bVar.getKey()), bVar);
    }

    private final boolean g(d dVar) {
        while (e(dVar.f7723b)) {
            i iVar = dVar.f7722a;
            if (iVar instanceof d) {
                dVar = (d) iVar;
            } else {
                r.e(iVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return e((i.b) iVar);
            }
        }
        return false;
    }

    private final int h() {
        int i10 = 2;
        d dVar = this;
        while (true) {
            i iVar = dVar.f7722a;
            if (iVar instanceof d) {
                dVar = (d) iVar;
            } else {
                dVar = null;
            }
            if (dVar == null) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i(String acc, i.b element) {
        boolean z10;
        r.g(acc, "acc");
        r.g(element, "element");
        if (acc.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return element.toString();
        }
        return acc + ", " + element;
    }

    @Override // bk.i
    public i a0(i iVar) {
        return i.a.b(this, iVar);
    }

    @Override // bk.i
    public <E extends i.b> E c(i.c<E> key) {
        r.g(key, "key");
        d dVar = this;
        while (true) {
            E e10 = (E) dVar.f7723b.c(key);
            if (e10 != null) {
                return e10;
            }
            i iVar = dVar.f7722a;
            if (iVar instanceof d) {
                dVar = (d) iVar;
            } else {
                return (E) iVar.c(key);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (dVar.h() != h() || !dVar.g(this)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f7722a.hashCode() + this.f7723b.hashCode();
    }

    @Override // bk.i
    public i o0(i.c<?> key) {
        r.g(key, "key");
        if (this.f7723b.c(key) != null) {
            return this.f7722a;
        }
        i o02 = this.f7722a.o0(key);
        if (o02 == this.f7722a) {
            return this;
        }
        if (o02 == j.f7725a) {
            return this.f7723b;
        }
        return new d(o02, this.f7723b);
    }

    @Override // bk.i
    public <R> R t(R r10, p<? super R, ? super i.b, ? extends R> operation) {
        r.g(operation, "operation");
        return operation.invoke((Object) this.f7722a.t(r10, operation), this.f7723b);
    }

    public String toString() {
        return '[' + ((String) t("", new p() { // from class: bk.c
            @Override // jk.p
            public final Object invoke(Object obj, Object obj2) {
                String i10;
                i10 = d.i((String) obj, (i.b) obj2);
                return i10;
            }
        })) + ']';
    }
}
