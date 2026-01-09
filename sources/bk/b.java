package bk;

import bk.i;
import bk.i.b;
import jk.l;
import kotlin.jvm.internal.r;
/* compiled from: CoroutineContextImpl.kt */
/* loaded from: classes5.dex */
public abstract class b<B extends i.b, E extends B> implements i.c<E> {

    /* renamed from: a  reason: collision with root package name */
    private final l<i.b, E> f7720a;

    /* renamed from: b  reason: collision with root package name */
    private final i.c<?> f7721b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [jk.l<bk.i$b, E extends B>, jk.l<? super bk.i$b, ? extends E extends B>, java.lang.Object] */
    public b(i.c<B> baseKey, l<? super i.b, ? extends E> safeCast) {
        r.g(baseKey, "baseKey");
        r.g(safeCast, "safeCast");
        this.f7720a = safeCast;
        this.f7721b = baseKey instanceof b ? (i.c<B>) ((b) baseKey).f7721b : baseKey;
    }

    public final boolean a(i.c<?> key) {
        r.g(key, "key");
        if (key != this && this.f7721b != key) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Incorrect return type in method signature: (Lbk/i$b;)TE; */
    public final i.b b(i.b element) {
        r.g(element, "element");
        return (i.b) this.f7720a.invoke(element);
    }
}
