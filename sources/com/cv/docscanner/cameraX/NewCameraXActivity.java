package com.cv.docscanner.cameraX;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.camera.core.CameraControl;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.d0;
import androidx.camera.core.d1;
import androidx.camera.core.o0;
import androidx.camera.core.u;
import androidx.camera.core.z1;
import androidx.camera.view.PreviewView;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.cameraX.c1;
import com.cv.docscanner.model.PostFinishData;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x0;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.b8;
import g5.p6;
import i0.c;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.greenrobot.eventbus.ThreadMode;
import u4.j;
/* loaded from: classes2.dex */
public class NewCameraXActivity extends com.cv.lufick.common.activity.b implements View.OnTouchListener {
    androidx.camera.core.s A;
    z0 B;
    ProgressBar H;
    m0 L;
    public androidx.camera.core.o0 M;
    public androidx.camera.core.n N;
    public LinearLayout O;
    public ColorOptionEnum P;
    private c1 R;
    int S;
    int T;
    long U;
    long V;

    /* renamed from: b  reason: collision with root package name */
    Activity f11485b;

    /* renamed from: c  reason: collision with root package name */
    public PreviewView f11486c;

    /* renamed from: d  reason: collision with root package name */
    public MaterialCardView f11487d;

    /* renamed from: e  reason: collision with root package name */
    public MaterialCardView f11488e;

    /* renamed from: f  reason: collision with root package name */
    ImageView f11489f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f11490g;

    /* renamed from: h  reason: collision with root package name */
    public ProgressBar f11491h;

    /* renamed from: i  reason: collision with root package name */
    public androidx.camera.core.z1 f11492i;

    /* renamed from: k  reason: collision with root package name */
    public com.cv.lufick.common.model.q f11494k;

    /* renamed from: l  reason: collision with root package name */
    public long f11495l;

    /* renamed from: m  reason: collision with root package name */
    public Long f11496m;

    /* renamed from: q  reason: collision with root package name */
    public k0 f11500q;

    /* renamed from: r  reason: collision with root package name */
    public j f11501r;

    /* renamed from: t  reason: collision with root package name */
    public u4.j f11503t;

    /* renamed from: u  reason: collision with root package name */
    public x0 f11504u;

    /* renamed from: v  reason: collision with root package name */
    Executor f11505v;

    /* renamed from: w  reason: collision with root package name */
    public ExecutorService f11506w;

    /* renamed from: x  reason: collision with root package name */
    private com.google.common.util.concurrent.f<androidx.camera.lifecycle.e> f11507x;

    /* renamed from: y  reason: collision with root package name */
    public androidx.camera.lifecycle.e f11508y;

    /* renamed from: z  reason: collision with root package name */
    public androidx.camera.core.u f11509z;

    /* renamed from: a  reason: collision with root package name */
    public CaptureTypeMenuEnum f11484a = CaptureTypeMenuEnum.DOCUMENT;

    /* renamed from: j  reason: collision with root package name */
    public androidx.camera.core.d1 f11493j = null;

    /* renamed from: n  reason: collision with root package name */
    private int f11497n = -1;

    /* renamed from: o  reason: collision with root package name */
    private int f11498o = -1;

    /* renamed from: p  reason: collision with root package name */
    CameraControl f11499p = null;

    /* renamed from: s  reason: collision with root package name */
    HashMap<CaptureTypeMenuEnum, u4.j> f11502s = new HashMap<>();
    public boolean C = false;
    public final Object D = new Object();
    public final Object E = new Object();
    boolean F = false;
    AtomicInteger G = new AtomicInteger(0);
    long I = 0;
    boolean J = false;
    public boolean K = false;
    public boolean Q = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements d1.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j.a f11510a;

        a(j.a aVar) {
            this.f11510a = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(ImageCaptureException imageCaptureException) {
            try {
                if (NewCameraXActivity.this.isDestroyed()) {
                    return;
                }
                NewCameraXActivity.this.f11491h.setVisibility(8);
                NewCameraXActivity.this.H.setVisibility(8);
                o6.a.f(NewCameraXActivity.this.t0(imageCaptureException), imageCaptureException.getMessage());
                if (!TextUtils.isEmpty(imageCaptureException.getMessage())) {
                    Toast.makeText(com.cv.lufick.common.helper.c.d(), imageCaptureException.getMessage(), 1).show();
                }
            } catch (Exception e10) {
                o6.a.h(NewCameraXActivity.this.t0(e10));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h() {
            if (j.k().isBGCropFilterProcess()) {
                NewCameraXActivity.this.H.setVisibility(8);
            }
        }

        @Override // androidx.camera.core.d1.f
        public void c(final ImageCaptureException imageCaptureException) {
            NewCameraXActivity newCameraXActivity = NewCameraXActivity.this;
            newCameraXActivity.C = false;
            if (newCameraXActivity.isDestroyed()) {
                return;
            }
            o6.a.h(imageCaptureException);
            NewCameraXActivity.this.l0();
            NewCameraXActivity.this.runOnUiThread(new Runnable() { // from class: com.cv.docscanner.cameraX.z1
                @Override // java.lang.Runnable
                public final void run() {
                    NewCameraXActivity.a.this.g(imageCaptureException);
                }
            });
        }

        @Override // androidx.camera.core.d1.f
        public void d(d1.h hVar) {
            w4.v("CameraX: Capture Img end");
            NewCameraXActivity newCameraXActivity = NewCameraXActivity.this;
            newCameraXActivity.C = false;
            newCameraXActivity.l0();
            NewCameraXActivity.this.o0(this.f11510a);
            NewCameraXActivity.this.runOnUiThread(new Runnable() { // from class: com.cv.docscanner.cameraX.a2
                @Override // java.lang.Runnable
                public final void run() {
                    NewCameraXActivity.a.this.h();
                }
            });
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0() {
        this.f11491h.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.cv.lufick.common.model.p B0(j.a aVar, int i10) {
        synchronized (this.D) {
            long currentTimeMillis = System.currentTimeMillis();
            this.G.incrementAndGet();
            runOnUiThread(new Runnable() { // from class: com.cv.docscanner.cameraX.w1
                @Override // java.lang.Runnable
                public final void run() {
                    NewCameraXActivity.this.A0();
                }
            });
            if (com.cv.lufick.common.helper.e0.N(this)) {
                this.G.decrementAndGet();
                return null;
            } else if (this.f11503t.g() == null && !this.f11503t.k()) {
                this.G.decrementAndGet();
                return null;
            } else {
                File file = aVar.f53389b;
                if (file.exists() && file.length() != 0) {
                    k0.j(file, i10);
                    if (file.exists() && file.length() != 0) {
                        w4.v("CameraX: Captured Img resize completed");
                        com.cv.lufick.common.model.p n10 = this.f11503t.n(file, aVar);
                        g1();
                        if (n10 != null && j.k().isBGCropFilterProcess()) {
                            w4.v("CameraX: Captured Img applying auto crop and filter");
                            this.f11503t.b(file, n10, j.k());
                        }
                        this.U = System.currentTimeMillis() - currentTimeMillis;
                        this.G.decrementAndGet();
                        return n10;
                    }
                    throw new DSException("Unable to save captured file.", true);
                }
                throw new DSException("Unable to save captured file.", true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object C0(boolean z10, m2.e eVar) {
        if (com.cv.lufick.common.helper.e0.N(this)) {
            return null;
        }
        if (!w0()) {
            this.f11491h.setVisibility(8);
        }
        if (!j.k().isBGCropFilterProcess()) {
            this.H.setVisibility(8);
        }
        Log.e("CameraXActivity", "Queue Count " + this.G.get());
        if (!eVar.m() && eVar.j() != null) {
            w4.v("CameraX: Captured Img successfully completed");
            X0();
            com.cv.lufick.common.model.p pVar = (com.cv.lufick.common.model.p) eVar.j();
            if (pVar != null) {
                this.f11503t.m(pVar);
                if (this.f11503t.B()) {
                    e1(pVar, z10);
                }
            }
            V0(-1);
            com.cv.lufick.common.misc.i.a(this, this.U);
        } else if (eVar.i() != null) {
            w4.v("CameraX: Captured Img process error");
            Toast.makeText(com.cv.lufick.common.helper.c.d(), o6.a.h(t0(eVar.i())), 1).show();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0(com.google.common.util.concurrent.f fVar, b bVar) {
        try {
            try {
                if (((androidx.camera.core.e0) fVar.get()).c()) {
                    this.f11504u.K(true);
                    this.f11500q.B();
                }
            } catch (Exception e10) {
                o6.a.h(t0(e10));
            }
        } finally {
            bVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean E0(View view, sg.c cVar, y0 y0Var, int i10) {
        this.f11504u.E(y0Var);
        return W0(cVar, y0Var, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F0(View view) {
        i1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G0(View view) {
        if (x0()) {
            Toast.makeText(this.f11485b, q3.e(R.string.please_wait_processing), 0).show();
            return;
        }
        if (this.f11503t.g() != null) {
            this.f11503t.x(new PostFinishData(true));
        } else if (this.f11484a == CaptureTypeMenuEnum.SIGNATURE) {
            this.f11503t.x(new PostFinishData(false));
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H0(int i10, int i11) {
        try {
            float f10 = i11;
            RotateAnimation rotateAnimation = new RotateAnimation(i10, f10, this.f11487d.getWidth() / 2.0f, this.f11487d.getHeight() / 2.0f);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            rotateAnimation.setDuration(300L);
            rotateAnimation.setFillAfter(true);
            this.f11487d.startAnimation(rotateAnimation);
            this.f11504u.f11765n.setRotation(f10);
            this.f11503t.t(i11);
            if (k0.k() && y0() && (i11 == 90 || i11 == -90)) {
                this.O.setVisibility(0);
            } else {
                this.O.setVisibility(8);
            }
        } catch (Exception e10) {
            w4.v("NewCameraXActivity rotate capture button in MyCameraXListener callback = " + o6.a.h(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I0(final int i10, final int i11) {
        try {
            this.f11487d.postDelayed(new Runnable() { // from class: com.cv.docscanner.cameraX.q1
                @Override // java.lang.Runnable
                public final void run() {
                    NewCameraXActivity.this.H0(i11, i10);
                }
            }, 100L);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J0(y0 y0Var, sg.c cVar, int i10, DialogInterface dialogInterface, int i11) {
        h1(y0Var.f(), true);
        sg.d A = cVar.n().A(yg.a.class);
        if (A instanceof yg.a) {
            yg.a aVar = (yg.a) A;
            aVar.o();
            aVar.z(i10, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K0(DialogInterface dialogInterface, int i10) {
        this.f11504u.D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M0() {
        u4.j jVar = this.f11503t;
        if (jVar instanceof u4.f) {
            ((u4.f) jVar).k0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N0() {
        L0();
        com.cv.lufick.common.helper.x0.p(this.f11485b, q3.e(R.string.hold_photo_steady_info), R.drawable.ic_holding_phone2_svg, 0, "photo_steady_key", new x0.d() { // from class: com.cv.docscanner.cameraX.m1
            @Override // com.cv.lufick.common.helper.x0.d
            public final void a() {
                NewCameraXActivity.this.M0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O0() {
        getPermissionHelper().c(new b8() { // from class: com.cv.docscanner.cameraX.l1
            @Override // g5.b8
            public final void a() {
                NewCameraXActivity.this.N0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q0() {
        this.f11491h.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object R0(String str, i7.h hVar, ColorOptionEnum colorOptionEnum, com.cv.lufick.common.model.p pVar) {
        Bitmap bitmap;
        synchronized (this.E) {
            try {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    this.G.incrementAndGet();
                    if (this.F) {
                        this.G.decrementAndGet();
                        return null;
                    } else if (new File(str).exists() && new File(str).length() != 0) {
                        runOnUiThread(new Runnable() { // from class: com.cv.docscanner.cameraX.e1
                            @Override // java.lang.Runnable
                            public final void run() {
                                NewCameraXActivity.this.Q0();
                            }
                        });
                        Bitmap d10 = com.cv.lufick.common.helper.k.d(str, com.cv.lufick.common.misc.i.b());
                        if (hVar.a()) {
                            bitmap = z7.a.g(d10, hVar.f44949a, hVar.f44950b, hVar.f44951c);
                            if (bitmap != d10) {
                                com.cv.lufick.common.helper.e0.T(d10);
                            }
                            d10 = bitmap;
                        } else {
                            bitmap = null;
                        }
                        float f10 = hVar.f44952d;
                        if (f10 > 0.0f) {
                            d10 = com.cv.lufick.common.helper.k.g(d10, f10);
                        }
                        Bitmap h10 = k0.h(d10, colorOptionEnum);
                        this.f11500q.I(h10, pVar.O());
                        com.cv.lufick.common.helper.e0.T(d10);
                        com.cv.lufick.common.helper.e0.T(bitmap);
                        com.cv.lufick.common.helper.e0.T(h10);
                        pVar.f0(colorOptionEnum.name());
                        this.V = System.currentTimeMillis() - currentTimeMillis;
                        r2.j("Total save time(Decode,Crop,Rotate,Filter):" + this.V, 3);
                        this.G.decrementAndGet();
                        return null;
                    } else {
                        throw new DSException("Unable to save cropped file.", true);
                    }
                } catch (Exception e10) {
                    throw e10;
                }
            } catch (OutOfMemoryError e11) {
                DSException l10 = o6.a.l(e11);
                if (l10 instanceof DSException) {
                    l10.x(true);
                }
                throw l10;
            } catch (Throwable th2) {
                throw o6.a.l(th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object S0(int i10, m2.e eVar) {
        if (this.F) {
            return null;
        }
        if (!w0()) {
            this.f11491h.setVisibility(8);
        }
        if (!eVar.m()) {
            X0();
            V0(i10);
        } else if (eVar.i() != null) {
            Toast.makeText(this.f11485b, o6.a.h(eVar.i()), 1).show();
        }
        com.cv.lufick.common.misc.i.a(this, this.V);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T0() {
        try {
            w4.v("CameraX: ShowPreview getting camera preview");
            androidx.camera.lifecycle.e eVar = this.f11507x.get();
            this.f11508y = eVar;
            if (eVar != null) {
                v0();
                w4.v("CameraX: Camera facing " + l0.f11648b);
                k0(this.f11508y);
                return;
            }
            throw new RuntimeException("Camera Provider found null");
        } catch (Exception e10) {
            Toast.makeText(com.cv.lufick.common.helper.c.d(), o6.a.h(e10), 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U0() {
        this.f11503t.f53384e = true;
    }

    private void Y0(Bundle bundle) {
        this.f11484a = k0.o(bundle.getString(l0.f11659m, CaptureTypeMenuEnum.DOCUMENT.name()));
        this.P = k0.q(bundle.getString(l0.f11660n));
        this.K = bundle.getBoolean("onlySignatureMenu");
        h1(this.f11484a, false);
        this.f11503t.w(bundle);
        this.f11504u.G();
        this.f11503t.F();
        x0 x0Var = this.f11504u;
        if (x0Var != null) {
            x0Var.M();
        }
    }

    private void c1() {
        androidx.camera.core.d1 d1Var = this.f11493j;
        if (d1Var != null) {
            this.f11500q.E(d1Var, this.f11499p);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0() {
        try {
            CameraControl cameraControl = this.f11499p;
            if (cameraControl != null) {
                cameraControl.c();
                this.f11504u.r();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void m0() {
        boolean z10;
        try {
            CaptureTypeMenuEnum captureTypeMenuEnum = this.f11484a;
            if (captureTypeMenuEnum != null) {
                w4.k1("CAMERA_MODE", "name", captureTypeMenuEnum.name());
            }
            w4.v("CameraX: Capture Img Start");
            System.gc();
            j.a i10 = this.f11503t.i();
            this.f11500q.A();
            if (k0.k()) {
                try {
                    int e10 = this.B.e();
                    this.f11493j.F0(e10);
                    w4.v("CameraX: Capture Rotation: " + e10);
                } catch (Exception e11) {
                    o6.a.h(e11);
                }
            } else {
                this.f11493j.F0(0);
                w4.v("CameraX: Capture Rotation: 0");
            }
            d1.d dVar = new d1.d();
            if (l0.f11648b == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            dVar.d(z10);
            w4.v("CameraX: Capture LensFacing: " + l0.f11648b);
            w4.v("CameraX: Capture path: " + i10.f53389b.getPath());
            this.f11493j.y0(new d1.g.a(i10.f53389b).b(dVar).a(), this.f11505v, new a(i10));
        } catch (Throwable th2) {
            this.C = false;
            this.f11491h.setVisibility(8);
            this.H.setVisibility(8);
            Toast.makeText(this.f11485b, o6.a.h(th2), 0).show();
        }
    }

    private void n0() {
        m0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(final j.a aVar) {
        Log.e("mytag", "completeImageProcessing: called");
        final int i10 = l0.f11648b;
        final boolean z02 = z0();
        m2.e.d(new Callable() { // from class: com.cv.docscanner.cameraX.u1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.cv.lufick.common.model.p B0;
                B0 = NewCameraXActivity.this.B0(aVar, i10);
                return B0;
            }
        }).g(new m2.d() { // from class: com.cv.docscanner.cameraX.v1
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object C0;
                C0 = NewCameraXActivity.this.C0(z02, eVar);
                return C0;
            }
        }, m2.e.f48664k);
    }

    private void q0(final b bVar) {
        try {
            if (this.A == null) {
                bVar.a();
                return;
            }
            if (this.f11497n != -1 && this.f11498o != -1) {
                this.f11504u.o().setX(this.f11497n);
                this.f11504u.o().setY(this.f11498o);
            }
            this.f11504u.K(false);
            Point s02 = s0();
            final com.google.common.util.concurrent.f<androidx.camera.core.e0> h10 = this.f11499p.h(new d0.a(new androidx.camera.core.a0(this.f11486c.getDisplay(), this.A, this.f11486c.getWidth(), this.f11486c.getHeight()).b(s02.x, s02.y, 0.5f), 7).c().b());
            h10.addListener(new Runnable() { // from class: com.cv.docscanner.cameraX.f1
                @Override // java.lang.Runnable
                public final void run() {
                    NewCameraXActivity.this.D0(h10, bVar);
                }
            }, this.f11505v);
        } catch (Exception e10) {
            o6.a.h(t0(e10));
            bVar.a();
        }
    }

    private Point s0() {
        Point point = new Point();
        int i10 = this.f11497n;
        if (i10 != -1 && this.f11498o != -1) {
            point.x = i10 + (this.f11504u.o().getWidth() / 2);
            point.y = this.f11498o + (this.f11504u.o().getHeight() / 2);
        } else {
            point.x = ((int) this.f11486c.getX()) + (this.f11486c.getWidth() / 2);
            point.y = ((int) this.f11486c.getY()) + (this.f11486c.getHeight() / 2);
        }
        return point;
    }

    private void u0(Bundle bundle) {
        this.f11485b = this;
        this.P = z7.f.b(null);
        PreviewView previewView = (PreviewView) findViewById(R.id.cameraView);
        this.f11486c = previewView;
        previewView.setOnTouchListener(this);
        this.f11490g = (ImageView) findViewById(R.id.done);
        this.f11487d = (MaterialCardView) findViewById(R.id.take_picture);
        this.f11488e = (MaterialCardView) findViewById(R.id.image_card_view);
        this.f11489f = (ImageView) this.f11485b.findViewById(R.id.capture_btn_image_view);
        this.O = (LinearLayout) findViewById(R.id.rotation_layout);
        a1(CommunityMaterial.Icon.cmd_camera);
        this.H = (ProgressBar) findViewById(R.id.center_progress);
        this.f11491h = (ProgressBar) findViewById(R.id.progressbar);
        this.f11500q.J(this.f11485b);
        j jVar = new j(this);
        this.f11501r = jVar;
        x0 x0Var = new x0(this, jVar);
        this.f11504u = x0Var;
        this.L = new m0(this, x0Var);
        this.f11504u.s();
        this.f11504u.L();
        if (bundle != null) {
            Y0(bundle);
        } else if (getIntent() != null) {
            CaptureTypeMenuEnum o10 = k0.o(getIntent().getStringExtra("CAPTURE_TYPE_ENUM_VALUE"));
            if (o10 != null) {
                this.f11484a = o10;
            }
            this.K = getIntent().getBooleanExtra("onlySignatureMenu", false);
            this.f11495l = getIntent().getLongExtra("bucketid", 0L);
            com.cv.lufick.common.model.q qVar = (com.cv.lufick.common.model.q) getIntent().getParcelableExtra("folderDataModalKey");
            this.f11494k = qVar;
            if (qVar != null) {
                this.f11484a = h6.k.g(qVar.A());
            }
            try {
                Long valueOf = Long.valueOf(getIntent().getLongExtra("RETAKE_IMAGE_ID", 0L));
                this.f11496m = valueOf;
                if (valueOf.longValue() == 0) {
                    this.f11496m = null;
                } else {
                    f1(this.f11496m);
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
            h1(this.f11484a, true);
        }
        this.f11504u.I(new xg.h() { // from class: com.cv.docscanner.cameraX.g1
            @Override // xg.h
            public final boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
                boolean E0;
                E0 = NewCameraXActivity.this.E0(view, cVar, (y0) lVar, i10);
                return E0;
            }
        });
        this.f11487d.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewCameraXActivity.this.F0(view);
            }
        });
        this.f11490g.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewCameraXActivity.this.G0(view);
            }
        });
        this.B = new z0(this, new com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.c() { // from class: com.cv.docscanner.cameraX.j1
            @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.c
            public final void a(int i10, int i11) {
                NewCameraXActivity.this.I0(i10, i11);
            }
        });
        this.f11504u.F(this.f11484a);
        this.f11504u.K(true);
    }

    private void v0() {
        androidx.camera.lifecycle.e eVar = this.f11508y;
        if (eVar == null || this.J) {
            return;
        }
        this.J = true;
        if (eVar.w(androidx.camera.core.u.f3370d)) {
            l0.f11648b = 1;
        } else if (this.f11508y.w(androidx.camera.core.u.f3369c)) {
            l0.f11648b = 0;
        } else {
            throw new IllegalStateException("Back and front camera are unavailable");
        }
    }

    public void V0(int i10) {
        if (!this.f11503t.j()) {
            Log.e("mytag", "onCaptureCompleted: called");
            if (i10 > 1) {
                this.f11503t.x(new PostFinishData(true));
            } else if (i10 == this.f11503t.d()) {
                this.f11503t.x(new PostFinishData(true));
            }
        }
    }

    public boolean W0(final sg.c cVar, final y0 y0Var, final int i10) {
        if (!x0() && !this.Q) {
            if (ei.d.k()) {
                ei.d.j();
            }
            y0 n10 = this.f11504u.n();
            if (this.f11503t.l()) {
                if (n10 != null && n10.f11779b != y0Var.f11779b) {
                    this.f11501r.v(new DialogInterface.OnClickListener() { // from class: com.cv.docscanner.cameraX.n1
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i11) {
                            NewCameraXActivity.this.J0(y0Var, cVar, i10, dialogInterface, i11);
                        }
                    }, new DialogInterface.OnClickListener() { // from class: com.cv.docscanner.cameraX.p1
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i11) {
                            NewCameraXActivity.this.K0(dialogInterface, i11);
                        }
                    });
                }
                return true;
            }
            sg.d A = cVar.n().A(yg.a.class);
            if (A instanceof yg.a) {
                yg.a aVar = (yg.a) A;
                aVar.o();
                aVar.z(i10, false);
            }
            h1(y0Var.f(), true);
            return false;
        }
        Toast.makeText(this.f11485b, q3.e(R.string.please_wait_processing), 0).show();
        this.f11504u.D();
        return true;
    }

    public void X0() {
        this.f11504u.M();
        this.f11503t.F();
    }

    public void Z0(final com.cv.lufick.common.model.p pVar, final String str, final ColorOptionEnum colorOptionEnum, final i7.h hVar, final int i10) {
        Log.e("mytag", "saveCroppedImageFromDialogFragment: called");
        m2.e.d(new Callable() { // from class: com.cv.docscanner.cameraX.x1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object R0;
                R0 = NewCameraXActivity.this.R0(str, hVar, colorOptionEnum, pVar);
                return R0;
            }
        }).g(new m2.d() { // from class: com.cv.docscanner.cameraX.y1
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object S0;
                S0 = NewCameraXActivity.this.S0(i10, eVar);
                return S0;
            }
        }, m2.e.f48664k);
    }

    public void a1(hh.a aVar) {
        ImageView imageView = this.f11489f;
        if (imageView != null) {
            imageView.setImageDrawable(com.cv.lufick.common.helper.k2.h(aVar).D(3));
        }
    }

    public void b1() {
        try {
            this.f11497n = (((int) this.f11486c.getX()) + (this.f11486c.getWidth() / 2)) - (this.f11504u.o().getWidth() / 2);
            this.f11498o = (((int) this.f11486c.getY()) + (this.f11486c.getHeight() / 2)) - (this.f11504u.o().getHeight() / 2);
            this.f11504u.o().setX(this.f11497n);
            this.f11504u.o().setY(this.f11498o);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* renamed from: d1 */
    public void L0() {
        try {
            if (this.f11486c.getDisplay() == null) {
                return;
            }
            if (this.f11507x == null) {
                this.f11507x = androidx.camera.lifecycle.e.s(this);
            }
            this.f11507x.addListener(new Runnable() { // from class: com.cv.docscanner.cameraX.k1
                @Override // java.lang.Runnable
                public final void run() {
                    NewCameraXActivity.this.T0();
                }
            }, this.f11505v);
        } catch (Exception e10) {
            Toast.makeText(com.cv.lufick.common.helper.c.d(), o6.a.h(e10), 0).show();
        }
    }

    public void e1(com.cv.lufick.common.model.p pVar, boolean z10) {
        w4.v("CameraX: starting crop dialog");
        d0 d0Var = new d0();
        Bundle bundle = new Bundle();
        bundle.putBoolean(l0.f11661o, z10);
        bundle.putLong("DIALOG_FRAGMENT_IMAGE_DATA_MODAL_IDs", pVar.B());
        d0Var.setArguments(bundle);
        d0Var.show(getSupportFragmentManager().q(), "MagnifierImageCropHelper");
    }

    public void f1(Long l10) {
        this.f11496m = l10;
        if (this.f11503t == null) {
            h1(this.f11484a, true);
        }
        this.f11503t.A(this.f11496m);
        k0.C(l10);
        X0();
    }

    public void g1() {
        this.f11496m = null;
        this.f11503t.A(null);
    }

    public synchronized void h1(CaptureTypeMenuEnum captureTypeMenuEnum, boolean z10) {
        if (captureTypeMenuEnum == null) {
            captureTypeMenuEnum = CaptureTypeMenuEnum.DOCUMENT;
        }
        u4.j jVar = this.f11503t;
        if (jVar != null) {
            jVar.E();
        }
        u4.j r02 = r0(captureTypeMenuEnum);
        this.f11503t = r02;
        r02.z(this.f11495l, this.f11494k, this.f11496m);
        u4.j jVar2 = this.f11503t;
        jVar2.f53387h = z10;
        jVar2.D(new t4.a() { // from class: com.cv.docscanner.cameraX.o1
            @Override // t4.a
            public final void a() {
                NewCameraXActivity.this.U0();
            }
        });
        this.f11484a = captureTypeMenuEnum;
        x0 x0Var = this.f11504u;
        if (x0Var != null) {
            x0Var.M();
        }
        this.f11503t.t(0);
        if (this.f11504u == null) {
            return;
        }
        w4.v("CameraX: Switched mode to " + captureTypeMenuEnum.name());
    }

    public void i1() {
        if (!this.f11503t.f53384e) {
            return;
        }
        if (p0() != null) {
            p0().n0();
        }
        if (!this.C) {
            this.f11503t.u();
            if (this.f11503t.j()) {
                this.C = true;
                this.f11491h.setVisibility(0);
                this.H.setVisibility(0);
                this.I = System.currentTimeMillis();
                n0();
                return;
            }
            this.f11503t.C();
        } else if (System.currentTimeMillis() - this.I > 3000) {
            this.C = false;
        }
    }

    public void k0(androidx.camera.lifecycle.e eVar) {
        if (eVar != null) {
            int rotation = this.f11486c.getDisplay().getRotation();
            this.f11509z = new u.a().b(l0.f11648b).a();
            c.a aVar = new c.a();
            i0.a aVar2 = i0.a.f44721c;
            this.f11492i = new z1.a().n("Preview").b(rotation).j(aVar.d(aVar2).f(i0.d.f44733c).a()).e();
            this.f11493j = new d1.b().h(0).k(100).m(new c.a().d(aVar2).f(new i0.d(com.cv.lufick.common.misc.i.g(), 1)).c(1).a()).b(rotation).e();
            this.M = new o0.c().h(0).b(rotation).l(new c.a().d(aVar2).f(new i0.d(new Size(400, 300), 3)).a()).e();
            eVar.A();
            androidx.camera.core.n n10 = eVar.n(this, this.f11509z, this.M, this.f11492i, this.f11493j);
            this.N = n10;
            this.A = n10.c();
            this.f11492i.o0(this.f11486c.getSurfaceProvider());
            this.f11499p = this.N.b();
            try {
                androidx.camera.core.a2 o02 = this.f11493j.o0();
                if (o02 != null) {
                    Size a10 = o02.a();
                    w4.v("ImageCapture selected: " + a10.getWidth() + "x" + a10.getHeight());
                }
                androidx.camera.core.a2 h02 = this.f11492i.h0();
                if (h02 != null) {
                    Size a11 = h02.a();
                    w4.v("Preview selected: " + a11.getWidth() + "x" + a11.getHeight());
                }
            } catch (Throwable unused) {
            }
            w4.v("CameraX: preview completed: Quality=" + com.cv.lufick.common.misc.i.b().name());
            c1();
            this.f11503t.q();
            return;
        }
        throw new IllegalStateException("Camera initialization failed.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        Log.e("mytag", "onActivityResult: CameraActivit called ");
        super.onActivityResult(i10, i11, intent);
        if (i10 == 201 && i11 == -1) {
            if (intent != null) {
                ArrayList<Long> arrayList = (ArrayList) intent.getExtras().getSerializable("DELETED_IMAGES_ID");
                if (arrayList != null && !arrayList.isEmpty()) {
                    this.f11503t.v(arrayList);
                }
                X0();
            }
        } else if (i10 == 201 && i11 == 204) {
            if (intent != null) {
                ArrayList<Long> arrayList2 = (ArrayList) intent.getExtras().getSerializable("DELETED_IMAGES_ID");
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    this.f11503t.v(arrayList2);
                }
                long longExtra = intent.getLongExtra("IMAGE_ID", 0L);
                if (longExtra > 0) {
                    f1(Long.valueOf(longExtra));
                }
            }
        } else if (i10 == 201 && i11 == 203) {
            if (intent != null) {
                ArrayList<Long> arrayList3 = (ArrayList) intent.getExtras().getSerializable("DELETED_IMAGES_ID");
                if (arrayList3 != null && arrayList3.size() != 0) {
                    this.f11503t.v(arrayList3);
                }
                X0();
            }
        } else if (i10 == 12308 && i11 == -1) {
            try {
                ArrayList<Uri> a10 = NewGalleryActivity.f14978y.a(intent);
                com.cv.lufick.common.model.e F1 = CVDatabaseHandler.c2().F1(this.f11495l);
                if (a10 != null && a10.size() > 0) {
                    p6.b(this.f11485b, a10, this.f11494k, F1, false, "IMAGE_PICKER", 12308, 0);
                }
                finish();
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        } else {
            File file = null;
            if (i10 == 4 && i11 == -1) {
                ArrayList<Uri> a11 = NewGalleryActivity.f14978y.a(intent);
                if (a11 != null && a11.size() > 0) {
                    file = com.cv.lufick.common.helper.e0.q(a11.get(a11.size() - 1));
                }
                if (file != null && file.exists()) {
                    try {
                        if (this.f11503t instanceof u4.k0) {
                            j.a aVar = new j.a();
                            aVar.f53389b = file;
                            aVar.f53388a = -1L;
                            this.f11503t.n(file, aVar);
                        }
                    } catch (Throwable unused) {
                    }
                    u4.k0.P(this, file, true);
                    return;
                }
                Toast.makeText(this, q3.e(R.string.file_not_found), 0).show();
            } else if (i10 == 5 && i11 == -1) {
                ArrayList<Uri> a12 = NewGalleryActivity.f14978y.a(intent);
                if (a12.size() == 1) {
                    try {
                        if (this.f11503t instanceof u4.g0) {
                            ((u4.g0) this.f11503t).Y(xd.a.b(this, a12.get(0)), null, true);
                        }
                    } catch (Exception e11) {
                        o6.a.h(e11);
                    }
                }
            } else if (i10 == 201 && i11 == 12309) {
                k0.F();
                finish();
            } else if (i10 == 16061) {
                finish();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f11503t.e().size() > 0) {
            this.f11501r.w();
            return;
        }
        u4.j jVar = this.f11503t;
        if (jVar.f53383d && jVar.g() != null) {
            try {
                com.cv.lufick.common.helper.m0.f(this.f11503t.g().A());
            } catch (Exception e10) {
                Toast.makeText(this.f11485b, o6.a.h(e10), 0).show();
            }
        }
        super.onBackPressed();
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (this.S != i10 || this.T != i11) {
            this.S = i10;
            this.T = i11;
            this.f11486c.post(new Runnable() { // from class: com.cv.docscanner.cameraX.r1
                @Override // java.lang.Runnable
                public final void run() {
                    NewCameraXActivity.this.L0();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_new_camera_x);
        this.S = getResources().getConfiguration().screenWidthDp;
        this.T = getResources().getConfiguration().screenHeightDp;
        this.F = false;
        w4.i1();
        w4.v("NewCameraXActivity open");
        this.f11505v = androidx.core.content.b.getMainExecutor(this);
        this.f11506w = Executors.newSingleThreadExecutor();
        k0 k0Var = new k0(this.f11485b);
        this.f11500q = k0Var;
        k0Var.s();
        if (this.f11484a == CaptureTypeMenuEnum.SIGNATURE) {
            this.f11484a = CaptureTypeMenuEnum.DOCUMENT;
        }
        u0(bundle);
        this.f11486c.post(new Runnable() { // from class: com.cv.docscanner.cameraX.s1
            @Override // java.lang.Runnable
            public final void run() {
                NewCameraXActivity.this.O0();
            }
        });
        this.R = new c1(this, new c1.b() { // from class: com.cv.docscanner.cameraX.t1
            @Override // com.cv.docscanner.cameraX.c1.b
            public final void a() {
                NewCameraXActivity.this.l0();
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.F = true;
        this.f11500q.H();
        ExecutorService executorService = this.f11506w;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // androidx.appcompat.app.d, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 25 && i10 != 24) {
            return super.onKeyDown(i10, keyEvent);
        }
        if (k0.t()) {
            MaterialCardView materialCardView = this.f11487d;
            if (materialCardView != null) {
                materialCardView.performClick();
                return true;
            }
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.fragment.app.j, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f11503t.o();
        this.B.c();
        this.L.b();
        c1 c1Var = this.R;
        if (c1Var != null) {
            c1Var.h();
        }
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f11503t.s();
        this.B.d();
        this.L.e();
        c1 c1Var = this.R;
        if (c1Var != null) {
            c1Var.g();
        }
        c1();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        u4.j jVar = this.f11503t;
        if (jVar == null) {
            return;
        }
        jVar.y(bundle);
        bundle.putString(l0.f11659m, this.f11484a.name());
        bundle.putString(l0.f11660n, this.P.name());
        bundle.putBoolean("onlySignatureMenu", this.K);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        super.onStart();
        to.c.d().r(this);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStop() {
        super.onStop();
        to.c.d().w(this);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 2) {
            return false;
        }
        try {
            if (ei.d.k()) {
                ei.d.j();
                return false;
            }
        } catch (Exception unused) {
        }
        this.f11497n = ((int) motionEvent.getX()) - (this.f11504u.o().getWidth() / 2);
        this.f11498o = ((int) motionEvent.getY()) - (this.f11504u.o().getHeight() / 2);
        this.f11503t.r(view, motionEvent);
        q0(new b() { // from class: com.cv.docscanner.cameraX.d1
            @Override // com.cv.docscanner.cameraX.NewCameraXActivity.b
            public final void a() {
                NewCameraXActivity.P0();
            }
        });
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (p0() != null) {
            p0().N(z10);
        }
    }

    public u4.f p0() {
        u4.j jVar = this.f11503t;
        if (jVar instanceof u4.f) {
            return (u4.f) jVar;
        }
        return null;
    }

    public synchronized u4.j r0(CaptureTypeMenuEnum captureTypeMenuEnum) {
        u4.j kVar;
        if (this.f11502s.get(captureTypeMenuEnum) != null) {
            return this.f11502s.get(captureTypeMenuEnum);
        }
        if (captureTypeMenuEnum == CaptureTypeMenuEnum.ID) {
            kVar = new u4.p(this);
        } else if (captureTypeMenuEnum == CaptureTypeMenuEnum.PHOTO) {
            kVar = new u4.y(this);
        } else if (captureTypeMenuEnum == CaptureTypeMenuEnum.BOOK) {
            kVar = new u4.i(this);
        } else if (captureTypeMenuEnum == CaptureTypeMenuEnum.SIGNATURE) {
            kVar = new u4.k0(this);
        } else if (captureTypeMenuEnum == CaptureTypeMenuEnum.QR) {
            kVar = new u4.g0(this);
        } else if (captureTypeMenuEnum == CaptureTypeMenuEnum.OCR) {
            kVar = new u4.v(this);
        } else {
            kVar = new u4.k(this);
        }
        this.f11502s.put(captureTypeMenuEnum, kVar);
        return kVar;
    }

    @Override // com.lufick.globalappsmodule.theme.a
    public void setThemeStyles() {
        super.setThemeStyles();
        setTheme(R.style.CameraXActivityAdditionalStyle);
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void showToast(com.cv.lufick.common.misc.m mVar) {
        String str = mVar.f13736a;
        if (str != null) {
            Toast.makeText(this, str, 1).show();
        }
    }

    public Throwable t0(Throwable th2) {
        String d10 = o6.a.d(th2);
        if (w4.s(d10, "is supported on this camera")) {
            return new DSException(d10, th2, false);
        }
        if (w4.s(d10, "Cancelled by another startFocusAndMetering")) {
            return new DSException(d10, th2, false);
        }
        if (w4.s(d10, "Task was cancelled")) {
            return new DSException(d10, th2, false);
        }
        if (w4.s(d10, "Cancelled by cancelFocusAndMetering")) {
            return new DSException(d10, th2, false);
        }
        if (w4.s(d10, "Camera is not active")) {
            return new DSException("Camera is not active, Please restart the app.", th2, true);
        }
        return th2;
    }

    public boolean w0() {
        if (this.G.get() > 0) {
            return true;
        }
        return false;
    }

    public boolean x0() {
        if (!w0() && !this.C) {
            return false;
        }
        return true;
    }

    public boolean y0() {
        CaptureTypeMenuEnum captureTypeMenuEnum = this.f11484a;
        if (captureTypeMenuEnum != CaptureTypeMenuEnum.DOCUMENT && captureTypeMenuEnum != CaptureTypeMenuEnum.ID) {
            return false;
        }
        return true;
    }

    public boolean z0() {
        Long l10 = this.f11496m;
        if (l10 != null && l10.longValue() > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P0() {
    }
}
