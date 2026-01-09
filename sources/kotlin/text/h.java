package kotlin.text;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* compiled from: Regex.kt */
/* loaded from: classes5.dex */
public final class h implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    public static final a f48100b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final Pattern f48101a;

    /* compiled from: Regex.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public h(Pattern nativePattern) {
        kotlin.jvm.internal.r.g(nativePattern, "nativePattern");
        this.f48101a = nativePattern;
    }

    public final boolean a(CharSequence input) {
        kotlin.jvm.internal.r.g(input, "input");
        return this.f48101a.matcher(input).find();
    }

    public final boolean b(CharSequence input) {
        kotlin.jvm.internal.r.g(input, "input");
        return this.f48101a.matcher(input).matches();
    }

    public final String c(CharSequence input, String replacement) {
        kotlin.jvm.internal.r.g(input, "input");
        kotlin.jvm.internal.r.g(replacement, "replacement");
        String replaceAll = this.f48101a.matcher(input).replaceAll(replacement);
        kotlin.jvm.internal.r.f(replaceAll, "replaceAll(...)");
        return replaceAll;
    }

    public final List<String> d(CharSequence input, int i10) {
        List<String> d10;
        kotlin.jvm.internal.r.g(input, "input");
        x.x0(i10);
        Matcher matcher = this.f48101a.matcher(input);
        if (i10 == 1 || !matcher.find()) {
            d10 = yj.q.d(input.toString());
            return d10;
        }
        int i11 = 10;
        if (i10 > 0) {
            i11 = ok.g.d(i10, 10);
        }
        ArrayList arrayList = new ArrayList(i11);
        int i12 = i10 - 1;
        int i13 = 0;
        do {
            arrayList.add(input.subSequence(i13, matcher.start()).toString());
            i13 = matcher.end();
            if (i12 >= 0 && arrayList.size() == i12) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(i13, input.length()).toString());
        return arrayList;
    }

    public String toString() {
        String pattern = this.f48101a.toString();
        kotlin.jvm.internal.r.f(pattern, "toString(...)");
        return pattern;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public h(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "pattern"
            kotlin.jvm.internal.r.g(r2, r0)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.lang.String r0 = "compile(...)"
            kotlin.jvm.internal.r.f(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.h.<init>(java.lang.String):void");
    }
}
