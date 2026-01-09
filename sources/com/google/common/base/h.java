package com.google.common.base;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;
/* compiled from: Joiner.java */
/* loaded from: classes3.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private final String f18170a;

    /* compiled from: Joiner.java */
    /* loaded from: classes3.dex */
    class a extends h {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f18171b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h hVar, String str) {
            super(hVar, null);
            this.f18171b = str;
        }

        @Override // com.google.common.base.h
        CharSequence h(Object obj) {
            if (obj == null) {
                return this.f18171b;
            }
            return h.this.h(obj);
        }

        @Override // com.google.common.base.h
        public h i(String str) {
            throw new UnsupportedOperationException("already specified useForNull");
        }
    }

    /* synthetic */ h(h hVar, a aVar) {
        this(hVar);
    }

    public static h f(char c10) {
        return new h(String.valueOf(c10));
    }

    public static h g(String str) {
        return new h(str);
    }

    public <A extends Appendable> A a(A a10, Iterator<? extends Object> it2) {
        o.n(a10);
        if (it2.hasNext()) {
            a10.append(h(it2.next()));
            while (it2.hasNext()) {
                a10.append(this.f18170a);
                a10.append(h(it2.next()));
            }
        }
        return a10;
    }

    public final StringBuilder b(StringBuilder sb2, Iterable<? extends Object> iterable) {
        return c(sb2, iterable.iterator());
    }

    public final StringBuilder c(StringBuilder sb2, Iterator<? extends Object> it2) {
        try {
            a(sb2, it2);
            return sb2;
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public final String d(Iterable<? extends Object> iterable) {
        return e(iterable.iterator());
    }

    public final String e(Iterator<? extends Object> it2) {
        return c(new StringBuilder(), it2).toString();
    }

    CharSequence h(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    public h i(String str) {
        o.n(str);
        return new a(this, str);
    }

    private h(String str) {
        this.f18170a = (String) o.n(str);
    }

    private h(h hVar) {
        this.f18170a = hVar.f18170a;
    }
}
