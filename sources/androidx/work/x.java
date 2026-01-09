package androidx.work;

import android.content.Context;
/* compiled from: WorkerFactory.java */
/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7341a = n.i("WorkerFactory");

    /* compiled from: WorkerFactory.java */
    /* loaded from: classes.dex */
    class a extends x {
        a() {
        }

        @Override // androidx.work.x
        public m a(Context context, String str, WorkerParameters workerParameters) {
            return null;
        }
    }

    public static x c() {
        return new a();
    }

    public abstract m a(Context context, String str, WorkerParameters workerParameters);

    public final m b(Context context, String str, WorkerParameters workerParameters) {
        Class cls;
        m a10 = a(context, str, workerParameters);
        if (a10 == null) {
            try {
                cls = Class.forName(str).asSubclass(m.class);
            } catch (Throwable th2) {
                n e10 = n.e();
                String str2 = f7341a;
                e10.d(str2, "Invalid class: " + str, th2);
                cls = null;
            }
            if (cls != null) {
                try {
                    a10 = (m) cls.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                } catch (Throwable th3) {
                    n e11 = n.e();
                    String str3 = f7341a;
                    e11.d(str3, "Could not instantiate " + str, th3);
                }
            }
        }
        if (a10 != null && a10.isUsed()) {
            String name = getClass().getName();
            throw new IllegalStateException("WorkerFactory (" + name + ") returned an instance of a ListenableWorker (" + str + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
        }
        return a10;
    }
}
