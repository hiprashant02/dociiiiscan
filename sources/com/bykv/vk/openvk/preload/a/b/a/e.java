package com.bykv.vk.openvk.preload.a.b.a;

import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
/* compiled from: JsonTreeReader.java */
/* loaded from: classes.dex */
public final class e extends com.bykv.vk.openvk.preload.a.d.a {

    /* renamed from: b  reason: collision with root package name */
    private static final Object f10084b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f10085c;

    /* renamed from: d  reason: collision with root package name */
    private int f10086d;

    /* renamed from: e  reason: collision with root package name */
    private String[] f10087e;

    /* renamed from: f  reason: collision with root package name */
    private int[] f10088f;

    static {
        new Reader() { // from class: com.bykv.vk.openvk.preload.a.b.a.e.1
            @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                throw new AssertionError();
            }

            @Override // java.io.Reader
            public final int read(char[] cArr, int i10, int i11) {
                throw new AssertionError();
            }
        };
        f10084b = new Object();
    }

    private Object t() {
        return this.f10085c[this.f10086d - 1];
    }

    private Object u() {
        Object[] objArr = this.f10085c;
        int i10 = this.f10086d - 1;
        this.f10086d = i10;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    private String v() {
        return " at path " + p();
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void a() {
        a(com.bykv.vk.openvk.preload.a.d.b.BEGIN_ARRAY);
        a(((com.bykv.vk.openvk.preload.a.f) t()).iterator());
        this.f10088f[this.f10086d - 1] = 0;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void b() {
        a(com.bykv.vk.openvk.preload.a.d.b.END_ARRAY);
        u();
        u();
        int i10 = this.f10086d;
        if (i10 > 0) {
            int[] iArr = this.f10088f;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void c() {
        a(com.bykv.vk.openvk.preload.a.d.b.BEGIN_OBJECT);
        a(((com.bykv.vk.openvk.preload.a.k) t()).g().iterator());
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10085c = new Object[]{f10084b};
        this.f10086d = 1;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void d() {
        a(com.bykv.vk.openvk.preload.a.d.b.END_OBJECT);
        u();
        u();
        int i10 = this.f10086d;
        if (i10 > 0) {
            int[] iArr = this.f10088f;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final boolean e() {
        com.bykv.vk.openvk.preload.a.d.b f10 = f();
        if (f10 != com.bykv.vk.openvk.preload.a.d.b.END_OBJECT && f10 != com.bykv.vk.openvk.preload.a.d.b.END_ARRAY) {
            return true;
        }
        return false;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final com.bykv.vk.openvk.preload.a.d.b f() {
        while (this.f10086d != 0) {
            Object t10 = t();
            if (t10 instanceof Iterator) {
                boolean z10 = this.f10085c[this.f10086d - 2] instanceof com.bykv.vk.openvk.preload.a.k;
                Iterator it2 = (Iterator) t10;
                if (it2.hasNext()) {
                    if (z10) {
                        return com.bykv.vk.openvk.preload.a.d.b.NAME;
                    }
                    a(it2.next());
                } else if (z10) {
                    return com.bykv.vk.openvk.preload.a.d.b.END_OBJECT;
                } else {
                    return com.bykv.vk.openvk.preload.a.d.b.END_ARRAY;
                }
            } else if (t10 instanceof com.bykv.vk.openvk.preload.a.k) {
                return com.bykv.vk.openvk.preload.a.d.b.BEGIN_OBJECT;
            } else {
                if (t10 instanceof com.bykv.vk.openvk.preload.a.f) {
                    return com.bykv.vk.openvk.preload.a.d.b.BEGIN_ARRAY;
                }
                if (t10 instanceof com.bykv.vk.openvk.preload.a.m) {
                    com.bykv.vk.openvk.preload.a.m mVar = (com.bykv.vk.openvk.preload.a.m) t10;
                    if (mVar.i()) {
                        return com.bykv.vk.openvk.preload.a.d.b.STRING;
                    }
                    if (mVar.g()) {
                        return com.bykv.vk.openvk.preload.a.d.b.BOOLEAN;
                    }
                    if (mVar.h()) {
                        return com.bykv.vk.openvk.preload.a.d.b.NUMBER;
                    }
                    throw new AssertionError();
                } else if (t10 instanceof com.bykv.vk.openvk.preload.a.j) {
                    return com.bykv.vk.openvk.preload.a.d.b.NULL;
                } else {
                    if (t10 == f10084b) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                    throw new AssertionError();
                }
            }
        }
        return com.bykv.vk.openvk.preload.a.d.b.END_DOCUMENT;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final String g() {
        a(com.bykv.vk.openvk.preload.a.d.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) t()).next();
        String str = (String) entry.getKey();
        this.f10087e[this.f10086d - 1] = str;
        a(entry.getValue());
        return str;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final String h() {
        com.bykv.vk.openvk.preload.a.d.b f10 = f();
        com.bykv.vk.openvk.preload.a.d.b bVar = com.bykv.vk.openvk.preload.a.d.b.STRING;
        if (f10 != bVar && f10 != com.bykv.vk.openvk.preload.a.d.b.NUMBER) {
            throw new IllegalStateException("Expected " + bVar + " but was " + f10 + v());
        }
        String b10 = ((com.bykv.vk.openvk.preload.a.m) u()).b();
        int i10 = this.f10086d;
        if (i10 > 0) {
            int[] iArr = this.f10088f;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return b10;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final boolean i() {
        a(com.bykv.vk.openvk.preload.a.d.b.BOOLEAN);
        boolean f10 = ((com.bykv.vk.openvk.preload.a.m) u()).f();
        int i10 = this.f10086d;
        if (i10 > 0) {
            int[] iArr = this.f10088f;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return f10;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void j() {
        a(com.bykv.vk.openvk.preload.a.d.b.NULL);
        u();
        int i10 = this.f10086d;
        if (i10 > 0) {
            int[] iArr = this.f10088f;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final double k() {
        com.bykv.vk.openvk.preload.a.d.b f10 = f();
        com.bykv.vk.openvk.preload.a.d.b bVar = com.bykv.vk.openvk.preload.a.d.b.NUMBER;
        if (f10 != bVar && f10 != com.bykv.vk.openvk.preload.a.d.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + f10 + v());
        }
        double c10 = ((com.bykv.vk.openvk.preload.a.m) t()).c();
        if (!q() && (Double.isNaN(c10) || Double.isInfinite(c10))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: ".concat(String.valueOf(c10)));
        }
        u();
        int i10 = this.f10086d;
        if (i10 > 0) {
            int[] iArr = this.f10088f;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return c10;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final long l() {
        com.bykv.vk.openvk.preload.a.d.b f10 = f();
        com.bykv.vk.openvk.preload.a.d.b bVar = com.bykv.vk.openvk.preload.a.d.b.NUMBER;
        if (f10 != bVar && f10 != com.bykv.vk.openvk.preload.a.d.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + f10 + v());
        }
        long d10 = ((com.bykv.vk.openvk.preload.a.m) t()).d();
        u();
        int i10 = this.f10086d;
        if (i10 > 0) {
            int[] iArr = this.f10088f;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return d10;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final int m() {
        com.bykv.vk.openvk.preload.a.d.b f10 = f();
        com.bykv.vk.openvk.preload.a.d.b bVar = com.bykv.vk.openvk.preload.a.d.b.NUMBER;
        if (f10 != bVar && f10 != com.bykv.vk.openvk.preload.a.d.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + f10 + v());
        }
        int e10 = ((com.bykv.vk.openvk.preload.a.m) t()).e();
        u();
        int i10 = this.f10086d;
        if (i10 > 0) {
            int[] iArr = this.f10088f;
            int i11 = i10 - 1;
            iArr[i11] = iArr[i11] + 1;
        }
        return e10;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void n() {
        if (f() == com.bykv.vk.openvk.preload.a.d.b.NAME) {
            g();
            this.f10087e[this.f10086d - 2] = "null";
        } else {
            u();
            int i10 = this.f10086d;
            if (i10 > 0) {
                this.f10087e[i10 - 1] = "null";
            }
        }
        int i11 = this.f10086d;
        if (i11 > 0) {
            int[] iArr = this.f10088f;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
    }

    public final void o() {
        a(com.bykv.vk.openvk.preload.a.d.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) t()).next();
        a(entry.getValue());
        a(new com.bykv.vk.openvk.preload.a.m((String) entry.getKey()));
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final String p() {
        StringBuilder sb2 = new StringBuilder("$");
        int i10 = 0;
        while (i10 < this.f10086d) {
            Object[] objArr = this.f10085c;
            Object obj = objArr[i10];
            if (obj instanceof com.bykv.vk.openvk.preload.a.f) {
                i10++;
                if (objArr[i10] instanceof Iterator) {
                    sb2.append('[');
                    sb2.append(this.f10088f[i10]);
                    sb2.append(']');
                }
            } else if (obj instanceof com.bykv.vk.openvk.preload.a.k) {
                i10++;
                if (objArr[i10] instanceof Iterator) {
                    sb2.append('.');
                    String str = this.f10087e[i10];
                    if (str != null) {
                        sb2.append(str);
                    }
                }
            }
            i10++;
        }
        return sb2.toString();
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final String toString() {
        return e.class.getSimpleName();
    }

    private void a(com.bykv.vk.openvk.preload.a.d.b bVar) {
        if (f() == bVar) {
            return;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + f() + v());
    }

    private void a(Object obj) {
        int i10 = this.f10086d;
        Object[] objArr = this.f10085c;
        if (i10 == objArr.length) {
            int i11 = i10 << 1;
            this.f10085c = Arrays.copyOf(objArr, i11);
            this.f10088f = Arrays.copyOf(this.f10088f, i11);
            this.f10087e = (String[]) Arrays.copyOf(this.f10087e, i11);
        }
        Object[] objArr2 = this.f10085c;
        int i12 = this.f10086d;
        this.f10086d = i12 + 1;
        objArr2[i12] = obj;
    }
}
