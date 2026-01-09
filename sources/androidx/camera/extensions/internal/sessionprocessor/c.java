package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import androidx.camera.core.impl.CameraCaptureMetaData$AeMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import androidx.camera.core.impl.i2;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.utils.ExifData;
import androidx.camera.core.n1;
import java.nio.BufferUnderflowException;
import java.util.Map;
/* compiled from: KeyValueMapCameraCaptureResult.java */
/* loaded from: classes.dex */
class c implements o {

    /* renamed from: a  reason: collision with root package name */
    private final Map<CaptureResult.Key, Object> f3433a;

    /* renamed from: b  reason: collision with root package name */
    private i2 f3434b;

    /* renamed from: c  reason: collision with root package name */
    private final long f3435c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(long j10, i2 i2Var, Map<CaptureResult.Key, Object> map) {
        this.f3433a = map;
        this.f3434b = i2Var;
        this.f3435c = j10;
    }

    @Override // androidx.camera.core.impl.o
    public long a() {
        return this.f3435c;
    }

    @Override // androidx.camera.core.impl.o
    public void b(ExifData.b bVar) {
        super.b(bVar);
        try {
            Integer num = (Integer) this.f3433a.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                bVar.m(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            n1.l("KeyValueMapCameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l10 = (Long) this.f3433a.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l10 != null) {
            bVar.f(l10.longValue());
        }
        Float f10 = (Float) this.f3433a.get(CaptureResult.LENS_APERTURE);
        if (f10 != null) {
            bVar.l(f10.floatValue());
        }
        Integer num2 = (Integer) this.f3433a.get(CaptureResult.SENSOR_SENSITIVITY);
        if (num2 != null) {
            Integer num3 = (Integer) this.f3433a.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num3 != null) {
                num2 = Integer.valueOf(num2.intValue() * ((int) (num3.intValue() / 100.0f)));
            }
            bVar.k(num2.intValue());
        }
        Float f11 = (Float) this.f3433a.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f11 != null) {
            bVar.h(f11.floatValue());
        }
        Integer num4 = (Integer) this.f3433a.get(CaptureResult.CONTROL_AWB_MODE);
        if (num4 != null) {
            ExifData.WhiteBalanceMode whiteBalanceMode = ExifData.WhiteBalanceMode.AUTO;
            if (num4.intValue() == 0) {
                whiteBalanceMode = ExifData.WhiteBalanceMode.MANUAL;
            }
            bVar.n(whiteBalanceMode);
        }
    }

    @Override // androidx.camera.core.impl.o
    public i2 c() {
        return this.f3434b;
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$FlashState d() {
        Integer num = (Integer) this.f3433a.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return CameraCaptureMetaData$FlashState.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0 && intValue != 1) {
            if (intValue != 2) {
                if (intValue != 3 && intValue != 4) {
                    n1.c("KeyValueMapCameraCaptureResult", "Undefined flash state: " + num);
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
        Integer num = (Integer) this.f3433a.get(CaptureResult.CONTROL_AWB_MODE);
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
        return null;
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$AeMode g() {
        Integer num = (Integer) this.f3433a.get(CaptureResult.CONTROL_AE_MODE);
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
                            return CameraCaptureMetaData$AeMode.ON_EXTERNAL_FLASH;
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
        Integer num = (Integer) this.f3433a.get(CaptureResult.CONTROL_AF_STATE);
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
                n1.c("KeyValueMapCameraCaptureResult", "Undefined af state: " + num);
                return CameraCaptureMetaData$AfState.UNKNOWN;
        }
    }

    @Override // androidx.camera.core.impl.o
    public CameraCaptureMetaData$AwbState i() {
        Integer num = (Integer) this.f3433a.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return CameraCaptureMetaData$AwbState.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue != 2) {
                    if (intValue != 3) {
                        n1.c("KeyValueMapCameraCaptureResult", "Undefined awb state: " + num);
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
        Integer num = (Integer) this.f3433a.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return CameraCaptureMetaData$AfMode.UNKNOWN;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue != 1 && intValue != 2) {
                if (intValue != 3 && intValue != 4) {
                    if (intValue != 5) {
                        n1.c("KeyValueMapCameraCaptureResult", "Undefined af mode: " + num);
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
        Integer num = (Integer) this.f3433a.get(CaptureResult.CONTROL_AE_STATE);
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
                                n1.c("KeyValueMapCameraCaptureResult", "Undefined ae state: " + num);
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
}
