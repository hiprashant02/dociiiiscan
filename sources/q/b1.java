package q;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import androidx.camera.core.n1;
import q.z0;
/* compiled from: StreamConfigurationMapCompatBaseImpl.java */
/* loaded from: classes.dex */
class b1 implements z0.a {

    /* renamed from: a  reason: collision with root package name */
    final StreamConfigurationMap f50625a;

    /* compiled from: StreamConfigurationMapCompatBaseImpl.java */
    /* loaded from: classes.dex */
    static class a {
        static Size[] a(StreamConfigurationMap streamConfigurationMap, int i10) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b1(StreamConfigurationMap streamConfigurationMap) {
        this.f50625a = streamConfigurationMap;
    }

    @Override // q.z0.a
    public StreamConfigurationMap a() {
        return this.f50625a;
    }

    @Override // q.z0.a
    public int[] c() {
        try {
            return this.f50625a.getOutputFormats();
        } catch (IllegalArgumentException | NullPointerException e10) {
            n1.m("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e10);
            return null;
        }
    }

    @Override // q.z0.a
    public Size[] d(int i10) {
        return a.a(this.f50625a, i10);
    }
}
