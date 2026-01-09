package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import androidx.camera.core.impl.q1;
import q.c0;
/* loaded from: classes.dex */
public class AeFpsRangeLegacyQuirk implements q1 {

    /* renamed from: a  reason: collision with root package name */
    private final Range<Integer> f2186a;

    public AeFpsRangeLegacyQuirk(c0 c0Var) {
        this.f2186a = f((Range[]) c0Var.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES));
    }

    private Range<Integer> c(Range<Integer> range) {
        int intValue = range.getUpper().intValue();
        int intValue2 = range.getLower().intValue();
        if (range.getUpper().intValue() >= 1000) {
            intValue = range.getUpper().intValue() / 1000;
        }
        if (range.getLower().intValue() >= 1000) {
            intValue2 = range.getLower().intValue() / 1000;
        }
        return new Range<>(Integer.valueOf(intValue2), Integer.valueOf(intValue));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean e(c0 c0Var) {
        Integer num = (Integer) c0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    private Range<Integer> f(Range<Integer>[] rangeArr) {
        Range<Integer> range = null;
        if (rangeArr != null && rangeArr.length != 0) {
            for (Range<Integer> range2 : rangeArr) {
                Range<Integer> c10 = c(range2);
                if (c10.getUpper().intValue() == 30 && (range == null || c10.getLower().intValue() < range.getLower().intValue())) {
                    range = c10;
                }
            }
        }
        return range;
    }

    public Range<Integer> d() {
        return this.f2186a;
    }
}
