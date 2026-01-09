package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureResult;
import android.os.Build;
import androidx.camera.core.impl.CameraCaptureMetaData$AeMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import androidx.camera.core.impl.utils.ExifData;
import java.nio.BufferUnderflowException;
/* compiled from: Camera2CameraCaptureResult.java */
/* loaded from: classes.dex */
public class h implements androidx.camera.core.impl.o {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.core.impl.i2 f2299a;

    /* renamed from: b  reason: collision with root package name */
    private final CaptureResult f2300b;

    public h(androidx.camera.core.impl.i2 i2Var, CaptureResult captureResult) {
        this.f2299a = i2Var;
        this.f2300b = captureResult;
    }

    @Override // androidx.camera.core.impl.o
    public long a() {
        Long l10 = (Long) this.f2300b.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l10 == null) {
            return -1L;
        }
        return l10.longValue();
    }

    @Override // androidx.camera.core.impl.o
    public void b(ExifData.b bVar) {
        super.b(bVar);
        try {
            Integer num = (Integer) this.f2300b.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                bVar.m(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            androidx.camera.core.n1.l("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l10 = (Long) this.f2300b.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l10 != null) {
            bVar.f(l10.longValue());
        }
        Float f10 = (Float) this.f2300b.get(CaptureResult.LENS_APERTURE);
        if (f10 != null) {
            bVar.l(f10.floatValue());
        }
        Integer num2 = (Integer) this.f2300b.get(CaptureResult.SENSOR_SENSITIVITY);
        if (num2 != null) {
            Integer num3 = (Integer) this.f2300b.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num3 != null) {
                num2 = Integer.valueOf(num2.intValue() * ((int) (num3.intValue() / 100.0f)));
            }
            bVar.k(num2.intValue());
        }
        Float f11 = (Float) this.f2300b.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f11 != null) {
            bVar.h(f11.floatValue());
        }
        Integer num4 = (Integer) this.f2300b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num4 != null) {
            ExifData.WhiteBalanceMode whiteBalanceMode = ExifData.WhiteBalanceMode.AUTO;
            if (num4.intValue() == 0) {
                whiteBalanceMode = ExifData.WhiteBalanceMode.MANUAL;
            }
            bVar.n(whiteBalanceMode);
        }
    }

    @Override // androidx.camera.core.impl.o
    public androidx.camera.core.impl.i2 c() {
        return this.f2299a;
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$FlashState d() {
        Integer num = (Integer) this.f2300b.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return CameraCaptureMetaData$FlashState.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0 && intValue != 1) {
            if (intValue != 2) {
                if (intValue != 3 && intValue != 4) {
                    androidx.camera.core.n1.c("C2CameraCaptureResult", "Undefined flash state: " + num);
                    return CameraCaptureMetaData$FlashState.UNKNOWN;
                }
                return CameraCaptureMetaData$FlashState.FIRED;
            }
            return CameraCaptureMetaData$FlashState.READY;
        }
        return CameraCaptureMetaData$FlashState.NONE;
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$AwbMode e() {
        Integer num = (Integer) this.f2300b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num == null) {
            return CameraCaptureMetaData$AwbMode.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return CameraCaptureMetaData$AwbMode.OFF;
            case 1:
                return CameraCaptureMetaData$AwbMode.AUTO;
            case 2:
                return CameraCaptureMetaData$AwbMode.INCANDESCENT;
            case 3:
                return CameraCaptureMetaData$AwbMode.FLUORESCENT;
            case 4:
                return CameraCaptureMetaData$AwbMode.WARM_FLUORESCENT;
            case 5:
                return CameraCaptureMetaData$AwbMode.DAYLIGHT;
            case 6:
                return CameraCaptureMetaData$AwbMode.CLOUDY_DAYLIGHT;
            case 7:
                return CameraCaptureMetaData$AwbMode.TWILIGHT;
            case 8:
                return CameraCaptureMetaData$AwbMode.SHADE;
            default:
                return CameraCaptureMetaData$AwbMode.UNKNOWN;
        }
    }

    @Override // androidx.camera.core.impl.o
    public CaptureResult f() {
        return this.f2300b;
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$AeMode g() {
        Integer num = (Integer) this.f2300b.get(CaptureResult.CONTROL_AE_MODE);
        if (num == null) {
            return CameraCaptureMetaData$AeMode.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue != 2) {
                    if (intValue != 3) {
                        if (intValue != 4) {
                            if (intValue != 5) {
                                return CameraCaptureMetaData$AeMode.UNKNOWN;
                            }
                            if (Build.VERSION.SDK_INT >= 28) {
                                return CameraCaptureMetaData$AeMode.ON_EXTERNAL_FLASH;
                            }
                            return CameraCaptureMetaData$AeMode.UNKNOWN;
                        }
                        return CameraCaptureMetaData$AeMode.ON_AUTO_FLASH_REDEYE;
                    }
                    return CameraCaptureMetaData$AeMode.ON_ALWAYS_FLASH;
                }
                return CameraCaptureMetaData$AeMode.ON_AUTO_FLASH;
            }
            return CameraCaptureMetaData$AeMode.ON;
        }
        return CameraCaptureMetaData$AeMode.OFF;
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$AfState h() {
        Integer num = (Integer) this.f2300b.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return CameraCaptureMetaData$AfState.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return CameraCaptureMetaData$AfState.INACTIVE;
            case 1:
            case 3:
                return CameraCaptureMetaData$AfState.SCANNING;
            case 2:
                return CameraCaptureMetaData$AfState.PASSIVE_FOCUSED;
            case 4:
                return CameraCaptureMetaData$AfState.LOCKED_FOCUSED;
            case 5:
                return CameraCaptureMetaData$AfState.LOCKED_NOT_FOCUSED;
            case 6:
                return CameraCaptureMetaData$AfState.PASSIVE_NOT_FOCUSED;
            default:
                androidx.camera.core.n1.c("C2CameraCaptureResult", "Undefined af state: " + num);
                return CameraCaptureMetaData$AfState.UNKNOWN;
        }
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$AwbState i() {
        Integer num = (Integer) this.f2300b.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return CameraCaptureMetaData$AwbState.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue != 2) {
                    if (intValue != 3) {
                        androidx.camera.core.n1.c("C2CameraCaptureResult", "Undefined awb state: " + num);
                        return CameraCaptureMetaData$AwbState.UNKNOWN;
                    }
                    return CameraCaptureMetaData$AwbState.LOCKED;
                }
                return CameraCaptureMetaData$AwbState.CONVERGED;
            }
            return CameraCaptureMetaData$AwbState.METERING;
        }
        return CameraCaptureMetaData$AwbState.INACTIVE;
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$AfMode j() {
        Integer num = (Integer) this.f2300b.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return CameraCaptureMetaData$AfMode.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue != 1 && intValue != 2) {
                if (intValue != 3 && intValue != 4) {
                    if (intValue != 5) {
                        androidx.camera.core.n1.c("C2CameraCaptureResult", "Undefined af mode: " + num);
                        return CameraCaptureMetaData$AfMode.UNKNOWN;
                    }
                } else {
                    return CameraCaptureMetaData$AfMode.ON_CONTINUOUS_AUTO;
                }
            } else {
                return CameraCaptureMetaData$AfMode.ON_MANUAL_AUTO;
            }
        }
        return CameraCaptureMetaData$AfMode.OFF;
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$AeState k() {
        Integer num = (Integer) this.f2300b.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return CameraCaptureMetaData$AeState.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue != 2) {
                    if (intValue != 3) {
                        if (intValue != 4) {
                            if (intValue != 5) {
                                androidx.camera.core.n1.c("C2CameraCaptureResult", "Undefined ae state: " + num);
                                return CameraCaptureMetaData$AeState.UNKNOWN;
                            }
                        } else {
                            return CameraCaptureMetaData$AeState.FLASH_REQUIRED;
                        }
                    } else {
                        return CameraCaptureMetaData$AeState.LOCKED;
                    }
                } else {
                    return CameraCaptureMetaData$AeState.CONVERGED;
                }
            }
            return CameraCaptureMetaData$AeState.SEARCHING;
        }
        return CameraCaptureMetaData$AeState.INACTIVE;
    }

    public h(CaptureResult captureResult) {
        this(androidx.camera.core.impl.i2.b(), captureResult);
    }
}
