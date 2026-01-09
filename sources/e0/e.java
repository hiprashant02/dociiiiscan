package e0;

import androidx.camera.core.e1;
import androidx.camera.core.i1;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.p;
/* compiled from: ZslRingBuffer.java */
/* loaded from: classes.dex */
public final class e extends a<i1> {
    public e(int i10, b<i1> bVar) {
        super(i10, bVar);
    }

    private boolean e(e1 e1Var) {
        o a10 = p.a(e1Var);
        if ((a10.h() != CameraCaptureMetaData$AfState.LOCKED_FOCUSED && a10.h() != CameraCaptureMetaData$AfState.PASSIVE_FOCUSED) || a10.k() != CameraCaptureMetaData$AeState.CONVERGED || a10.i() != CameraCaptureMetaData$AwbState.CONVERGED) {
            return false;
        }
        return true;
    }

    public void d(i1 i1Var) {
        if (e(i1Var.Q0())) {
            super.b(i1Var);
        } else {
            this.f41743d.a(i1Var);
        }
    }
}
