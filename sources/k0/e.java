package k0;

import android.text.TextUtils;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.math.BigInteger;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* compiled from: Version.java */
/* loaded from: classes.dex */
public abstract class e implements Comparable<e> {

    /* renamed from: a  reason: collision with root package name */
    public static final e f47335a = c(1, 0, 0, "");

    /* renamed from: b  reason: collision with root package name */
    public static final e f47336b = c(1, 1, 0, "");

    /* renamed from: c  reason: collision with root package name */
    public static final e f47337c = c(1, 2, 0, "");

    /* renamed from: d  reason: collision with root package name */
    public static final e f47338d = c(1, 3, 0, "");

    /* renamed from: e  reason: collision with root package name */
    public static final e f47339e = c(1, 4, 0, "");

    /* renamed from: f  reason: collision with root package name */
    private static final Pattern f47340f = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:\\-(.+))?");

    public static e c(int i10, int i11, int i12, String str) {
        return new a(i10, i11, i12, str);
    }

    private static BigInteger d(e eVar) {
        return BigInteger.valueOf(eVar.f()).shiftLeft(32).or(BigInteger.valueOf(eVar.g())).shiftLeft(32).or(BigInteger.valueOf(eVar.h()));
    }

    public static e i(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = f47340f.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        int parseInt = Integer.parseInt(matcher.group(1));
        int parseInt2 = Integer.parseInt(matcher.group(2));
        int parseInt3 = Integer.parseInt(matcher.group(3));
        if (matcher.group(4) != null) {
            str2 = matcher.group(4);
        } else {
            str2 = "";
        }
        return c(parseInt, parseInt2, parseInt3, str2);
    }

    public int a(int i10, int i11) {
        if (f() == i10) {
            return Integer.compare(g(), i11);
        }
        return Integer.compare(f(), i10);
    }

    @Override // java.lang.Comparable
    /* renamed from: b */
    public int compareTo(e eVar) {
        return d(this).compareTo(d(eVar));
    }

    abstract String e();

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!Objects.equals(Integer.valueOf(f()), Integer.valueOf(eVar.f())) || !Objects.equals(Integer.valueOf(g()), Integer.valueOf(eVar.g())) || !Objects.equals(Integer.valueOf(h()), Integer.valueOf(eVar.h()))) {
            return false;
        }
        return true;
    }

    public abstract int f();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int g();

    abstract int h();

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(f()), Integer.valueOf(g()), Integer.valueOf(h()));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(f() + "." + g() + "." + h());
        if (!TextUtils.isEmpty(e())) {
            sb2.append(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + e());
        }
        return sb2.toString();
    }
}
