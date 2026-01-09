package androidx.profileinstaller;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Map;
import java.util.TreeMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProfileTranscoder.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    static final byte[] f6030a = {112, 114, 111, 0};

    /* renamed from: b  reason: collision with root package name */
    static final byte[] f6031b = {112, 114, 109, 0};

    private static void A(InputStream inputStream) {
        d.h(inputStream);
        int j10 = d.j(inputStream);
        if (j10 == 6 || j10 == 7) {
            return;
        }
        while (j10 > 0) {
            d.j(inputStream);
            for (int j11 = d.j(inputStream); j11 > 0; j11--) {
                d.h(inputStream);
            }
            j10--;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean B(OutputStream outputStream, byte[] bArr, c[] cVarArr) {
        if (Arrays.equals(bArr, l.f6032a)) {
            N(outputStream, cVarArr);
            return true;
        } else if (Arrays.equals(bArr, l.f6033b)) {
            M(outputStream, cVarArr);
            return true;
        } else if (Arrays.equals(bArr, l.f6035d)) {
            K(outputStream, cVarArr);
            return true;
        } else if (Arrays.equals(bArr, l.f6034c)) {
            L(outputStream, cVarArr);
            return true;
        } else if (Arrays.equals(bArr, l.f6036e)) {
            J(outputStream, cVarArr);
            return true;
        } else {
            return false;
        }
    }

    private static void C(OutputStream outputStream, c cVar) {
        int i10 = 0;
        for (int i11 : cVar.f6018h) {
            Integer valueOf = Integer.valueOf(i11);
            d.p(outputStream, valueOf.intValue() - i10);
            i10 = valueOf.intValue();
        }
    }

    private static m D(c[] cVarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            d.p(byteArrayOutputStream, cVarArr.length);
            int i10 = 2;
            for (c cVar : cVarArr) {
                d.q(byteArrayOutputStream, cVar.f6013c);
                d.q(byteArrayOutputStream, cVar.f6014d);
                d.q(byteArrayOutputStream, cVar.f6017g);
                String j10 = j(cVar.f6011a, cVar.f6012b, l.f6032a);
                int k10 = d.k(j10);
                d.p(byteArrayOutputStream, k10);
                i10 = i10 + 4 + 4 + 4 + 2 + (k10 * 1);
                d.n(byteArrayOutputStream, j10);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i10 == byteArray.length) {
                m mVar = new m(FileSectionType.DEX_FILES, i10, byteArray, false);
                byteArrayOutputStream.close();
                return mVar;
            }
            throw d.c("Expected size " + i10 + ", does not match actual size " + byteArray.length);
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void E(OutputStream outputStream, byte[] bArr) {
        outputStream.write(f6030a);
        outputStream.write(bArr);
    }

    private static void F(OutputStream outputStream, c cVar) {
        I(outputStream, cVar);
        C(outputStream, cVar);
        H(outputStream, cVar);
    }

    private static void G(OutputStream outputStream, c cVar, String str) {
        d.p(outputStream, d.k(str));
        d.p(outputStream, cVar.f6015e);
        d.q(outputStream, cVar.f6016f);
        d.q(outputStream, cVar.f6013c);
        d.q(outputStream, cVar.f6017g);
        d.n(outputStream, str);
    }

    private static void H(OutputStream outputStream, c cVar) {
        byte[] bArr = new byte[k(cVar.f6017g)];
        for (Map.Entry<Integer, Integer> entry : cVar.f6019i.entrySet()) {
            int intValue = entry.getKey().intValue();
            int intValue2 = entry.getValue().intValue();
            if ((intValue2 & 2) != 0) {
                z(bArr, 2, intValue, cVar);
            }
            if ((intValue2 & 4) != 0) {
                z(bArr, 4, intValue, cVar);
            }
        }
        outputStream.write(bArr);
    }

    private static void I(OutputStream outputStream, c cVar) {
        int i10 = 0;
        for (Map.Entry<Integer, Integer> entry : cVar.f6019i.entrySet()) {
            int intValue = entry.getKey().intValue();
            if ((entry.getValue().intValue() & 1) != 0) {
                d.p(outputStream, intValue - i10);
                d.p(outputStream, 0);
                i10 = intValue;
            }
        }
    }

    private static void J(OutputStream outputStream, c[] cVarArr) {
        d.p(outputStream, cVarArr.length);
        for (c cVar : cVarArr) {
            String j10 = j(cVar.f6011a, cVar.f6012b, l.f6036e);
            d.p(outputStream, d.k(j10));
            d.p(outputStream, cVar.f6019i.size());
            d.p(outputStream, cVar.f6018h.length);
            d.q(outputStream, cVar.f6013c);
            d.n(outputStream, j10);
            for (Integer num : cVar.f6019i.keySet()) {
                d.p(outputStream, num.intValue());
            }
            for (int i10 : cVar.f6018h) {
                d.p(outputStream, i10);
            }
        }
    }

    private static void K(OutputStream outputStream, c[] cVarArr) {
        d.r(outputStream, cVarArr.length);
        for (c cVar : cVarArr) {
            String j10 = j(cVar.f6011a, cVar.f6012b, l.f6035d);
            d.p(outputStream, d.k(j10));
            d.p(outputStream, cVar.f6018h.length);
            d.q(outputStream, cVar.f6019i.size() * 4);
            d.q(outputStream, cVar.f6013c);
            d.n(outputStream, j10);
            for (Integer num : cVar.f6019i.keySet()) {
                d.p(outputStream, num.intValue());
                d.p(outputStream, 0);
            }
            for (int i10 : cVar.f6018h) {
                d.p(outputStream, i10);
            }
        }
    }

    private static void L(OutputStream outputStream, c[] cVarArr) {
        byte[] b10 = b(cVarArr, l.f6034c);
        d.r(outputStream, cVarArr.length);
        d.m(outputStream, b10);
    }

    private static void M(OutputStream outputStream, c[] cVarArr) {
        byte[] b10 = b(cVarArr, l.f6033b);
        d.r(outputStream, cVarArr.length);
        d.m(outputStream, b10);
    }

    private static void N(OutputStream outputStream, c[] cVarArr) {
        O(outputStream, cVarArr);
    }

    private static void O(OutputStream outputStream, c[] cVarArr) {
        int length;
        byte[] bArr;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(D(cVarArr));
        arrayList.add(c(cVarArr));
        arrayList.add(d(cVarArr));
        long length2 = l.f6032a.length + f6030a.length + 4 + (arrayList.size() * 16);
        d.q(outputStream, arrayList.size());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            m mVar = (m) arrayList.get(i10);
            d.q(outputStream, mVar.f6039a.getValue());
            d.q(outputStream, length2);
            if (mVar.f6042d) {
                byte[] b10 = d.b(mVar.f6041c);
                arrayList2.add(b10);
                d.q(outputStream, b10.length);
                d.q(outputStream, bArr.length);
                length = b10.length;
            } else {
                arrayList2.add(mVar.f6041c);
                d.q(outputStream, mVar.f6041c.length);
                d.q(outputStream, 0L);
                length = mVar.f6041c.length;
            }
            length2 += length;
        }
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            outputStream.write((byte[]) arrayList2.get(i11));
        }
    }

    private static int a(c cVar) {
        int i10 = 0;
        for (Map.Entry<Integer, Integer> entry : cVar.f6019i.entrySet()) {
            i10 |= entry.getValue().intValue();
        }
        return i10;
    }

    private static byte[] b(c[] cVarArr, byte[] bArr) {
        int i10 = 0;
        int i11 = 0;
        for (c cVar : cVarArr) {
            i11 += d.k(j(cVar.f6011a, cVar.f6012b, bArr)) + 16 + (cVar.f6015e * 2) + cVar.f6016f + k(cVar.f6017g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i11);
        if (Arrays.equals(bArr, l.f6034c)) {
            int length = cVarArr.length;
            while (i10 < length) {
                c cVar2 = cVarArr[i10];
                G(byteArrayOutputStream, cVar2, j(cVar2.f6011a, cVar2.f6012b, bArr));
                F(byteArrayOutputStream, cVar2);
                i10++;
            }
        } else {
            for (c cVar3 : cVarArr) {
                G(byteArrayOutputStream, cVar3, j(cVar3.f6011a, cVar3.f6012b, bArr));
            }
            int length2 = cVarArr.length;
            while (i10 < length2) {
                F(byteArrayOutputStream, cVarArr[i10]);
                i10++;
            }
        }
        if (byteArrayOutputStream.size() == i11) {
            return byteArrayOutputStream.toByteArray();
        }
        throw d.c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i11);
    }

    private static m c(c[] cVarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        for (int i11 = 0; i11 < cVarArr.length; i11++) {
            try {
                c cVar = cVarArr[i11];
                d.p(byteArrayOutputStream, i11);
                d.p(byteArrayOutputStream, cVar.f6015e);
                i10 = i10 + 2 + 2 + (cVar.f6015e * 2);
                C(byteArrayOutputStream, cVar);
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i10 == byteArray.length) {
            m mVar = new m(FileSectionType.CLASSES, i10, byteArray, true);
            byteArrayOutputStream.close();
            return mVar;
        }
        throw d.c("Expected size " + i10 + ", does not match actual size " + byteArray.length);
    }

    private static m d(c[] cVarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        for (int i11 = 0; i11 < cVarArr.length; i11++) {
            try {
                c cVar = cVarArr[i11];
                int a10 = a(cVar);
                byte[] e10 = e(cVar);
                byte[] f10 = f(cVar);
                d.p(byteArrayOutputStream, i11);
                int length = e10.length + 2 + f10.length;
                d.q(byteArrayOutputStream, length);
                d.p(byteArrayOutputStream, a10);
                byteArrayOutputStream.write(e10);
                byteArrayOutputStream.write(f10);
                i10 = i10 + 2 + 4 + length;
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i10 == byteArray.length) {
            m mVar = new m(FileSectionType.METHODS, i10, byteArray, true);
            byteArrayOutputStream.close();
            return mVar;
        }
        throw d.c("Expected size " + i10 + ", does not match actual size " + byteArray.length);
    }

    private static byte[] e(c cVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            H(byteArrayOutputStream, cVar);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static byte[] f(c cVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            I(byteArrayOutputStream, cVar);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static String g(String str, String str2) {
        if ("!".equals(str2)) {
            return str.replace(":", "!");
        }
        if (":".equals(str2)) {
            return str.replace("!", ":");
        }
        return str;
    }

    private static String h(String str) {
        int indexOf = str.indexOf("!");
        if (indexOf < 0) {
            indexOf = str.indexOf(":");
        }
        if (indexOf > 0) {
            return str.substring(indexOf + 1);
        }
        return str;
    }

    private static c i(c[] cVarArr, String str) {
        if (cVarArr.length <= 0) {
            return null;
        }
        String h10 = h(str);
        for (int i10 = 0; i10 < cVarArr.length; i10++) {
            if (cVarArr[i10].f6012b.equals(h10)) {
                return cVarArr[i10];
            }
        }
        return null;
    }

    private static String j(String str, String str2, byte[] bArr) {
        String a10 = l.a(bArr);
        if (str.length() <= 0) {
            return g(str2, a10);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (!str2.contains("!") && !str2.contains(":")) {
            if (str2.endsWith(".apk")) {
                return str2;
            }
            return str + l.a(bArr) + str2;
        }
        return g(str2, a10);
    }

    private static int k(int i10) {
        return y(i10 * 2) / 8;
    }

    private static int l(int i10, int i11, int i12) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 4) {
                    return i11 + i12;
                }
                throw d.c("Unexpected flag: " + i10);
            }
            return i11;
        }
        throw d.c("HOT methods are not stored in the bitmap");
    }

    private static int[] m(InputStream inputStream, int i10) {
        int[] iArr = new int[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += d.h(inputStream);
            iArr[i12] = i11;
        }
        return iArr;
    }

    private static int n(BitSet bitSet, int i10, int i11) {
        int i12 = 2;
        if (!bitSet.get(l(2, i10, i11))) {
            i12 = 0;
        }
        if (bitSet.get(l(4, i10, i11))) {
            return i12 | 4;
        }
        return i12;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] o(InputStream inputStream, byte[] bArr) {
        if (Arrays.equals(bArr, d.d(inputStream, bArr.length))) {
            return d.d(inputStream, l.f6033b.length);
        }
        throw d.c("Invalid magic");
    }

    private static void p(InputStream inputStream, c cVar) {
        int available = inputStream.available() - cVar.f6016f;
        int i10 = 0;
        while (inputStream.available() > available) {
            i10 += d.h(inputStream);
            cVar.f6019i.put(Integer.valueOf(i10), 1);
            for (int h10 = d.h(inputStream); h10 > 0; h10--) {
                A(inputStream);
            }
        }
        if (inputStream.available() == available) {
            return;
        }
        throw d.c("Read too much data during profile line parse");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c[] q(InputStream inputStream, byte[] bArr, byte[] bArr2, c[] cVarArr) {
        if (Arrays.equals(bArr, l.f6037f)) {
            if (!Arrays.equals(l.f6032a, bArr2)) {
                return r(inputStream, bArr, cVarArr);
            }
            throw d.c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        } else if (Arrays.equals(bArr, l.f6038g)) {
            return t(inputStream, bArr2, cVarArr);
        } else {
            throw d.c("Unsupported meta version");
        }
    }

    static c[] r(InputStream inputStream, byte[] bArr, c[] cVarArr) {
        if (Arrays.equals(bArr, l.f6037f)) {
            int j10 = d.j(inputStream);
            byte[] e10 = d.e(inputStream, (int) d.i(inputStream), (int) d.i(inputStream));
            if (inputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(e10);
                try {
                    c[] s10 = s(byteArrayInputStream, j10, cVarArr);
                    byteArrayInputStream.close();
                    return s10;
                } catch (Throwable th2) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
            throw d.c("Content found after the end of file");
        }
        throw d.c("Unsupported meta version");
    }

    private static c[] s(InputStream inputStream, int i10, c[] cVarArr) {
        if (inputStream.available() == 0) {
            return new c[0];
        }
        if (i10 == cVarArr.length) {
            String[] strArr = new String[i10];
            int[] iArr = new int[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                int h10 = d.h(inputStream);
                iArr[i11] = d.h(inputStream);
                strArr[i11] = d.f(inputStream, h10);
            }
            for (int i12 = 0; i12 < i10; i12++) {
                c cVar = cVarArr[i12];
                if (cVar.f6012b.equals(strArr[i12])) {
                    int i13 = iArr[i12];
                    cVar.f6015e = i13;
                    cVar.f6018h = m(inputStream, i13);
                } else {
                    throw d.c("Order of dexfiles in metadata did not match baseline");
                }
            }
            return cVarArr;
        }
        throw d.c("Mismatched number of dex files found in metadata");
    }

    static c[] t(InputStream inputStream, byte[] bArr, c[] cVarArr) {
        int h10 = d.h(inputStream);
        byte[] e10 = d.e(inputStream, (int) d.i(inputStream), (int) d.i(inputStream));
        if (inputStream.read() <= 0) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(e10);
            try {
                c[] u10 = u(byteArrayInputStream, bArr, h10, cVarArr);
                byteArrayInputStream.close();
                return u10;
            } catch (Throwable th2) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        throw d.c("Content found after the end of file");
    }

    private static c[] u(InputStream inputStream, byte[] bArr, int i10, c[] cVarArr) {
        if (inputStream.available() == 0) {
            return new c[0];
        }
        if (i10 == cVarArr.length) {
            for (int i11 = 0; i11 < i10; i11++) {
                d.h(inputStream);
                String f10 = d.f(inputStream, d.h(inputStream));
                long i12 = d.i(inputStream);
                int h10 = d.h(inputStream);
                c i13 = i(cVarArr, f10);
                if (i13 != null) {
                    i13.f6014d = i12;
                    int[] m10 = m(inputStream, h10);
                    if (Arrays.equals(bArr, l.f6036e)) {
                        i13.f6015e = h10;
                        i13.f6018h = m10;
                    }
                } else {
                    throw d.c("Missing profile key: " + f10);
                }
            }
            return cVarArr;
        }
        throw d.c("Mismatched number of dex files found in metadata");
    }

    private static void v(InputStream inputStream, c cVar) {
        BitSet valueOf = BitSet.valueOf(d.d(inputStream, d.a(cVar.f6017g * 2)));
        int i10 = 0;
        while (true) {
            int i11 = cVar.f6017g;
            if (i10 < i11) {
                int n10 = n(valueOf, i10, i11);
                if (n10 != 0) {
                    Integer num = cVar.f6019i.get(Integer.valueOf(i10));
                    if (num == null) {
                        num = 0;
                    }
                    cVar.f6019i.put(Integer.valueOf(i10), Integer.valueOf(n10 | num.intValue()));
                }
                i10++;
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c[] w(InputStream inputStream, byte[] bArr, String str) {
        if (Arrays.equals(bArr, l.f6033b)) {
            int j10 = d.j(inputStream);
            byte[] e10 = d.e(inputStream, (int) d.i(inputStream), (int) d.i(inputStream));
            if (inputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(e10);
                try {
                    c[] x10 = x(byteArrayInputStream, str, j10);
                    byteArrayInputStream.close();
                    return x10;
                } catch (Throwable th2) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
            throw d.c("Content found after the end of file");
        }
        throw d.c("Unsupported version");
    }

    private static c[] x(InputStream inputStream, String str, int i10) {
        if (inputStream.available() == 0) {
            return new c[0];
        }
        c[] cVarArr = new c[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int h10 = d.h(inputStream);
            int h11 = d.h(inputStream);
            cVarArr[i11] = new c(str, d.f(inputStream, h10), d.i(inputStream), 0L, h11, (int) d.i(inputStream), (int) d.i(inputStream), new int[h11], new TreeMap());
        }
        for (int i12 = 0; i12 < i10; i12++) {
            c cVar = cVarArr[i12];
            p(inputStream, cVar);
            cVar.f6018h = m(inputStream, cVar.f6015e);
            v(inputStream, cVar);
        }
        return cVarArr;
    }

    private static int y(int i10) {
        return ((i10 + 8) - 1) & (-8);
    }

    private static void z(byte[] bArr, int i10, int i11, c cVar) {
        int l10 = l(i10, i11, cVar.f6017g);
        int i12 = l10 / 8;
        bArr[i12] = (byte) ((1 << (l10 % 8)) | bArr[i12]);
    }
}
