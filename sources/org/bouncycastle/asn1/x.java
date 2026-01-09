package org.bouncycastle.asn1;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import okhttp3.HttpUrl;
import oo.a;
/* loaded from: classes5.dex */
public abstract class x extends t implements Iterable {

    /* renamed from: c  reason: collision with root package name */
    static final g0 f49832c = new a(x.class, 17);

    /* renamed from: a  reason: collision with root package name */
    protected final ol.c[] f49833a;

    /* renamed from: b  reason: collision with root package name */
    protected final boolean f49834b;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t c(w wVar) {
            return wVar.A();
        }
    }

    /* loaded from: classes5.dex */
    class b implements Enumeration {

        /* renamed from: a  reason: collision with root package name */
        private int f49835a = 0;

        b() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            if (this.f49835a < x.this.f49833a.length) {
                return true;
            }
            return false;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            int i10 = this.f49835a;
            ol.c[] cVarArr = x.this.f49833a;
            if (i10 < cVarArr.length) {
                this.f49835a = i10 + 1;
                return cVarArr[i10];
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public x() {
        this.f49833a = e.f49735d;
        this.f49834b = true;
    }

    private static byte[] r(ol.c cVar) {
        try {
            return cVar.d().g("DER");
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public static x s(Object obj) {
        if (obj != null && !(obj instanceof x)) {
            if (obj instanceof ol.c) {
                t d10 = ((ol.c) obj).d();
                if (d10 instanceof x) {
                    return (x) d10;
                }
            } else if (obj instanceof byte[]) {
                try {
                    return (x) f49832c.b((byte[]) obj);
                } catch (IOException e10) {
                    throw new IllegalArgumentException("failed to construct set from byte[]: " + e10.getMessage());
                }
            }
            throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
        }
        return (x) obj;
    }

    public static x t(b0 b0Var, boolean z10) {
        return (x) f49832c.e(b0Var, z10);
    }

    private static boolean w(byte[] bArr, byte[] bArr2) {
        int i10 = bArr[0] & (-33);
        int i11 = bArr2[0] & (-33);
        if (i10 != i11) {
            if (i10 >= i11) {
                return false;
            }
            return true;
        }
        int min = Math.min(bArr.length, bArr2.length) - 1;
        for (int i12 = 1; i12 < min; i12++) {
            byte b10 = bArr[i12];
            byte b11 = bArr2[i12];
            if (b10 != b11) {
                if ((b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >= (b11 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) {
                    return false;
                }
                return true;
            }
        }
        if ((bArr[min] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) > (bArr2[min] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) {
            return false;
        }
        return true;
    }

    private static void x(ol.c[] cVarArr) {
        int length = cVarArr.length;
        if (length < 2) {
            return;
        }
        ol.c cVar = cVarArr[0];
        ol.c cVar2 = cVarArr[1];
        byte[] r10 = r(cVar);
        byte[] r11 = r(cVar2);
        if (w(r11, r10)) {
            cVar2 = cVar;
            cVar = cVar2;
            r11 = r10;
            r10 = r11;
        }
        for (int i10 = 2; i10 < length; i10++) {
            ol.c cVar3 = cVarArr[i10];
            byte[] r12 = r(cVar3);
            if (w(r11, r12)) {
                cVarArr[i10 - 2] = cVar;
                cVar = cVar2;
                r10 = r11;
                cVar2 = cVar3;
                r11 = r12;
            } else if (w(r10, r12)) {
                cVarArr[i10 - 2] = cVar;
                cVar = cVar3;
                r10 = r12;
            } else {
                int i11 = i10 - 1;
                while (true) {
                    i11--;
                    if (i11 <= 0) {
                        break;
                    }
                    ol.c cVar4 = cVarArr[i11 - 1];
                    if (w(r(cVar4), r12)) {
                        break;
                    }
                    cVarArr[i11] = cVar4;
                }
                cVarArr[i11] = cVar3;
            }
        }
        cVarArr[length - 2] = cVar;
        cVarArr[length - 1] = cVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean h(t tVar) {
        if (!(tVar instanceof x)) {
            return false;
        }
        x xVar = (x) tVar;
        int size = size();
        if (xVar.size() != size) {
            return false;
        }
        p1 p1Var = (p1) p();
        p1 p1Var2 = (p1) xVar.p();
        for (int i10 = 0; i10 < size; i10++) {
            t d10 = p1Var.f49833a[i10].d();
            t d11 = p1Var2.f49833a[i10].d();
            if (d10 != d11 && !d10.h(d11)) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public int hashCode() {
        int length = this.f49833a.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length >= 0) {
                i10 += this.f49833a[length].d().hashCode();
            } else {
                return i10;
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<ol.c> iterator() {
        return new a.C0656a(y());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t p() {
        ol.c[] cVarArr;
        if (this.f49834b) {
            cVarArr = this.f49833a;
        } else {
            cVarArr = (ol.c[]) this.f49833a.clone();
            x(cVarArr);
        }
        return new p1(true, cVarArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t q() {
        return new e2(this.f49834b, this.f49833a);
    }

    public int size() {
        return this.f49833a.length;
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
            stringBuffer.append(this.f49833a[i10]);
            i10++;
            if (i10 >= size) {
                stringBuffer.append(']');
                return stringBuffer.toString();
            }
            stringBuffer.append(", ");
        }
    }

    public ol.c u(int i10) {
        return this.f49833a[i10];
    }

    public Enumeration v() {
        return new b();
    }

    public ol.c[] y() {
        return e.b(this.f49833a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public x(ol.c cVar) {
        if (cVar == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        this.f49833a = new ol.c[]{cVar};
        this.f49834b = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public x(e eVar, boolean z10) {
        ol.c[] g10;
        if (eVar == null) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        if (!z10 || eVar.f() < 2) {
            g10 = eVar.g();
        } else {
            g10 = eVar.c();
            x(g10);
        }
        this.f49833a = g10;
        this.f49834b = z10 || g10.length < 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(boolean z10, ol.c[] cVarArr) {
        this.f49833a = cVarArr;
        this.f49834b = z10 || cVarArr.length < 2;
    }
}
