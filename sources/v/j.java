package v;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.c0;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.g1;
import androidx.camera.core.impl.h1;
import androidx.camera.core.impl.m1;
import androidx.camera.core.impl.w1;
/* compiled from: CaptureRequestOptions.java */
/* loaded from: classes.dex */
public class j implements w1 {
    private final Config I;

    /* compiled from: CaptureRequestOptions.java */
    /* loaded from: classes.dex */
    public static final class a implements c0<j> {

        /* renamed from: a */
        private final h1 f53850a = h1.c0();

        public static a e(Config config) {
            a aVar = new a();
            config.c("camera2.captureRequest.option.", new i(aVar, config));
            return aVar;
        }

        public static /* synthetic */ boolean f(a aVar, Config config, Config.a aVar2) {
            aVar.a().p(aVar2, config.h(aVar2), config.a(aVar2));
            return true;
        }

        @Override // androidx.camera.core.c0
        public g1 a() {
            return this.f53850a;
        }

        public j c() {
            return new j(m1.a0(this.f53850a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> a g(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f53850a.r(p.a.Y(key), valuet);
            return this;
        }
    }

    public j(Config config) {
        this.I = config;
    }

    @Override // androidx.camera.core.impl.w1
    public Config m() {
        return this.I;
    }
}
