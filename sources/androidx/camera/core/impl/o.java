package androidx.camera.core.impl;

import android.hardware.camera2.CaptureResult;
import androidx.camera.core.impl.utils.ExifData;
/* compiled from: CameraCaptureResult.java */
/* loaded from: classes.dex */
public interface o {

    /* compiled from: CameraCaptureResult.java */
    /* loaded from: classes.dex */
    public static final class a implements o {
        public static o l() {
            return new a();
        }

        @Override // androidx.camera.core.impl.o
        public long a() {
            return -1L;
        }

        @Override // androidx.camera.core.impl.o
        public i2 c() {
            return i2.b();
        }

        @Override // androidx.camera.core.impl.o
        public CameraCaptureMetaData$FlashState d() {
            return CameraCaptureMetaData$FlashState.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.o
        public CameraCaptureMetaData$AwbMode e() {
            return CameraCaptureMetaData$AwbMode.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.o
        public CaptureResult f() {
            return null;
        }

        @Override // androidx.camera.core.impl.o
        public CameraCaptureMetaData$AeMode g() {
            return CameraCaptureMetaData$AeMode.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.o
        public CameraCaptureMetaData$AfState h() {
            return CameraCaptureMetaData$AfState.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.o
        public CameraCaptureMetaData$AwbState i() {
            return CameraCaptureMetaData$AwbState.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.o
        public CameraCaptureMetaData$AfMode j() {
            return CameraCaptureMetaData$AfMode.UNKNOWN;
        }

        @Override // androidx.camera.core.impl.o
        public CameraCaptureMetaData$AeState k() {
            return CameraCaptureMetaData$AeState.UNKNOWN;
        }
    }

    long a();

    default void b(ExifData.b bVar) {
        bVar.g(d());
    }

    i2 c();

    CameraCaptureMetaData$FlashState d();

    CameraCaptureMetaData$AwbMode e();

    default CaptureResult f() {
        return null;
    }

    CameraCaptureMetaData$AeMode g();

    CameraCaptureMetaData$AfState h();

    CameraCaptureMetaData$AwbState i();

    CameraCaptureMetaData$AfMode j();

    CameraCaptureMetaData$AeState k();
}
