package androidx.camera.camera2.internal;

import android.content.Context;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.g0;
/* compiled from: Camera2UseCaseConfigFactory.java */
/* loaded from: classes.dex */
public final class j2 implements UseCaseConfigFactory {

    /* renamed from: b  reason: collision with root package name */
    final g3 f2332b;

    public j2(Context context) {
        this.f2332b = g3.c(context);
    }

    @Override // androidx.camera.core.impl.UseCaseConfigFactory
    public Config a(UseCaseConfigFactory.CaptureType captureType, int i10) {
        Object obj;
        androidx.camera.core.impl.h1 c02 = androidx.camera.core.impl.h1.c0();
        SessionConfig.b bVar = new SessionConfig.b();
        bVar.x(c5.b(captureType, i10));
        c02.r(androidx.camera.core.impl.p2.f3018x, bVar.o());
        c02.r(androidx.camera.core.impl.p2.f3020z, i2.f2318a);
        g0.a aVar = new g0.a();
        aVar.u(c5.a(captureType, i10));
        c02.r(androidx.camera.core.impl.p2.f3019y, aVar.h());
        Config.a<g0.b> aVar2 = androidx.camera.core.impl.p2.A;
        if (captureType == UseCaseConfigFactory.CaptureType.IMAGE_CAPTURE) {
            obj = c4.f2179c;
        } else {
            obj = u0.f2513a;
        }
        c02.r(aVar2, obj);
        if (captureType == UseCaseConfigFactory.CaptureType.PREVIEW) {
            c02.r(androidx.camera.core.impl.x0.f3130t, this.f2332b.f());
        }
        c02.r(androidx.camera.core.impl.x0.f3125o, Integer.valueOf(this.f2332b.d(true).getRotation()));
        if (captureType == UseCaseConfigFactory.CaptureType.VIDEO_CAPTURE || captureType == UseCaseConfigFactory.CaptureType.STREAM_SHARING) {
            c02.r(androidx.camera.core.impl.p2.D, Boolean.TRUE);
        }
        return androidx.camera.core.impl.m1.a0(c02);
    }
}
