package qj;

import io.michaelrocks.libphonenumber.android.m;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* compiled from: RegexBasedMatcher.java */
/* loaded from: classes5.dex */
public final class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private final c f51125a = new c(100);

    private b() {
    }

    public static a b() {
        return new b();
    }

    private static boolean c(CharSequence charSequence, Pattern pattern, boolean z10) {
        Matcher matcher = pattern.matcher(charSequence);
        if (!matcher.lookingAt()) {
            return false;
        }
        if (matcher.matches()) {
            return true;
        }
        return z10;
    }

    @Override // qj.a
    public boolean a(CharSequence charSequence, m mVar, boolean z10) {
        String b10 = mVar.b();
        if (b10.length() == 0) {
            return false;
        }
        return c(charSequence, this.f51125a.a(b10), z10);
    }
}
