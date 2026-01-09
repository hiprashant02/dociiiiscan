package db;

import android.content.Context;
import android.graphics.Color;
import com.google.android.material.R$attr;
import hb.b;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: ElevationOverlayProvider.java */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: f  reason: collision with root package name */
    private static final int f41430f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a  reason: collision with root package name */
    private final boolean f41431a;

    /* renamed from: b  reason: collision with root package name */
    private final int f41432b;

    /* renamed from: c  reason: collision with root package name */
    private final int f41433c;

    /* renamed from: d  reason: collision with root package name */
    private final int f41434d;

    /* renamed from: e  reason: collision with root package name */
    private final float f41435e;

    public a(Context context) {
        this(b.b(context, R$attr.elevationOverlayEnabled, false), ab.a.b(context, R$attr.elevationOverlayColor, 0), ab.a.b(context, R$attr.elevationOverlayAccentColor, 0), ab.a.b(context, R$attr.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean f(int i10) {
        if (androidx.core.graphics.a.k(i10, LoaderCallbackInterface.INIT_FAILED) == this.f41434d) {
            return true;
        }
        return false;
    }

    public float a(float f10) {
        float f11 = this.f41435e;
        if (f11 <= 0.0f || f10 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i10, float f10) {
        int i11;
        float a10 = a(f10);
        int alpha = Color.alpha(i10);
        int i12 = ab.a.i(androidx.core.graphics.a.k(i10, LoaderCallbackInterface.INIT_FAILED), this.f41432b, a10);
        if (a10 > 0.0f && (i11 = this.f41433c) != 0) {
            i12 = ab.a.h(i12, androidx.core.graphics.a.k(i11, f41430f));
        }
        return androidx.core.graphics.a.k(i12, alpha);
    }

    public int c(int i10, float f10) {
        if (this.f41431a && f(i10)) {
            return b(i10, f10);
        }
        return i10;
    }

    public int d(float f10) {
        return c(this.f41434d, f10);
    }

    public boolean e() {
        return this.f41431a;
    }

    public a(boolean z10, int i10, int i11, int i12, float f10) {
        this.f41431a = z10;
        this.f41432b = i10;
        this.f41433c = i11;
        this.f41434d = i12;
        this.f41435e = f10;
    }
}
