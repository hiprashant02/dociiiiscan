package hl;

import java.util.Arrays;
/* compiled from: JsonToStringWriter.kt */
/* loaded from: classes5.dex */
public final class e0 implements m0 {

    /* renamed from: a  reason: collision with root package name */
    private char[] f44571a = i.f44582a.b();

    /* renamed from: b  reason: collision with root package name */
    private int f44572b;

    private final void d(int i10, int i11, String str) {
        int i12;
        int length = str.length();
        while (i10 < length) {
            int f10 = f(i11, 2);
            char charAt = str.charAt(i10);
            if (charAt < t0.a().length) {
                byte b10 = t0.a()[charAt];
                if (b10 == 0) {
                    i12 = f10 + 1;
                    this.f44571a[f10] = charAt;
                } else {
                    if (b10 == 1) {
                        String str2 = t0.b()[charAt];
                        kotlin.jvm.internal.r.d(str2);
                        int f11 = f(f10, str2.length());
                        str2.getChars(0, str2.length(), this.f44571a, f11);
                        i11 = f11 + str2.length();
                        this.f44572b = i11;
                    } else {
                        char[] cArr = this.f44571a;
                        cArr[f10] = '\\';
                        cArr[f10 + 1] = (char) b10;
                        i11 = f10 + 2;
                        this.f44572b = i11;
                    }
                    i10++;
                }
            } else {
                i12 = f10 + 1;
                this.f44571a[f10] = charAt;
            }
            i11 = i12;
            i10++;
        }
        int f12 = f(i11, 1);
        this.f44571a[f12] = '\"';
        this.f44572b = f12 + 1;
    }

    private final void e(int i10) {
        f(this.f44572b, i10);
    }

    private final int f(int i10, int i11) {
        int b10;
        int i12 = i11 + i10;
        char[] cArr = this.f44571a;
        if (cArr.length <= i12) {
            b10 = ok.g.b(i12, i10 * 2);
            char[] copyOf = Arrays.copyOf(cArr, b10);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
            this.f44571a = copyOf;
        }
        return i10;
    }

    @Override // hl.m0
    public void a(char c10) {
        e(1);
        char[] cArr = this.f44571a;
        int i10 = this.f44572b;
        this.f44572b = i10 + 1;
        cArr[i10] = c10;
    }

    @Override // hl.m0
    public void b(String text) {
        kotlin.jvm.internal.r.g(text, "text");
        e(text.length() + 2);
        char[] cArr = this.f44571a;
        int i10 = this.f44572b;
        int i11 = i10 + 1;
        cArr[i10] = '\"';
        int length = text.length();
        text.getChars(0, length, cArr, i11);
        int i12 = length + i11;
        for (int i13 = i11; i13 < i12; i13++) {
            char c10 = cArr[i13];
            if (c10 < t0.a().length && t0.a()[c10] != 0) {
                d(i13 - i11, i13, text);
                return;
            }
        }
        cArr[i12] = '\"';
        this.f44572b = i12 + 1;
    }

    @Override // hl.m0
    public void c(String text) {
        kotlin.jvm.internal.r.g(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        e(length);
        text.getChars(0, text.length(), this.f44571a, this.f44572b);
        this.f44572b += length;
    }

    public void g() {
        i.f44582a.a(this.f44571a);
    }

    public String toString() {
        return new String(this.f44571a, 0, this.f44572b);
    }

    @Override // hl.m0
    public void writeLong(long j10) {
        c(String.valueOf(j10));
    }
}
