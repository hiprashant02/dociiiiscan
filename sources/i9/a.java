package i9;
/* compiled from: Preconditions.java */
/* loaded from: classes2.dex */
public final class a {
    public static void a(boolean z10) {
        if (z10) {
            return;
        }
        throw new IllegalArgumentException();
    }

    public static <T> T b(T t10) {
        t10.getClass();
        return t10;
    }

    public static void c(boolean z10) {
        if (z10) {
            return;
        }
        throw new IllegalStateException();
    }
}
