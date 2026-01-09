package m9;

import com.fasterxml.jackson.core.JsonFactory;
import java.util.Arrays;
import java.util.BitSet;
import n9.e;
/* compiled from: CharsToNameCanonicalizer.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: m  reason: collision with root package name */
    static final b f48822m = new b();

    /* renamed from: a  reason: collision with root package name */
    protected b f48823a;

    /* renamed from: b  reason: collision with root package name */
    private final int f48824b;

    /* renamed from: c  reason: collision with root package name */
    protected final int f48825c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f48826d;

    /* renamed from: e  reason: collision with root package name */
    protected String[] f48827e;

    /* renamed from: f  reason: collision with root package name */
    protected a[] f48828f;

    /* renamed from: g  reason: collision with root package name */
    protected int f48829g;

    /* renamed from: h  reason: collision with root package name */
    protected int f48830h;

    /* renamed from: i  reason: collision with root package name */
    protected int f48831i;

    /* renamed from: j  reason: collision with root package name */
    protected int f48832j;

    /* renamed from: k  reason: collision with root package name */
    protected boolean f48833k;

    /* renamed from: l  reason: collision with root package name */
    protected BitSet f48834l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CharsToNameCanonicalizer.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f48835a;

        /* renamed from: b  reason: collision with root package name */
        public final a f48836b;

        /* renamed from: c  reason: collision with root package name */
        public final int f48837c;

        public a(String str, a aVar) {
            this.f48835a = str;
            this.f48836b = aVar;
            this.f48837c = aVar != null ? 1 + aVar.f48837c : 1;
        }

        public String a(char[] cArr, int i10, int i11) {
            if (this.f48835a.length() != i11) {
                return null;
            }
            int i12 = 0;
            while (this.f48835a.charAt(i12) == cArr[i10 + i12]) {
                i12++;
                if (i12 >= i11) {
                    return this.f48835a;
                }
            }
            return null;
        }
    }

    private b() {
        this.f48826d = true;
        this.f48825c = -1;
        this.f48833k = true;
        this.f48824b = 0;
        this.f48832j = 0;
        m(64);
    }

    private String a(char[] cArr, int i10, int i11, int i12, int i13) {
        if (!this.f48833k) {
            h();
            this.f48833k = true;
        } else if (this.f48829g >= this.f48830h) {
            r();
            i13 = d(g(cArr, i10, i11));
        }
        String str = new String(cArr, i10, i11);
        if (JsonFactory.Feature.INTERN_FIELD_NAMES.enabledIn(this.f48825c)) {
            str = e.f49201b.a(str);
        }
        this.f48829g++;
        String[] strArr = this.f48827e;
        if (strArr[i13] == null) {
            strArr[i13] = str;
        } else {
            int i14 = i13 >> 1;
            a aVar = new a(str, this.f48828f[i14]);
            int i15 = aVar.f48837c;
            if (i15 > 100) {
                c(i14, aVar);
            } else {
                this.f48828f[i14] = aVar;
                this.f48832j = Math.max(i15, this.f48832j);
            }
        }
        return str;
    }

    private String b(char[] cArr, int i10, int i11, a aVar) {
        while (aVar != null) {
            String a10 = aVar.a(cArr, i10, i11);
            if (a10 != null) {
                return a10;
            }
            aVar = aVar.f48836b;
        }
        return null;
    }

    private void c(int i10, a aVar) {
        BitSet bitSet = this.f48834l;
        if (bitSet == null) {
            BitSet bitSet2 = new BitSet();
            this.f48834l = bitSet2;
            bitSet2.set(i10);
        } else if (bitSet.get(i10)) {
            if (JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW.enabledIn(this.f48825c)) {
                t(100);
            }
            this.f48826d = false;
        } else {
            this.f48834l.set(i10);
        }
        this.f48827e[i10 + i10] = aVar.f48835a;
        this.f48828f[i10] = null;
        this.f48829g -= aVar.f48837c;
        this.f48832j = -1;
    }

    private static int e(int i10) {
        return i10 - (i10 >> 2);
    }

    private void h() {
        String[] strArr = this.f48827e;
        this.f48827e = (String[]) Arrays.copyOf(strArr, strArr.length);
        a[] aVarArr = this.f48828f;
        this.f48828f = (a[]) Arrays.copyOf(aVarArr, aVarArr.length);
    }

    public static b i() {
        long currentTimeMillis = System.currentTimeMillis();
        return j((((int) currentTimeMillis) + ((int) (currentTimeMillis >>> 32))) | 1);
    }

    protected static b j(int i10) {
        return f48822m.o(i10);
    }

    private void m(int i10) {
        this.f48827e = new String[i10];
        this.f48828f = new a[i10 >> 1];
        this.f48831i = i10 - 1;
        this.f48829g = 0;
        this.f48832j = 0;
        this.f48830h = e(i10);
    }

    private b o(int i10) {
        return new b(null, -1, this.f48827e, this.f48828f, this.f48829g, i10, this.f48832j);
    }

    private void q(b bVar) {
        if (bVar.u() > 12000) {
            synchronized (this) {
                m(256);
                this.f48833k = false;
            }
        } else if (bVar.u() <= u()) {
        } else {
            synchronized (this) {
                this.f48827e = bVar.f48827e;
                this.f48828f = bVar.f48828f;
                this.f48829g = bVar.f48829g;
                this.f48830h = bVar.f48830h;
                this.f48831i = bVar.f48831i;
                this.f48832j = bVar.f48832j;
                this.f48833k = false;
            }
        }
    }

    private void r() {
        String[] strArr = this.f48827e;
        int length = strArr.length;
        int i10 = length + length;
        if (i10 > 65536) {
            this.f48829g = 0;
            this.f48826d = false;
            this.f48827e = new String[64];
            this.f48828f = new a[32];
            this.f48831i = 63;
            this.f48833k = true;
            return;
        }
        a[] aVarArr = this.f48828f;
        this.f48827e = new String[i10];
        this.f48828f = new a[i10 >> 1];
        this.f48831i = i10 - 1;
        this.f48830h = e(i10);
        int i11 = 0;
        int i12 = 0;
        for (String str : strArr) {
            if (str != null) {
                i11++;
                int d10 = d(f(str));
                String[] strArr2 = this.f48827e;
                if (strArr2[d10] == null) {
                    strArr2[d10] = str;
                } else {
                    int i13 = d10 >> 1;
                    a aVar = new a(str, this.f48828f[i13]);
                    this.f48828f[i13] = aVar;
                    i12 = Math.max(i12, aVar.f48837c);
                }
            }
        }
        int i14 = length >> 1;
        for (int i15 = 0; i15 < i14; i15++) {
            for (a aVar2 = aVarArr[i15]; aVar2 != null; aVar2 = aVar2.f48836b) {
                i11++;
                String str2 = aVar2.f48835a;
                int d11 = d(f(str2));
                String[] strArr3 = this.f48827e;
                if (strArr3[d11] == null) {
                    strArr3[d11] = str2;
                } else {
                    int i16 = d11 >> 1;
                    a aVar3 = new a(str2, this.f48828f[i16]);
                    this.f48828f[i16] = aVar3;
                    i12 = Math.max(i12, aVar3.f48837c);
                }
            }
        }
        this.f48832j = i12;
        this.f48834l = null;
        if (i11 == this.f48829g) {
            return;
        }
        throw new Error("Internal error on SymbolTable.rehash(): had " + this.f48829g + " entries; now have " + i11 + ".");
    }

    public int d(int i10) {
        int i11 = i10 + (i10 >>> 15);
        int i12 = i11 ^ (i11 << 7);
        return (i12 + (i12 >>> 3)) & this.f48831i;
    }

    public int f(String str) {
        int length = str.length();
        int i10 = this.f48824b;
        for (int i11 = 0; i11 < length; i11++) {
            i10 = (i10 * 33) + str.charAt(i11);
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }

    public int g(char[] cArr, int i10, int i11) {
        int i12 = this.f48824b;
        int i13 = i11 + i10;
        while (i10 < i13) {
            i12 = (i12 * 33) + cArr[i10];
            i10++;
        }
        if (i12 == 0) {
            return 1;
        }
        return i12;
    }

    public String k(char[] cArr, int i10, int i11, int i12) {
        if (i11 < 1) {
            return "";
        }
        if (!this.f48826d) {
            return new String(cArr, i10, i11);
        }
        int d10 = d(i12);
        String str = this.f48827e[d10];
        if (str != null) {
            if (str.length() == i11) {
                int i13 = 0;
                while (str.charAt(i13) == cArr[i10 + i13]) {
                    i13++;
                    if (i13 == i11) {
                        return str;
                    }
                }
            }
            a aVar = this.f48828f[d10 >> 1];
            if (aVar != null) {
                String a10 = aVar.a(cArr, i10, i11);
                if (a10 != null) {
                    return a10;
                }
                String b10 = b(cArr, i10, i11, aVar.f48836b);
                if (b10 != null) {
                    return b10;
                }
            }
        }
        return a(cArr, i10, i11, i12, d10);
    }

    public int l() {
        return this.f48824b;
    }

    public b n(int i10) {
        String[] strArr;
        a[] aVarArr;
        int i11;
        int i12;
        int i13;
        synchronized (this) {
            strArr = this.f48827e;
            aVarArr = this.f48828f;
            i11 = this.f48829g;
            i12 = this.f48824b;
            i13 = this.f48832j;
        }
        return new b(this, i10, strArr, aVarArr, i11, i12, i13);
    }

    public boolean p() {
        return this.f48833k;
    }

    public void s() {
        b bVar;
        if (p() && (bVar = this.f48823a) != null && this.f48826d) {
            bVar.q(this);
            this.f48833k = false;
        }
    }

    protected void t(int i10) {
        throw new IllegalStateException("Longest collision chain in symbol table (of size " + this.f48829g + ") now exceeds maximum, " + i10 + " -- suspect a DoS attack based on hash collisions");
    }

    public int u() {
        return this.f48829g;
    }

    private b(b bVar, int i10, String[] strArr, a[] aVarArr, int i11, int i12, int i13) {
        this.f48823a = bVar;
        this.f48825c = i10;
        this.f48826d = JsonFactory.Feature.CANONICALIZE_FIELD_NAMES.enabledIn(i10);
        this.f48827e = strArr;
        this.f48828f = aVarArr;
        this.f48829g = i11;
        this.f48824b = i12;
        int length = strArr.length;
        this.f48830h = e(length);
        this.f48831i = length - 1;
        this.f48832j = i13;
        this.f48833k = false;
    }
}
