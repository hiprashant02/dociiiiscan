package ak;

import java.util.Comparator;
import kotlin.jvm.internal.r;
/* compiled from: Comparisons.kt */
/* loaded from: classes5.dex */
final class f implements Comparator<Comparable<? super Object>> {

    /* renamed from: a  reason: collision with root package name */
    public static final f f528a = new f();

    private f() {
    }

    @Override // java.util.Comparator
    /* renamed from: a */
    public int compare(Comparable<Object> a10, Comparable<Object> b10) {
        r.g(a10, "a");
        r.g(b10, "b");
        return b10.compareTo(a10);
    }

    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return e.f527a;
    }
}
