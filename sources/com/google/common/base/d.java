package com.google.common.base;
/* compiled from: Converter.java */
/* loaded from: classes3.dex */
public abstract class d<A, B> implements g<A, B> {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f18167a;

    /* JADX INFO: Access modifiers changed from: protected */
    public d() {
        this(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private B d(A a10) {
        return (B) c(j.a(a10));
    }

    public final B a(A a10) {
        return b(a10);
    }

    @Override // com.google.common.base.g
    @Deprecated
    public final B apply(A a10) {
        return a(a10);
    }

    B b(A a10) {
        if (this.f18167a) {
            if (a10 == null) {
                return null;
            }
            return (B) o.n(c(a10));
        }
        return d(a10);
    }

    protected abstract B c(A a10);

    d(boolean z10) {
        this.f18167a = z10;
    }
}
