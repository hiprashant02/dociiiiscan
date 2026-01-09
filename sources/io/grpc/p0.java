package io.grpc;

import com.google.common.io.BaseEncoding;
import com.ironsource.b9;
import com.ironsource.cc;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.concurrent.Immutable;
/* compiled from: Metadata.java */
/* loaded from: classes5.dex */
public final class p0 {

    /* renamed from: c  reason: collision with root package name */
    private static final Logger f46497c = Logger.getLogger(p0.class.getName());

    /* renamed from: d  reason: collision with root package name */
    public static final e<byte[]> f46498d = new a();

    /* renamed from: e  reason: collision with root package name */
    public static final d<String> f46499e = new b();

    /* renamed from: f  reason: collision with root package name */
    static final BaseEncoding f46500f = BaseEncoding.a().k();

    /* renamed from: a  reason: collision with root package name */
    private Object[] f46501a;

    /* renamed from: b  reason: collision with root package name */
    private int f46502b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Metadata.java */
    /* loaded from: classes5.dex */
    public class a implements e<byte[]> {
        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Metadata.java */
    /* loaded from: classes5.dex */
    public static class c<T> extends g<T> {

        /* renamed from: f  reason: collision with root package name */
        private final d<T> f46503f;

        /* synthetic */ c(String str, boolean z10, d dVar, a aVar) {
            this(str, z10, dVar);
        }

        @Override // io.grpc.p0.g
        T h(byte[] bArr) {
            return this.f46503f.b(new String(bArr, com.google.common.base.c.f18161a));
        }

        @Override // io.grpc.p0.g
        byte[] j(T t10) {
            return this.f46503f.a(t10).getBytes(com.google.common.base.c.f18161a);
        }

        private c(String str, boolean z10, d<T> dVar) {
            super(str, z10, dVar, null);
            com.google.common.base.o.k(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
            this.f46503f = (d) com.google.common.base.o.o(dVar, "marshaller");
        }
    }

    /* compiled from: Metadata.java */
    /* loaded from: classes5.dex */
    public interface d<T> {
        String a(T t10);

        T b(String str);
    }

    /* compiled from: Metadata.java */
    /* loaded from: classes5.dex */
    public interface e<T> {
    }

    /* compiled from: Metadata.java */
    /* loaded from: classes5.dex */
    public interface f<T> {
        InputStream a(T t10);

        T b(InputStream inputStream);
    }

    /* compiled from: Metadata.java */
    @Immutable
    /* loaded from: classes5.dex */
    public static abstract class g<T> {

        /* renamed from: e  reason: collision with root package name */
        private static final BitSet f46504e = b();

        /* renamed from: a  reason: collision with root package name */
        private final String f46505a;

        /* renamed from: b  reason: collision with root package name */
        private final String f46506b;

        /* renamed from: c  reason: collision with root package name */
        private final byte[] f46507c;

        /* renamed from: d  reason: collision with root package name */
        private final Object f46508d;

        /* synthetic */ g(String str, boolean z10, Object obj, a aVar) {
            this(str, z10, obj);
        }

        private static BitSet b() {
            BitSet bitSet = new BitSet(127);
            bitSet.set(45);
            bitSet.set(95);
            bitSet.set(46);
            for (char c10 = '0'; c10 <= '9'; c10 = (char) (c10 + 1)) {
                bitSet.set(c10);
            }
            for (char c11 = 'a'; c11 <= 'z'; c11 = (char) (c11 + 1)) {
                bitSet.set(c11);
            }
            return bitSet;
        }

        public static <T> g<T> e(String str, d<T> dVar) {
            return f(str, false, dVar);
        }

        static <T> g<T> f(String str, boolean z10, d<T> dVar) {
            return new c(str, z10, dVar, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static <T> g<T> g(String str, boolean z10, j<T> jVar) {
            return new i(str, z10, jVar, null);
        }

        private static String k(String str, boolean z10) {
            com.google.common.base.o.o(str, "name");
            com.google.common.base.o.e(!str.isEmpty(), "token must have at least 1 tchar");
            if (str.equals("connection")) {
                p0.f46497c.log(Level.WARNING, "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
            }
            for (int i10 = 0; i10 < str.length(); i10++) {
                char charAt = str.charAt(i10);
                if (!z10 || charAt != ':' || i10 != 0) {
                    com.google.common.base.o.g(f46504e.get(charAt), "Invalid character '%s' in key name '%s'", charAt, str);
                }
            }
            return str;
        }

        byte[] a() {
            return this.f46507c;
        }

        final <M> M c(Class<M> cls) {
            if (cls.isInstance(this.f46508d)) {
                return cls.cast(this.f46508d);
            }
            return null;
        }

        public final String d() {
            return this.f46506b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                return this.f46506b.equals(((g) obj).f46506b);
            }
            return false;
        }

        abstract T h(byte[] bArr);

        public final int hashCode() {
            return this.f46506b.hashCode();
        }

        boolean i() {
            return false;
        }

        abstract byte[] j(T t10);

        public String toString() {
            return "Key{name='" + this.f46506b + "'}";
        }

        private g(String str, boolean z10, Object obj) {
            String str2 = (String) com.google.common.base.o.o(str, "name");
            this.f46505a = str2;
            String k10 = k(str2.toLowerCase(Locale.ROOT), z10);
            this.f46506b = k10;
            this.f46507c = k10.getBytes(com.google.common.base.c.f18161a);
            this.f46508d = obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Metadata.java */
    /* loaded from: classes5.dex */
    public static final class h<T> {

        /* renamed from: a  reason: collision with root package name */
        private final f<T> f46509a;

        /* renamed from: b  reason: collision with root package name */
        private final T f46510b;

        /* renamed from: c  reason: collision with root package name */
        private volatile byte[] f46511c;

        h(f<T> fVar, T t10) {
            this.f46509a = fVar;
            this.f46510b = t10;
        }

        static <T> h<T> a(g<T> gVar, T t10) {
            return new h<>((f) com.google.common.base.o.n(b(gVar)), t10);
        }

        private static <T> f<T> b(g<T> gVar) {
            return (f) gVar.c(f.class);
        }

        byte[] c() {
            if (this.f46511c == null) {
                synchronized (this) {
                    if (this.f46511c == null) {
                        this.f46511c = p0.r(e());
                    }
                }
            }
            return this.f46511c;
        }

        <T2> T2 d(g<T2> gVar) {
            f b10;
            if (gVar.i() && (b10 = b(gVar)) != null) {
                return (T2) b10.b(e());
            }
            return gVar.h(c());
        }

        InputStream e() {
            return this.f46509a.a(this.f46510b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Metadata.java */
    /* loaded from: classes5.dex */
    public static final class i<T> extends g<T> {

        /* renamed from: f  reason: collision with root package name */
        private final j<T> f46512f;

        /* synthetic */ i(String str, boolean z10, j jVar, a aVar) {
            this(str, z10, jVar);
        }

        @Override // io.grpc.p0.g
        T h(byte[] bArr) {
            return this.f46512f.b(bArr);
        }

        @Override // io.grpc.p0.g
        byte[] j(T t10) {
            return this.f46512f.a(t10);
        }

        private i(String str, boolean z10, j<T> jVar) {
            super(str, z10, jVar, null);
            com.google.common.base.o.k(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
            this.f46512f = (j) com.google.common.base.o.o(jVar, "marshaller");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Metadata.java */
    @Immutable
    /* loaded from: classes5.dex */
    public interface j<T> {
        byte[] a(T t10);

        T b(byte[] bArr);
    }

    public p0() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p0(byte[]... bArr) {
        this(bArr.length / 2, bArr);
    }

    private boolean c(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    private int d() {
        Object[] objArr = this.f46501a;
        if (objArr != null) {
            return objArr.length;
        }
        return 0;
    }

    private void f(int i10) {
        Object[] objArr = new Object[i10];
        if (!i()) {
            System.arraycopy(this.f46501a, 0, objArr, 0, k());
        }
        this.f46501a = objArr;
    }

    private boolean i() {
        if (this.f46502b == 0) {
            return true;
        }
        return false;
    }

    private int k() {
        return this.f46502b * 2;
    }

    private void l() {
        if (k() == 0 || k() == d()) {
            f(Math.max(k() * 2, 8));
        }
    }

    private void n(int i10, byte[] bArr) {
        this.f46501a[i10 * 2] = bArr;
    }

    private byte[] o(int i10) {
        return (byte[]) this.f46501a[i10 * 2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] r(InputStream inputStream) {
        try {
            return com.google.common.io.a.d(inputStream);
        } catch (IOException e10) {
            throw new RuntimeException("failure reading serialized stream", e10);
        }
    }

    private Object s(int i10) {
        return this.f46501a[(i10 * 2) + 1];
    }

    private void t(int i10, Object obj) {
        if (this.f46501a instanceof byte[][]) {
            f(d());
        }
        this.f46501a[(i10 * 2) + 1] = obj;
    }

    private void u(int i10, byte[] bArr) {
        this.f46501a[(i10 * 2) + 1] = bArr;
    }

    private byte[] v(int i10) {
        Object s10 = s(i10);
        if (s10 instanceof byte[]) {
            return (byte[]) s10;
        }
        return ((h) s10).c();
    }

    private <T> T w(int i10, g<T> gVar) {
        Object s10 = s(i10);
        if (s10 instanceof byte[]) {
            return gVar.h((byte[]) s10);
        }
        return (T) ((h) s10).d(gVar);
    }

    public <T> void e(g<T> gVar) {
        if (i()) {
            return;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f46502b; i11++) {
            if (!c(gVar.a(), o(i11))) {
                n(i10, o(i11));
                t(i10, s(i11));
                i10++;
            }
        }
        Arrays.fill(this.f46501a, i10 * 2, k(), (Object) null);
        this.f46502b = i10;
    }

    public <T> T g(g<T> gVar) {
        for (int i10 = this.f46502b - 1; i10 >= 0; i10--) {
            if (c(gVar.a(), o(i10))) {
                return (T) w(i10, gVar);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h() {
        return this.f46502b;
    }

    public Set<String> j() {
        if (i()) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet(this.f46502b);
        for (int i10 = 0; i10 < this.f46502b; i10++) {
            hashSet.add(new String(o(i10), 0));
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public void m(p0 p0Var) {
        if (p0Var.i()) {
            return;
        }
        int d10 = d() - k();
        if (i() || d10 < p0Var.k()) {
            f(k() + p0Var.k());
        }
        System.arraycopy(p0Var.f46501a, 0, this.f46501a, k(), p0Var.k());
        this.f46502b += p0Var.f46502b;
    }

    public <T> void p(g<T> gVar, T t10) {
        com.google.common.base.o.o(gVar, b9.h.W);
        com.google.common.base.o.o(t10, "value");
        l();
        n(this.f46502b, gVar.a());
        if (gVar.i()) {
            t(this.f46502b, h.a(gVar, t10));
        } else {
            u(this.f46502b, gVar.j(t10));
        }
        this.f46502b++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[][] q() {
        byte[][] bArr = new byte[k()];
        Object[] objArr = this.f46501a;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, k());
        } else {
            for (int i10 = 0; i10 < this.f46502b; i10++) {
                int i11 = i10 * 2;
                bArr[i11] = o(i10);
                bArr[i11 + 1] = v(i10);
            }
        }
        return bArr;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Metadata(");
        for (int i10 = 0; i10 < this.f46502b; i10++) {
            if (i10 != 0) {
                sb2.append(',');
            }
            byte[] o10 = o(i10);
            Charset charset = com.google.common.base.c.f18161a;
            String str = new String(o10, charset);
            sb2.append(str);
            sb2.append(cc.T);
            if (str.endsWith("-bin")) {
                sb2.append(f46500f.e(v(i10)));
            } else {
                sb2.append(new String(v(i10), charset));
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    p0(int i10, byte[]... bArr) {
        this(i10, (Object[]) bArr);
    }

    p0(int i10, Object[] objArr) {
        this.f46502b = i10;
        this.f46501a = objArr;
    }

    /* compiled from: Metadata.java */
    /* loaded from: classes5.dex */
    class b implements d<String> {
        b() {
        }

        @Override // io.grpc.p0.d
        /* renamed from: c */
        public String b(String str) {
            return str;
        }

        @Override // io.grpc.p0.d
        /* renamed from: d */
        public String a(String str) {
            return str;
        }
    }
}
