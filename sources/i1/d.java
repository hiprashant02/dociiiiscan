package i1;

import i1.a;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* compiled from: CreationExtras.kt */
/* loaded from: classes.dex */
public final class d extends a {
    public d() {
        this(null, 1, null);
    }

    @Override // i1.a
    public <T> T a(a.b<T> key) {
        r.g(key, "key");
        return (T) b().get(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void c(a.b<T> key, T t10) {
        r.g(key, "key");
        b().put(key, t10);
    }

    public d(a initialExtras) {
        r.g(initialExtras, "initialExtras");
        b().putAll(initialExtras.b());
    }

    public /* synthetic */ d(a aVar, int i10, j jVar) {
        this((i10 & 1) != 0 ? a.C0567a.f44737b : aVar);
    }
}
