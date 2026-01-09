package k0;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.h1;
import androidx.camera.core.impl.m1;
import androidx.camera.core.impl.w1;
/* compiled from: RequestOptionConfig.java */
/* loaded from: classes.dex */
public class d implements w1 {
    private Config I;

    /* compiled from: RequestOptionConfig.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private h1 f47334a = h1.c0();

        public d a() {
            return new d(m1.a0(this.f47334a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> b b(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f47334a.r(d.Y(key), valuet);
            return this;
        }
    }

    static Config.a<Object> Y(CaptureRequest.Key<?> key) {
        return Config.a.b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    @Override // androidx.camera.core.impl.w1
    public Config m() {
        return this.I;
    }

    private d(Config config) {
        this.I = config;
    }
}
