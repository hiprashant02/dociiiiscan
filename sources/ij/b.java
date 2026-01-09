package ij;

import java.io.Serializable;
import java.nio.CharBuffer;
/* compiled from: CharArrayBuffer.java */
/* loaded from: classes5.dex */
public final class b implements CharSequence, Serializable {

    /* renamed from: a  reason: collision with root package name */
    private char[] f45175a;

    /* renamed from: b  reason: collision with root package name */
    private int f45176b;

    public b(int i10) {
        a.a(i10, "Buffer capacity");
        this.f45175a = new char[i10];
    }

    private void b(int i10) {
        char[] cArr = new char[Math.max(this.f45175a.length << 1, i10)];
        System.arraycopy(this.f45175a, 0, cArr, 0, this.f45176b);
        this.f45175a = cArr;
    }

    public void a(String str) {
        if (str == null) {
            str = "null";
        }
        int length = str.length();
        int i10 = this.f45176b + length;
        if (i10 > this.f45175a.length) {
            b(i10);
        }
        str.getChars(0, length, this.f45175a, this.f45176b);
        this.f45176b = i10;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f45175a[i10];
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f45176b;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        if (i10 >= 0) {
            if (i11 <= this.f45176b) {
                if (i10 <= i11) {
                    return CharBuffer.wrap(this.f45175a, i10, i11);
                }
                throw new IndexOutOfBoundsException("beginIndex: " + i10 + " > endIndex: " + i11);
            }
            throw new IndexOutOfBoundsException("endIndex: " + i11 + " > length: " + this.f45176b);
        }
        throw new IndexOutOfBoundsException("Negative beginIndex: " + i10);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return new String(this.f45175a, 0, this.f45176b);
    }
}
