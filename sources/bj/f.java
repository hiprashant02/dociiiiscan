package bj;
/* compiled from: ObjectUtils.java */
/* loaded from: classes5.dex */
public final class f {
    public static String a(Object obj) {
        return b(obj, "null");
    }

    public static String b(Object obj, String str) {
        if (obj != null) {
            return obj.toString();
        }
        return str;
    }
}
