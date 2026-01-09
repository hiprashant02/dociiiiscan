package jg;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Locale;
import java.util.Objects;
/* compiled from: TimeOfDay.java */
/* loaded from: classes4.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final int f47162a;

    /* renamed from: b  reason: collision with root package name */
    private final int f47163b;

    /* renamed from: c  reason: collision with root package name */
    private final int f47164c;

    public d(int i10, int i11, int i12) {
        this.f47162a = i10;
        this.f47163b = i11;
        this.f47164c = i12;
    }

    public static d a(String str) {
        Objects.requireNonNull(str, "parameter timeStr cannot be null");
        String[] split = str.split(":");
        if (split.length == 3) {
            return new d(Integer.parseInt(split[0]), Integer.parseInt(split[1]), new BigDecimal(split[2]).intValue());
        }
        throw new ParseException("Expected time string format 'HH:mm:ss' but found: " + str, 0);
    }

    public String toString() {
        return String.format(Locale.ROOT, "%02d:%02d:%02d", Integer.valueOf(this.f47162a), Integer.valueOf(this.f47163b), Integer.valueOf(this.f47164c));
    }
}
