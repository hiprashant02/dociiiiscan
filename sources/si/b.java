package si;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;
/* compiled from: Version.java */
/* loaded from: classes5.dex */
public final class b implements Comparable<b> {

    /* renamed from: d  reason: collision with root package name */
    private static final Pattern f52486d = Pattern.compile("\\b(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\b");

    /* renamed from: a  reason: collision with root package name */
    public final byte f52487a;

    /* renamed from: b  reason: collision with root package name */
    public final byte f52488b;

    /* renamed from: c  reason: collision with root package name */
    public final byte f52489c;

    public b(int i10, int i11, int i12) {
        this(a(i10), a(i11), a(i12));
    }

    private static byte a(int i10) {
        if (i10 >= 0 && i10 <= 127) {
            return (byte) i10;
        }
        throw new IllegalArgumentException("Version component out of supported range (0-127)");
    }

    private int c(int i10, int i11, int i12) {
        return Integer.compare((this.f52487a << 16) | (this.f52488b << 8) | this.f52489c, (i10 << 16) | (i11 << 8) | i12);
    }

    public static b d(byte[] bArr) {
        if (bArr.length >= 3) {
            return new b(bArr[0], bArr[1], bArr[2]);
        }
        throw new IllegalArgumentException("Version byte array must contain 3 bytes.");
    }

    @Override // java.lang.Comparable
    /* renamed from: b */
    public int compareTo(b bVar) {
        return c(bVar.f52487a, bVar.f52488b, bVar.f52489c);
    }

    public boolean e(int i10, int i11, int i12) {
        if (c(i10, i11, i12) >= 0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f52487a == bVar.f52487a && this.f52488b == bVar.f52488b && this.f52489c == bVar.f52489c) {
            return true;
        }
        return false;
    }

    public boolean f(int i10, int i11, int i12) {
        if (c(i10, i11, i12) < 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Byte.valueOf(this.f52487a), Byte.valueOf(this.f52488b), Byte.valueOf(this.f52489c));
    }

    public String toString() {
        return String.format(Locale.ROOT, "%d.%d.%d", Integer.valueOf(this.f52487a & AdConfig.NETWORK_LOAD_LIMIT_DISABLED), Integer.valueOf(this.f52488b & AdConfig.NETWORK_LOAD_LIMIT_DISABLED), Integer.valueOf(this.f52489c & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    }

    public b(byte b10, byte b11, byte b12) {
        this.f52487a = b10;
        this.f52488b = b11;
        this.f52489c = b12;
    }
}
