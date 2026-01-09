package com.eclipsesource.json;

import com.eclipsesource.json.d;
import java.io.Writer;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JsonWriter.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: b  reason: collision with root package name */
    private static final char[] f15902b = {'\\', '\"'};

    /* renamed from: c  reason: collision with root package name */
    private static final char[] f15903c = {'\\', '\\'};

    /* renamed from: d  reason: collision with root package name */
    private static final char[] f15904d = {'\\', 'n'};

    /* renamed from: e  reason: collision with root package name */
    private static final char[] f15905e = {'\\', 'r'};

    /* renamed from: f  reason: collision with root package name */
    private static final char[] f15906f = {'\\', 't'};

    /* renamed from: g  reason: collision with root package name */
    private static final char[] f15907g = {'\\', 'u', '2', '0', '2', '8'};

    /* renamed from: h  reason: collision with root package name */
    private static final char[] f15908h = {'\\', 'u', '2', '0', '2', '9'};

    /* renamed from: i  reason: collision with root package name */
    private static final char[] f15909i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a  reason: collision with root package name */
    protected final Writer f15910a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Writer writer) {
        this.f15910a = writer;
    }

    private static char[] a(char c10) {
        if (c10 == '\"') {
            return f15902b;
        }
        if (c10 == '\\') {
            return f15903c;
        }
        if (c10 == '\n') {
            return f15904d;
        }
        if (c10 == '\r') {
            return f15905e;
        }
        if (c10 == '\t') {
            return f15906f;
        }
        if (c10 == 8232) {
            return f15907g;
        }
        if (c10 == 8233) {
            return f15908h;
        }
        if (c10 >= 0 && c10 <= 31) {
            char[] cArr = {'\\', 'u', '0', '0', '0', '0'};
            char[] cArr2 = f15909i;
            cArr[4] = cArr2[(c10 >> 4) & 15];
            cArr[5] = cArr2[c10 & 15];
            return cArr;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str) {
        this.f15910a.write(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(a aVar) {
        e();
        Iterator<g> it2 = aVar.iterator();
        boolean z10 = true;
        while (it2.hasNext()) {
            g next = it2.next();
            if (!z10) {
                d();
            }
            next.v(this);
            z10 = false;
        }
        g();
    }

    protected void d() {
        this.f15910a.write(44);
    }

    protected void e() {
        this.f15910a.write(91);
    }

    protected void f() {
        this.f15910a.write(123);
    }

    protected void g() {
        this.f15910a.write(93);
    }

    protected void h() {
        this.f15910a.write(125);
    }

    protected void i() {
        this.f15910a.write(58);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void j(d dVar) {
        f();
        Iterator<d.c> it2 = dVar.iterator();
        boolean z10 = true;
        while (it2.hasNext()) {
            d.c next = it2.next();
            if (!z10) {
                k();
            }
            l(next.a());
            i();
            next.b().v(this);
            z10 = false;
        }
        h();
    }

    protected void k() {
        this.f15910a.write(44);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(String str) {
        this.f15910a.write(34);
        int length = str.length();
        char[] cArr = new char[length];
        str.getChars(0, length, cArr, 0);
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char[] a10 = a(cArr[i11]);
            if (a10 != null) {
                this.f15910a.write(cArr, i10, i11 - i10);
                this.f15910a.write(a10);
                i10 = i11 + 1;
            }
        }
        this.f15910a.write(cArr, i10, length - i10);
        this.f15910a.write(34);
    }
}
