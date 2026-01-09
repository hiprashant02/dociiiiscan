package q;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CameraManagerCompatApi28Impl.java */
/* loaded from: classes.dex */
public class u0 extends y0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public u0(Context context) {
        super(context, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static u0 i(Context context) {
        return new u0(context);
    }

    private boolean j(Throwable th2) {
        if (Build.VERSION.SDK_INT == 28 && k(th2)) {
            return true;
        }
        return false;
    }

    private static boolean k(Throwable th2) {
        StackTraceElement[] stackTrace;
        if (!th2.getClass().equals(RuntimeException.class) || (stackTrace = th2.getStackTrace()) == null || stackTrace.length < 0) {
            return false;
        }
        return "_enableShutterSound".equals(stackTrace[0].getMethodName());
    }

    private void l(Throwable th2) {
        throw new CameraAccessExceptionCompat(Sdk$SDKError.Reason.AD_NO_FILL_VALUE, th2);
    }

    @Override // q.y0, q.r0.b
    public void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f50705a.registerAvailabilityCallback(executor, availabilityCallback);
    }

    @Override // q.y0, q.r0.b
    public CameraCharacteristics b(String str) {
        try {
            return super.b(str);
        } catch (RuntimeException e10) {
            if (j(e10)) {
                l(e10);
            }
            throw e10;
        }
    }

    @Override // q.y0, q.r0.b
    public void d(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        try {
            this.f50705a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.e(e10);
        } catch (IllegalArgumentException e11) {
            throw e11;
        } catch (SecurityException e12) {
        } catch (RuntimeException e13) {
            if (j(e13)) {
                l(e13);
            }
            throw e13;
        }
    }

    @Override // q.y0, q.r0.b
    public void f(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f50705a.unregisterAvailabilityCallback(availabilityCallback);
    }
}
