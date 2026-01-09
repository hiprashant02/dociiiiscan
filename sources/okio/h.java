package okio;

import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
/* compiled from: ByteString.kt */
/* loaded from: classes5.dex */
public class h implements Serializable, Comparable<h> {

    /* renamed from: d  reason: collision with root package name */
    public static final a f49610d = new a(null);

    /* renamed from: e  reason: collision with root package name */
    public static final h f49611e = new h(new byte[0]);

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f49612a;

    /* renamed from: b  reason: collision with root package name */
    private transient int f49613b;

    /* renamed from: c  reason: collision with root package name */
    private transient String f49614c;

    /* compiled from: ByteString.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public static /* synthetic */ h g(a aVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = b.c();
            }
            return aVar.f(bArr, i10, i11);
        }

        public final h a(String str) {
            kotlin.jvm.internal.r.g(str, "<this>");
            byte[] a10 = okio.a.a(str);
            if (a10 != null) {
                return new h(a10);
            }
            return null;
        }

        public final h b(String str) {
            boolean z10;
            kotlin.jvm.internal.r.g(str, "<this>");
            if (str.length() % 2 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int length = str.length() / 2;
                byte[] bArr = new byte[length];
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = i10 * 2;
                    bArr[i10] = (byte) ((ll.b.b(str.charAt(i11)) << 4) + ll.b.b(str.charAt(i11 + 1)));
                }
                return new h(bArr);
            }
            throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
        }

        public final h c(String str, Charset charset) {
            kotlin.jvm.internal.r.g(str, "<this>");
            kotlin.jvm.internal.r.g(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            kotlin.jvm.internal.r.f(bytes, "this as java.lang.String).getBytes(charset)");
            return new h(bytes);
        }

        public final h d(String str) {
            kotlin.jvm.internal.r.g(str, "<this>");
            h hVar = new h(g0.a(str));
            hVar.r(str);
            return hVar;
        }

        public final h e(byte... data) {
            kotlin.jvm.internal.r.g(data, "data");
            byte[] copyOf = Arrays.copyOf(data, data.length);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(this, size)");
            return new h(copyOf);
        }

        public final h f(byte[] bArr, int i10, int i11) {
            byte[] h10;
            kotlin.jvm.internal.r.g(bArr, "<this>");
            int f10 = b.f(bArr, i11);
            b.b(bArr.length, i10, f10);
            h10 = yj.l.h(bArr, i10, f10 + i10);
            return new h(h10);
        }
    }

    public h(byte[] data) {
        kotlin.jvm.internal.r.g(data, "data");
        this.f49612a = data;
    }

    public static final h d(String str) {
        return f49610d.d(str);
    }

    public static final h n(byte... bArr) {
        return f49610d.e(bArr);
    }

    public String a() {
        return okio.a.c(f(), null, 1, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
        if (r0 < r1) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
        if (r7 < r8) goto L12;
     */
    @Override // java.lang.Comparable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int compareTo(okio.h r10) {
        /*
            r9 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.r.g(r10, r0)
            int r0 = r9.u()
            int r1 = r10.u()
            int r2 = java.lang.Math.min(r0, r1)
            r3 = 0
            r4 = r3
        L13:
            r5 = -1
            r6 = 1
            if (r4 >= r2) goto L2b
            byte r7 = r9.e(r4)
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r8 = r10.e(r4)
            r8 = r8 & 255(0xff, float:3.57E-43)
            if (r7 != r8) goto L28
            int r4 = r4 + 1
            goto L13
        L28:
            if (r7 >= r8) goto L32
            goto L30
        L2b:
            if (r0 != r1) goto L2e
            goto L33
        L2e:
            if (r0 >= r1) goto L32
        L30:
            r3 = r5
            goto L33
        L32:
            r3 = r6
        L33:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.h.compareTo(okio.h):int");
    }

    public h c(String algorithm) {
        kotlin.jvm.internal.r.g(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        messageDigest.update(this.f49612a, 0, u());
        byte[] digest = messageDigest.digest();
        kotlin.jvm.internal.r.d(digest);
        return new h(digest);
    }

    public final byte e(int i10) {
        return l(i10);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (hVar.u() == f().length && hVar.p(0, f(), 0, f().length)) {
                return true;
            }
        }
        return false;
    }

    public final byte[] f() {
        return this.f49612a;
    }

    public final int g() {
        return this.f49613b;
    }

    public int h() {
        return f().length;
    }

    public int hashCode() {
        int g10 = g();
        if (g10 == 0) {
            int hashCode = Arrays.hashCode(f());
            q(hashCode);
            return hashCode;
        }
        return g10;
    }

    public final String i() {
        return this.f49614c;
    }

    public String j() {
        byte[] f10;
        String t10;
        char[] cArr = new char[f().length * 2];
        int i10 = 0;
        for (byte b10 : f()) {
            int i11 = i10 + 1;
            cArr[i10] = ll.b.f()[(b10 >> 4) & 15];
            i10 = i11 + 1;
            cArr[i11] = ll.b.f()[b10 & 15];
        }
        t10 = kotlin.text.u.t(cArr);
        return t10;
    }

    public byte[] k() {
        return f();
    }

    public byte l(int i10) {
        return f()[i10];
    }

    public final h m() {
        return c("MD5");
    }

    public boolean o(int i10, h other, int i11, int i12) {
        kotlin.jvm.internal.r.g(other, "other");
        return other.p(i11, f(), i10, i12);
    }

    public boolean p(int i10, byte[] other, int i11, int i12) {
        kotlin.jvm.internal.r.g(other, "other");
        if (i10 >= 0 && i10 <= f().length - i12 && i11 >= 0 && i11 <= other.length - i12 && b.a(f(), i10, other, i11, i12)) {
            return true;
        }
        return false;
    }

    public final void q(int i10) {
        this.f49613b = i10;
    }

    public final void r(String str) {
        this.f49614c = str;
    }

    public final h s() {
        return c(IDevicePopManager.SHA_1);
    }

    public final h t() {
        return c(KeyUtil.HMAC_KEY_HASH_ALGORITHM);
    }

    public String toString() {
        boolean z10;
        String G;
        String G2;
        String G3;
        boolean z11;
        h hVar;
        byte[] h10;
        String str;
        boolean z12 = true;
        if (f().length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            str = "[size=0]";
        } else {
            int a10 = ll.b.a(f(), 64);
            if (a10 == -1) {
                if (f().length <= 64) {
                    str = "[hex=" + j() + ']';
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("[size=");
                    sb2.append(f().length);
                    sb2.append(" hex=");
                    int e10 = b.e(this, 64);
                    if (e10 <= f().length) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        if (e10 + 0 < 0) {
                            z12 = false;
                        }
                        if (z12) {
                            if (e10 != f().length) {
                                h10 = yj.l.h(f(), 0, e10);
                                hVar = new h(h10);
                            } else {
                                hVar = this;
                            }
                            sb2.append(hVar.j());
                            sb2.append("…]");
                            return sb2.toString();
                        }
                        throw new IllegalArgumentException("endIndex < beginIndex".toString());
                    }
                    throw new IllegalArgumentException(("endIndex > length(" + f().length + ')').toString());
                }
            } else {
                String y10 = y();
                String substring = y10.substring(0, a10);
                kotlin.jvm.internal.r.f(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                G = kotlin.text.u.G(substring, "\\", "\\\\", false, 4, null);
                G2 = kotlin.text.u.G(G, "\n", "\\n", false, 4, null);
                G3 = kotlin.text.u.G(G2, "\r", "\\r", false, 4, null);
                if (a10 < y10.length()) {
                    return "[size=" + f().length + " text=" + G3 + "…]";
                }
                return "[text=" + G3 + ']';
            }
        }
        return str;
    }

    public final int u() {
        return h();
    }

    public final boolean v(h prefix) {
        kotlin.jvm.internal.r.g(prefix, "prefix");
        return o(0, prefix, 0, prefix.u());
    }

    public h w() {
        for (int i10 = 0; i10 < f().length; i10++) {
            byte b10 = f()[i10];
            if (b10 >= 65 && b10 <= 90) {
                byte[] f10 = f();
                byte[] copyOf = Arrays.copyOf(f10, f10.length);
                kotlin.jvm.internal.r.f(copyOf, "copyOf(this, size)");
                copyOf[i10] = (byte) (b10 + 32);
                for (int i11 = i10 + 1; i11 < copyOf.length; i11++) {
                    byte b11 = copyOf[i11];
                    if (b11 >= 65 && b11 <= 90) {
                        copyOf[i11] = (byte) (b11 + 32);
                    }
                }
                return new h(copyOf);
            }
        }
        return this;
    }

    public byte[] x() {
        byte[] f10 = f();
        byte[] copyOf = Arrays.copyOf(f10, f10.length);
        kotlin.jvm.internal.r.f(copyOf, "copyOf(this, size)");
        return copyOf;
    }

    public String y() {
        String i10 = i();
        if (i10 == null) {
            String b10 = g0.b(k());
            r(b10);
            return b10;
        }
        return i10;
    }

    public void z(e buffer, int i10, int i11) {
        kotlin.jvm.internal.r.g(buffer, "buffer");
        ll.b.d(this, buffer, i10, i11);
    }
}
