package ed;
/* compiled from: SystemClock.java */
/* loaded from: classes2.dex */
public class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private static b f42005a;

    private b() {
    }

    public static b a() {
        if (f42005a == null) {
            f42005a = new b();
        }
        return f42005a;
    }

    @Override // ed.a
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
