package jl;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.os.Handler;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.List;
/* compiled from: CameraPreview.java */
/* loaded from: classes5.dex */
public class c extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a  reason: collision with root package name */
    private e f47248a;

    /* renamed from: b  reason: collision with root package name */
    private Handler f47249b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f47250c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f47251d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f47252e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f47253f;

    /* renamed from: g  reason: collision with root package name */
    private Camera.PreviewCallback f47254g;

    /* renamed from: h  reason: collision with root package name */
    private Runnable f47255h;

    /* renamed from: i  reason: collision with root package name */
    Camera.AutoFocusCallback f47256i;

    /* compiled from: CameraPreview.java */
    /* loaded from: classes5.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f47248a != null && c.this.f47250c && c.this.f47251d && c.this.f47252e) {
                c.this.i();
            }
        }
    }

    /* compiled from: CameraPreview.java */
    /* loaded from: classes5.dex */
    class b implements Camera.AutoFocusCallback {
        b() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z10, Camera camera) {
            c.this.j();
        }
    }

    public c(Context context, e eVar, Camera.PreviewCallback previewCallback) {
        super(context);
        this.f47250c = true;
        this.f47251d = true;
        this.f47252e = false;
        this.f47253f = true;
        this.f47255h = new a();
        this.f47256i = new b();
        h(eVar, previewCallback);
    }

    private void f(Camera.Size size) {
        Point g10 = g(new Point(getWidth(), getHeight()));
        float f10 = size.width / size.height;
        int i10 = g10.x;
        int i11 = g10.y;
        if (i10 / i11 > f10) {
            l((int) (i11 * f10), i11);
        } else {
            l(i10, (int) (i10 / f10));
        }
    }

    private Point g(Point point) {
        if (getDisplayOrientation() % SubsamplingScaleImageView.ORIENTATION_180 == 0) {
            return point;
        }
        return new Point(point.y, point.x);
    }

    private Camera.Size getOptimalPreviewSize() {
        e eVar = this.f47248a;
        Camera.Size size = null;
        if (eVar == null) {
            return null;
        }
        List<Camera.Size> supportedPreviewSizes = eVar.f47259a.getParameters().getSupportedPreviewSizes();
        int width = getWidth();
        int height = getHeight();
        if (f.a(getContext()) == 1) {
            height = width;
            width = height;
        }
        double d10 = width / height;
        if (supportedPreviewSizes == null) {
            return null;
        }
        double d11 = Double.MAX_VALUE;
        double d12 = Double.MAX_VALUE;
        for (Camera.Size size2 : supportedPreviewSizes) {
            if (Math.abs((size2.width / size2.height) - d10) <= 0.1d && Math.abs(size2.height - height) < d12) {
                d12 = Math.abs(size2.height - height);
                size = size2;
            }
        }
        if (size == null) {
            for (Camera.Size size3 : supportedPreviewSizes) {
                if (Math.abs(size3.height - height) < d11) {
                    size = size3;
                    d11 = Math.abs(size3.height - height);
                }
            }
        }
        return size;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        this.f47249b.postDelayed(this.f47255h, 1000L);
    }

    private void l(int i10, int i11) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (getDisplayOrientation() % SubsamplingScaleImageView.ORIENTATION_180 != 0) {
            i11 = i10;
            i10 = i11;
        }
        if (this.f47253f) {
            float f10 = i10;
            float width = ((View) getParent()).getWidth() / f10;
            float f11 = i11;
            float height = ((View) getParent()).getHeight() / f11;
            if (width <= height) {
                width = height;
            }
            i10 = Math.round(f10 * width);
            i11 = Math.round(f11 * width);
        }
        layoutParams.width = i10;
        layoutParams.height = i11;
        setLayoutParams(layoutParams);
    }

    public int getDisplayOrientation() {
        int i10 = 0;
        if (this.f47248a == null) {
            return 0;
        }
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i11 = this.f47248a.f47260b;
        if (i11 == -1) {
            Camera.getCameraInfo(0, cameraInfo);
        } else {
            Camera.getCameraInfo(i11, cameraInfo);
        }
        int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation != 0) {
            if (rotation != 1) {
                if (rotation != 2) {
                    if (rotation == 3) {
                        i10 = SubsamplingScaleImageView.ORIENTATION_270;
                    }
                } else {
                    i10 = SubsamplingScaleImageView.ORIENTATION_180;
                }
            } else {
                i10 = 90;
            }
        }
        if (cameraInfo.facing == 1) {
            return (360 - ((cameraInfo.orientation + i10) % 360)) % 360;
        }
        return ((cameraInfo.orientation - i10) + 360) % 360;
    }

    public void h(e eVar, Camera.PreviewCallback previewCallback) {
        k(eVar, previewCallback);
        this.f47249b = new Handler();
        getHolder().addCallback(this);
        getHolder().setType(3);
    }

    public void i() {
        try {
            this.f47248a.f47259a.autoFocus(this.f47256i);
        } catch (RuntimeException unused) {
            j();
        }
    }

    public void k(e eVar, Camera.PreviewCallback previewCallback) {
        this.f47248a = eVar;
        this.f47254g = previewCallback;
    }

    public void m() {
        Camera.Size optimalPreviewSize = getOptimalPreviewSize();
        Camera.Parameters parameters = this.f47248a.f47259a.getParameters();
        parameters.setPreviewSize(optimalPreviewSize.width, optimalPreviewSize.height);
        this.f47248a.f47259a.setParameters(parameters);
        f(optimalPreviewSize);
    }

    public void n() {
        if (this.f47248a != null) {
            try {
                getHolder().addCallback(this);
                this.f47250c = true;
                m();
                this.f47248a.f47259a.setPreviewDisplay(getHolder());
                this.f47248a.f47259a.setDisplayOrientation(getDisplayOrientation());
                this.f47248a.f47259a.setOneShotPreviewCallback(this.f47254g);
                this.f47248a.f47259a.startPreview();
                if (this.f47251d) {
                    if (this.f47252e) {
                        i();
                    } else {
                        j();
                    }
                }
            } catch (Exception e10) {
                Log.e("CameraPreview", e10.toString(), e10);
            }
        }
    }

    public void o() {
        if (this.f47248a != null) {
            try {
                this.f47250c = false;
                getHolder().removeCallback(this);
                this.f47248a.f47259a.cancelAutoFocus();
                this.f47248a.f47259a.setOneShotPreviewCallback(null);
                this.f47248a.f47259a.stopPreview();
            } catch (Exception e10) {
                Log.e("CameraPreview", e10.toString(), e10);
            }
        }
    }

    public void setAutoFocus(boolean z10) {
        if (this.f47248a == null || !this.f47250c || z10 == this.f47251d) {
            return;
        }
        this.f47251d = z10;
        if (z10) {
            if (this.f47252e) {
                Log.v("CameraPreview", "Starting autofocus");
                i();
                return;
            }
            j();
            return;
        }
        Log.v("CameraPreview", "Cancelling autofocus");
        this.f47248a.f47259a.cancelAutoFocus();
    }

    public void setShouldScaleToFill(boolean z10) {
        this.f47253f = z10;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        if (surfaceHolder.getSurface() == null) {
            return;
        }
        o();
        n();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f47252e = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f47252e = false;
        o();
    }
}
