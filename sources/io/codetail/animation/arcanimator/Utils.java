package io.codetail.animation.arcanimator;

import android.view.View;
import vh.a;
/* loaded from: classes5.dex */
class Utils {
    Utils() {
    }

    public static float acos(double d10) {
        return (float) Math.toDegrees(Math.acos(d10));
    }

    public static float asin(double d10) {
        return (float) Math.toDegrees(Math.asin(d10));
    }

    public static float centerX(View view) {
        return a.a(view) + (view.getWidth() / 2);
    }

    public static float centerY(View view) {
        return a.b(view) + (view.getHeight() / 2);
    }

    public static float cos(double d10) {
        return (float) Math.cos(Math.toRadians(d10));
    }

    public static float sin(double d10) {
        return (float) Math.sin(Math.toRadians(d10));
    }
}
