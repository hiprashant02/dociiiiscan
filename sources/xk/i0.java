package xk;
/* compiled from: SystemProps.kt */
/* loaded from: classes5.dex */
final /* synthetic */ class i0 {

    /* renamed from: a  reason: collision with root package name */
    private static final int f54903a = Runtime.getRuntime().availableProcessors();

    public static final int a() {
        return f54903a;
    }

    public static final String b(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
