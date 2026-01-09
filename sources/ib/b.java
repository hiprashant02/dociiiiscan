package ib;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.util.StateSet;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: RippleUtils.java */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f45143a = true;

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f45144b = {16842919};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f45145c = {16843623, 16842908};

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f45146d = {16842908};

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f45147e = {16843623};

    /* renamed from: f  reason: collision with root package name */
    private static final int[] f45148f = {16842913, 16842919};

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f45149g = {16842913, 16843623, 16842908};

    /* renamed from: h  reason: collision with root package name */
    private static final int[] f45150h = {16842913, 16842908};

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f45151i = {16842913, 16843623};

    /* renamed from: j  reason: collision with root package name */
    private static final int[] f45152j = {16842913};

    /* renamed from: k  reason: collision with root package name */
    private static final int[] f45153k = {16842910, 16842919};

    /* renamed from: l  reason: collision with root package name */
    static final String f45154l = b.class.getSimpleName();

    private b() {
    }

    public static ColorStateList a(ColorStateList colorStateList) {
        if (f45143a) {
            int[] iArr = f45146d;
            return new ColorStateList(new int[][]{f45152j, iArr, StateSet.NOTHING}, new int[]{c(colorStateList, f45148f), c(colorStateList, iArr), c(colorStateList, f45144b)});
        }
        int[] iArr2 = f45148f;
        int[] iArr3 = f45149g;
        int[] iArr4 = f45150h;
        int[] iArr5 = f45151i;
        int[] iArr6 = f45144b;
        int[] iArr7 = f45145c;
        int[] iArr8 = f45146d;
        int[] iArr9 = f45147e;
        return new ColorStateList(new int[][]{iArr2, iArr3, iArr4, iArr5, f45152j, iArr6, iArr7, iArr8, iArr9, StateSet.NOTHING}, new int[]{c(colorStateList, iArr2), c(colorStateList, iArr3), c(colorStateList, iArr4), c(colorStateList, iArr5), 0, c(colorStateList, iArr6), c(colorStateList, iArr7), c(colorStateList, iArr8), c(colorStateList, iArr9), 0});
    }

    private static int b(int i10) {
        return androidx.core.graphics.a.k(i10, Math.min(Color.alpha(i10) * 2, (int) LoaderCallbackInterface.INIT_FAILED));
    }

    private static int c(ColorStateList colorStateList, int[] iArr) {
        int i10;
        if (colorStateList != null) {
            i10 = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        } else {
            i10 = 0;
        }
        if (f45143a) {
            return b(i10);
        }
        return i10;
    }

    public static ColorStateList d(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f45153k, 0)) != 0) {
                Log.w(f45154l, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
            }
            return colorStateList;
        }
        return ColorStateList.valueOf(0);
    }

    public static boolean e(int[] iArr) {
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 : iArr) {
            if (i10 == 16842910) {
                z10 = true;
            } else if (i10 == 16842908 || i10 == 16842919 || i10 == 16843623) {
                z11 = true;
            }
        }
        if (!z10 || !z11) {
            return false;
        }
        return true;
    }
}
