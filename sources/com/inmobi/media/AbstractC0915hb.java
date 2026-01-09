package com.inmobi.media;

import android.graphics.Insets;
import android.view.DisplayCutout;
import android.view.RoundedCorner;
import android.view.WindowInsets;
import androidx.core.view.t3;
/* renamed from: com.inmobi.media.hb  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0915hb {

    /* renamed from: a  reason: collision with root package name */
    public static final xj.j f22538a;

    static {
        xj.j a10;
        a10 = xj.l.a(C0900gb.f22500a);
        f22538a = a10;
    }

    public static final Nd a(WindowInsets windowInsets) {
        kotlin.jvm.internal.r.g(windowInsets, "<this>");
        return a(e(windowInsets), c(windowInsets), d(windowInsets), (Nd) f22538a.getValue());
    }

    public static final Nd b(WindowInsets windowInsets) {
        Insets insets;
        int i10;
        int i11;
        int i12;
        int i13;
        kotlin.jvm.internal.r.g(windowInsets, "<this>");
        Nd e10 = e(windowInsets);
        Nd c10 = c(windowInsets);
        Nd d10 = d(windowInsets);
        kotlin.jvm.internal.r.g(windowInsets, "<this>");
        insets = windowInsets.getInsets(t3.m.e());
        kotlin.jvm.internal.r.f(insets, "getInsets(...)");
        i10 = insets.left;
        i11 = insets.top;
        i12 = insets.right;
        i13 = insets.bottom;
        return a(e10, c10, d10, new Nd(i10, i11, i12, i13));
    }

    public static final Nd c(WindowInsets windowInsets) {
        DisplayCutout displayCutout;
        int i10;
        DisplayCutout displayCutout2;
        int i11;
        DisplayCutout displayCutout3;
        int i12;
        DisplayCutout displayCutout4;
        Insets insets;
        int i13;
        int i14;
        int i15;
        int i16;
        kotlin.jvm.internal.r.g(windowInsets, "<this>");
        E3 e32 = E3.f21428a;
        if (e32.z()) {
            insets = windowInsets.getInsets(t3.m.a());
            kotlin.jvm.internal.r.f(insets, "getInsets(...)");
            i13 = insets.left;
            i14 = insets.top;
            i15 = insets.right;
            i16 = insets.bottom;
            return new Nd(i13, i14, i15, i16);
        } else if (e32.x()) {
            displayCutout = windowInsets.getDisplayCutout();
            int i17 = 0;
            if (displayCutout != null) {
                i10 = displayCutout.getSafeInsetLeft();
            } else {
                i10 = 0;
            }
            displayCutout2 = windowInsets.getDisplayCutout();
            if (displayCutout2 != null) {
                i11 = displayCutout2.getSafeInsetTop();
            } else {
                i11 = 0;
            }
            displayCutout3 = windowInsets.getDisplayCutout();
            if (displayCutout3 != null) {
                i12 = displayCutout3.getSafeInsetRight();
            } else {
                i12 = 0;
            }
            displayCutout4 = windowInsets.getDisplayCutout();
            if (displayCutout4 != null) {
                i17 = displayCutout4.getSafeInsetBottom();
            }
            return new Nd(i10, i11, i12, i17);
        } else {
            return (Nd) f22538a.getValue();
        }
    }

    public static final Nd d(WindowInsets windowInsets) {
        RoundedCorner roundedCorner;
        RoundedCorner roundedCorner2;
        RoundedCorner roundedCorner3;
        RoundedCorner roundedCorner4;
        int i10;
        int i11;
        int i12;
        int radius;
        int radius2;
        int radius3;
        int radius4;
        kotlin.jvm.internal.r.g(windowInsets, "<this>");
        if (E3.f21428a.A()) {
            roundedCorner = windowInsets.getRoundedCorner(3);
            int i13 = 0;
            roundedCorner2 = windowInsets.getRoundedCorner(0);
            roundedCorner3 = windowInsets.getRoundedCorner(1);
            roundedCorner4 = windowInsets.getRoundedCorner(2);
            if (roundedCorner != null) {
                radius4 = roundedCorner.getRadius();
                i10 = (int) (Math.sin(Math.toRadians(45.0d)) * radius4);
            } else {
                i10 = 0;
            }
            if (roundedCorner2 != null) {
                radius3 = roundedCorner2.getRadius();
                i11 = (int) (Math.sin(Math.toRadians(45.0d)) * radius3);
            } else {
                i11 = 0;
            }
            if (roundedCorner3 != null) {
                radius2 = roundedCorner3.getRadius();
                i12 = (int) (Math.sin(Math.toRadians(45.0d)) * radius2);
            } else {
                i12 = 0;
            }
            if (roundedCorner4 != null) {
                radius = roundedCorner4.getRadius();
                i13 = (int) (Math.sin(Math.toRadians(45.0d)) * radius);
            }
            return new Nd(Math.max(i10, i11), Math.max(i11, i12), Math.max(i13, i12), Math.max(i10, i13));
        }
        return (Nd) f22538a.getValue();
    }

    public static final Nd e(WindowInsets windowInsets) {
        Insets systemGestureInsets;
        int i10;
        Insets systemGestureInsets2;
        int i11;
        Insets systemGestureInsets3;
        int i12;
        Insets systemGestureInsets4;
        int i13;
        Insets insets;
        int i14;
        int i15;
        int i16;
        int i17;
        kotlin.jvm.internal.r.g(windowInsets, "<this>");
        E3 e32 = E3.f21428a;
        if (e32.z()) {
            insets = windowInsets.getInsets(t3.m.h());
            kotlin.jvm.internal.r.f(insets, "getInsets(...)");
            i14 = insets.left;
            i15 = insets.top;
            i16 = insets.right;
            i17 = insets.bottom;
            return new Nd(i14, i15, i16, i17);
        } else if (e32.y()) {
            systemGestureInsets = windowInsets.getSystemGestureInsets();
            i10 = systemGestureInsets.left;
            systemGestureInsets2 = windowInsets.getSystemGestureInsets();
            i11 = systemGestureInsets2.top;
            systemGestureInsets3 = windowInsets.getSystemGestureInsets();
            i12 = systemGestureInsets3.right;
            systemGestureInsets4 = windowInsets.getSystemGestureInsets();
            i13 = systemGestureInsets4.bottom;
            return new Nd(i10, i11, i12, i13);
        } else {
            return (Nd) f22538a.getValue();
        }
    }

    public static final Nd a(Nd area, Nd display, Nd roundedCorner, Nd navigationBar) {
        int c10;
        int c11;
        int c12;
        int c13;
        kotlin.jvm.internal.r.g(area, "area");
        kotlin.jvm.internal.r.g(display, "display");
        kotlin.jvm.internal.r.g(roundedCorner, "roundedCorner");
        kotlin.jvm.internal.r.g(navigationBar, "navigationBar");
        c10 = ak.c.c(area.f21773a, display.f21773a, roundedCorner.f21773a, navigationBar.f21773a);
        c11 = ak.c.c(area.f21775c, display.f21775c, roundedCorner.f21775c, navigationBar.f21775c);
        c12 = ak.c.c(area.f21774b, display.f21774b, roundedCorner.f21774b, navigationBar.f21774b);
        c13 = ak.c.c(area.f21776d, display.f21776d, roundedCorner.f21776d, navigationBar.f21776d);
        return new Nd(c10, c12, c11, c13);
    }
}
