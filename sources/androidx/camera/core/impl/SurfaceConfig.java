package androidx.camera.core.impl;

import android.util.Size;
/* loaded from: classes.dex */
public abstract class SurfaceConfig {

    /* loaded from: classes.dex */
    public enum ConfigSize {
        VGA(0),
        s720p(1),
        PREVIEW(2),
        s1440p(3),
        RECORD(4),
        MAXIMUM(5),
        ULTRA_MAXIMUM(6),
        NOT_SUPPORT(7);
        
        final int mId;

        ConfigSize(int i10) {
            this.mId = i10;
        }

        int getId() {
            return this.mId;
        }
    }

    /* loaded from: classes.dex */
    public enum ConfigType {
        PRIV,
        YUV,
        JPEG,
        JPEG_R,
        RAW
    }

    public static SurfaceConfig a(ConfigType configType, ConfigSize configSize) {
        return new k(configType, configSize, 0L);
    }

    public static SurfaceConfig b(ConfigType configType, ConfigSize configSize, long j10) {
        return new k(configType, configSize, j10);
    }

    public static ConfigType e(int i10) {
        if (i10 == 35) {
            return ConfigType.YUV;
        }
        if (i10 == 256) {
            return ConfigType.JPEG;
        }
        if (i10 == 4101) {
            return ConfigType.JPEG_R;
        }
        if (i10 == 32) {
            return ConfigType.RAW;
        }
        return ConfigType.PRIV;
    }

    public static SurfaceConfig h(int i10, int i11, Size size, h2 h2Var) {
        ConfigType e10 = e(i11);
        ConfigSize configSize = ConfigSize.NOT_SUPPORT;
        int b10 = e0.c.b(size);
        if (i10 == 1) {
            if (b10 <= e0.c.b(h2Var.i(i11))) {
                configSize = ConfigSize.s720p;
            } else if (b10 <= e0.c.b(h2Var.g(i11))) {
                configSize = ConfigSize.s1440p;
            }
        } else if (b10 <= e0.c.b(h2Var.b())) {
            configSize = ConfigSize.VGA;
        } else if (b10 <= e0.c.b(h2Var.e())) {
            configSize = ConfigSize.PREVIEW;
        } else if (b10 <= e0.c.b(h2Var.f())) {
            configSize = ConfigSize.RECORD;
        } else if (b10 <= e0.c.b(h2Var.c(i11))) {
            configSize = ConfigSize.MAXIMUM;
        } else {
            Size k10 = h2Var.k(i11);
            if (k10 != null && b10 <= e0.c.b(k10)) {
                configSize = ConfigSize.ULTRA_MAXIMUM;
            }
        }
        return a(e10, configSize);
    }

    public abstract ConfigSize c();

    public abstract ConfigType d();

    public abstract long f();

    public final boolean g(SurfaceConfig surfaceConfig) {
        ConfigType d10 = surfaceConfig.d();
        if (surfaceConfig.c().getId() <= c().getId() && d10 == d()) {
            return true;
        }
        return false;
    }
}
