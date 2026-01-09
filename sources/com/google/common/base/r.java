package com.google.common.base;

import java.util.Iterator;
/* compiled from: Splitter.java */
/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.common.base.b f18182a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f18183b;

    /* renamed from: c  reason: collision with root package name */
    private final d f18184c;

    /* renamed from: d  reason: collision with root package name */
    private final int f18185d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Splitter.java */
    /* loaded from: classes3.dex */
    public class a implements d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.google.common.base.b f18186a;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Splitter.java */
        /* renamed from: com.google.common.base.r$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public class C0346a extends c {
            C0346a(r rVar, CharSequence charSequence) {
                super(rVar, charSequence);
            }

            @Override // com.google.common.base.r.c
            int e(int i10) {
                return i10 + 1;
            }

            @Override // com.google.common.base.r.c
            int f(int i10) {
                return a.this.f18186a.c(this.f18190c, i10);
            }
        }

        a(com.google.common.base.b bVar) {
            this.f18186a = bVar;
        }

        @Override // com.google.common.base.r.d
        /* renamed from: b */
        public c a(r rVar, CharSequence charSequence) {
            return new C0346a(rVar, charSequence);
        }
    }

    /* compiled from: Splitter.java */
    /* loaded from: classes3.dex */
    class b implements Iterable<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CharSequence f18188a;

        b(CharSequence charSequence) {
            this.f18188a = charSequence;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return r.this.h(this.f18188a);
        }

        public String toString() {
            h g10 = h.g(", ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            StringBuilder b10 = g10.b(sb2, this);
            b10.append(']');
            return b10.toString();
        }
    }

    /* compiled from: Splitter.java */
    /* loaded from: classes3.dex */
    private static abstract class c extends AbstractIterator<String> {

        /* renamed from: c  reason: collision with root package name */
        final CharSequence f18190c;

        /* renamed from: d  reason: collision with root package name */
        final com.google.common.base.b f18191d;

        /* renamed from: e  reason: collision with root package name */
        final boolean f18192e;

        /* renamed from: f  reason: collision with root package name */
        int f18193f = 0;

        /* renamed from: g  reason: collision with root package name */
        int f18194g;

        protected c(r rVar, CharSequence charSequence) {
            this.f18191d = rVar.f18182a;
            this.f18192e = rVar.f18183b;
            this.f18194g = rVar.f18185d;
            this.f18190c = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.AbstractIterator
        /* renamed from: d */
        public String a() {
            int f10;
            int i10 = this.f18193f;
            while (true) {
                int i11 = this.f18193f;
                if (i11 != -1) {
                    f10 = f(i11);
                    if (f10 == -1) {
                        f10 = this.f18190c.length();
                        this.f18193f = -1;
                    } else {
                        this.f18193f = e(f10);
                    }
                    int i12 = this.f18193f;
                    if (i12 == i10) {
                        int i13 = i12 + 1;
                        this.f18193f = i13;
                        if (i13 > this.f18190c.length()) {
                            this.f18193f = -1;
                        }
                    } else {
                        while (i10 < f10 && this.f18191d.e(this.f18190c.charAt(i10))) {
                            i10++;
                        }
                        while (f10 > i10 && this.f18191d.e(this.f18190c.charAt(f10 - 1))) {
                            f10--;
                        }
                        if (!this.f18192e || i10 != f10) {
                            break;
                        }
                        i10 = this.f18193f;
                    }
                } else {
                    return b();
                }
            }
            int i14 = this.f18194g;
            if (i14 == 1) {
                f10 = this.f18190c.length();
                this.f18193f = -1;
                while (f10 > i10 && this.f18191d.e(this.f18190c.charAt(f10 - 1))) {
                    f10--;
                }
            } else {
                this.f18194g = i14 - 1;
            }
            return this.f18190c.subSequence(i10, f10).toString();
        }

        abstract int e(int i10);

        abstract int f(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Splitter.java */
    /* loaded from: classes3.dex */
    public interface d {
        Iterator<String> a(r rVar, CharSequence charSequence);
    }

    private r(d dVar) {
        this(dVar, false, com.google.common.base.b.f(), Integer.MAX_VALUE);
    }

    public static r e(char c10) {
        return f(com.google.common.base.b.d(c10));
    }

    public static r f(com.google.common.base.b bVar) {
        o.n(bVar);
        return new r(new a(bVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Iterator<String> h(CharSequence charSequence) {
        return this.f18184c.a(this, charSequence);
    }

    public Iterable<String> g(CharSequence charSequence) {
        o.n(charSequence);
        return new b(charSequence);
    }

    public r i() {
        return j(com.google.common.base.b.h());
    }

    public r j(com.google.common.base.b bVar) {
        o.n(bVar);
        return new r(this.f18184c, this.f18183b, bVar, this.f18185d);
    }

    private r(d dVar, boolean z10, com.google.common.base.b bVar, int i10) {
        this.f18184c = dVar;
        this.f18183b = z10;
        this.f18182a = bVar;
        this.f18185d = i10;
    }
}
