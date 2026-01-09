package bp;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import bp.c;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
/* compiled from: EasyPermissions.java */
/* loaded from: classes5.dex */
public class b {

    /* compiled from: EasyPermissions.java */
    /* loaded from: classes5.dex */
    public interface a {
        void a(int i10, List<String> list);

        void b(int i10, List<String> list);
    }

    /* compiled from: EasyPermissions.java */
    /* renamed from: bp.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0120b {
        void onRationaleAccepted(int i10);

        void onRationaleDenied(int i10);
    }

    public static boolean a(Context context, String... strArr) {
        if (context != null) {
            for (String str : strArr) {
                if (androidx.core.content.b.checkSelfPermission(context, str) != 0) {
                    return false;
                }
            }
            return true;
        }
        throw new IllegalArgumentException("Can't check permissions for null context");
    }

    private static boolean b(Object obj) {
        if (!obj.getClass().getSimpleName().endsWith("_")) {
            return false;
        }
        try {
            return Class.forName("org.androidannotations.api.view.HasViews").isInstance(obj);
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static void c(Object obj, int i10, String[] strArr) {
        int[] iArr = new int[strArr.length];
        for (int i11 = 0; i11 < strArr.length; i11++) {
            iArr[i11] = 0;
        }
        d(i10, strArr, iArr, obj);
    }

    public static void d(int i10, String[] strArr, int[] iArr, Object... objArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < strArr.length; i11++) {
            String str = strArr[i11];
            if (iArr[i11] == 0) {
                arrayList.add(str);
            } else {
                arrayList2.add(str);
            }
        }
        for (Object obj : objArr) {
            if (!arrayList.isEmpty() && (obj instanceof a)) {
                ((a) obj).b(i10, arrayList);
            }
            if (!arrayList2.isEmpty() && (obj instanceof a)) {
                ((a) obj).a(i10, arrayList2);
            }
            if (!arrayList.isEmpty() && arrayList2.isEmpty()) {
                g(obj, i10);
            }
        }
    }

    public static void e(Activity activity, String str, int i10, String... strArr) {
        f(new c.b(activity, i10, strArr).c(str).a());
    }

    public static void f(c cVar) {
        if (a(cVar.a().b(), cVar.c())) {
            c(cVar.a().c(), cVar.f(), cVar.c());
        } else {
            cVar.a().g(cVar.e(), cVar.d(), cVar.b(), cVar.g(), cVar.f(), cVar.c());
        }
    }

    private static void g(Object obj, int i10) {
        Method[] declaredMethods;
        Class<?> cls = obj.getClass();
        if (b(obj)) {
            cls = cls.getSuperclass();
        }
        while (cls != null) {
            for (Method method : cls.getDeclaredMethods()) {
                bp.a aVar = (bp.a) method.getAnnotation(bp.a.class);
                if (aVar != null && aVar.value() == i10) {
                    if (method.getParameterTypes().length <= 0) {
                        try {
                            if (!method.isAccessible()) {
                                method.setAccessible(true);
                            }
                            method.invoke(obj, new Object[0]);
                        } catch (IllegalAccessException e10) {
                            Log.e("EasyPermissions", "runDefaultMethod:IllegalAccessException", e10);
                        } catch (InvocationTargetException e11) {
                            Log.e("EasyPermissions", "runDefaultMethod:InvocationTargetException", e11);
                        }
                    } else {
                        throw new RuntimeException("Cannot execute method " + method.getName() + " because it is non-void method and/or has input parameters.");
                    }
                }
            }
            cls = cls.getSuperclass();
        }
    }

    public static boolean h(Activity activity, List<String> list) {
        return cp.d.d(activity).k(list);
    }
}
