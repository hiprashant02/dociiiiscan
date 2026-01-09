package hl;

import xj.p;
/* compiled from: CharArrayPool.kt */
/* loaded from: classes5.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final i f44582a = new i();

    /* renamed from: b  reason: collision with root package name */
    private static final yj.h<char[]> f44583b = new yj.h<>();

    /* renamed from: c  reason: collision with root package name */
    private static int f44584c;

    /* renamed from: d  reason: collision with root package name */
    private static final int f44585d;

    static {
        Object b10;
        int i10;
        Integer p10;
        try {
            p.a aVar = xj.p.f54856b;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            kotlin.jvm.internal.r.f(property, "getProperty(\"kotlinx.ser…lization.json.pool.size\")");
            p10 = kotlin.text.t.p(property);
            b10 = xj.p.b(p10);
        } catch (Throwable th2) {
            p.a aVar2 = xj.p.f54856b;
            b10 = xj.p.b(xj.q.a(th2));
        }
        if (xj.p.g(b10)) {
            b10 = null;
        }
        Integer num = (Integer) b10;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 1048576;
        }
        f44585d = i10;
    }

    private i() {
    }

    public final void a(char[] array) {
        kotlin.jvm.internal.r.g(array, "array");
        synchronized (this) {
            int i10 = f44584c;
            if (array.length + i10 < f44585d) {
                f44584c = i10 + array.length;
                f44583b.addLast(array);
            }
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }

    public final char[] b() {
        char[] n10;
        synchronized (this) {
            n10 = f44583b.n();
            if (n10 != null) {
                f44584c -= n10.length;
            } else {
                n10 = null;
            }
        }
        if (n10 == null) {
            return new char[128];
        }
        return n10;
    }
}
