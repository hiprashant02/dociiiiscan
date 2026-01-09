package ej;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.b9;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
/* compiled from: URLEncodedUtils.java */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final BitSet f42121a;

    /* renamed from: b  reason: collision with root package name */
    private static final BitSet f42122b;

    /* renamed from: c  reason: collision with root package name */
    private static final BitSet f42123c;

    /* renamed from: d  reason: collision with root package name */
    private static final BitSet f42124d;

    /* renamed from: e  reason: collision with root package name */
    private static final BitSet f42125e;

    /* renamed from: f  reason: collision with root package name */
    private static final BitSet f42126f;

    /* renamed from: g  reason: collision with root package name */
    private static final BitSet f42127g;

    /* renamed from: h  reason: collision with root package name */
    private static final BitSet f42128h;

    /* renamed from: i  reason: collision with root package name */
    private static final BitSet f42129i;

    static {
        BitSet bitSet = new BitSet(256);
        f42121a = bitSet;
        bitSet.set(47);
        f42122b = new BitSet(256);
        f42123c = new BitSet(256);
        f42124d = new BitSet(256);
        f42125e = new BitSet(256);
        f42126f = new BitSet(256);
        f42127g = new BitSet(256);
        f42128h = new BitSet(256);
        f42129i = new BitSet(256);
        for (int i10 = 97; i10 <= 122; i10++) {
            f42122b.set(i10);
        }
        for (int i11 = 65; i11 <= 90; i11++) {
            f42122b.set(i11);
        }
        for (int i12 = 48; i12 <= 57; i12++) {
            f42122b.set(i12);
        }
        BitSet bitSet2 = f42122b;
        bitSet2.set(95);
        bitSet2.set(45);
        bitSet2.set(46);
        bitSet2.set(42);
        f42128h.or(bitSet2);
        bitSet2.set(33);
        bitSet2.set(126);
        bitSet2.set(39);
        bitSet2.set(40);
        bitSet2.set(41);
        BitSet bitSet3 = f42123c;
        bitSet3.set(44);
        bitSet3.set(59);
        bitSet3.set(58);
        bitSet3.set(36);
        bitSet3.set(38);
        bitSet3.set(43);
        bitSet3.set(61);
        BitSet bitSet4 = f42124d;
        bitSet4.or(bitSet2);
        bitSet4.or(bitSet3);
        BitSet bitSet5 = f42125e;
        bitSet5.or(bitSet2);
        bitSet5.set(59);
        bitSet5.set(58);
        bitSet5.set(64);
        bitSet5.set(38);
        bitSet5.set(61);
        bitSet5.set(43);
        bitSet5.set(36);
        bitSet5.set(44);
        BitSet bitSet6 = f42129i;
        bitSet6.or(bitSet5);
        bitSet6.set(47);
        BitSet bitSet7 = f42127g;
        bitSet7.set(59);
        bitSet7.set(47);
        bitSet7.set(63);
        bitSet7.set(58);
        bitSet7.set(64);
        bitSet7.set(38);
        bitSet7.set(61);
        bitSet7.set(43);
        bitSet7.set(36);
        bitSet7.set(44);
        bitSet7.set(91);
        bitSet7.set(93);
        BitSet bitSet8 = f42126f;
        bitSet8.or(bitSet7);
        bitSet8.or(bitSet2);
    }

    private static List<dj.b> a() {
        return new ArrayList(0);
    }

    private static String b(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        if (charset == null) {
            charset = dj.a.f41518a;
        }
        return n(str, charset, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String c(String str, Charset charset) {
        return o(str, charset, f42126f, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String d(String str, Charset charset) {
        return o(str, charset, f42124d, false);
    }

    private static String e(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        if (charset == null) {
            charset = dj.a.f41518a;
        }
        return o(str, charset, f42128h, true);
    }

    public static String f(Iterable<? extends dj.b> iterable, char c10, Charset charset) {
        ij.a.b(iterable, "Parameters");
        StringBuilder sb2 = new StringBuilder();
        for (dj.b bVar : iterable) {
            String e10 = e(bVar.getName(), charset);
            String e11 = e(bVar.getValue(), charset);
            if (sb2.length() > 0) {
                sb2.append(c10);
            }
            sb2.append(e10);
            if (e11 != null) {
                sb2.append(b9.i.f23662b);
                sb2.append(e11);
            }
        }
        return sb2.toString();
    }

    public static String g(Iterable<? extends dj.b> iterable, Charset charset) {
        return f(iterable, '&', charset);
    }

    public static String h(Iterable<String> iterable, Charset charset) {
        ij.a.b(iterable, "Segments");
        StringBuilder sb2 = new StringBuilder();
        for (String str : iterable) {
            sb2.append('/');
            sb2.append(o(str, charset, f42125e, false));
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0027 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<dj.b> i(ij.b r7, java.nio.charset.Charset r8, char... r9) {
        /*
            java.lang.String r0 = "Char array buffer"
            ij.a.b(r7, r0)
            hj.c r0 = hj.c.f44544a
            java.util.BitSet r1 = new java.util.BitSet
            r1.<init>()
            int r2 = r9.length
            r3 = 0
            r4 = r3
        Lf:
            if (r4 >= r2) goto L19
            char r5 = r9[r4]
            r1.set(r5)
            int r4 = r4 + 1
            goto Lf
        L19:
            hj.b r9 = new hj.b
            int r2 = r7.length()
            r9.<init>(r3, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L27:
            boolean r3 = r9.a()
            if (r3 != 0) goto L7e
            r3 = 61
            r1.set(r3)
            java.lang.String r4 = r0.c(r7, r9, r1)
            boolean r5 = r9.a()
            if (r5 != 0) goto L66
            int r5 = r9.b()
            char r5 = r7.charAt(r5)
            int r6 = r9.b()
            int r6 = r6 + 1
            r9.d(r6)
            if (r5 != r3) goto L66
            r1.clear(r3)
            java.lang.String r3 = r0.c(r7, r9, r1)
            boolean r5 = r9.a()
            if (r5 != 0) goto L67
            int r5 = r9.b()
            int r5 = r5 + 1
            r9.d(r5)
            goto L67
        L66:
            r3 = 0
        L67:
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L27
            hj.a r5 = new hj.a
            java.lang.String r4 = b(r4, r8)
            java.lang.String r3 = b(r3, r8)
            r5.<init>(r4, r3)
            r2.add(r5)
            goto L27
        L7e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ej.b.i(ij.b, java.nio.charset.Charset, char[]):java.util.List");
    }

    public static List<dj.b> j(String str, Charset charset) {
        if (str == null) {
            return a();
        }
        ij.b bVar = new ij.b(str.length());
        bVar.a(str);
        return i(bVar, charset, '&', ';');
    }

    public static List<String> k(CharSequence charSequence, Charset charset) {
        Charset charset2;
        ij.a.b(charSequence, "Char sequence");
        List<String> l10 = l(charSequence);
        for (int i10 = 0; i10 < l10.size(); i10++) {
            String str = l10.get(i10);
            if (charset != null) {
                charset2 = charset;
            } else {
                charset2 = dj.a.f41518a;
            }
            l10.set(i10, n(str, charset2, false));
        }
        return l10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<String> l(CharSequence charSequence) {
        return m(charSequence, f42121a);
    }

    static List<String> m(CharSequence charSequence, BitSet bitSet) {
        hj.b bVar = new hj.b(0, charSequence.length());
        if (bVar.a()) {
            return Collections.emptyList();
        }
        if (bitSet.get(charSequence.charAt(bVar.b()))) {
            bVar.d(bVar.b() + 1);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        while (!bVar.a()) {
            char charAt = charSequence.charAt(bVar.b());
            if (bitSet.get(charAt)) {
                arrayList.add(sb2.toString());
                sb2.setLength(0);
            } else {
                sb2.append(charAt);
            }
            bVar.d(bVar.b() + 1);
        }
        arrayList.add(sb2.toString());
        return arrayList;
    }

    private static String n(String str, Charset charset, boolean z10) {
        if (str == null) {
            return null;
        }
        ByteBuffer allocate = ByteBuffer.allocate(str.length());
        CharBuffer wrap = CharBuffer.wrap(str);
        while (wrap.hasRemaining()) {
            char c10 = wrap.get();
            if (c10 == '%' && wrap.remaining() >= 2) {
                char c11 = wrap.get();
                char c12 = wrap.get();
                int digit = Character.digit(c11, 16);
                int digit2 = Character.digit(c12, 16);
                if (digit != -1 && digit2 != -1) {
                    allocate.put((byte) ((digit << 4) + digit2));
                } else {
                    allocate.put((byte) 37);
                    allocate.put((byte) c11);
                    allocate.put((byte) c12);
                }
            } else if (z10 && c10 == '+') {
                allocate.put((byte) 32);
            } else {
                allocate.put((byte) c10);
            }
        }
        allocate.flip();
        return charset.decode(allocate).toString();
    }

    private static String o(String str, Charset charset, BitSet bitSet, boolean z10) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        ByteBuffer encode = charset.encode(str);
        while (encode.hasRemaining()) {
            int i10 = encode.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (bitSet.get(i10)) {
                sb2.append((char) i10);
            } else if (z10 && i10 == 32) {
                sb2.append('+');
            } else {
                sb2.append("%");
                char upperCase = Character.toUpperCase(Character.forDigit((i10 >> 4) & 15, 16));
                char upperCase2 = Character.toUpperCase(Character.forDigit(i10 & 15, 16));
                sb2.append(upperCase);
                sb2.append(upperCase2);
            }
        }
        return sb2.toString();
    }
}
