package p;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.c0;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.g1;
import androidx.camera.core.impl.h1;
import androidx.camera.core.impl.m1;
import v.j;
/* compiled from: Camera2ImplConfig.java */
/* loaded from: classes.dex */
public final class a extends j {
    public static final Config.a<Integer> J = Config.a.a("camera2.captureRequest.templateType", Integer.TYPE);
    public static final Config.a<Long> K = Config.a.a("camera2.cameraCaptureSession.streamUseCase", Long.TYPE);
    public static final Config.a<CameraDevice.StateCallback> L = Config.a.a("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);
    public static final Config.a<CameraCaptureSession.StateCallback> M = Config.a.a("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);
    public static final Config.a<CameraCaptureSession.CaptureCallback> N = Config.a.a("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);
    public static final Config.a<Object> O = Config.a.a("camera2.captureRequest.tag", Object.class);
    public static final Config.a<String> P = Config.a.a("camera2.cameraCaptureSession.physicalCameraId", String.class);

    /* compiled from: Camera2ImplConfig.java */
    /* renamed from: p.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0657a implements c0<a> {

        /* renamed from: a  reason: collision with root package name */
        private final h1 f49975a = h1.c0();

        @Override // androidx.camera.core.c0
        public g1 a() {
            return this.f49975a;
        }

        public a b() {
            return new a(m1.a0(this.f49975a));
        }

        public C0657a c(Config config) {
            e(config, Config.OptionPriority.OPTIONAL);
            return this;
        }

        public C0657a e(Config config, Config.OptionPriority optionPriority) {
            for (Config.a<?> aVar : config.e()) {
                this.f49975a.p(aVar, optionPriority, config.a(aVar));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> C0657a f(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f49975a.r(a.Y(key), valuet);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> C0657a g(CaptureRequest.Key<ValueT> key, ValueT valuet, Config.OptionPriority optionPriority) {
            this.f49975a.p(a.Y(key), optionPriority, valuet);
            return this;
        }
    }

    public a(Config config) {
        super(config);
    }

    public static Config.a<Object> Y(CaptureRequest.Key<?> key) {
        return Config.a.b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    public j Z() {
        return j.a.e(m()).c();
    }

    public int a0(int i10) {
        return ((Integer) m().g(J, Integer.valueOf(i10))).intValue();
    }

    public CameraDevice.StateCallback b0(CameraDevice.StateCallback stateCallback) {
        return (CameraDevice.StateCallback) m().g(L, stateCallback);
    }

    public String c0(String str) {
        return (String) m().g(P, str);
    }

    public CameraCaptureSession.CaptureCallback d0(CameraCaptureSession.CaptureCallback captureCallback) {
        return (CameraCaptureSession.CaptureCallback) m().g(N, captureCallback);
    }

    public CameraCaptureSession.StateCallback e0(CameraCaptureSession.StateCallback stateCallback) {
        return (CameraCaptureSession.StateCallback) m().g(M, stateCallback);
    }

    public long f0(long j10) {
        return ((Long) m().g(K, Long.valueOf(j10))).longValue();
    }
}
