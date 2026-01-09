package jg;

import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.text.ParseException;
import java.util.Locale;
import java.util.Objects;
/* compiled from: DateOnly.java */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f47159a;

    /* renamed from: b  reason: collision with root package name */
    private final int f47160b;

    /* renamed from: c  reason: collision with root package name */
    private final int f47161c;

    public b(int i10, int i11, int i12) {
        this.f47159a = i10;
        this.f47160b = i11;
        this.f47161c = i12;
    }

    public static b a(String str) {
        Objects.requireNonNull(str, "parameter dateStr cannot be null");
        String[] split = str.split(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR);
        if (split.length == 3) {
            return new b(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]));
        }
        throw new ParseException("Expected datestring format 'yyyy-mm-dd' but found: " + str, 0);
    }

    public String toString() {
        return String.format(Locale.ROOT, "%04d-%02d-%02d", Integer.valueOf(this.f47159a), Integer.valueOf(this.f47160b), Integer.valueOf(this.f47161c));
    }
}
