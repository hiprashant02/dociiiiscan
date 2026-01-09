package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;
/* compiled from: ResourcesFlusher.java */
/* loaded from: classes.dex */
class x {

    /* renamed from: a  reason: collision with root package name */
    private static Field f952a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f953b;

    /* renamed from: c  reason: collision with root package name */
    private static Class<?> f954c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f955d;

    /* renamed from: e  reason: collision with root package name */
    private static Field f956e;

    /* renamed from: f  reason: collision with root package name */
    private static boolean f957f;

    /* renamed from: g  reason: collision with root package name */
    private static Field f958g;

    /* renamed from: h  reason: collision with root package name */
    private static boolean f959h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ResourcesFlusher.java */
    /* loaded from: classes.dex */
    public static class a {
        static void a(LongSparseArray longSparseArray) {
            longSparseArray.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Resources resources) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        b(resources);
    }

    private static void b(Resources resources) {
        Object obj;
        if (!f959h) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f958g = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e10);
            }
            f959h = true;
        }
        Field field = f958g;
        if (field == null) {
            return;
        }
        Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException e11) {
            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e11);
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!f953b) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                f952a = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException e12) {
                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e12);
            }
            f953b = true;
        }
        Field field2 = f952a;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException e13) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e13);
            }
        }
        if (obj2 != null) {
            c(obj2);
        }
    }

    private static void c(Object obj) {
        LongSparseArray longSparseArray;
        if (!f955d) {
            try {
                f954c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e10) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e10);
            }
            f955d = true;
        }
        Class<?> cls = f954c;
        if (cls == null) {
            return;
        }
        if (!f957f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f956e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e11) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e11);
            }
            f957f = true;
        }
        Field field = f956e;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e12) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e12);
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            a.a(longSparseArray);
        }
    }
}
