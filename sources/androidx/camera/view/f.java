package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import androidx.camera.core.n1;
import androidx.camera.core.t2;
import androidx.camera.view.PreviewView;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PreviewTransformation.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: i  reason: collision with root package name */
    private static final PreviewView.ScaleType f3526i = PreviewView.ScaleType.FILL_CENTER;

    /* renamed from: a  reason: collision with root package name */
    private Size f3527a;

    /* renamed from: b  reason: collision with root package name */
    private Rect f3528b;

    /* renamed from: c  reason: collision with root package name */
    private int f3529c;

    /* renamed from: d  reason: collision with root package name */
    private Matrix f3530d;

    /* renamed from: e  reason: collision with root package name */
    private int f3531e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f3532f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f3533g;

    /* renamed from: h  reason: collision with root package name */
    private PreviewView.ScaleType f3534h = f3526i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewTransformation.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3535a;

        static {
            int[] iArr = new int[PreviewView.ScaleType.values().length];
            f3535a = iArr;
            try {
                iArr[PreviewView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3535a[PreviewView.ScaleType.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3535a[PreviewView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3535a[PreviewView.ScaleType.FILL_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3535a[PreviewView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3535a[PreviewView.ScaleType.FILL_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private static RectF b(RectF rectF, float f10) {
        float f11 = f10 + f10;
        return new RectF(f11 - rectF.right, rectF.top, f11 - rectF.left, rectF.bottom);
    }

    private int e() {
        if (!this.f3533g) {
            return this.f3529c;
        }
        return -y.b.b(this.f3531e);
    }

    private Size f() {
        if (y.m.i(this.f3529c)) {
            return new Size(this.f3528b.height(), this.f3528b.width());
        }
        return new Size(this.f3528b.width(), this.f3528b.height());
    }

    private RectF l(Size size, int i10) {
        androidx.core.util.i.i(m());
        Matrix j10 = j(size, i10);
        RectF rectF = new RectF(0.0f, 0.0f, this.f3527a.getWidth(), this.f3527a.getHeight());
        j10.mapRect(rectF);
        return rectF;
    }

    private boolean m() {
        boolean z10;
        if (this.f3533g && this.f3531e == -1) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (this.f3528b == null || this.f3527a == null || !z10) {
            return false;
        }
        return true;
    }

    private static void p(Matrix matrix, RectF rectF, RectF rectF2, PreviewView.ScaleType scaleType) {
        Matrix.ScaleToFit scaleToFit;
        boolean z10;
        switch (a.f3535a[scaleType.ordinal()]) {
            case 1:
            case 2:
                scaleToFit = Matrix.ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                scaleToFit = Matrix.ScaleToFit.END;
                break;
            case 5:
            case 6:
                scaleToFit = Matrix.ScaleToFit.START;
                break;
            default:
                n1.c("PreviewTransform", "Unexpected crop rect: " + scaleType);
                scaleToFit = Matrix.ScaleToFit.FILL;
                break;
        }
        if (scaleType != PreviewView.ScaleType.FIT_CENTER && scaleType != PreviewView.ScaleType.FIT_START && scaleType != PreviewView.ScaleType.FIT_END) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
            return;
        }
        matrix.setRectToRect(rectF2, rectF, scaleToFit);
        matrix.invert(matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bitmap a(Bitmap bitmap, Size size, int i10) {
        if (!m()) {
            return bitmap;
        }
        Matrix k10 = k();
        RectF l10 = l(size, i10);
        Bitmap createBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(createBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(k10);
        matrix.postScale(l10.width() / this.f3527a.getWidth(), l10.height() / this.f3527a.getHeight());
        matrix.postTranslate(l10.left, l10.top);
        canvas.drawBitmap(bitmap, matrix, new Paint(7));
        return createBitmap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Matrix c(Size size, int i10, Rect rect) {
        if (!m()) {
            return null;
        }
        Matrix matrix = new Matrix();
        h(size, i10).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(0.0f, 0.0f, rect.width(), rect.height()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    RectF d(Size size, int i10) {
        RectF rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        Size f10 = f();
        RectF rectF2 = new RectF(0.0f, 0.0f, f10.getWidth(), f10.getHeight());
        Matrix matrix = new Matrix();
        p(matrix, rectF2, rectF, this.f3534h);
        matrix.mapRect(rectF2);
        if (i10 == 1) {
            return b(rectF2, size.getWidth() / 2.0f);
        }
        return rectF2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PreviewView.ScaleType g() {
        return this.f3534h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Matrix h(Size size, int i10) {
        if (!m()) {
            return null;
        }
        Matrix matrix = new Matrix(this.f3530d);
        matrix.postConcat(j(size, i10));
        return matrix;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Rect i() {
        return this.f3528b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Matrix j(Size size, int i10) {
        RectF d10;
        androidx.core.util.i.i(m());
        if (n(size)) {
            d10 = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        } else {
            d10 = d(size, i10);
        }
        Matrix d11 = y.m.d(new RectF(this.f3528b), d10, this.f3529c);
        if (this.f3532f && this.f3533g) {
            if (y.m.i(this.f3529c)) {
                d11.preScale(1.0f, -1.0f, this.f3528b.centerX(), this.f3528b.centerY());
            } else {
                d11.preScale(-1.0f, 1.0f, this.f3528b.centerX(), this.f3528b.centerY());
            }
        }
        return d11;
    }

    Matrix k() {
        androidx.core.util.i.i(m());
        RectF rectF = new RectF(0.0f, 0.0f, this.f3527a.getWidth(), this.f3527a.getHeight());
        return y.m.d(rectF, rectF, e());
    }

    boolean n(Size size) {
        return y.m.k(size, true, f(), false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(int i10, int i11) {
        if (!this.f3533g) {
            return;
        }
        this.f3529c = i10;
        this.f3531e = i11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(PreviewView.ScaleType scaleType) {
        this.f3534h = scaleType;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(t2.h hVar, Size size, boolean z10) {
        n1.a("PreviewTransform", "Transformation info set: " + hVar + TokenAuthenticationScheme.SCHEME_DELIMITER + size + TokenAuthenticationScheme.SCHEME_DELIMITER + z10);
        this.f3528b = hVar.a();
        this.f3529c = hVar.b();
        this.f3531e = hVar.d();
        this.f3527a = size;
        this.f3532f = z10;
        this.f3533g = hVar.e();
        this.f3530d = hVar.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(Size size, int i10, View view) {
        boolean z10;
        if (size.getHeight() != 0 && size.getWidth() != 0) {
            if (!m()) {
                return;
            }
            if (view instanceof TextureView) {
                ((TextureView) view).setTransform(k());
            } else {
                Display display = view.getDisplay();
                boolean z11 = true;
                if (this.f3533g && display != null && display.getRotation() != this.f3531e) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (this.f3533g || e() == 0) {
                    z11 = false;
                }
                if (z10 || z11) {
                    n1.c("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF l10 = l(size, i10);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(l10.width() / this.f3527a.getWidth());
            view.setScaleY(l10.height() / this.f3527a.getHeight());
            view.setTranslationX(l10.left - view.getLeft());
            view.setTranslationY(l10.top - view.getTop());
            return;
        }
        n1.l("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
    }
}
