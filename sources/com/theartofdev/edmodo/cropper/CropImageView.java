package com.theartofdev.edmodo.cropper;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.theartofdev.edmodo.cropper.CropOverlayView;
import com.theartofdev.edmodo.cropper.a;
import com.theartofdev.edmodo.cropper.b;
import java.lang.ref.WeakReference;
import java.util.UUID;
/* loaded from: classes4.dex */
public class CropImageView extends FrameLayout {
    private float A;
    private float B;
    private RectF C;
    private int D;
    private boolean E;
    private Uri F;
    private WeakReference<com.theartofdev.edmodo.cropper.b> G;
    private WeakReference<com.theartofdev.edmodo.cropper.a> H;

    /* renamed from: a  reason: collision with root package name */
    private final ImageView f40712a;

    /* renamed from: b  reason: collision with root package name */
    private final CropOverlayView f40713b;

    /* renamed from: c  reason: collision with root package name */
    private final Matrix f40714c;

    /* renamed from: d  reason: collision with root package name */
    private final Matrix f40715d;

    /* renamed from: e  reason: collision with root package name */
    private final ProgressBar f40716e;

    /* renamed from: f  reason: collision with root package name */
    private final float[] f40717f;

    /* renamed from: g  reason: collision with root package name */
    private final float[] f40718g;

    /* renamed from: h  reason: collision with root package name */
    private com.theartofdev.edmodo.cropper.d f40719h;

    /* renamed from: i  reason: collision with root package name */
    private Bitmap f40720i;

    /* renamed from: j  reason: collision with root package name */
    private int f40721j;

    /* renamed from: k  reason: collision with root package name */
    private int f40722k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f40723l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f40724m;

    /* renamed from: n  reason: collision with root package name */
    private int f40725n;

    /* renamed from: o  reason: collision with root package name */
    private int f40726o;

    /* renamed from: p  reason: collision with root package name */
    private int f40727p;

    /* renamed from: q  reason: collision with root package name */
    private ScaleType f40728q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f40729r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f40730s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f40731t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f40732u;

    /* renamed from: v  reason: collision with root package name */
    private int f40733v;

    /* renamed from: w  reason: collision with root package name */
    private c f40734w;

    /* renamed from: x  reason: collision with root package name */
    private Uri f40735x;

    /* renamed from: y  reason: collision with root package name */
    private int f40736y;

    /* renamed from: z  reason: collision with root package name */
    private float f40737z;

    /* loaded from: classes4.dex */
    public enum CropShape {
        RECTANGLE,
        OVAL
    }

    /* loaded from: classes4.dex */
    public enum Guidelines {
        OFF,
        ON_TOUCH,
        ON
    }

    /* loaded from: classes4.dex */
    public enum RequestSizeOptions {
        NONE,
        SAMPLING,
        RESIZE_INSIDE,
        RESIZE_FIT,
        RESIZE_EXACT
    }

    /* loaded from: classes4.dex */
    public enum ScaleType {
        FIT_CENTER,
        CENTER,
        CENTER_CROP,
        CENTER_INSIDE
    }

    /* loaded from: classes4.dex */
    class a implements CropOverlayView.b {
        a() {
        }

        @Override // com.theartofdev.edmodo.cropper.CropOverlayView.b
        public void a(boolean z10) {
            CropImageView.this.k(z10, true);
            CropImageView.b(CropImageView.this);
            CropImageView.c(CropImageView.this);
        }
    }

    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Bitmap f40739a;

        /* renamed from: b  reason: collision with root package name */
        private final Uri f40740b;

        /* renamed from: c  reason: collision with root package name */
        private final Bitmap f40741c;

        /* renamed from: d  reason: collision with root package name */
        private final Uri f40742d;

        /* renamed from: e  reason: collision with root package name */
        private final Exception f40743e;

        /* renamed from: f  reason: collision with root package name */
        private final float[] f40744f;

        /* renamed from: g  reason: collision with root package name */
        private final Rect f40745g;

        /* renamed from: h  reason: collision with root package name */
        private final Rect f40746h;

        /* renamed from: i  reason: collision with root package name */
        private final int f40747i;

        /* renamed from: j  reason: collision with root package name */
        private final int f40748j;

        b(Bitmap bitmap, Uri uri, Bitmap bitmap2, Uri uri2, Exception exc, float[] fArr, Rect rect, Rect rect2, int i10, int i11) {
            this.f40739a = bitmap;
            this.f40740b = uri;
            this.f40741c = bitmap2;
            this.f40742d = uri2;
            this.f40743e = exc;
            this.f40744f = fArr;
            this.f40745g = rect;
            this.f40746h = rect2;
            this.f40747i = i10;
            this.f40748j = i11;
        }

        public Bitmap a() {
            return this.f40741c;
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a(CropImageView cropImageView, b bVar);
    }

    /* loaded from: classes4.dex */
    public interface d {
    }

    /* loaded from: classes4.dex */
    public interface e {
    }

    /* loaded from: classes4.dex */
    public interface f {
    }

    /* loaded from: classes4.dex */
    public interface g {
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Bundle bundleExtra;
        this.f40714c = new Matrix();
        this.f40715d = new Matrix();
        this.f40717f = new float[8];
        this.f40718g = new float[8];
        this.f40729r = false;
        this.f40730s = true;
        this.f40731t = true;
        this.f40732u = true;
        this.f40736y = 1;
        this.f40737z = 1.0f;
        com.theartofdev.edmodo.cropper.e eVar = null;
        Intent intent = context instanceof Activity ? ((Activity) context).getIntent() : null;
        if (intent != null && (bundleExtra = intent.getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE")) != null) {
            eVar = (com.theartofdev.edmodo.cropper.e) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
        }
        if (eVar == null) {
            eVar = new com.theartofdev.edmodo.cropper.e();
            if (attributeSet != null) {
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CropImageView, 0, 0);
                try {
                    int i10 = R$styleable.CropImageView_cropFixAspectRatio;
                    eVar.f40852l = obtainStyledAttributes.getBoolean(i10, eVar.f40852l);
                    int i11 = R$styleable.CropImageView_cropAspectRatioX;
                    eVar.f40853m = obtainStyledAttributes.getInteger(i11, eVar.f40853m);
                    eVar.f40854n = obtainStyledAttributes.getInteger(R$styleable.CropImageView_cropAspectRatioY, eVar.f40854n);
                    eVar.f40845e = ScaleType.values()[obtainStyledAttributes.getInt(R$styleable.CropImageView_cropScaleType, eVar.f40845e.ordinal())];
                    eVar.f40848h = obtainStyledAttributes.getBoolean(R$styleable.CropImageView_cropAutoZoomEnabled, eVar.f40848h);
                    eVar.f40849i = obtainStyledAttributes.getBoolean(R$styleable.CropImageView_cropMultiTouchEnabled, eVar.f40849i);
                    eVar.f40850j = obtainStyledAttributes.getInteger(R$styleable.CropImageView_cropMaxZoom, eVar.f40850j);
                    eVar.f40841a = CropShape.values()[obtainStyledAttributes.getInt(R$styleable.CropImageView_cropShape, eVar.f40841a.ordinal())];
                    eVar.f40844d = Guidelines.values()[obtainStyledAttributes.getInt(R$styleable.CropImageView_cropGuidelines, eVar.f40844d.ordinal())];
                    eVar.f40842b = obtainStyledAttributes.getDimension(R$styleable.CropImageView_cropSnapRadius, eVar.f40842b);
                    eVar.f40843c = obtainStyledAttributes.getDimension(R$styleable.CropImageView_cropTouchRadius, eVar.f40843c);
                    eVar.f40851k = obtainStyledAttributes.getFloat(R$styleable.CropImageView_cropInitialCropWindowPaddingRatio, eVar.f40851k);
                    eVar.f40855o = obtainStyledAttributes.getDimension(R$styleable.CropImageView_cropBorderLineThickness, eVar.f40855o);
                    eVar.f40856p = obtainStyledAttributes.getInteger(R$styleable.CropImageView_cropBorderLineColor, eVar.f40856p);
                    int i12 = R$styleable.CropImageView_cropBorderCornerThickness;
                    eVar.f40857q = obtainStyledAttributes.getDimension(i12, eVar.f40857q);
                    eVar.f40858r = obtainStyledAttributes.getDimension(R$styleable.CropImageView_cropBorderCornerOffset, eVar.f40858r);
                    eVar.f40859s = obtainStyledAttributes.getDimension(R$styleable.CropImageView_cropBorderCornerLength, eVar.f40859s);
                    eVar.f40860t = obtainStyledAttributes.getInteger(R$styleable.CropImageView_cropBorderCornerColor, eVar.f40860t);
                    eVar.f40861u = obtainStyledAttributes.getDimension(R$styleable.CropImageView_cropGuidelinesThickness, eVar.f40861u);
                    eVar.f40862v = obtainStyledAttributes.getInteger(R$styleable.CropImageView_cropGuidelinesColor, eVar.f40862v);
                    eVar.f40863w = obtainStyledAttributes.getInteger(R$styleable.CropImageView_cropBackgroundColor, eVar.f40863w);
                    eVar.f40846f = obtainStyledAttributes.getBoolean(R$styleable.CropImageView_cropShowCropOverlay, this.f40730s);
                    eVar.f40847g = obtainStyledAttributes.getBoolean(R$styleable.CropImageView_cropShowProgressBar, this.f40731t);
                    eVar.f40857q = obtainStyledAttributes.getDimension(i12, eVar.f40857q);
                    eVar.f40864x = (int) obtainStyledAttributes.getDimension(R$styleable.CropImageView_cropMinCropWindowWidth, eVar.f40864x);
                    eVar.f40865y = (int) obtainStyledAttributes.getDimension(R$styleable.CropImageView_cropMinCropWindowHeight, eVar.f40865y);
                    eVar.f40866z = (int) obtainStyledAttributes.getFloat(R$styleable.CropImageView_cropMinCropResultWidthPX, eVar.f40866z);
                    eVar.A = (int) obtainStyledAttributes.getFloat(R$styleable.CropImageView_cropMinCropResultHeightPX, eVar.A);
                    eVar.B = (int) obtainStyledAttributes.getFloat(R$styleable.CropImageView_cropMaxCropResultWidthPX, eVar.B);
                    eVar.C = (int) obtainStyledAttributes.getFloat(R$styleable.CropImageView_cropMaxCropResultHeightPX, eVar.C);
                    int i13 = R$styleable.CropImageView_cropFlipHorizontally;
                    eVar.S = obtainStyledAttributes.getBoolean(i13, eVar.S);
                    eVar.T = obtainStyledAttributes.getBoolean(i13, eVar.T);
                    this.f40729r = obtainStyledAttributes.getBoolean(R$styleable.CropImageView_cropSaveBitmapToInstanceState, this.f40729r);
                    if (obtainStyledAttributes.hasValue(i11) && obtainStyledAttributes.hasValue(i11) && !obtainStyledAttributes.hasValue(i10)) {
                        eVar.f40852l = true;
                    }
                } finally {
                    obtainStyledAttributes.recycle();
                }
            }
        }
        eVar.a();
        this.f40728q = eVar.f40845e;
        this.f40732u = eVar.f40848h;
        this.f40733v = eVar.f40850j;
        this.f40730s = eVar.f40846f;
        this.f40731t = eVar.f40847g;
        this.f40723l = eVar.S;
        this.f40724m = eVar.T;
        View inflate = LayoutInflater.from(context).inflate(R$layout.crop_image_view, (ViewGroup) this, true);
        ImageView imageView = (ImageView) inflate.findViewById(R$id.ImageView_image);
        this.f40712a = imageView;
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        CropOverlayView cropOverlayView = (CropOverlayView) inflate.findViewById(R$id.CropOverlayView);
        this.f40713b = cropOverlayView;
        cropOverlayView.setCropWindowChangeListener(new a());
        cropOverlayView.setInitialAttributeValues(eVar);
        this.f40716e = (ProgressBar) inflate.findViewById(R$id.CropProgressBar);
        r();
    }

    static /* synthetic */ e b(CropImageView cropImageView) {
        cropImageView.getClass();
        return null;
    }

    static /* synthetic */ d c(CropImageView cropImageView) {
        cropImageView.getClass();
        return null;
    }

    private void d(float f10, float f11, boolean z10, boolean z11) {
        float f12;
        float f13;
        float max;
        if (this.f40720i != null) {
            float f14 = 0.0f;
            if (f10 > 0.0f && f11 > 0.0f) {
                this.f40714c.invert(this.f40715d);
                RectF cropWindowRect = this.f40713b.getCropWindowRect();
                this.f40715d.mapRect(cropWindowRect);
                this.f40714c.reset();
                this.f40714c.postTranslate((f10 - this.f40720i.getWidth()) / 2.0f, (f11 - this.f40720i.getHeight()) / 2.0f);
                l();
                int i10 = this.f40722k;
                if (i10 > 0) {
                    this.f40714c.postRotate(i10, com.theartofdev.edmodo.cropper.c.q(this.f40717f), com.theartofdev.edmodo.cropper.c.r(this.f40717f));
                    l();
                }
                float min = Math.min(f10 / com.theartofdev.edmodo.cropper.c.x(this.f40717f), f11 / com.theartofdev.edmodo.cropper.c.t(this.f40717f));
                ScaleType scaleType = this.f40728q;
                if (scaleType == ScaleType.FIT_CENTER || ((scaleType == ScaleType.CENTER_INSIDE && min < 1.0f) || (min > 1.0f && this.f40732u))) {
                    this.f40714c.postScale(min, min, com.theartofdev.edmodo.cropper.c.q(this.f40717f), com.theartofdev.edmodo.cropper.c.r(this.f40717f));
                    l();
                }
                if (this.f40723l) {
                    f12 = -this.f40737z;
                } else {
                    f12 = this.f40737z;
                }
                if (this.f40724m) {
                    f13 = -this.f40737z;
                } else {
                    f13 = this.f40737z;
                }
                this.f40714c.postScale(f12, f13, com.theartofdev.edmodo.cropper.c.q(this.f40717f), com.theartofdev.edmodo.cropper.c.r(this.f40717f));
                l();
                this.f40714c.mapRect(cropWindowRect);
                if (z10) {
                    if (f10 > com.theartofdev.edmodo.cropper.c.x(this.f40717f)) {
                        max = 0.0f;
                    } else {
                        max = Math.max(Math.min((f10 / 2.0f) - cropWindowRect.centerX(), -com.theartofdev.edmodo.cropper.c.u(this.f40717f)), getWidth() - com.theartofdev.edmodo.cropper.c.v(this.f40717f)) / f12;
                    }
                    this.A = max;
                    if (f11 <= com.theartofdev.edmodo.cropper.c.t(this.f40717f)) {
                        f14 = Math.max(Math.min((f11 / 2.0f) - cropWindowRect.centerY(), -com.theartofdev.edmodo.cropper.c.w(this.f40717f)), getHeight() - com.theartofdev.edmodo.cropper.c.p(this.f40717f)) / f13;
                    }
                    this.B = f14;
                } else {
                    this.A = Math.min(Math.max(this.A * f12, -cropWindowRect.left), (-cropWindowRect.right) + f10) / f12;
                    this.B = Math.min(Math.max(this.B * f13, -cropWindowRect.top), (-cropWindowRect.bottom) + f11) / f13;
                }
                this.f40714c.postTranslate(this.A * f12, this.B * f13);
                cropWindowRect.offset(this.A * f12, this.B * f13);
                this.f40713b.setCropWindowRect(cropWindowRect);
                l();
                this.f40713b.invalidate();
                if (z11) {
                    this.f40719h.a(this.f40717f, this.f40714c);
                    this.f40712a.startAnimation(this.f40719h);
                } else {
                    this.f40712a.setImageMatrix(this.f40714c);
                }
                t(false);
            }
        }
    }

    private void e() {
        Bitmap bitmap = this.f40720i;
        if (bitmap != null && (this.f40727p > 0 || this.f40735x != null)) {
            bitmap.recycle();
        }
        this.f40720i = null;
        this.f40727p = 0;
        this.f40735x = null;
        this.f40736y = 1;
        this.f40722k = 0;
        this.f40737z = 1.0f;
        this.A = 0.0f;
        this.B = 0.0f;
        this.f40714c.reset();
        this.F = null;
        this.f40712a.setImageBitmap(null);
        q();
    }

    private static int j(int i10, int i11, int i12) {
        if (i10 != 1073741824) {
            if (i10 == Integer.MIN_VALUE) {
                return Math.min(i12, i11);
            }
            return i12;
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void k(boolean r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.theartofdev.edmodo.cropper.CropImageView.k(boolean, boolean):void");
    }

    private void l() {
        float[] fArr = this.f40717f;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = this.f40720i.getWidth();
        float[] fArr2 = this.f40717f;
        fArr2[3] = 0.0f;
        fArr2[4] = this.f40720i.getWidth();
        this.f40717f[5] = this.f40720i.getHeight();
        float[] fArr3 = this.f40717f;
        fArr3[6] = 0.0f;
        fArr3[7] = this.f40720i.getHeight();
        this.f40714c.mapPoints(this.f40717f);
        float[] fArr4 = this.f40718g;
        fArr4[0] = 0.0f;
        fArr4[1] = 0.0f;
        fArr4[2] = 100.0f;
        fArr4[3] = 0.0f;
        fArr4[4] = 100.0f;
        fArr4[5] = 100.0f;
        fArr4[6] = 0.0f;
        fArr4[7] = 100.0f;
        this.f40714c.mapPoints(fArr4);
    }

    private void p(Bitmap bitmap, int i10, Uri uri, int i11, int i12) {
        Bitmap bitmap2 = this.f40720i;
        if (bitmap2 == null || !bitmap2.equals(bitmap)) {
            this.f40712a.clearAnimation();
            e();
            this.f40720i = bitmap;
            this.f40712a.setImageBitmap(bitmap);
            this.f40735x = uri;
            this.f40727p = i10;
            this.f40736y = i11;
            this.f40722k = i12;
            d(getWidth(), getHeight(), true, false);
            CropOverlayView cropOverlayView = this.f40713b;
            if (cropOverlayView != null) {
                cropOverlayView.r();
                q();
            }
        }
    }

    private void q() {
        int i10;
        CropOverlayView cropOverlayView = this.f40713b;
        if (cropOverlayView != null) {
            if (this.f40730s && this.f40720i != null) {
                i10 = 0;
            } else {
                i10 = 4;
            }
            cropOverlayView.setVisibility(i10);
        }
    }

    private void r() {
        boolean z10;
        int i10 = 0;
        if (this.f40731t && ((this.f40720i == null && this.G != null) || this.H != null)) {
            z10 = true;
        } else {
            z10 = false;
        }
        ProgressBar progressBar = this.f40716e;
        if (!z10) {
            i10 = 4;
        }
        progressBar.setVisibility(i10);
    }

    private void t(boolean z10) {
        float[] fArr;
        if (this.f40720i != null && !z10) {
            this.f40713b.t(getWidth(), getHeight(), (this.f40736y * 100.0f) / com.theartofdev.edmodo.cropper.c.x(this.f40718g), (this.f40736y * 100.0f) / com.theartofdev.edmodo.cropper.c.t(this.f40718g));
        }
        CropOverlayView cropOverlayView = this.f40713b;
        if (z10) {
            fArr = null;
        } else {
            fArr = this.f40717f;
        }
        cropOverlayView.s(fArr, getWidth(), getHeight());
    }

    public void f() {
        this.f40723l = !this.f40723l;
        d(getWidth(), getHeight(), true, false);
    }

    public Bitmap g(int i10, int i11, RequestSizeOptions requestSizeOptions) {
        int i12;
        int i13;
        Bitmap bitmap;
        if (this.f40720i != null) {
            this.f40712a.clearAnimation();
            RequestSizeOptions requestSizeOptions2 = RequestSizeOptions.NONE;
            int i14 = 0;
            if (requestSizeOptions != requestSizeOptions2) {
                i12 = i10;
            } else {
                i12 = 0;
            }
            if (requestSizeOptions != requestSizeOptions2) {
                i14 = i11;
            }
            if (this.f40735x != null && (this.f40736y > 1 || requestSizeOptions == RequestSizeOptions.SAMPLING)) {
                i13 = i12;
                bitmap = com.theartofdev.edmodo.cropper.c.d(getContext(), this.f40735x, getCropPoints(), this.f40722k, this.f40720i.getWidth() * this.f40736y, this.f40720i.getHeight() * this.f40736y, this.f40713b.m(), this.f40713b.getAspectRatioX(), this.f40713b.getAspectRatioY(), i12, i14, this.f40723l, this.f40724m).f40826a;
            } else {
                i13 = i12;
                bitmap = com.theartofdev.edmodo.cropper.c.g(this.f40720i, getCropPoints(), this.f40722k, this.f40713b.m(), this.f40713b.getAspectRatioX(), this.f40713b.getAspectRatioY(), this.f40723l, this.f40724m).f40826a;
            }
            return com.theartofdev.edmodo.cropper.c.y(bitmap, i13, i14, requestSizeOptions);
        }
        return null;
    }

    public Pair<Integer, Integer> getAspectRatio() {
        return new Pair<>(Integer.valueOf(this.f40713b.getAspectRatioX()), Integer.valueOf(this.f40713b.getAspectRatioY()));
    }

    public float[] getCropPoints() {
        RectF cropWindowRect = this.f40713b.getCropWindowRect();
        float[] fArr = new float[8];
        float f10 = cropWindowRect.left;
        fArr[0] = f10;
        float f11 = cropWindowRect.top;
        fArr[1] = f11;
        float f12 = cropWindowRect.right;
        fArr[2] = f12;
        fArr[3] = f11;
        fArr[4] = f12;
        float f13 = cropWindowRect.bottom;
        fArr[5] = f13;
        fArr[6] = f10;
        fArr[7] = f13;
        this.f40714c.invert(this.f40715d);
        this.f40715d.mapPoints(fArr);
        for (int i10 = 0; i10 < 8; i10++) {
            fArr[i10] = fArr[i10] * this.f40736y;
        }
        return fArr;
    }

    public Rect getCropRect() {
        int i10 = this.f40736y;
        Bitmap bitmap = this.f40720i;
        if (bitmap == null) {
            return null;
        }
        return com.theartofdev.edmodo.cropper.c.s(getCropPoints(), bitmap.getWidth() * i10, i10 * bitmap.getHeight(), this.f40713b.m(), this.f40713b.getAspectRatioX(), this.f40713b.getAspectRatioY());
    }

    public CropShape getCropShape() {
        return this.f40713b.getCropShape();
    }

    public RectF getCropWindowRect() {
        CropOverlayView cropOverlayView = this.f40713b;
        if (cropOverlayView == null) {
            return null;
        }
        return cropOverlayView.getCropWindowRect();
    }

    public Bitmap getCroppedImage() {
        return g(0, 0, RequestSizeOptions.NONE);
    }

    public void getCroppedImageAsync() {
        i(0, 0, RequestSizeOptions.NONE);
    }

    public Guidelines getGuidelines() {
        return this.f40713b.getGuidelines();
    }

    public int getImageResource() {
        return this.f40727p;
    }

    public Uri getImageUri() {
        return this.f40735x;
    }

    public int getMaxZoom() {
        return this.f40733v;
    }

    public int getRotatedDegrees() {
        return this.f40722k;
    }

    public ScaleType getScaleType() {
        return this.f40728q;
    }

    public Rect getWholeImageRect() {
        int i10 = this.f40736y;
        Bitmap bitmap = this.f40720i;
        if (bitmap == null) {
            return null;
        }
        return new Rect(0, 0, bitmap.getWidth() * i10, bitmap.getHeight() * i10);
    }

    public void h(int i10, int i11) {
        i(i10, i11, RequestSizeOptions.RESIZE_INSIDE);
    }

    public void i(int i10, int i11, RequestSizeOptions requestSizeOptions) {
        if (this.f40734w != null) {
            s(i10, i11, requestSizeOptions, null, null, 0);
            return;
        }
        throw new IllegalArgumentException("mOnCropImageCompleteListener is not set");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(a.C0455a c0455a) {
        this.H = null;
        r();
        c cVar = this.f40734w;
        if (cVar != null) {
            cVar.a(this, new b(this.f40720i, this.f40735x, c0455a.f40804a, c0455a.f40805b, c0455a.f40806c, getCropPoints(), getCropRect(), getWholeImageRect(), getRotatedDegrees(), c0455a.f40808e));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(b.a aVar) {
        this.G = null;
        r();
        if (aVar.f40818e == null) {
            int i10 = aVar.f40817d;
            this.f40721j = i10;
            p(aVar.f40815b, 0, aVar.f40814a, aVar.f40816c, i10);
        }
    }

    public void o(int i10) {
        int i11;
        boolean z10;
        float width;
        float height;
        if (this.f40720i != null) {
            if (i10 < 0) {
                i11 = (i10 % 360) + 360;
            } else {
                i11 = i10 % 360;
            }
            if (!this.f40713b.m() && ((i11 > 45 && i11 < 135) || (i11 > 215 && i11 < 305))) {
                z10 = true;
            } else {
                z10 = false;
            }
            RectF rectF = com.theartofdev.edmodo.cropper.c.f40821c;
            rectF.set(this.f40713b.getCropWindowRect());
            if (z10) {
                width = rectF.height();
            } else {
                width = rectF.width();
            }
            float f10 = width / 2.0f;
            if (z10) {
                height = rectF.width();
            } else {
                height = rectF.height();
            }
            float f11 = height / 2.0f;
            if (z10) {
                boolean z11 = this.f40723l;
                this.f40723l = this.f40724m;
                this.f40724m = z11;
            }
            this.f40714c.invert(this.f40715d);
            float[] fArr = com.theartofdev.edmodo.cropper.c.f40822d;
            fArr[0] = rectF.centerX();
            fArr[1] = rectF.centerY();
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 1.0f;
            fArr[5] = 0.0f;
            this.f40715d.mapPoints(fArr);
            this.f40722k = (this.f40722k + i11) % 360;
            d(getWidth(), getHeight(), true, false);
            Matrix matrix = this.f40714c;
            float[] fArr2 = com.theartofdev.edmodo.cropper.c.f40823e;
            matrix.mapPoints(fArr2, fArr);
            float sqrt = (float) (this.f40737z / Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d)));
            this.f40737z = sqrt;
            this.f40737z = Math.max(sqrt, 1.0f);
            d(getWidth(), getHeight(), true, false);
            this.f40714c.mapPoints(fArr2, fArr);
            double sqrt2 = Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d));
            float f12 = (float) (f10 * sqrt2);
            float f13 = (float) (f11 * sqrt2);
            float f14 = fArr2[0];
            float f15 = fArr2[1];
            rectF.set(f14 - f12, f15 - f13, f14 + f12, f15 + f13);
            this.f40713b.r();
            this.f40713b.setCropWindowRect(rectF);
            d(getWidth(), getHeight(), true, false);
            k(false, false);
            this.f40713b.i();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f40725n > 0 && this.f40726o > 0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.width = this.f40725n;
            layoutParams.height = this.f40726o;
            setLayoutParams(layoutParams);
            if (this.f40720i != null) {
                float f10 = i12 - i10;
                float f11 = i13 - i11;
                d(f10, f11, true, false);
                if (this.C != null) {
                    int i14 = this.D;
                    if (i14 != this.f40721j) {
                        this.f40722k = i14;
                        d(f10, f11, true, false);
                    }
                    this.f40714c.mapRect(this.C);
                    this.f40713b.setCropWindowRect(this.C);
                    k(false, false);
                    this.f40713b.i();
                    this.C = null;
                    return;
                } else if (this.E) {
                    this.E = false;
                    k(false, false);
                    return;
                } else {
                    return;
                }
            }
            t(true);
            return;
        }
        t(true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        double d10;
        double d11;
        int width;
        int i12;
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        Bitmap bitmap = this.f40720i;
        if (bitmap != null) {
            if (size2 == 0) {
                size2 = bitmap.getHeight();
            }
            if (size < this.f40720i.getWidth()) {
                d10 = size / this.f40720i.getWidth();
            } else {
                d10 = Double.POSITIVE_INFINITY;
            }
            if (size2 < this.f40720i.getHeight()) {
                d11 = size2 / this.f40720i.getHeight();
            } else {
                d11 = Double.POSITIVE_INFINITY;
            }
            if (d10 == Double.POSITIVE_INFINITY && d11 == Double.POSITIVE_INFINITY) {
                width = this.f40720i.getWidth();
                i12 = this.f40720i.getHeight();
            } else if (d10 <= d11) {
                i12 = (int) (this.f40720i.getHeight() * d10);
                width = size;
            } else {
                width = (int) (this.f40720i.getWidth() * d11);
                i12 = size2;
            }
            int j10 = j(mode, size, width);
            int j11 = j(mode2, size2, i12);
            this.f40725n = j10;
            this.f40726o = j11;
            setMeasuredDimension(j10, j11);
            return;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Bitmap bitmap;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            if (this.G == null && this.f40735x == null && this.f40720i == null && this.f40727p == 0) {
                Uri uri = (Uri) bundle.getParcelable("LOADED_IMAGE_URI");
                if (uri != null) {
                    String string = bundle.getString("LOADED_IMAGE_STATE_BITMAP_KEY");
                    if (string != null) {
                        Pair<String, WeakReference<Bitmap>> pair = com.theartofdev.edmodo.cropper.c.f40825g;
                        if (pair != null && ((String) pair.first).equals(string)) {
                            bitmap = (Bitmap) ((WeakReference) com.theartofdev.edmodo.cropper.c.f40825g.second).get();
                        } else {
                            bitmap = null;
                        }
                        com.theartofdev.edmodo.cropper.c.f40825g = null;
                        if (bitmap != null && !bitmap.isRecycled()) {
                            p(bitmap, 0, uri, bundle.getInt("LOADED_SAMPLE_SIZE"), 0);
                        }
                    }
                    if (this.f40735x == null) {
                        setImageUriAsync(uri);
                    }
                } else {
                    int i10 = bundle.getInt("LOADED_IMAGE_RESOURCE");
                    if (i10 > 0) {
                        setImageResource(i10);
                    } else {
                        Uri uri2 = (Uri) bundle.getParcelable("LOADING_IMAGE_URI");
                        if (uri2 != null) {
                            setImageUriAsync(uri2);
                        }
                    }
                }
                int i11 = bundle.getInt("DEGREES_ROTATED");
                this.D = i11;
                this.f40722k = i11;
                Rect rect = (Rect) bundle.getParcelable("INITIAL_CROP_RECT");
                if (rect != null && (rect.width() > 0 || rect.height() > 0)) {
                    this.f40713b.setInitialCropWindowRect(rect);
                }
                RectF rectF = (RectF) bundle.getParcelable("CROP_WINDOW_RECT");
                if (rectF != null && (rectF.width() > 0.0f || rectF.height() > 0.0f)) {
                    this.C = rectF;
                }
                this.f40713b.setCropShape(CropShape.valueOf(bundle.getString("CROP_SHAPE")));
                this.f40732u = bundle.getBoolean("CROP_AUTO_ZOOM_ENABLED");
                this.f40733v = bundle.getInt("CROP_MAX_ZOOM");
                this.f40723l = bundle.getBoolean("CROP_FLIP_HORIZONTALLY");
                this.f40724m = bundle.getBoolean("CROP_FLIP_VERTICALLY");
            }
            super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        com.theartofdev.edmodo.cropper.b bVar;
        if (this.f40735x == null && this.f40720i == null && this.f40727p < 1) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        Uri uri = this.f40735x;
        if (this.f40729r && uri == null && this.f40727p < 1) {
            uri = com.theartofdev.edmodo.cropper.c.D(getContext(), this.f40720i, this.F);
            this.F = uri;
        }
        if (uri != null && this.f40720i != null) {
            String uuid = UUID.randomUUID().toString();
            com.theartofdev.edmodo.cropper.c.f40825g = new Pair<>(uuid, new WeakReference(this.f40720i));
            bundle.putString("LOADED_IMAGE_STATE_BITMAP_KEY", uuid);
        }
        WeakReference<com.theartofdev.edmodo.cropper.b> weakReference = this.G;
        if (weakReference != null && (bVar = weakReference.get()) != null) {
            bundle.putParcelable("LOADING_IMAGE_URI", bVar.b());
        }
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putParcelable("LOADED_IMAGE_URI", uri);
        bundle.putInt("LOADED_IMAGE_RESOURCE", this.f40727p);
        bundle.putInt("LOADED_SAMPLE_SIZE", this.f40736y);
        bundle.putInt("DEGREES_ROTATED", this.f40722k);
        bundle.putParcelable("INITIAL_CROP_RECT", this.f40713b.getInitialCropWindowRect());
        RectF rectF = com.theartofdev.edmodo.cropper.c.f40821c;
        rectF.set(this.f40713b.getCropWindowRect());
        this.f40714c.invert(this.f40715d);
        this.f40715d.mapRect(rectF);
        bundle.putParcelable("CROP_WINDOW_RECT", rectF);
        bundle.putString("CROP_SHAPE", this.f40713b.getCropShape().name());
        bundle.putBoolean("CROP_AUTO_ZOOM_ENABLED", this.f40732u);
        bundle.putInt("CROP_MAX_ZOOM", this.f40733v);
        bundle.putBoolean("CROP_FLIP_HORIZONTALLY", this.f40723l);
        bundle.putBoolean("CROP_FLIP_VERTICALLY", this.f40724m);
        return bundle;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        boolean z10;
        super.onSizeChanged(i10, i11, i12, i13);
        if (i12 > 0 && i13 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.E = z10;
    }

    public void s(int i10, int i11, RequestSizeOptions requestSizeOptions, Uri uri, Bitmap.CompressFormat compressFormat, int i12) {
        com.theartofdev.edmodo.cropper.a aVar;
        int i13;
        int i14;
        CropImageView cropImageView;
        Bitmap bitmap = this.f40720i;
        if (bitmap != null) {
            this.f40712a.clearAnimation();
            WeakReference<com.theartofdev.edmodo.cropper.a> weakReference = this.H;
            if (weakReference != null) {
                aVar = weakReference.get();
            } else {
                aVar = null;
            }
            if (aVar != null) {
                aVar.cancel(true);
            }
            RequestSizeOptions requestSizeOptions2 = RequestSizeOptions.NONE;
            if (requestSizeOptions != requestSizeOptions2) {
                i13 = i10;
            } else {
                i13 = 0;
            }
            if (requestSizeOptions != requestSizeOptions2) {
                i14 = i11;
            } else {
                i14 = 0;
            }
            int width = bitmap.getWidth() * this.f40736y;
            int height = bitmap.getHeight();
            int i15 = this.f40736y;
            int i16 = height * i15;
            if (this.f40735x != null && (i15 > 1 || requestSizeOptions == RequestSizeOptions.SAMPLING)) {
                this.H = new WeakReference<>(new com.theartofdev.edmodo.cropper.a(this, this.f40735x, getCropPoints(), this.f40722k, width, i16, this.f40713b.m(), this.f40713b.getAspectRatioX(), this.f40713b.getAspectRatioY(), i13, i14, this.f40723l, this.f40724m, requestSizeOptions, uri, compressFormat, i12));
                cropImageView = this;
            } else {
                cropImageView = this;
                cropImageView.H = new WeakReference<>(new com.theartofdev.edmodo.cropper.a(this, bitmap, getCropPoints(), this.f40722k, this.f40713b.m(), this.f40713b.getAspectRatioX(), this.f40713b.getAspectRatioY(), i13, i14, this.f40723l, this.f40724m, requestSizeOptions, uri, compressFormat, i12));
            }
            cropImageView.H.get().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            r();
        }
    }

    public void setAutoZoomEnabled(boolean z10) {
        if (this.f40732u != z10) {
            this.f40732u = z10;
            k(false, false);
            this.f40713b.invalidate();
        }
    }

    public void setCropRect(Rect rect) {
        this.f40713b.setInitialCropWindowRect(rect);
    }

    public void setCropShape(CropShape cropShape) {
        this.f40713b.setCropShape(cropShape);
    }

    public void setFixedAspectRatio(boolean z10) {
        this.f40713b.setFixedAspectRatio(z10);
    }

    public void setFlippedHorizontally(boolean z10) {
        if (this.f40723l != z10) {
            this.f40723l = z10;
            d(getWidth(), getHeight(), true, false);
        }
    }

    public void setFlippedVertically(boolean z10) {
        if (this.f40724m != z10) {
            this.f40724m = z10;
            d(getWidth(), getHeight(), true, false);
        }
    }

    public void setGuidelines(Guidelines guidelines) {
        this.f40713b.setGuidelines(guidelines);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.f40713b.setInitialCropWindowRect(null);
        p(bitmap, 0, null, 1, 0);
    }

    public void setImageResource(int i10) {
        if (i10 != 0) {
            this.f40713b.setInitialCropWindowRect(null);
            p(BitmapFactory.decodeResource(getResources(), i10), i10, null, 1, 0);
        }
    }

    public void setImageUriAsync(Uri uri) {
        com.theartofdev.edmodo.cropper.b bVar;
        if (uri != null) {
            WeakReference<com.theartofdev.edmodo.cropper.b> weakReference = this.G;
            if (weakReference != null) {
                bVar = weakReference.get();
            } else {
                bVar = null;
            }
            if (bVar != null) {
                bVar.cancel(true);
            }
            e();
            this.C = null;
            this.D = 0;
            this.f40713b.setInitialCropWindowRect(null);
            WeakReference<com.theartofdev.edmodo.cropper.b> weakReference2 = new WeakReference<>(new com.theartofdev.edmodo.cropper.b(this, uri));
            this.G = weakReference2;
            weakReference2.get().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            r();
        }
    }

    public void setMaxZoom(int i10) {
        if (this.f40733v != i10 && i10 > 0) {
            this.f40733v = i10;
            k(false, false);
            this.f40713b.invalidate();
        }
    }

    public void setMultiTouchEnabled(boolean z10) {
        if (this.f40713b.u(z10)) {
            k(false, false);
            this.f40713b.invalidate();
        }
    }

    public void setOnCropImageCompleteListener(c cVar) {
        this.f40734w = cVar;
    }

    public void setRotatedDegrees(int i10) {
        int i11 = this.f40722k;
        if (i11 != i10) {
            o(i10 - i11);
        }
    }

    public void setSaveBitmapToInstanceState(boolean z10) {
        this.f40729r = z10;
    }

    public void setScaleType(ScaleType scaleType) {
        if (scaleType != this.f40728q) {
            this.f40728q = scaleType;
            this.f40737z = 1.0f;
            this.B = 0.0f;
            this.A = 0.0f;
            this.f40713b.r();
            requestLayout();
        }
    }

    public void setShowCropOverlay(boolean z10) {
        if (this.f40730s != z10) {
            this.f40730s = z10;
            q();
        }
    }

    public void setShowProgressBar(boolean z10) {
        if (this.f40731t != z10) {
            this.f40731t = z10;
            r();
        }
    }

    public void setSnapRadius(float f10) {
        if (f10 >= 0.0f) {
            this.f40713b.setSnapRadius(f10);
        }
    }

    public void setOnCropWindowChangedListener(f fVar) {
    }

    public void setOnSetCropOverlayMovedListener(d dVar) {
    }

    public void setOnSetCropOverlayReleasedListener(e eVar) {
    }

    public void setOnSetImageUriCompleteListener(g gVar) {
    }
}
