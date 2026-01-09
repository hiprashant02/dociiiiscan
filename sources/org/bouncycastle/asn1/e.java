package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class e {

    /* renamed from: d  reason: collision with root package name */
    static final ol.c[] f49735d = new ol.c[0];

    /* renamed from: a  reason: collision with root package name */
    private ol.c[] f49736a;

    /* renamed from: b  reason: collision with root package name */
    private int f49737b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f49738c;

    public e() {
        this(10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ol.c[] b(ol.c[] cVarArr) {
        if (cVarArr.length < 1) {
            return f49735d;
        }
        return (ol.c[]) cVarArr.clone();
    }

    private void e(int i10) {
        ol.c[] cVarArr = new ol.c[Math.max(this.f49736a.length, i10 + (i10 >> 1))];
        System.arraycopy(this.f49736a, 0, cVarArr, 0, this.f49737b);
        this.f49736a = cVarArr;
        this.f49738c = false;
    }

    public void a(ol.c cVar) {
        if (cVar != null) {
            int length = this.f49736a.length;
            boolean z10 = true;
            int i10 = this.f49737b + 1;
            if (i10 <= length) {
                z10 = false;
            }
            if (this.f49738c | z10) {
                e(i10);
            }
            this.f49736a[this.f49737b] = cVar;
            this.f49737b = i10;
            return;
        }
        throw new NullPointerException("'element' cannot be null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ol.c[] c() {
        int i10 = this.f49737b;
        if (i10 == 0) {
            return f49735d;
        }
        ol.c[] cVarArr = new ol.c[i10];
        System.arraycopy(this.f49736a, 0, cVarArr, 0, i10);
        return cVarArr;
    }

    public ol.c d(int i10) {
        if (i10 < this.f49737b) {
            return this.f49736a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10 + " >= " + this.f49737b);
    }

    public int f() {
        return this.f49737b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ol.c[] g() {
        int i10 = this.f49737b;
        if (i10 == 0) {
            return f49735d;
        }
        ol.c[] cVarArr = this.f49736a;
        if (cVarArr.length == i10) {
            this.f49738c = true;
            return cVarArr;
        }
        ol.c[] cVarArr2 = new ol.c[i10];
        System.arraycopy(cVarArr, 0, cVarArr2, 0, i10);
        return cVarArr2;
    }

    public e(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("'initialCapacity' must not be negative");
        }
        this.f49736a = i10 == 0 ? f49735d : new ol.c[i10];
        this.f49737b = 0;
        this.f49738c = false;
    }
}
