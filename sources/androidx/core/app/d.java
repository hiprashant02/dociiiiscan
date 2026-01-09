package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ActivityRecreator.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    protected static final Class<?> f4418a;

    /* renamed from: b  reason: collision with root package name */
    protected static final Field f4419b;

    /* renamed from: c  reason: collision with root package name */
    protected static final Field f4420c;

    /* renamed from: d  reason: collision with root package name */
    protected static final Method f4421d;

    /* renamed from: e  reason: collision with root package name */
    protected static final Method f4422e;

    /* renamed from: f  reason: collision with root package name */
    protected static final Method f4423f;

    /* renamed from: g  reason: collision with root package name */
    private static final Handler f4424g = new Handler(Looper.getMainLooper());

    /* compiled from: ActivityRecreator.java */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ C0046d f4425a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f4426b;

        a(C0046d c0046d, Object obj) {
            this.f4425a = c0046d;
            this.f4426b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4425a.f4431a = this.f4426b;
        }
    }

    /* compiled from: ActivityRecreator.java */
    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Application f4427a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ C0046d f4428b;

        b(Application application, C0046d c0046d) {
            this.f4427a = application;
            this.f4428b = c0046d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4427a.unregisterActivityLifecycleCallbacks(this.f4428b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActivityRecreator.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f4429a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f4430b;

        c(Object obj, Object obj2) {
            this.f4429a = obj;
            this.f4430b = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = d.f4421d;
                if (method != null) {
                    method.invoke(this.f4429a, this.f4430b, Boolean.FALSE, "AppCompat recreation");
                } else {
                    d.f4422e.invoke(this.f4429a, this.f4430b, Boolean.FALSE);
                }
            } catch (RuntimeException e10) {
                if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                    throw e10;
                }
            } catch (Throwable th2) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th2);
            }
        }
    }

    static {
        Class<?> a10 = a();
        f4418a = a10;
        f4419b = b();
        f4420c = f();
        f4421d = d(a10);
        f4422e = c(a10);
        f4423f = e(a10);
    }

    private static Class<?> a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class<?> cls) {
        if (g() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 != 26 && i10 != 27) {
            return false;
        }
        return true;
    }

    protected static boolean h(Object obj, int i10, Activity activity) {
        try {
            Object obj2 = f4420c.get(activity);
            if (obj2 == obj && activity.hashCode() == i10) {
                f4424g.postAtFrontOfQueue(new c(f4419b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th2) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        } else if (g() && f4423f == null) {
            return false;
        } else {
            if (f4422e == null && f4421d == null) {
                return false;
            }
            try {
                Object obj2 = f4420c.get(activity);
                if (obj2 == null || (obj = f4419b.get(activity)) == null) {
                    return false;
                }
                Application application = activity.getApplication();
                C0046d c0046d = new C0046d(activity);
                application.registerActivityLifecycleCallbacks(c0046d);
                Handler handler = f4424g;
                handler.post(new a(c0046d, obj2));
                if (g()) {
                    Method method = f4423f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, c0046d));
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
    }

    /* compiled from: ActivityRecreator.java */
    /* renamed from: androidx.core.app.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0046d implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a  reason: collision with root package name */
        Object f4431a;

        /* renamed from: b  reason: collision with root package name */
        private Activity f4432b;

        /* renamed from: c  reason: collision with root package name */
        private final int f4433c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f4434d = false;

        /* renamed from: e  reason: collision with root package name */
        private boolean f4435e = false;

        /* renamed from: f  reason: collision with root package name */
        private boolean f4436f = false;

        C0046d(Activity activity) {
            this.f4432b = activity;
            this.f4433c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f4432b == activity) {
                this.f4432b = null;
                this.f4435e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (this.f4435e && !this.f4436f && !this.f4434d && d.h(this.f4431a, this.f4433c, activity)) {
                this.f4436f = true;
                this.f4431a = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f4432b == activity) {
                this.f4434d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
