package q;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
/* compiled from: CameraManagerCompat.java */
/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: a */
    private final b f50690a;

    /* renamed from: b */
    private final Map<String, c0> f50691b = new ArrayMap(4);

    /* compiled from: CameraManagerCompat.java */
    /* loaded from: classes.dex */
    public static final class a extends CameraManager.AvailabilityCallback {

        /* renamed from: a */
        private final Executor f50692a;

        /* renamed from: b */
        final CameraManager.AvailabilityCallback f50693b;

        /* renamed from: c */
        private final Object f50694c = new Object();

        /* renamed from: d */
        private boolean f50695d = false;

        public a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
            this.f50692a = executor;
            this.f50693b = availabilityCallback;
        }

        public /* synthetic */ void d() {
            g.a(this.f50693b);
        }

        public /* synthetic */ void e(String str) {
            this.f50693b.onCameraAvailable(str);
        }

        public /* synthetic */ void f(String str) {
            this.f50693b.onCameraUnavailable(str);
        }

        public void g() {
            synchronized (this.f50694c) {
                this.f50695d = true;
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAccessPrioritiesChanged() {
            synchronized (this.f50694c) {
                if (!this.f50695d) {
                    this.f50692a.execute(new o0(this));
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String str) {
            synchronized (this.f50694c) {
                if (!this.f50695d) {
                    this.f50692a.execute(new q0(this, str));
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String str) {
            synchronized (this.f50694c) {
                if (!this.f50695d) {
                    this.f50692a.execute(new p0(this, str));
                }
            }
        }
    }

    /* compiled from: CameraManagerCompat.java */
    /* loaded from: classes.dex */
    public interface b {
        static b g(Context context, Handler handler) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                return new x0(context);
            }
            if (i10 >= 29) {
                return new v0(context);
            }
            if (i10 >= 28) {
                return u0.i(context);
            }
            return y0.h(context, handler);
        }

        void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback);

        CameraCharacteristics b(String str);

        Set<Set<String>> c();

        void d(String str, Executor executor, CameraDevice.StateCallback stateCallback);

        String[] e();

        void f(CameraManager.AvailabilityCallback availabilityCallback);
    }

    private r0(b bVar) {
        this.f50690a = bVar;
    }

    public static r0 a(Context context) {
        return b(context, y.h.a());
    }

    public static r0 b(Context context, Handler handler) {
        return new r0(b.g(context, handler));
    }

    public c0 c(String str) {
        c0 c0Var;
        synchronized (this.f50691b) {
            c0Var = this.f50691b.get(str);
            if (c0Var == null) {
                try {
                    c0Var = c0.e(this.f50690a.b(str), str);
                    this.f50691b.put(str, c0Var);
                } catch (AssertionError e10) {
                    throw new CameraAccessExceptionCompat(Sdk$SDKError.Reason.AD_LOAD_TOO_FREQUENTLY_VALUE, e10.getMessage(), e10);
                }
            }
        }
        return c0Var;
    }

    public String[] d() {
        return this.f50690a.e();
    }

    public Set<Set<String>> e() {
        return this.f50690a.c();
    }

    public void f(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        this.f50690a.d(str, executor, stateCallback);
    }

    public void g(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f50690a.a(executor, availabilityCallback);
    }

    public void h(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f50690a.f(availabilityCallback);
    }
}
