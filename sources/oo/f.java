package oo;
/* loaded from: classes5.dex */
public class f {
    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || obj2 == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static int b(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
