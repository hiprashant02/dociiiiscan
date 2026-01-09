package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpunits;

import android.content.Context;
import android.content.res.Configuration;
import android.provider.Settings;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import com.cv.lufick.common.helper.w4;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Iterator;
import l7.e;
/* loaded from: classes2.dex */
public class RotationHandler extends OrientationEventListener {

    /* renamed from: b  reason: collision with root package name */
    private static c f14123b;

    /* renamed from: c  reason: collision with root package name */
    private static SCREEN_ROTATION_MODE f14124c;

    /* renamed from: e  reason: collision with root package name */
    private static RotationHandler f14126e;

    /* renamed from: a  reason: collision with root package name */
    private int f14128a;

    /* renamed from: d  reason: collision with root package name */
    private static ScreenOrientation f14125d = ScreenOrientation.PORTRAIT;

    /* renamed from: f  reason: collision with root package name */
    private static int f14127f = -1;

    /* loaded from: classes2.dex */
    public enum SCREEN_ROTATION_MODE {
        SENSOR_WHEN_ROTATION_ENABLED,
        SENSOR_ALWAYS,
        FIXED_ORIENTATION
    }

    /* loaded from: classes2.dex */
    public enum ScreenOrientation {
        REVERSED_LANDSCAPE,
        LANDSCAPE,
        PORTRAIT,
        REVERSED_PORTRAIT;

        public static ScreenOrientation fromSurfaceOrientation(int i10) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return PORTRAIT;
                    }
                    return REVERSED_LANDSCAPE;
                }
                return REVERSED_PORTRAIT;
            }
            return LANDSCAPE;
        }

        public int getRotation() {
            int ordinal = ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 3) {
                        return 0;
                    }
                    return SubsamplingScaleImageView.ORIENTATION_180;
                }
                return 90;
            }
            return SubsamplingScaleImageView.ORIENTATION_270;
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(ScreenOrientation screenOrientation);
    }

    /* loaded from: classes2.dex */
    private static class c extends e<b> implements b {
        private c() {
        }

        @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpunits.RotationHandler.b
        public void a(ScreenOrientation screenOrientation) {
            Iterator<b> it2 = iterator();
            while (it2.hasNext()) {
                it2.next().a(screenOrientation);
            }
        }
    }

    public RotationHandler(Context context, int i10) {
        super(context, i10);
        this.f14128a = -1073741824;
        f14123b = new c();
    }

    public static int b() {
        if (f14127f == -1) {
            com.cv.lufick.common.helper.c d10 = com.cv.lufick.common.helper.c.d();
            WindowManager Q0 = w4.Q0();
            Configuration configuration = d10.getResources().getConfiguration();
            int rotation = Q0.getDefaultDisplay().getRotation();
            int i10 = configuration.orientation;
            if ((i10 == 2 && (rotation == 0 || rotation == 2)) || (i10 == 1 && (rotation == 1 || rotation == 3))) {
                f14127f = -90;
            } else {
                f14127f = 0;
            }
        }
        return f14127f;
    }

    public static RotationHandler c() {
        if (f14126e == null) {
            e(com.cv.lufick.common.helper.c.d());
        }
        return f14126e;
    }

    private boolean d() {
        int ordinal = f14124c.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return false;
            }
            if (ordinal == 2) {
                return true;
            }
            throw new RuntimeException("Illegal Rotation Mode");
        } else if (Settings.System.getInt(com.cv.lufick.common.helper.c.d().getContentResolver(), "accelerometer_rotation", 0) != 0) {
            return false;
        } else {
            return true;
        }
    }

    public static void e(Context context) {
        RotationHandler rotationHandler = f14126e;
        if (rotationHandler == null) {
            rotationHandler = new RotationHandler(context, 2);
        }
        f14126e = rotationHandler;
    }

    public void a(b bVar) {
        if (bVar != null) {
            f14123b.d(bVar);
            bVar.a(f14125d);
        }
    }

    public void f(b bVar) {
        f14123b.g(bVar);
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i10) {
        ScreenOrientation screenOrientation;
        if (d()) {
            screenOrientation = ScreenOrientation.PORTRAIT;
        } else if (i10 != -1 && Math.abs(this.f14128a - i10) > 10) {
            int b10 = (i10 + (b() + 360)) % 360;
            this.f14128a = b10;
            if (b10 >= 60 && b10 <= 140) {
                screenOrientation = ScreenOrientation.REVERSED_LANDSCAPE;
            } else if (b10 >= 140 && b10 <= 220) {
                screenOrientation = ScreenOrientation.REVERSED_PORTRAIT;
            } else if (b10 >= 220 && b10 <= 300) {
                screenOrientation = ScreenOrientation.LANDSCAPE;
            } else {
                screenOrientation = ScreenOrientation.PORTRAIT;
            }
        } else {
            return;
        }
        if (screenOrientation != f14125d) {
            f14125d = screenOrientation;
            f14123b.a(screenOrientation);
        }
    }
}
