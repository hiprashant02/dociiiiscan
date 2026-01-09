package com.inmobi.media;

import android.app.Activity;
import android.content.Intent;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.t3;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.media.P4;
import com.inmobi.media.Q3;
import java.lang.ref.WeakReference;
import java.util.Objects;
/* loaded from: classes4.dex */
public final class P4 implements L9 {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f21814a;

    /* renamed from: b  reason: collision with root package name */
    public InterfaceC1135x f21815b;

    /* renamed from: c  reason: collision with root package name */
    public P f21816c;

    /* renamed from: d  reason: collision with root package name */
    public RelativeLayout f21817d;

    /* renamed from: e  reason: collision with root package name */
    public Q3 f21818e;

    /* renamed from: f  reason: collision with root package name */
    public I9 f21819f;

    /* renamed from: g  reason: collision with root package name */
    public float f21820g;

    /* renamed from: h  reason: collision with root package name */
    public InterfaceC0879f5 f21821h;

    /* renamed from: i  reason: collision with root package name */
    public final O4 f21822i;

    /* renamed from: j  reason: collision with root package name */
    public final N4 f21823j;

    public P4(InMobiAdActivity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f21814a = new WeakReference(activity);
        this.f21819f = J9.a(N3.g());
        this.f21820g = 1.0f;
        this.f21822i = new O4(this);
        this.f21823j = new N4(this);
    }

    public final void a(Intent intent, SparseArray adContainers) {
        Q3 q32;
        Window window;
        kotlin.jvm.internal.r.g(intent, "intent");
        kotlin.jvm.internal.r.g(adContainers, "adContainers");
        if (intent.hasExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX")) {
            InterfaceC1135x interfaceC1135x = (InterfaceC1135x) adContainers.get(intent.getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", -1));
            if (interfaceC1135x == null) {
                b();
                return;
            }
            int intExtra = intent.getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", 0);
            if (intExtra == 0) {
                InterfaceC1121w fullScreenEventsListener = interfaceC1135x.getFullScreenEventsListener();
                if (fullScreenEventsListener != null) {
                    fullScreenEventsListener.a();
                }
                b();
                return;
            }
            if (intent.getBooleanExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", false) && (this.f21814a.get() instanceof InMobiAdActivity)) {
                Object obj = this.f21814a.get();
                kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
                if (!((InMobiAdActivity) obj).f21279g) {
                    Object obj2 = this.f21814a.get();
                    kotlin.jvm.internal.r.e(obj2, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
                    ((InMobiAdActivity) obj2).f21279g = true;
                    if (!(interfaceC1135x instanceof Ya) ? false : ((Ya) interfaceC1135x).H0) {
                        InterfaceC0879f5 interfaceC0879f5 = this.f21821h;
                        if (interfaceC0879f5 != null) {
                            ((C0894g5) interfaceC0879f5).a("InMobiActivityViewHandler", "showInImmersiveMode");
                        }
                        Object obj3 = this.f21814a.get();
                        InMobiAdActivity inMobiAdActivity = obj3 instanceof InMobiAdActivity ? (InMobiAdActivity) obj3 : null;
                        if (inMobiAdActivity != null && (window = inMobiAdActivity.getWindow()) != null) {
                            E3 e32 = E3.f21428a;
                            if (e32.z()) {
                                WindowManager.LayoutParams attributes = window.getAttributes();
                                attributes.layoutInDisplayCutoutMode = 3;
                                window.setAttributes(attributes);
                                androidx.core.view.d3.b(window, false);
                            } else if (e32.x()) {
                                WindowManager.LayoutParams attributes2 = window.getAttributes();
                                attributes2.layoutInDisplayCutoutMode = 1;
                                window.setAttributes(attributes2);
                                androidx.core.view.d3.b(window, false);
                            }
                            if (e32.z()) {
                                androidx.core.view.w4 a10 = androidx.core.view.d3.a(window, window.getDecorView());
                                if (a10 != null) {
                                    a10.e(2);
                                }
                                if (a10 != null) {
                                    a10.a(t3.m.g());
                                }
                                if (a10 != null) {
                                    a10.a(t3.m.a());
                                }
                            } else if (e32.F()) {
                                window.getDecorView().setSystemUiVisibility(5638);
                            }
                        }
                    } else {
                        Activity activity = (Activity) this.f21814a.get();
                        if (activity != null) {
                            kotlin.jvm.internal.r.g(activity, "<this>");
                            try {
                                activity.requestWindowFeature(1);
                                activity.getWindow().setFlags(1024, 1024);
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
            if ((200 == intExtra && !kotlin.jvm.internal.r.b("html", interfaceC1135x.getMarkupType())) || ((202 == intExtra && !kotlin.jvm.internal.r.b("htmlUrl", interfaceC1135x.getMarkupType())) || (201 == intExtra && !kotlin.jvm.internal.r.b("inmobiJson", interfaceC1135x.getMarkupType())))) {
                InterfaceC1121w fullScreenEventsListener2 = interfaceC1135x.getFullScreenEventsListener();
                if (fullScreenEventsListener2 != null) {
                    fullScreenEventsListener2.a();
                }
                b();
                return;
            }
            try {
                this.f21815b = interfaceC1135x;
                interfaceC1135x.setFullScreenActivityContext((Activity) this.f21814a.get());
                a();
                Activity activity2 = (Activity) this.f21814a.get();
                if (activity2 != null) {
                    RelativeLayout relativeLayout = new RelativeLayout(activity2);
                    relativeLayout.setId(65534);
                    this.f21817d = relativeLayout;
                }
                a(interfaceC1135x);
                P p10 = this.f21816c;
                if (p10 != null) {
                    p10.f();
                }
                Activity activity3 = (Activity) this.f21814a.get();
                if (activity3 != null) {
                    FrameLayout frameLayout = (FrameLayout) activity3.findViewById(16908290);
                    RelativeLayout relativeLayout2 = frameLayout != null ? (RelativeLayout) frameLayout.findViewById(65519) : null;
                    RelativeLayout relativeLayout3 = this.f21817d;
                    if (relativeLayout3 != null && relativeLayout2 != null) {
                        RelativeLayout relativeLayout4 = (RelativeLayout) relativeLayout2.findViewById(65534);
                        if (relativeLayout4 != null) {
                            relativeLayout2.removeView(relativeLayout4);
                        }
                        relativeLayout2.addView(relativeLayout3);
                        P p11 = this.f21816c;
                        if (p11 != null) {
                            p11.e();
                        }
                    }
                }
                if (interfaceC1135x instanceof Ya) {
                    ((Ya) interfaceC1135x).setEmbeddedBrowserJSCallbacks(this.f21823j);
                }
                if ((interfaceC1135x instanceof Ya) && (q32 = this.f21818e) != null) {
                    q32.setUserLeftApplicationListener(((Ya) interfaceC1135x).getListener());
                    return;
                }
                return;
            } catch (Exception e10) {
                interfaceC1135x.setFullScreenActivityContext(null);
                InterfaceC1121w fullScreenEventsListener3 = interfaceC1135x.getFullScreenEventsListener();
                if (fullScreenEventsListener3 != null) {
                    fullScreenEventsListener3.a();
                }
                b();
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
                return;
            }
        }
        b();
    }

    public final void b() {
        Activity activity = (Activity) this.f21814a.get();
        if (!(activity instanceof InMobiAdActivity)) {
            return;
        }
        ((InMobiAdActivity) activity).finish();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        if (com.inmobi.media.AbstractC1152y2.a(r0) == true) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            r5 = this;
            com.inmobi.media.Q3 r0 = r5.f21818e
            if (r0 != 0) goto L5
            return
        L5:
            com.inmobi.media.x r0 = r5.f21815b
            r1 = 1
            if (r0 == 0) goto L2e
            boolean r2 = r0 instanceof com.inmobi.media.Ya
            if (r2 != 0) goto L10
            r0 = 0
            goto L14
        L10:
            com.inmobi.media.Ya r0 = (com.inmobi.media.Ya) r0
            boolean r0 = r0.H0
        L14:
            if (r0 != 0) goto L29
            java.lang.ref.WeakReference r0 = r5.f21814a
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            if (r0 == 0) goto L2e
            kotlin.jvm.internal.r.d(r0)
            boolean r0 = com.inmobi.media.AbstractC1152y2.a(r0)
            if (r0 != r1) goto L2e
        L29:
            com.inmobi.media.O3 r0 = com.inmobi.media.N3.h()
            goto L32
        L2e:
            com.inmobi.media.O3 r0 = com.inmobi.media.N3.d()
        L32:
            int r2 = r0.f21781a
            float r2 = (float) r2
            float r3 = r0.f21783c
            float r2 = r2 * r3
            int r0 = r0.f21782b
            float r0 = (float) r0
            float r0 = r0 * r3
            com.inmobi.media.I9 r3 = r5.f21819f
            boolean r3 = com.inmobi.media.J9.b(r3)
            r4 = -1
            if (r3 == 0) goto L52
            float r0 = (float) r1
            float r1 = r5.f21820g
            float r0 = r0 - r1
            float r0 = r0 * r2
            int r0 = lk.a.b(r0)
            r5.a(r0, r4)
            goto L5e
        L52:
            float r1 = (float) r1
            float r2 = r5.f21820g
            float r1 = r1 - r2
            float r1 = r1 * r0
            int r0 = lk.a.b(r1)
            r5.a(r4, r0)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P4.c():void");
    }

    public final void d() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        try {
            final Q3 q32 = this.f21818e;
            if (q32 != null) {
                ViewParent parent = q32.getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    viewGroup.removeView(q32);
                }
                ViewParent parent2 = q32.getParent();
                if (parent2 instanceof ViewGroup) {
                    viewGroup2 = (ViewGroup) parent2;
                } else {
                    viewGroup2 = null;
                }
                if (viewGroup2 != null) {
                    viewGroup2.post(new Runnable() { // from class: af.c2
                        @Override // java.lang.Runnable
                        public final void run() {
                            P4.a(Q3.this);
                        }
                    });
                }
            }
            Q3 q33 = this.f21818e;
            if (q33 != null) {
                Y3 y32 = q33.f21899c;
                if (y32 != null) {
                    y32.destroy();
                }
                q33.f21899c = null;
                q33.f21900d = null;
                q33.f21901e = null;
                Pd pd2 = q33.f21903g;
                if (pd2 != null) {
                    pd2.a();
                }
                q33.removeAllViews();
            }
            this.f21818e = null;
        } catch (Exception unused) {
        }
    }

    public final void a() {
        Activity activity = (Activity) this.f21814a.get();
        if (activity == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(16908290);
        if ((frameLayout != null ? (RelativeLayout) frameLayout.findViewById(65519) : null) != null) {
            return;
        }
        RelativeLayout relativeLayout = new RelativeLayout(activity);
        relativeLayout.setId(65519);
        relativeLayout.setBackgroundColor(0);
        frameLayout.removeAllViews();
        frameLayout.addView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
        r1 = new com.inmobi.media.D4(r4.f21814a, r5, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.inmobi.media.InterfaceC1135x r5) {
        /*
            r4 = this;
            java.lang.ref.WeakReference r0 = r4.f21814a
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            android.widget.RelativeLayout r0 = r4.f21817d
            if (r0 != 0) goto L10
            return
        L10:
            java.lang.String r1 = r5.getMarkupType()
            int r2 = r1.hashCode()
            r3 = -1084172778(0xffffffffbf60d616, float:-0.8782667)
            if (r2 == r3) goto L40
            r3 = 3213227(0x3107ab, float:4.50269E-39)
            if (r2 == r3) goto L30
            r3 = 1236050372(0x49aca1c4, float:1414200.5)
            if (r2 != r3) goto L67
            java.lang.String r2 = "htmlUrl"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L67
            goto L38
        L30:
            java.lang.String r2 = "html"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L67
        L38:
            com.inmobi.media.D4 r1 = new com.inmobi.media.D4
            java.lang.ref.WeakReference r2 = r4.f21814a
            r1.<init>(r2, r5, r0)
            goto L4f
        L40:
            java.lang.String r2 = "inmobiJson"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L67
            com.inmobi.media.b6 r1 = new com.inmobi.media.b6
            java.lang.ref.WeakReference r2 = r4.f21814a
            r1.<init>(r2, r5, r0)
        L4f:
            r4.f21816c = r1
            com.inmobi.media.I9 r0 = r4.f21819f
            r1.a(r0)
            float r0 = r4.f21820g
            r1.f21799c = r0
            boolean r0 = r5 instanceof com.inmobi.media.Ya
            if (r0 != 0) goto L60
            r5 = 0
            goto L64
        L60:
            com.inmobi.media.Ya r5 = (com.inmobi.media.Ya) r5
            boolean r5 = r5.H0
        L64:
            r1.f21800d = r5
            return
        L67:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "InMobiActivityViewHandler: Unknown Markup type"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P4.a(com.inmobi.media.x):void");
    }

    @Override // com.inmobi.media.L9
    public final void a(I9 orientation) {
        kotlin.jvm.internal.r.g(orientation, "orientation");
        if (((Activity) this.f21814a.get()) == null) {
            return;
        }
        P p10 = this.f21816c;
        if (p10 != null) {
            p10.a(orientation);
        }
        I9 i92 = this.f21819f;
        if (i92 != orientation && J9.b(i92) != J9.b(orientation)) {
            Objects.toString(orientation);
            this.f21819f = orientation;
            P p11 = this.f21816c;
            if (p11 != null) {
                p11.e();
            }
            c();
            return;
        }
        Objects.toString(orientation);
        this.f21819f = orientation;
    }

    public static final void a(P4 p42) {
        p42.f21820g = 1.0f;
        P p10 = p42.f21816c;
        if (p10 != null) {
            p10.f21799c = 1.0f;
            p10.e();
        }
        Q3 q32 = p42.f21818e;
        if (q32 != null) {
            q32.setLayoutParams(new RelativeLayout.LayoutParams(0, 0));
        }
        p42.d();
    }

    public static final void a(Q3 this_run) {
        kotlin.jvm.internal.r.g(this_run, "$this_run");
        this_run.getParent().requestLayout();
    }

    public final void a(int i10, int i11) {
        RelativeLayout.LayoutParams layoutParams;
        Activity activity = (Activity) this.f21814a.get();
        if (activity == null) {
            return;
        }
        J9.b(this.f21819f);
        if (J9.b(this.f21819f)) {
            layoutParams = new RelativeLayout.LayoutParams(i10, i11);
            layoutParams.addRule(11);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(i10, i11);
            layoutParams.addRule(12);
        }
        RelativeLayout relativeLayout = (RelativeLayout) ((FrameLayout) activity.findViewById(16908290)).findViewById(65519);
        kotlin.jvm.internal.r.d(relativeLayout);
        if (((RelativeLayout) relativeLayout.findViewById(65518)) != null) {
            Q3 q32 = this.f21818e;
            if (q32 == null) {
                return;
            }
            q32.setLayoutParams(layoutParams);
            return;
        }
        Q3 q33 = this.f21818e;
        if (q33 != null) {
            relativeLayout.addView(q33, layoutParams);
        }
    }
}
