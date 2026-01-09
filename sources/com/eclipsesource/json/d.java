package com.eclipsesource.json;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
/* compiled from: JsonObject.java */
/* loaded from: classes2.dex */
public class d extends g implements Iterable<c> {

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f15879d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final List<g> f15880e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private transient b f15881f = new b();

    /* compiled from: JsonObject.java */
    /* loaded from: classes2.dex */
    class a implements Iterator<c> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Iterator f15882a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Iterator f15883b;

        a(Iterator it2, Iterator it3) {
            this.f15882a = it2;
            this.f15883b = it3;
        }

        @Override // java.util.Iterator
        /* renamed from: a */
        public c next() {
            return new c((String) this.f15882a.next(), (g) this.f15883b.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f15882a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsonObject.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f15885a = new byte[32];

        private int c(Object obj) {
            return obj.hashCode() & (this.f15885a.length - 1);
        }

        void a(String str, int i10) {
            int c10 = c(str);
            if (i10 < 255) {
                this.f15885a[c10] = (byte) (i10 + 1);
            } else {
                this.f15885a[c10] = 0;
            }
        }

        int b(Object obj) {
            return (this.f15885a[c(obj)] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) - 1;
        }

        void d(int i10) {
            int i11 = 0;
            while (true) {
                byte[] bArr = this.f15885a;
                if (i11 < bArr.length) {
                    byte b10 = bArr[i11];
                    int i12 = i10 + 1;
                    if (b10 == i12) {
                        bArr[i11] = 0;
                    } else if (b10 > i12) {
                        bArr[i11] = (byte) (b10 - 1);
                    }
                    i11++;
                } else {
                    return;
                }
            }
        }
    }

    /* compiled from: JsonObject.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final String f15886a;

        /* renamed from: b  reason: collision with root package name */
        private final g f15887b;

        c(String str, g gVar) {
            this.f15886a = str;
            this.f15887b = gVar;
        }

        public String a() {
            return this.f15886a;
        }

        public g b() {
            return this.f15887b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f15886a.equals(cVar.f15886a) && this.f15887b.equals(cVar.f15887b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return ((this.f15886a.hashCode() + 31) * 31) + this.f15887b.hashCode();
        }
    }

    public static d C(Reader reader) {
        return g.n(reader).g();
    }

    public static d D(String str) {
        return g.o(str).g();
    }

    int A(String str) {
        int b10 = this.f15881f.b(str);
        if (b10 != -1 && str.equals(this.f15879d.get(b10))) {
            return b10;
        }
        return this.f15879d.lastIndexOf(str);
    }

    public List<String> B() {
        return Collections.unmodifiableList(this.f15879d);
    }

    public d E(String str) {
        if (str != null) {
            int A = A(str);
            if (A != -1) {
                this.f15881f.d(A);
                this.f15879d.remove(A);
                this.f15880e.remove(A);
            }
            return this;
        }
        throw new NullPointerException("name is null");
    }

    public d F(String str, double d10) {
        J(str, g.p(d10));
        return this;
    }

    public d G(String str, float f10) {
        J(str, g.q(f10));
        return this;
    }

    public d H(String str, int i10) {
        J(str, g.r(i10));
        return this;
    }

    public d I(String str, long j10) {
        J(str, g.s(j10));
        return this;
    }

    public d J(String str, g gVar) {
        if (str != null) {
            if (gVar != null) {
                int A = A(str);
                if (A != -1) {
                    this.f15880e.set(A, gVar);
                } else {
                    this.f15881f.a(str, this.f15879d.size());
                    this.f15879d.add(str);
                    this.f15880e.add(gVar);
                }
                return this;
            }
            throw new NullPointerException("value is null");
        }
        throw new NullPointerException("name is null");
    }

    public d K(String str, String str2) {
        J(str, g.t(str2));
        return this;
    }

    public d L(String str, boolean z10) {
        J(str, g.u(z10));
        return this;
    }

    @Override // com.eclipsesource.json.g
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f15879d.equals(dVar.f15879d) && this.f15880e.equals(dVar.f15880e)) {
            return true;
        }
        return false;
    }

    @Override // com.eclipsesource.json.g
    public int hashCode() {
        return ((this.f15879d.hashCode() + 31) * 31) + this.f15880e.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<c> iterator() {
        return new a(this.f15879d.iterator(), this.f15880e.iterator());
    }

    @Override // com.eclipsesource.json.g
    public boolean l() {
        return true;
    }

    @Override // com.eclipsesource.json.g
    protected void v(h hVar) {
        hVar.j(this);
    }

    public d x(String str, g gVar) {
        if (str != null) {
            if (gVar != null) {
                this.f15881f.a(str, this.f15879d.size());
                this.f15879d.add(str);
                this.f15880e.add(gVar);
                return this;
            }
            throw new NullPointerException("value is null");
        }
        throw new NullPointerException("name is null");
    }

    public d y(String str, String str2) {
        x(str, g.t(str2));
        return this;
    }

    public g z(String str) {
        if (str != null) {
            int A = A(str);
            if (A != -1) {
                return this.f15880e.get(A);
            }
            return null;
        }
        throw new NullPointerException("name is null");
    }

    @Override // com.eclipsesource.json.g
    public d g() {
        return this;
    }
}
