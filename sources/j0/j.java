package j0;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.m1;
import androidx.camera.core.impl.p2;
import androidx.camera.core.impl.x0;
import java.util.List;
/* compiled from: StreamSharingConfig.java */
/* loaded from: classes.dex */
public class j implements p2<h>, x0, a0.l {
    static final Config.a<List<UseCaseConfigFactory.CaptureType>> J = Config.a.a("camerax.core.streamSharing.captureTypes", List.class);
    private final m1 I;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(m1 m1Var) {
        this.I = m1Var;
    }

    public List<UseCaseConfigFactory.CaptureType> Y() {
        return (List) a(J);
    }

    @Override // androidx.camera.core.impl.w1
    public Config m() {
        return this.I;
    }
}
