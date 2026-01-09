package com.theartofdev.edmodo.cropper;

import android.graphics.RectF;
import com.theartofdev.edmodo.cropper.CropImageView;
import com.theartofdev.edmodo.cropper.CropWindowMoveHandler;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CropWindowHandler.java */
/* loaded from: classes4.dex */
public final class f {

    /* renamed from: c  reason: collision with root package name */
    private float f40869c;

    /* renamed from: d  reason: collision with root package name */
    private float f40870d;

    /* renamed from: e  reason: collision with root package name */
    private float f40871e;

    /* renamed from: f  reason: collision with root package name */
    private float f40872f;

    /* renamed from: g  reason: collision with root package name */
    private float f40873g;

    /* renamed from: h  reason: collision with root package name */
    private float f40874h;

    /* renamed from: i  reason: collision with root package name */
    private float f40875i;

    /* renamed from: j  reason: collision with root package name */
    private float f40876j;

    /* renamed from: a  reason: collision with root package name */
    private final RectF f40867a = new RectF();

    /* renamed from: b  reason: collision with root package name */
    private final RectF f40868b = new RectF();

    /* renamed from: k  reason: collision with root package name */
    private float f40877k = 1.0f;

    /* renamed from: l  reason: collision with root package name */
    private float f40878l = 1.0f;

    private boolean a() {
        return !s();
    }

    private CropWindowMoveHandler.Type g(float f10, float f11) {
        float width = this.f40867a.width() / 6.0f;
        RectF rectF = this.f40867a;
        float f12 = rectF.left;
        float f13 = f12 + width;
        float f14 = f12 + (width * 5.0f);
        float height = rectF.height() / 6.0f;
        float f15 = this.f40867a.top;
        float f16 = f15 + height;
        float f17 = f15 + (height * 5.0f);
        if (f10 < f13) {
            if (f11 < f16) {
                return CropWindowMoveHandler.Type.TOP_LEFT;
            }
            if (f11 < f17) {
                return CropWindowMoveHandler.Type.LEFT;
            }
            return CropWindowMoveHandler.Type.BOTTOM_LEFT;
        } else if (f10 < f14) {
            if (f11 < f16) {
                return CropWindowMoveHandler.Type.TOP;
            }
            if (f11 < f17) {
                return CropWindowMoveHandler.Type.CENTER;
            }
            return CropWindowMoveHandler.Type.BOTTOM;
        } else if (f11 < f16) {
            return CropWindowMoveHandler.Type.TOP_RIGHT;
        } else {
            if (f11 < f17) {
                return CropWindowMoveHandler.Type.RIGHT;
            }
            return CropWindowMoveHandler.Type.BOTTOM_RIGHT;
        }
    }

    private CropWindowMoveHandler.Type i(float f10, float f11, float f12) {
        RectF rectF = this.f40867a;
        if (m(f10, f11, rectF.left, rectF.top, f12)) {
            return CropWindowMoveHandler.Type.TOP_LEFT;
        }
        RectF rectF2 = this.f40867a;
        if (m(f10, f11, rectF2.right, rectF2.top, f12)) {
            return CropWindowMoveHandler.Type.TOP_RIGHT;
        }
        RectF rectF3 = this.f40867a;
        if (m(f10, f11, rectF3.left, rectF3.bottom, f12)) {
            return CropWindowMoveHandler.Type.BOTTOM_LEFT;
        }
        RectF rectF4 = this.f40867a;
        if (m(f10, f11, rectF4.right, rectF4.bottom, f12)) {
            return CropWindowMoveHandler.Type.BOTTOM_RIGHT;
        }
        RectF rectF5 = this.f40867a;
        if (l(f10, f11, rectF5.left, rectF5.top, rectF5.right, rectF5.bottom) && a()) {
            return CropWindowMoveHandler.Type.CENTER;
        }
        RectF rectF6 = this.f40867a;
        if (n(f10, f11, rectF6.left, rectF6.right, rectF6.top, f12)) {
            return CropWindowMoveHandler.Type.TOP;
        }
        RectF rectF7 = this.f40867a;
        if (n(f10, f11, rectF7.left, rectF7.right, rectF7.bottom, f12)) {
            return CropWindowMoveHandler.Type.BOTTOM;
        }
        RectF rectF8 = this.f40867a;
        if (o(f10, f11, rectF8.left, rectF8.top, rectF8.bottom, f12)) {
            return CropWindowMoveHandler.Type.LEFT;
        }
        RectF rectF9 = this.f40867a;
        if (o(f10, f11, rectF9.right, rectF9.top, rectF9.bottom, f12)) {
            return CropWindowMoveHandler.Type.RIGHT;
        }
        RectF rectF10 = this.f40867a;
        if (l(f10, f11, rectF10.left, rectF10.top, rectF10.right, rectF10.bottom) && !a()) {
            return CropWindowMoveHandler.Type.CENTER;
        }
        return null;
    }

    private static boolean l(float f10, float f11, float f12, float f13, float f14, float f15) {
        if (f10 > f12 && f10 < f14 && f11 > f13 && f11 < f15) {
            return true;
        }
        return false;
    }

    private static boolean m(float f10, float f11, float f12, float f13, float f14) {
        if (Math.abs(f10 - f12) <= f14 && Math.abs(f11 - f13) <= f14) {
            return true;
        }
        return false;
    }

    private static boolean n(float f10, float f11, float f12, float f13, float f14, float f15) {
        if (f10 > f12 && f10 < f13 && Math.abs(f11 - f14) <= f15) {
            return true;
        }
        return false;
    }

    private static boolean o(float f10, float f11, float f12, float f13, float f14, float f15) {
        if (Math.abs(f10 - f12) <= f15 && f11 > f13 && f11 < f14) {
            return true;
        }
        return false;
    }

    public float b() {
        return Math.min(this.f40872f, this.f40876j / this.f40878l);
    }

    public float c() {
        return Math.min(this.f40871e, this.f40875i / this.f40877k);
    }

    public float d() {
        return Math.max(this.f40870d, this.f40874h / this.f40878l);
    }

    public float e() {
        return Math.max(this.f40869c, this.f40873g / this.f40877k);
    }

    public CropWindowMoveHandler f(float f10, float f11, float f12, CropImageView.CropShape cropShape) {
        CropWindowMoveHandler.Type i10;
        if (cropShape == CropImageView.CropShape.OVAL) {
            i10 = g(f10, f11);
        } else {
            i10 = i(f10, f11, f12);
        }
        if (i10 != null) {
            return new CropWindowMoveHandler(i10, this, f10, f11);
        }
        return null;
    }

    public RectF h() {
        this.f40868b.set(this.f40867a);
        return this.f40868b;
    }

    public float j() {
        return this.f40878l;
    }

    public float k() {
        return this.f40877k;
    }

    public void p(float f10, float f11, float f12, float f13) {
        this.f40871e = f10;
        this.f40872f = f11;
        this.f40877k = f12;
        this.f40878l = f13;
    }

    public void q(e eVar) {
        this.f40869c = eVar.f40864x;
        this.f40870d = eVar.f40865y;
        this.f40873g = eVar.f40866z;
        this.f40874h = eVar.A;
        this.f40875i = eVar.B;
        this.f40876j = eVar.C;
    }

    public void r(RectF rectF) {
        this.f40867a.set(rectF);
    }

    public boolean s() {
        if (this.f40867a.width() >= 100.0f && this.f40867a.height() >= 100.0f) {
            return true;
        }
        return false;
    }
}
