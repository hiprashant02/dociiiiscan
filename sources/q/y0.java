package q;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import q.d0;
import q.r0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CameraManagerCompatBaseImpl.java */
/* loaded from: classes.dex */
public class y0 implements r0.b {

    /* renamed from: a  reason: collision with root package name */
    final CameraManager f50705a;

    /* renamed from: b  reason: collision with root package name */
    final Object f50706b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CameraManagerCompatBaseImpl.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final Map<CameraManager.AvailabilityCallback, r0.a> f50707a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        final Handler f50708b;

        a(Handler handler) {
            this.f50708b = handler;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y0(Context context, Object obj) {
        this.f50705a = (CameraManager) context.getSystemService("camera");
        this.f50706b = obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static y0 h(Context context, Handler handler) {
        return new y0(context, new a(handler));
    }

    @Override // q.r0.b
    public void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        r0.a aVar;
        if (executor != null) {
            a aVar2 = (a) this.f50706b;
            if (availabilityCallback != null) {
                synchronized (aVar2.f50707a) {
                    aVar = aVar2.f50707a.get(availabilityCallback);
                    if (aVar == null) {
                        aVar = new r0.a(executor, availabilityCallback);
                        aVar2.f50707a.put(availabilityCallback, aVar);
                    }
                }
            } else {
                aVar = null;
            }
            this.f50705a.registerAvailabilityCallback(aVar, aVar2.f50708b);
            return;
        }
        throw new IllegalArgumentException("executor was null");
    }

    @Override // q.r0.b
    public CameraCharacteristics b(String str) {
        try {
            return this.f50705a.getCameraCharacteristics(str);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.e(e10);
        }
    }

    @Override // q.r0.b
    public Set<Set<String>> c() {
        return Collections.emptySet();
    }

    @Override // q.r0.b
    public void d(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        androidx.core.util.i.g(executor);
        androidx.core.util.i.g(stateCallback);
        try {
            this.f50705a.openCamera(str, new d0.b(executor, stateCallback), ((a) this.f50706b).f50708b);
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.e(e10);
        }
    }

    @Override // q.r0.b
    public String[] e() {
        try {
            return this.f50705a.getCameraIdList();
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.e(e10);
        }
    }

    @Override // q.r0.b
    public void f(CameraManager.AvailabilityCallback availabilityCallback) {
        r0.a aVar;
        if (availabilityCallback != null) {
            a aVar2 = (a) this.f50706b;
            synchronized (aVar2.f50707a) {
                aVar = aVar2.f50707a.remove(availabilityCallback);
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.g();
        }
        this.f50705a.unregisterAvailabilityCallback(aVar);
    }
}
