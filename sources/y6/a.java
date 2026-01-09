package y6;

import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.helper.Native;
import com.ironsource.b9;
/* compiled from: GDLCanvText.java */
/* loaded from: classes2.dex */
public class a extends x6.a {

    /* renamed from: o  reason: collision with root package name */
    private Surface f55157o;

    /* renamed from: p  reason: collision with root package name */
    public SurfaceTexture f55158p;

    /* renamed from: q  reason: collision with root package name */
    private int f55159q;

    /* renamed from: r  reason: collision with root package name */
    private int f55160r;

    /* renamed from: s  reason: collision with root package name */
    private Canvas f55161s;

    /* renamed from: t  reason: collision with root package name */
    public volatile boolean f55162t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f55163u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f55164v;

    public a(int i10, int i11) {
        super(36197);
        this.f55159q = 0;
        this.f55160r = 0;
        this.f55162t = false;
        this.f55159q = i10;
        this.f55160r = i11;
        this.f55163u = false;
        this.f55164v = false;
    }

    public String A() {
        boolean z10;
        boolean z11;
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("surface");
            sb2.append(b9.i.f23662b);
            boolean z12 = true;
            if (this.f55157o == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            sb2.append(z10);
            sb2.append("\n");
            sb2.append("surfaceTexture");
            sb2.append(b9.i.f23662b);
            if (this.f55158p == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            sb2.append(z11);
            sb2.append("\n");
            sb2.append("canvas");
            sb2.append(b9.i.f23662b);
            if (this.f55161s != null) {
                z12 = false;
            }
            sb2.append(z12);
            sb2.append("\n");
            sb2.append("isReleasedDebug");
            sb2.append(b9.i.f23662b);
            sb2.append(this.f55164v);
            sb2.append("\n");
            sb2.append("textureWidth");
            sb2.append(b9.i.f23662b);
            sb2.append(this.f55159q);
            sb2.append("\n");
            sb2.append("textureHeight");
            sb2.append(b9.i.f23662b);
            sb2.append(this.f55160r);
            sb2.append("\n");
            return sb2.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public Canvas B() {
        Surface surface = this.f55157o;
        if (surface == null) {
            return null;
        }
        Canvas lockCanvas = surface.lockCanvas(null);
        this.f55161s = lockCanvas;
        return lockCanvas;
    }

    public void C(int i10, int i11) {
        g();
        if (this.f55159q == i10 && i11 == this.f55160r) {
            return;
        }
        if (this.f55158p == null) {
            w4.v("GDLCanvText's surfaceTexture is null");
            return;
        }
        int j10 = x6.a.j();
        int min = Math.min(i10, j10);
        int min2 = Math.min(i11, j10);
        this.f55158p.setDefaultBufferSize(min, min2);
        this.f55159q = min;
        this.f55160r = min2;
    }

    public void D() {
        Canvas canvas = this.f55161s;
        if (canvas != null) {
            this.f55157o.unlockCanvasAndPost(canvas);
            this.f55161s = null;
            this.f55162t = true;
            this.f54647g++;
            r();
        }
        this.f55163u = true;
    }

    public void E() {
        SurfaceTexture surfaceTexture;
        if (this.f55162t && (surfaceTexture = this.f55158p) != null) {
            surfaceTexture.updateTexImage();
            w();
        }
        this.f55162t = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // x6.a, d7.b
    public void c() {
        super.c();
        this.f55158p.release();
        this.f55157o.release();
        this.f55157o = null;
        this.f55158p = null;
        this.f55164v = true;
    }

    @Override // x6.a
    public void h(int i10, int i11) {
        E();
        Native.e();
        super.h(i10, i11);
    }

    @Override // x6.a
    public int l() {
        return this.f55160r;
    }

    @Override // x6.a
    public int n() {
        return this.f55159q;
    }

    @Override // x6.a
    public boolean p() {
        return true;
    }

    @Override // x6.a
    public void s(int i10) {
        u(this.f54651k, this.f54650j, this.f54652l, this.f54653m);
        if (this.f55158p == null) {
            this.f55158p = new SurfaceTexture(i10);
        }
        int i11 = this.f55159q;
        int i12 = this.f55160r;
        this.f55159q = 0;
        this.f55160r = 0;
        C(i11, i12);
        if (this.f55157o == null) {
            this.f55157o = new Surface(this.f55158p);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // x6.a
    public void w() {
        x();
    }
}
