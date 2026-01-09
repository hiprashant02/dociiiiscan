package androidx.camera.camera2;

import android.content.Context;
import androidx.camera.camera2.internal.e2;
import androidx.camera.camera2.internal.j2;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.u;
import androidx.camera.core.y;
import java.util.Set;
import o.a;
import o.b;
import o.c;
/* loaded from: classes.dex */
public final class Camera2Config {

    /* loaded from: classes.dex */
    public static final class DefaultProvider implements y.b {
        @Override // androidx.camera.core.y.b
        public y getCameraXConfig() {
            return Camera2Config.c();
        }
    }

    public static y c() {
        a aVar = new a();
        b bVar = new b();
        return new y.a().c(aVar).d(bVar).g(new c()).a();
    }

    public static /* synthetic */ u d(Context context, Object obj, Set set) {
        try {
            return new e2(context, obj, set);
        } catch (CameraUnavailableException e10) {
            throw new InitializationException(e10);
        }
    }

    public static /* synthetic */ UseCaseConfigFactory e(Context context) {
        return new j2(context);
    }
}
