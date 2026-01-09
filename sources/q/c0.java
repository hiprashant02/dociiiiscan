package q;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;
/* compiled from: CameraCharacteristicsCompat.java */
/* loaded from: classes.dex */
public class c0 {

    /* renamed from: b  reason: collision with root package name */
    private final a f50627b;

    /* renamed from: c  reason: collision with root package name */
    private final String f50628c;

    /* renamed from: a  reason: collision with root package name */
    private final Map<CameraCharacteristics.Key<?>, Object> f50626a = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private z0 f50629d = null;

    /* compiled from: CameraCharacteristicsCompat.java */
    /* loaded from: classes.dex */
    public interface a {
        <T> T a(CameraCharacteristics.Key<T> key);
    }

    private c0(CameraCharacteristics cameraCharacteristics, String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f50627b = new a0(cameraCharacteristics);
        } else {
            this.f50627b = new b0(cameraCharacteristics);
        }
        this.f50628c = str;
    }

    private boolean c(CameraCharacteristics.Key<?> key) {
        return key.equals(CameraCharacteristics.SENSOR_ORIENTATION);
    }

    public static c0 e(CameraCharacteristics cameraCharacteristics, String str) {
        return new c0(cameraCharacteristics, str);
    }

    public <T> T a(CameraCharacteristics.Key<T> key) {
        if (c(key)) {
            return (T) this.f50627b.a(key);
        }
        synchronized (this) {
            T t10 = (T) this.f50626a.get(key);
            if (t10 != null) {
                return t10;
            }
            T t11 = (T) this.f50627b.a(key);
            if (t11 != null) {
                this.f50626a.put(key, t11);
            }
            return t11;
        }
    }

    public z0 b() {
        if (this.f50629d == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap != null) {
                    this.f50629d = z0.e(streamConfigurationMap, new t.n(this.f50628c));
                } else {
                    throw new IllegalArgumentException("StreamConfigurationMap is null!");
                }
            } catch (AssertionError | NullPointerException e10) {
                throw new IllegalArgumentException(e10.getMessage());
            }
        }
        return this.f50629d;
    }

    public boolean d() {
        int[] iArr;
        if (Build.VERSION.SDK_INT >= 34 && (iArr = (int[]) this.f50627b.a(CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES)) != null) {
            for (int i10 : iArr) {
                if (i10 == 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
