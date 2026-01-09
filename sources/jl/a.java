package jl;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
/* compiled from: BarcodeScannerView.java */
/* loaded from: classes5.dex */
public abstract class a extends FrameLayout implements Camera.PreviewCallback {

    /* renamed from: a  reason: collision with root package name */
    private e f47235a;

    /* renamed from: b  reason: collision with root package name */
    private c f47236b;

    /* renamed from: c  reason: collision with root package name */
    private g f47237c;

    /* renamed from: d  reason: collision with root package name */
    private Rect f47238d;

    /* renamed from: e  reason: collision with root package name */
    private b f47239e;

    /* renamed from: f  reason: collision with root package name */
    private Boolean f47240f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f47241g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f47242h;

    public a(Context context) {
        super(context);
        this.f47241g = true;
        this.f47242h = true;
    }

    protected g a(Context context) {
        return new h(context);
    }

    public synchronized Rect b(int i10, int i11) {
        if (this.f47238d == null) {
            Rect framingRect = this.f47237c.getFramingRect();
            int width = this.f47237c.getWidth();
            int height = this.f47237c.getHeight();
            if (framingRect != null && width != 0 && height != 0) {
                Rect rect = new Rect(framingRect);
                if (i10 < width) {
                    rect.left = (rect.left * i10) / width;
                    rect.right = (rect.right * i10) / width;
                }
                if (i11 < height) {
                    rect.top = (rect.top * i11) / height;
                    rect.bottom = (rect.bottom * i11) / height;
                }
                this.f47238d = rect;
            }
            return null;
        }
        return this.f47238d;
    }

    public void c(int i10) {
        if (this.f47239e == null) {
            this.f47239e = new b(this);
        }
        this.f47239e.b(i10);
    }

    public void d() {
        if (this.f47235a != null) {
            this.f47236b.o();
            this.f47236b.k(null, null);
            this.f47235a.f47259a.release();
            this.f47235a = null;
        }
        b bVar = this.f47239e;
        if (bVar != null) {
            bVar.quit();
            this.f47239e = null;
        }
    }

    public void e() {
        c cVar = this.f47236b;
        if (cVar != null) {
            cVar.o();
        }
    }

    public boolean getFlash() {
        e eVar = this.f47235a;
        if (eVar == null || !d.b(eVar.f47259a) || !this.f47235a.f47259a.getParameters().getFlashMode().equals("torch")) {
            return false;
        }
        return true;
    }

    public void setAutoFocus(boolean z10) {
        this.f47241g = z10;
        c cVar = this.f47236b;
        if (cVar != null) {
            cVar.setAutoFocus(z10);
        }
    }

    public void setFlash(boolean z10) {
        try {
            this.f47240f = Boolean.valueOf(z10);
            e eVar = this.f47235a;
            if (eVar != null && d.b(eVar.f47259a)) {
                Camera.Parameters parameters = this.f47235a.f47259a.getParameters();
                if (z10) {
                    if (parameters.getFlashMode().equals("torch")) {
                        return;
                    }
                    parameters.setFlashMode("torch");
                } else if (parameters.getFlashMode().equals("off")) {
                    return;
                } else {
                    parameters.setFlashMode("off");
                }
                this.f47235a.f47259a.setParameters(parameters);
            }
        } catch (Exception e10) {
            Log.e("Barcode", "Flash Error", e10);
        }
    }

    public void setShouldScaleToFill(boolean z10) {
        this.f47242h = z10;
    }

    public void setupCameraPreview(e eVar) {
        this.f47235a = eVar;
        if (eVar != null) {
            setupLayout(eVar);
            this.f47237c.a();
            Boolean bool = this.f47240f;
            if (bool != null) {
                setFlash(bool.booleanValue());
            }
            setAutoFocus(this.f47241g);
        }
    }

    public final void setupLayout(e eVar) {
        removeAllViews();
        c cVar = new c(getContext(), eVar, this);
        this.f47236b = cVar;
        cVar.setShouldScaleToFill(this.f47242h);
        if (!this.f47242h) {
            RelativeLayout relativeLayout = new RelativeLayout(getContext());
            relativeLayout.setGravity(17);
            relativeLayout.setBackgroundColor(-16777216);
            relativeLayout.addView(this.f47236b);
            addView(relativeLayout);
        } else {
            addView(this.f47236b);
        }
        g a10 = a(getContext());
        this.f47237c = a10;
        if (a10 instanceof View) {
            addView((View) a10);
            return;
        }
        throw new IllegalArgumentException("IViewFinder object returned by 'createViewFinderView()' should be instance of android.view.View");
    }
}
