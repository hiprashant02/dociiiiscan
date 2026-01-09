package q8;

import java.util.HashMap;
import java.util.Map;
/* compiled from: StoneDeserializerLogger.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static Map<Class<?>, a> f50973a = new HashMap();

    /* compiled from: StoneDeserializerLogger.java */
    /* loaded from: classes2.dex */
    public interface a {
        void a(Object obj, String str);
    }

    public static void a(Object obj, String str) {
        Class<?> cls = obj.getClass();
        if (f50973a.containsKey(cls)) {
            f50973a.get(cls).a(obj, str);
        }
    }
}
