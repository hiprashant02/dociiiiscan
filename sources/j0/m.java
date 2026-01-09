package j0;

import androidx.camera.core.impl.CameraCaptureMetaData$AeMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import androidx.camera.core.impl.i2;
/* compiled from: VirtualCameraCaptureResult.java */
/* loaded from: classes.dex */
public class m implements androidx.camera.core.impl.o {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.core.impl.o f46824a;

    /* renamed from: b  reason: collision with root package name */
    private final i2 f46825b;

    /* renamed from: c  reason: collision with root package name */
    private final long f46826c;

    public m(i2 i2Var, androidx.camera.core.impl.o oVar) {
        this(oVar, i2Var, -1L);
    }

    @Override // androidx.camera.core.impl.o
    public long a() {
        androidx.camera.core.impl.o oVar = this.f46824a;
        if (oVar != null) {
            return oVar.a();
        }
        long j10 = this.f46826c;
        if (j10 != -1) {
            return j10;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    @Override // androidx.camera.core.impl.o
    public i2 c() {
        return this.f46825b;
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$FlashState d() {
        androidx.camera.core.impl.o oVar = this.f46824a;
        if (oVar != null) {
            return oVar.d();
        }
        return CameraCaptureMetaData$FlashState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$AwbMode e() {
        androidx.camera.core.impl.o oVar = this.f46824a;
        if (oVar != null) {
            return oVar.e();
        }
        return CameraCaptureMetaData$AwbMode.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$AeMode g() {
        androidx.camera.core.impl.o oVar = this.f46824a;
        if (oVar != null) {
            return oVar.g();
        }
        return CameraCaptureMetaData$AeMode.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$AfState h() {
        androidx.camera.core.impl.o oVar = this.f46824a;
        if (oVar != null) {
            return oVar.h();
        }
        return CameraCaptureMetaData$AfState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$AwbState i() {
        androidx.camera.core.impl.o oVar = this.f46824a;
        if (oVar != null) {
            return oVar.i();
        }
        return CameraCaptureMetaData$AwbState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$AfMode j() {
        androidx.camera.core.impl.o oVar = this.f46824a;
        if (oVar != null) {
            return oVar.j();
        }
        return CameraCaptureMetaData$AfMode.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$AeState k() {
        androidx.camera.core.impl.o oVar = this.f46824a;
        if (oVar != null) {
            return oVar.k();
        }
        return CameraCaptureMetaData$AeState.UNKNOWN;
    }

    public m(i2 i2Var, long j10) {
        this(null, i2Var, j10);
    }

    private m(androidx.camera.core.impl.o oVar, i2 i2Var, long j10) {
        this.f46824a = oVar;
        this.f46825b = i2Var;
        this.f46826c = j10;
    }
}
