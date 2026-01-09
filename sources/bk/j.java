package bk;

import bk.i;
import java.io.Serializable;
import jk.p;
import kotlin.jvm.internal.r;
/* compiled from: CoroutineContextImpl.kt */
/* loaded from: classes5.dex */
public final class j implements i, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static final j f7725a = new j();

    private j() {
    }

    @Override // bk.i
    public i a0(i context) {
        r.g(context, "context");
        return context;
    }

    @Override // bk.i
    public <E extends i.b> E c(i.c<E> key) {
        r.g(key, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // bk.i
    public i o0(i.c<?> key) {
        r.g(key, "key");
        return this;
    }

    @Override // bk.i
    public <R> R t(R r10, p<? super R, ? super i.b, ? extends R> operation) {
        r.g(operation, "operation");
        return r10;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
