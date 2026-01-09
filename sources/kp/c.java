package kp;

import android.content.Intent;
import android.os.Bundle;
import java.util.List;
import java.util.Map;
/* compiled from: ConfigurationUtil.java */
@Deprecated
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static b f48207a = new b();

    public static List<a> a(List<a> list, a aVar) {
        return f48207a.a(list, aVar);
    }

    public static void b(Bundle bundle, a aVar) {
        f48207a.b(bundle, aVar);
    }

    public static void c(Intent intent, a aVar) {
        f48207a.c(intent, aVar);
    }

    public static <E extends a> E d(List<a> list, Class<E> cls) {
        return (E) f48207a.e(list, cls);
    }

    public static <E extends a> E e(Bundle bundle, Class<E> cls) {
        return (E) f48207a.f(bundle, cls);
    }

    public static <E extends a> E f(Map<String, Object> map, Class<E> cls) {
        return (E) f48207a.g(map, cls);
    }
}
