package com.google.common.io;

import com.google.common.base.o;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.cc;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes3.dex */
public abstract class BaseEncoding {

    /* renamed from: a  reason: collision with root package name */
    private static final BaseEncoding f18384a;

    /* renamed from: b  reason: collision with root package name */
    private static final BaseEncoding f18385b;

    /* renamed from: c  reason: collision with root package name */
    private static final BaseEncoding f18386c;

    /* renamed from: d  reason: collision with root package name */
    private static final BaseEncoding f18387d;

    /* renamed from: e  reason: collision with root package name */
    private static final BaseEncoding f18388e;

    /* loaded from: classes3.dex */
    public static final class DecodingException extends IOException {
        DecodingException(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f18389a;

        /* renamed from: b  reason: collision with root package name */
        private final char[] f18390b;

        /* renamed from: c  reason: collision with root package name */
        final int f18391c;

        /* renamed from: d  reason: collision with root package name */
        final int f18392d;

        /* renamed from: e  reason: collision with root package name */
        final int f18393e;

        /* renamed from: f  reason: collision with root package name */
        final int f18394f;

        /* renamed from: g  reason: collision with root package name */
        private final byte[] f18395g;

        /* renamed from: h  reason: collision with root package name */
        private final boolean[] f18396h;

        /* renamed from: i  reason: collision with root package name */
        private final boolean f18397i;

        a(String str, char[] cArr) {
            this(str, cArr, b(cArr), false);
        }

        private static byte[] b(char[] cArr) {
            boolean z10;
            byte[] bArr = new byte[128];
            Arrays.fill(bArr, (byte) -1);
            for (int i10 = 0; i10 < cArr.length; i10++) {
                char c10 = cArr[i10];
                boolean z11 = true;
                if (c10 < 128) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                o.f(z10, "Non-ASCII character: %s", c10);
                if (bArr[c10] != -1) {
                    z11 = false;
                }
                o.f(z11, "Duplicate character: %s", c10);
                bArr[c10] = (byte) i10;
            }
            return bArr;
        }

        int c(char c10) {
            if (c10 <= 127) {
                byte b10 = this.f18395g[c10];
                if (b10 == -1) {
                    if (c10 > ' ' && c10 != 127) {
                        throw new DecodingException("Unrecognized character: " + c10);
                    }
                    throw new DecodingException("Unrecognized character: 0x" + Integer.toHexString(c10));
                }
                return b10;
            }
            throw new DecodingException("Unrecognized character: 0x" + Integer.toHexString(c10));
        }

        char d(int i10) {
            return this.f18390b[i10];
        }

        boolean e(int i10) {
            return this.f18396h[i10 % this.f18393e];
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f18397i != aVar.f18397i || !Arrays.equals(this.f18390b, aVar.f18390b)) {
                return false;
            }
            return true;
        }

        public boolean f(char c10) {
            byte[] bArr = this.f18395g;
            if (c10 < bArr.length && bArr[c10] != -1) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i10;
            int hashCode = Arrays.hashCode(this.f18390b);
            if (this.f18397i) {
                i10 = 1231;
            } else {
                i10 = 1237;
            }
            return hashCode + i10;
        }

        public String toString() {
            return this.f18389a;
        }

        private a(String str, char[] cArr, byte[] bArr, boolean z10) {
            this.f18389a = (String) o.n(str);
            this.f18390b = (char[]) o.n(cArr);
            try {
                int d10 = com.google.common.math.a.d(cArr.length, RoundingMode.UNNECESSARY);
                this.f18392d = d10;
                int numberOfTrailingZeros = Integer.numberOfTrailingZeros(d10);
                int i10 = 1 << (3 - numberOfTrailingZeros);
                this.f18393e = i10;
                this.f18394f = d10 >> numberOfTrailingZeros;
                this.f18391c = cArr.length - 1;
                this.f18395g = bArr;
                boolean[] zArr = new boolean[i10];
                for (int i11 = 0; i11 < this.f18394f; i11++) {
                    zArr[com.google.common.math.a.a(i11 * 8, this.f18392d, RoundingMode.CEILING)] = true;
                }
                this.f18396h = zArr;
                this.f18397i = z10;
            } catch (ArithmeticException e10) {
                throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e10);
            }
        }
    }

    /* loaded from: classes3.dex */
    static final class b extends d {

        /* renamed from: h  reason: collision with root package name */
        final char[] f18398h;

        b(String str, String str2) {
            this(new a(str, str2.toCharArray()));
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        int d(byte[] bArr, CharSequence charSequence) {
            o.n(bArr);
            if (charSequence.length() % 2 != 1) {
                int i10 = 0;
                int i11 = 0;
                while (i10 < charSequence.length()) {
                    bArr[i11] = (byte) ((this.f18399f.c(charSequence.charAt(i10)) << 4) | this.f18399f.c(charSequence.charAt(i10 + 1)));
                    i10 += 2;
                    i11++;
                }
                return i11;
            }
            throw new DecodingException("Invalid input length " + charSequence.length());
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        void g(Appendable appendable, byte[] bArr, int i10, int i11) {
            o.n(appendable);
            o.s(i10, i10 + i11, bArr.length);
            for (int i12 = 0; i12 < i11; i12++) {
                int i13 = bArr[i10 + i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                appendable.append(this.f18398h[i13]);
                appendable.append(this.f18398h[i13 | 256]);
            }
        }

        @Override // com.google.common.io.BaseEncoding.d
        BaseEncoding n(a aVar, Character ch2) {
            return new b(aVar);
        }

        private b(a aVar) {
            super(aVar, null);
            this.f18398h = new char[512];
            o.d(aVar.f18390b.length == 16);
            for (int i10 = 0; i10 < 256; i10++) {
                this.f18398h[i10] = aVar.d(i10 >>> 4);
                this.f18398h[i10 | 256] = aVar.d(i10 & 15);
            }
        }
    }

    /* loaded from: classes3.dex */
    static final class c extends d {
        c(String str, String str2, Character ch2) {
            this(new a(str, str2.toCharArray()), ch2);
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        int d(byte[] bArr, CharSequence charSequence) {
            o.n(bArr);
            CharSequence l10 = l(charSequence);
            if (this.f18399f.e(l10.length())) {
                int i10 = 0;
                int i11 = 0;
                while (i10 < l10.length()) {
                    int i12 = i10 + 1;
                    int i13 = i12 + 1;
                    int c10 = (this.f18399f.c(l10.charAt(i10)) << 18) | (this.f18399f.c(l10.charAt(i12)) << 12);
                    int i14 = i11 + 1;
                    bArr[i11] = (byte) (c10 >>> 16);
                    if (i13 < l10.length()) {
                        int i15 = i13 + 1;
                        int c11 = c10 | (this.f18399f.c(l10.charAt(i13)) << 6);
                        i11 = i14 + 1;
                        bArr[i14] = (byte) ((c11 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
                        if (i15 < l10.length()) {
                            i13 = i15 + 1;
                            i14 = i11 + 1;
                            bArr[i11] = (byte) ((c11 | this.f18399f.c(l10.charAt(i15))) & LoaderCallbackInterface.INIT_FAILED);
                        } else {
                            i10 = i15;
                        }
                    }
                    i11 = i14;
                    i10 = i13;
                }
                return i11;
            }
            throw new DecodingException("Invalid input length " + l10.length());
        }

        @Override // com.google.common.io.BaseEncoding.d, com.google.common.io.BaseEncoding
        void g(Appendable appendable, byte[] bArr, int i10, int i11) {
            o.n(appendable);
            int i12 = i10 + i11;
            o.s(i10, i12, bArr.length);
            while (i11 >= 3) {
                int i13 = i10 + 1;
                int i14 = i13 + 1;
                int i15 = ((bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[i14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                appendable.append(this.f18399f.d(i15 >>> 18));
                appendable.append(this.f18399f.d((i15 >>> 12) & 63));
                appendable.append(this.f18399f.d((i15 >>> 6) & 63));
                appendable.append(this.f18399f.d(i15 & 63));
                i11 -= 3;
                i10 = i14 + 1;
            }
            if (i10 < i12) {
                m(appendable, bArr, i10, i12 - i10);
            }
        }

        @Override // com.google.common.io.BaseEncoding.d
        BaseEncoding n(a aVar, Character ch2) {
            return new c(aVar, ch2);
        }

        private c(a aVar, Character ch2) {
            super(aVar, ch2);
            o.d(aVar.f18390b.length == 64);
        }
    }

    /* loaded from: classes3.dex */
    static class d extends BaseEncoding {

        /* renamed from: f  reason: collision with root package name */
        final a f18399f;

        /* renamed from: g  reason: collision with root package name */
        final Character f18400g;

        d(String str, String str2, Character ch2) {
            this(new a(str, str2.toCharArray()), ch2);
        }

        @Override // com.google.common.io.BaseEncoding
        int d(byte[] bArr, CharSequence charSequence) {
            a aVar;
            o.n(bArr);
            CharSequence l10 = l(charSequence);
            if (this.f18399f.e(l10.length())) {
                int i10 = 0;
                int i11 = 0;
                while (i10 < l10.length()) {
                    long j10 = 0;
                    int i12 = 0;
                    int i13 = 0;
                    while (true) {
                        aVar = this.f18399f;
                        if (i12 >= aVar.f18393e) {
                            break;
                        }
                        j10 <<= aVar.f18392d;
                        if (i10 + i12 < l10.length()) {
                            j10 |= this.f18399f.c(l10.charAt(i13 + i10));
                            i13++;
                        }
                        i12++;
                    }
                    int i14 = aVar.f18394f;
                    int i15 = (i14 * 8) - (i13 * aVar.f18392d);
                    int i16 = (i14 - 1) * 8;
                    while (i16 >= i15) {
                        bArr[i11] = (byte) ((j10 >>> i16) & 255);
                        i16 -= 8;
                        i11++;
                    }
                    i10 += this.f18399f.f18393e;
                }
                return i11;
            }
            throw new DecodingException("Invalid input length " + l10.length());
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (!this.f18399f.equals(dVar.f18399f) || !Objects.equals(this.f18400g, dVar.f18400g)) {
                return false;
            }
            return true;
        }

        @Override // com.google.common.io.BaseEncoding
        void g(Appendable appendable, byte[] bArr, int i10, int i11) {
            o.n(appendable);
            o.s(i10, i10 + i11, bArr.length);
            int i12 = 0;
            while (i12 < i11) {
                m(appendable, bArr, i10 + i12, Math.min(this.f18399f.f18394f, i11 - i12));
                i12 += this.f18399f.f18394f;
            }
        }

        public int hashCode() {
            return this.f18399f.hashCode() ^ Objects.hashCode(this.f18400g);
        }

        @Override // com.google.common.io.BaseEncoding
        int i(int i10) {
            return (int) (((this.f18399f.f18392d * i10) + 7) / 8);
        }

        @Override // com.google.common.io.BaseEncoding
        int j(int i10) {
            a aVar = this.f18399f;
            return aVar.f18393e * com.google.common.math.a.a(i10, aVar.f18394f, RoundingMode.CEILING);
        }

        @Override // com.google.common.io.BaseEncoding
        public BaseEncoding k() {
            if (this.f18400g == null) {
                return this;
            }
            return n(this.f18399f, null);
        }

        @Override // com.google.common.io.BaseEncoding
        CharSequence l(CharSequence charSequence) {
            o.n(charSequence);
            Character ch2 = this.f18400g;
            if (ch2 == null) {
                return charSequence;
            }
            char charValue = ch2.charValue();
            int length = charSequence.length() - 1;
            while (length >= 0 && charSequence.charAt(length) == charValue) {
                length--;
            }
            return charSequence.subSequence(0, length + 1);
        }

        void m(Appendable appendable, byte[] bArr, int i10, int i11) {
            boolean z10;
            o.n(appendable);
            o.s(i10, i10 + i11, bArr.length);
            int i12 = 0;
            if (i11 <= this.f18399f.f18394f) {
                z10 = true;
            } else {
                z10 = false;
            }
            o.d(z10);
            long j10 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                j10 = (j10 | (bArr[i10 + i13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 8;
            }
            int i14 = ((i11 + 1) * 8) - this.f18399f.f18392d;
            while (i12 < i11 * 8) {
                a aVar = this.f18399f;
                appendable.append(aVar.d(((int) (j10 >>> (i14 - i12))) & aVar.f18391c));
                i12 += this.f18399f.f18392d;
            }
            if (this.f18400g != null) {
                while (i12 < this.f18399f.f18394f * 8) {
                    appendable.append(this.f18400g.charValue());
                    i12 += this.f18399f.f18392d;
                }
            }
        }

        BaseEncoding n(a aVar, Character ch2) {
            return new d(aVar, ch2);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("BaseEncoding.");
            sb2.append(this.f18399f);
            if (8 % this.f18399f.f18392d != 0) {
                if (this.f18400g == null) {
                    sb2.append(".omitPadding()");
                } else {
                    sb2.append(".withPadChar('");
                    sb2.append(this.f18400g);
                    sb2.append("')");
                }
            }
            return sb2.toString();
        }

        d(a aVar, Character ch2) {
            this.f18399f = (a) o.n(aVar);
            o.j(ch2 == null || !aVar.f(ch2.charValue()), "Padding character %s was already in alphabet", ch2);
            this.f18400g = ch2;
        }
    }

    static {
        Character valueOf = Character.valueOf(cc.T);
        f18384a = new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", valueOf);
        f18385b = new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", valueOf);
        f18386c = new d("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", valueOf);
        f18387d = new d("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", valueOf);
        f18388e = new b("base16()", "0123456789ABCDEF");
    }

    BaseEncoding() {
    }

    public static BaseEncoding a() {
        return f18384a;
    }

    private static byte[] h(byte[] bArr, int i10) {
        if (i10 == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        return bArr2;
    }

    public final byte[] b(CharSequence charSequence) {
        try {
            return c(charSequence);
        } catch (DecodingException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    final byte[] c(CharSequence charSequence) {
        CharSequence l10 = l(charSequence);
        byte[] bArr = new byte[i(l10.length())];
        return h(bArr, d(bArr, l10));
    }

    abstract int d(byte[] bArr, CharSequence charSequence);

    public String e(byte[] bArr) {
        return f(bArr, 0, bArr.length);
    }

    public final String f(byte[] bArr, int i10, int i11) {
        o.s(i10, i10 + i11, bArr.length);
        StringBuilder sb2 = new StringBuilder(j(i11));
        try {
            g(sb2, bArr, i10, i11);
            return sb2.toString();
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    abstract void g(Appendable appendable, byte[] bArr, int i10, int i11);

    abstract int i(int i10);

    abstract int j(int i10);

    public abstract BaseEncoding k();

    abstract CharSequence l(CharSequence charSequence);
}
