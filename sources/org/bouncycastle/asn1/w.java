package org.bouncycastle.asn1;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import okhttp3.HttpUrl;
import oo.a;
/* loaded from: classes5.dex */
public abstract class w extends t implements Iterable {

    /* renamed from: b  reason: collision with root package name */
    static final g0 f49825b = new a(w.class, 16);

    /* renamed from: a  reason: collision with root package name */
    ol.c[] f49826a;

    /* loaded from: classes5.dex */
    class b implements Enumeration {

        /* renamed from: a  reason: collision with root package name */
        private int f49827a = 0;

        b() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            if (this.f49827a < w.this.f49826a.length) {
                return true;
            }
            return false;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            int i10 = this.f49827a;
            ol.c[] cVarArr = w.this.f49826a;
            if (i10 < cVarArr.length) {
                this.f49827a = i10 + 1;
                return cVarArr[i10];
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public w() {
        this.f49826a = e.f49735d;
    }

    public static w t(Object obj) {
        if (obj != null && !(obj instanceof w)) {
            if (obj instanceof ol.c) {
                t d10 = ((ol.c) obj).d();
                if (d10 instanceof w) {
                    return (w) d10;
                }
            } else if (obj instanceof byte[]) {
                try {
                    return (w) f49825b.b((byte[]) obj);
                } catch (IOException e10) {
                    throw new IllegalArgumentException("failed to construct sequence from byte[]: " + e10.getMessage());
                }
            }
            throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
        }
        return (w) obj;
    }

    public static w u(b0 b0Var, boolean z10) {
        return (w) f49825b.e(b0Var, z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract x A();

    /* JADX INFO: Access modifiers changed from: package-private */
    public ol.c[] B() {
        return this.f49826a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean h(t tVar) {
        if (!(tVar instanceof w)) {
            return false;
        }
        w wVar = (w) tVar;
        int size = size();
        if (wVar.size() != size) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            t d10 = this.f49826a[i10].d();
            t d11 = wVar.f49826a[i10].d();
            if (d10 != d11 && !d10.h(d11)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public int hashCode() {
        int length = this.f49826a.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length >= 0) {
                i10 = (i10 * 257) ^ this.f49826a[length].d().hashCode();
            } else {
                return i10;
            }
        }
    }

    public Iterator<ol.c> iterator() {
        return new a.C0656a(this.f49826a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t p() {
        return new o1(this.f49826a, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t q() {
        return new c2(this.f49826a, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c[] r() {
        int size = size();
        c[] cVarArr = new c[size];
        for (int i10 = 0; i10 < size; i10++) {
            cVarArr[i10] = c.t(this.f49826a[i10]);
        }
        return cVarArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public r[] s() {
        int size = size();
        r[] rVarArr = new r[size];
        for (int i10 = 0; i10 < size; i10++) {
            rVarArr[i10] = r.s(this.f49826a[i10]);
        }
        return rVarArr;
    }

    public int size() {
        return this.f49826a.length;
    }

    public String toString() {
        int size = size();
        if (size == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('[');
        int i10 = 0;
        while (true) {
            stringBuffer.append(this.f49826a[i10]);
            i10++;
            if (i10 >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public ol.c v(int i10) {
        return this.f49826a[i10];
    }

    public Enumeration w() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract c x();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract g y();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract r z();

    /* JADX INFO: Access modifiers changed from: protected */
    public w(ol.c cVar) {
        if (cVar == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        this.f49826a = new ol.c[]{cVar};
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public w(e eVar) {
        if (eVar == null) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        this.f49826a = eVar.g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public w(ol.c[] cVarArr) {
        if (oo.a.w(cVarArr)) {
            throw new NullPointerException("'elements' cannot be null, or contain null");
        }
        this.f49826a = e.b(cVarArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(ol.c[] cVarArr, boolean z10) {
        this.f49826a = z10 ? e.b(cVarArr) : cVarArr;
    }

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // org.bouncycastle.asn1.g0
        t c(w wVar) {
            return wVar;
        }
    }
}
