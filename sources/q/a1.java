package q;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StreamConfigurationMapCompatApi23Impl.java */
/* loaded from: classes.dex */
public class a1 extends b1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public a1(StreamConfigurationMap streamConfigurationMap) {
        super(streamConfigurationMap);
    }

    @Override // q.z0.a
    public Size[] b(int i10) {
        return this.f50625a.getOutputSizes(i10);
    }
}
