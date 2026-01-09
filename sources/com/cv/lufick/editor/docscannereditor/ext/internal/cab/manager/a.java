package com.cv.lufick.editor.docscannereditor.ext.internal.cab.manager;

import android.hardware.Camera;
import com.cv.lufick.editor.docscannereditor.ext.internal.cab.models.CamFlash;
import com.cv.lufick.editor.docscannereditor.ext.internal.cab.models.CamFocalPoint;
import com.cv.lufick.editor.docscannereditor.ext.internal.cab.models.CamSide;
import com.cv.lufick.editor.docscannereditor.ext.internal.cab.models.FlickerFrequency;
import com.cv.lufick.editor.docscannereditor.ext.internal.cab.models.FootageScenery;
import com.cv.lufick.editor.docscannereditor.ext.internal.cab.models.WBalnc;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.List;
/* compiled from: MainCam.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: g  reason: collision with root package name */
    private static final boolean f14069g = h();

    /* renamed from: h  reason: collision with root package name */
    public static Camera.PreviewCallback f14070h = new C0285a();

    /* renamed from: i  reason: collision with root package name */
    private static Camera f14071i = null;

    /* renamed from: j  reason: collision with root package name */
    private static a f14072j;

    /* renamed from: b  reason: collision with root package name */
    private int f14074b;

    /* renamed from: e  reason: collision with root package name */
    private d f14077e;

    /* renamed from: c  reason: collision with root package name */
    private int f14075c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f14076d = 0;

    /* renamed from: f  reason: collision with root package name */
    private b f14078f = null;

    /* renamed from: a  reason: collision with root package name */
    private final c f14073a = new c();

    /* compiled from: MainCam.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(boolean z10, a aVar);
    }

    /* compiled from: MainCam.java */
    /* loaded from: classes2.dex */
    public class c {

        /* renamed from: l  reason: collision with root package name */
        private Camera.Parameters f14090l;

        /* renamed from: q  reason: collision with root package name */
        private final Camera.AutoFocusCallback f14095q;

        /* renamed from: c  reason: collision with root package name */
        protected final boolean f14081c = false;

        /* renamed from: a  reason: collision with root package name */
        protected final WBalnc f14079a = WBalnc.WB_SELF_ACTING;

        /* renamed from: b  reason: collision with root package name */
        protected final FlickerFrequency f14080b = FlickerFrequency.SELF_ACTING;

        /* renamed from: d  reason: collision with root package name */
        protected CamSide f14082d = CamSide.REAR_SIDE;

        /* renamed from: e  reason: collision with root package name */
        protected CamFocalPoint f14083e = CamFocalPoint.CONTINUOUS_PICTURE;

        /* renamed from: f  reason: collision with root package name */
        protected FootageScenery f14084f = FootageScenery.SC_SELF_ACTING;

        /* renamed from: g  reason: collision with root package name */
        protected CamFlash f14085g = CamFlash.OFF;

        /* renamed from: h  reason: collision with root package name */
        protected int[] f14086h = null;

        /* renamed from: i  reason: collision with root package name */
        int f14087i = SubsamplingScaleImageView.ORIENTATION_180;

        /* renamed from: j  reason: collision with root package name */
        int f14088j = SubsamplingScaleImageView.ORIENTATION_180;

        /* renamed from: k  reason: collision with root package name */
        private Camera.CameraInfo f14089k = null;

        /* renamed from: m  reason: collision with root package name */
        private boolean f14091m = false;

        /* renamed from: n  reason: collision with root package name */
        private boolean f14092n = false;

        /* renamed from: o  reason: collision with root package name */
        private boolean f14093o = false;

        /* renamed from: p  reason: collision with root package name */
        private int f14094p = 0;

        /* renamed from: r  reason: collision with root package name */
        private int[] f14096r = {-1, -1, -1};

        /* compiled from: MainCam.java */
        /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cab.manager.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class C0286a implements Camera.AutoFocusCallback {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a f14098a;

            C0286a(a aVar) {
                this.f14098a = aVar;
            }

            @Override // android.hardware.Camera.AutoFocusCallback
            public void onAutoFocus(boolean z10, Camera camera) {
                if (z10) {
                    c.this.f14094p = 0;
                } else if (c.b(c.this) < 3) {
                    try {
                        camera.autoFocus(this);
                    } catch (Exception e10) {
                        o6.a.h(e10);
                    }
                }
                if (a.this.f14078f != null) {
                    a.this.f14078f.a(z10, a.g());
                }
            }
        }

        public c() {
            this.f14095q = new C0286a(a.this);
        }

        static /* synthetic */ int b(c cVar) {
            int i10 = cVar.f14094p;
            cVar.f14094p = i10 + 1;
            return i10;
        }

        private synchronized Camera.Parameters f() {
            Camera.Parameters parameters;
            if (this.f14090l == null && a.f14069g) {
                Camera d10 = a.this.d();
                if (d10 != null) {
                    parameters = d10.getParameters();
                } else {
                    parameters = null;
                }
                this.f14090l = parameters;
            }
            return this.f14090l;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private <T> T g(java.lang.String r8, T r9, java.lang.Object[] r10) {
            /*
                r7 = this;
                android.hardware.Camera$Parameters r0 = r7.f()
                r1 = 0
                if (r0 == 0) goto L58
                r2 = 0
                java.lang.Class r3 = r0.getClass()     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.SecurityException -> L33
                java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.SecurityException -> L33
                java.lang.reflect.Method r8 = r3.getMethod(r8, r4)     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.SecurityException -> L33
                java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.SecurityException -> L33
                java.lang.Object r3 = r8.invoke(r0, r3)     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.SecurityException -> L33
                boolean r4 = r3 instanceof java.util.List     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.SecurityException -> L33
                if (r4 == 0) goto L37
                java.util.List r3 = (java.util.List) r3     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.SecurityException -> L33
                int r3 = r3.size()     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.SecurityException -> L33
                if (r3 <= 0) goto L37
                java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.SecurityException -> L33
                java.lang.Object r8 = r8.invoke(r0, r3)     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.SecurityException -> L33
                java.util.List r8 = (java.util.List) r8     // Catch: java.lang.IllegalAccessException -> L2d java.lang.reflect.InvocationTargetException -> L2f java.lang.NoSuchMethodException -> L31 java.lang.SecurityException -> L33
                goto L38
            L2d:
                r8 = move-exception
                goto L34
            L2f:
                r8 = move-exception
                goto L34
            L31:
                r8 = move-exception
                goto L34
            L33:
                r8 = move-exception
            L34:
                o6.a.h(r8)
            L37:
                r8 = r1
            L38:
                if (r8 == 0) goto L58
                r0 = 1
                if (r9 != 0) goto L3f
                r3 = r0
                goto L40
            L3f:
                r3 = r2
            L40:
                int r4 = r10.length
            L41:
                if (r2 >= r4) goto L58
                r5 = r10[r2]
                if (r3 != 0) goto L4d
                boolean r6 = r5.equals(r9)
                if (r6 == 0) goto L55
            L4d:
                boolean r3 = r8.contains(r5)
                if (r3 == 0) goto L54
                return r5
            L54:
                r3 = r0
            L55:
                int r2 = r2 + 1
                goto L41
            L58:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.editor.docscannereditor.ext.internal.cab.manager.a.c.g(java.lang.String, java.lang.Object, java.lang.Object[]):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(List<Camera.Area> list) {
            Camera d10;
            Camera.Parameters f10 = f();
            if (f10 != null && (d10 = a.this.d()) != null) {
                try {
                    d10.cancelAutoFocus();
                } catch (Exception e10) {
                    o6.a.h(e10);
                }
                this.f14083e = CamFocalPoint.SELF_ACTING;
                CamFocalPoint e11 = e();
                if (e11 != null) {
                    f10.setFocusMode(e11.value);
                }
                if (f10.getMaxNumFocusAreas() > 0) {
                    f10.setFocusAreas(list);
                }
                if (f10.getMaxNumMeteringAreas() > 0) {
                    f10.setMeteringAreas(list);
                }
                try {
                    d10.setParameters(f10);
                    d10.autoFocus(this.f14095q);
                    this.f14094p = 0;
                } catch (RuntimeException e12) {
                    o6.a.h(e12);
                }
            }
        }

        public CamSide d() {
            return this.f14082d;
        }

        public CamFocalPoint e() {
            return CamFocalPoint.get((String) g("getSupportedFocusModes", this.f14083e.value, w7.b.f54148c));
        }
    }

    /* compiled from: MainCam.java */
    /* loaded from: classes2.dex */
    public interface d {
    }

    private a() {
        this.f14074b = 0;
        this.f14074b = Camera.getNumberOfCameras();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Camera d() {
        return f14071i;
    }

    public static synchronized a g() {
        a aVar;
        synchronized (a.class) {
            if (f14072j == null) {
                f14072j = new a();
            }
            aVar = f14072j;
        }
        return aVar;
    }

    public static synchronized boolean h() {
        boolean hasSystemFeature;
        synchronized (a.class) {
            hasSystemFeature = com.cv.lufick.common.helper.c.d().getPackageManager().hasSystemFeature("android.hardware.camera.any");
        }
        return hasSystemFeature;
    }

    public CamSide e() {
        return this.f14073a.d();
    }

    public synchronized CamFlash f() {
        return this.f14073a.f14085g;
    }

    public void i(b bVar) {
        this.f14078f = bVar;
    }

    public synchronized void j(List<Camera.Area> list) {
        Camera camera;
        if (f14069g) {
            camera = d();
        } else {
            camera = null;
        }
        if (camera != null) {
            this.f14073a.h(list);
        }
    }

    public void k(d dVar) {
        this.f14077e = dVar;
    }

    /* compiled from: MainCam.java */
    /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cab.manager.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0285a implements Camera.PreviewCallback {
        C0285a() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
        }
    }
}
