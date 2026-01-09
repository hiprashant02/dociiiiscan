package com.inmobi.ads.rendering;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.inmobi.media.AbstractC0810ab;
import com.inmobi.media.AbstractC1152y2;
import com.inmobi.media.C0894g5;
import com.inmobi.media.C1083t3;
import com.inmobi.media.E3;
import com.inmobi.media.InterfaceC0879f5;
import com.inmobi.media.InterfaceC1121w;
import com.inmobi.media.InterfaceC1135x;
import com.inmobi.media.K9;
import com.inmobi.media.N3;
import com.inmobi.media.P;
import com.inmobi.media.P4;
import com.inmobi.media.Pd;
import com.inmobi.media.Q3;
import com.inmobi.media.R4;
import com.inmobi.media.T4;
import com.inmobi.media.U3;
import com.inmobi.media.Y3;
import com.inmobi.media.Ya;
import com.ironsource.b9;
import kotlin.jvm.internal.r;
import ze.a;
import ze.b;
import ze.c;
import ze.d;
import ze.e;
/* loaded from: classes2.dex */
public final class InMobiAdActivity extends Activity {

    /* renamed from: k  reason: collision with root package name */
    public static final SparseArray f21270k = new SparseArray();

    /* renamed from: l  reason: collision with root package name */
    public static Ya f21271l;

    /* renamed from: m  reason: collision with root package name */
    public static AbstractC0810ab f21272m;

    /* renamed from: a  reason: collision with root package name */
    public R4 f21273a;

    /* renamed from: b  reason: collision with root package name */
    public P4 f21274b;

    /* renamed from: c  reason: collision with root package name */
    public Ya f21275c;

    /* renamed from: d  reason: collision with root package name */
    public int f21276d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f21277e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f21278f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f21279g;

    /* renamed from: h  reason: collision with root package name */
    public InterfaceC0879f5 f21280h;

    /* renamed from: i  reason: collision with root package name */
    public Pd f21281i;

    /* renamed from: j  reason: collision with root package name */
    public OnBackInvokedCallback f21282j;

    public static final void a(InMobiAdActivity this$0) {
        r.g(this$0, "this$0");
        this$0.a();
    }

    public static final boolean b(InMobiAdActivity this$0, View view, MotionEvent motionEvent) {
        U3 u32;
        r.g(this$0, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            Ya ya2 = this$0.f21275c;
            if (ya2 != null && (u32 = ya2.f22150o0) != null) {
                U3.a(u32, 6, true, null, 12);
            }
            Ya ya3 = this$0.f21275c;
            if (ya3 != null) {
                ya3.reload();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean c(InMobiAdActivity this$0, View view, MotionEvent motionEvent) {
        U3 u32;
        r.g(this$0, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            Ya ya2 = this$0.f21275c;
            if (ya2 != null && ya2.canGoBack()) {
                Ya ya3 = this$0.f21275c;
                if (ya3 != null) {
                    ya3.goBack();
                }
            } else {
                Ya ya4 = this$0.f21275c;
                if (ya4 != null && (u32 = ya4.f22150o0) != null) {
                    U3.a(u32, 5, true, null, 12);
                }
                this$0.f21277e = true;
                this$0.finish();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean d(InMobiAdActivity this$0, View view, MotionEvent motionEvent) {
        Ya ya2;
        r.g(this$0, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            Ya ya3 = this$0.f21275c;
            if (ya3 != null && ya3.canGoForward() && (ya2 = this$0.f21275c) != null) {
                ya2.goForward();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        r.g(newConfig, "newConfig");
        InterfaceC0879f5 interfaceC0879f5 = this.f21280h;
        if (interfaceC0879f5 != null) {
            r.f("InMobiAdActivity", "TAG");
            ((C0894g5) interfaceC0879f5).c("InMobiAdActivity", "onConfigChanged");
        }
        super.onConfigurationChanged(newConfig);
        R4 r42 = this.f21273a;
        if (r42 != null) {
            r42.b();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007e, code lost:
        if (r1 == null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e1 A[Catch: Exception -> 0x0264, TryCatch #2 {Exception -> 0x0264, blocks: (B:64:0x01d0, B:68:0x01e6, B:72:0x01f0, B:75:0x01f6, B:71:0x01eb, B:67:0x01e1), top: B:110:0x01d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01eb A[Catch: Exception -> 0x0264, TryCatch #2 {Exception -> 0x0264, blocks: (B:64:0x01d0, B:68:0x01e6, B:72:0x01f0, B:75:0x01f6, B:71:0x01eb, B:67:0x01e1), top: B:110:0x01d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0209 A[Catch: Exception -> 0x0262, TryCatch #3 {Exception -> 0x0262, blocks: (B:78:0x01ff, B:80:0x0205, B:82:0x0209, B:83:0x020c, B:85:0x0234, B:86:0x023c, B:88:0x0240, B:89:0x0243, B:91:0x0247, B:92:0x024c), top: B:112:0x01ff }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0234 A[Catch: Exception -> 0x0262, TryCatch #3 {Exception -> 0x0262, blocks: (B:78:0x01ff, B:80:0x0205, B:82:0x0209, B:83:0x020c, B:85:0x0234, B:86:0x023c, B:88:0x0240, B:89:0x0243, B:91:0x0247, B:92:0x024c), top: B:112:0x01ff }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0240 A[Catch: Exception -> 0x0262, TryCatch #3 {Exception -> 0x0262, blocks: (B:78:0x01ff, B:80:0x0205, B:82:0x0209, B:83:0x020c, B:85:0x0234, B:86:0x023c, B:88:0x0240, B:89:0x0243, B:91:0x0247, B:92:0x024c), top: B:112:0x01ff }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0247 A[Catch: Exception -> 0x0262, TryCatch #3 {Exception -> 0x0262, blocks: (B:78:0x01ff, B:80:0x0205, B:82:0x0209, B:83:0x020c, B:85:0x0234, B:86:0x023c, B:88:0x0240, B:89:0x0243, B:91:0x0247, B:92:0x024c), top: B:112:0x01ff }] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r35) {
        /*
            Method dump skipped, instructions count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.ads.rendering.InMobiAdActivity.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        Ya ya2;
        U3 u32;
        InterfaceC1121w fullScreenEventsListener;
        InterfaceC0879f5 interfaceC0879f5 = this.f21280h;
        if (interfaceC0879f5 != null) {
            r.f("InMobiAdActivity", "TAG");
            ((C0894g5) interfaceC0879f5).c("InMobiAdActivity", "onDestroy");
        }
        if (this.f21277e) {
            int i10 = this.f21276d;
            if (100 == i10) {
                Ya ya3 = this.f21275c;
                if (ya3 != null && (fullScreenEventsListener = ya3.getFullScreenEventsListener()) != null) {
                    try {
                        fullScreenEventsListener.b(this.f21275c);
                        Ya ya4 = this.f21275c;
                        r.d(ya4);
                        ya4.b();
                        R4 r42 = this.f21273a;
                        if (r42 == null) {
                            r.x("orientationHandler");
                            r42 = null;
                        }
                        Ya orientationListener = this.f21275c;
                        r.d(orientationListener);
                        r42.getClass();
                        r.g(orientationListener, "orientationListener");
                        r42.f21926b.remove(orientationListener);
                        r42.a();
                        this.f21275c = null;
                    } catch (Exception unused) {
                    }
                }
            } else if (102 == i10) {
                P4 orientationListener2 = this.f21274b;
                if (orientationListener2 != null) {
                    R4 r43 = this.f21273a;
                    if (r43 == null) {
                        r.x("orientationHandler");
                        r43 = null;
                    }
                    r43.getClass();
                    r.g(orientationListener2, "orientationListener");
                    r43.f21926b.remove(orientationListener2);
                    r43.a();
                    P p10 = orientationListener2.f21816c;
                    if (p10 != null) {
                        p10.b();
                    }
                    RelativeLayout relativeLayout = orientationListener2.f21817d;
                    if (relativeLayout != null) {
                        relativeLayout.removeAllViews();
                    }
                    Q3 q32 = orientationListener2.f21818e;
                    if (q32 != null) {
                        Y3 y32 = q32.f21899c;
                        if (y32 != null) {
                            y32.destroy();
                        }
                        q32.f21899c = null;
                        q32.f21900d = null;
                        q32.f21901e = null;
                        Pd pd2 = q32.f21903g;
                        if (pd2 != null) {
                            pd2.a();
                        }
                        q32.removeAllViews();
                    }
                    orientationListener2.f21814a.clear();
                    orientationListener2.f21815b = null;
                    orientationListener2.f21816c = null;
                    orientationListener2.f21817d = null;
                    orientationListener2.f21818e = null;
                }
                this.f21274b = null;
            }
        } else {
            int i11 = this.f21276d;
            if (100 != i11 && 102 == i11) {
                P4 orientationListener3 = this.f21274b;
                if (orientationListener3 != null) {
                    R4 r44 = this.f21273a;
                    if (r44 == null) {
                        r.x("orientationHandler");
                        r44 = null;
                    }
                    r44.getClass();
                    r.g(orientationListener3, "orientationListener");
                    r44.f21926b.remove(orientationListener3);
                    r44.a();
                    P p11 = orientationListener3.f21816c;
                    if (p11 != null) {
                        p11.b();
                    }
                    RelativeLayout relativeLayout2 = orientationListener3.f21817d;
                    if (relativeLayout2 != null) {
                        relativeLayout2.removeAllViews();
                    }
                    Q3 q33 = orientationListener3.f21818e;
                    if (q33 != null) {
                        Y3 y33 = q33.f21899c;
                        if (y33 != null) {
                            y33.destroy();
                        }
                        q33.f21899c = null;
                        q33.f21900d = null;
                        q33.f21901e = null;
                        Pd pd3 = q33.f21903g;
                        if (pd3 != null) {
                            pd3.a();
                        }
                        q33.removeAllViews();
                    }
                    orientationListener3.f21814a.clear();
                    orientationListener3.f21815b = null;
                    orientationListener3.f21816c = null;
                    orientationListener3.f21817d = null;
                    orientationListener3.f21818e = null;
                }
                this.f21274b = null;
            }
            if (100 == this.f21276d && (ya2 = this.f21275c) != null && (u32 = ya2.f22150o0) != null) {
                U3.a(u32, 9, true, null, 12);
            }
        }
        Pd pd4 = this.f21281i;
        if (pd4 != null) {
            pd4.a();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z10) {
        P4 p42;
        R4 r42;
        InterfaceC0879f5 interfaceC0879f5 = this.f21280h;
        if (interfaceC0879f5 != null) {
            r.f("InMobiAdActivity", "TAG");
            ((C0894g5) interfaceC0879f5).c("InMobiAdActivity", "multiWindow mode - " + z10);
        }
        super.onMultiWindowModeChanged(z10);
        if (z10 || (p42 = this.f21274b) == null) {
            return;
        }
        InterfaceC1135x interfaceC1135x = p42.f21815b;
        K9 orientationProperties = (interfaceC1135x == null || !(interfaceC1135x instanceof Ya)) ? null : ((Ya) interfaceC1135x).getOrientationProperties();
        if (orientationProperties == null || (r42 = this.f21273a) == null) {
            return;
        }
        r42.a(orientationProperties);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        r.g(intent, "intent");
        InterfaceC0879f5 interfaceC0879f5 = this.f21280h;
        if (interfaceC0879f5 != null) {
            r.f("InMobiAdActivity", "TAG");
            ((C0894g5) interfaceC0879f5).c("InMobiAdActivity", "onNewIntent");
        }
        super.onNewIntent(intent);
        this.f21278f = false;
        this.f21275c = null;
        setIntent(intent);
        P4 p42 = this.f21274b;
        if (p42 != null) {
            SparseArray adContainers = f21270k;
            r.g(intent, "intent");
            r.g(adContainers, "adContainers");
            p42.a(intent, adContainers);
            P p10 = p42.f21816c;
            if (p10 != null) {
                p10.g();
            }
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        P4 p42;
        P p10;
        InterfaceC1121w fullScreenEventsListener;
        InterfaceC0879f5 interfaceC0879f5 = this.f21280h;
        if (interfaceC0879f5 != null) {
            r.f("InMobiAdActivity", "TAG");
            ((C0894g5) interfaceC0879f5).c("InMobiAdActivity", b9.h.f23649u0);
        }
        super.onResume();
        if (!this.f21277e) {
            int i10 = this.f21276d;
            if (100 == i10) {
                Ya ya2 = this.f21275c;
                if (ya2 != null && (fullScreenEventsListener = ya2.getFullScreenEventsListener()) != null) {
                    try {
                        if (!this.f21278f) {
                            this.f21278f = true;
                            fullScreenEventsListener.a(this.f21275c);
                        }
                    } catch (Exception unused) {
                    }
                }
            } else if (102 == i10 && (p42 = this.f21274b) != null && (p10 = p42.f21816c) != null) {
                p10.c();
            }
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        P4 p42;
        Window window;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        InterfaceC0879f5 interfaceC0879f5 = this.f21280h;
        if (interfaceC0879f5 != null) {
            r.f("InMobiAdActivity", "TAG");
            ((C0894g5) interfaceC0879f5).c("InMobiAdActivity", "onStart");
        }
        super.onStart();
        E3 e32 = E3.f21428a;
        InMobiAdActivity inMobiAdActivity = null;
        boolean z10 = false;
        if (e32.B()) {
            if (this.f21282j == null) {
                this.f21282j = new e(this);
            }
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            OnBackInvokedCallback onBackInvokedCallback = this.f21282j;
            if (onBackInvokedCallback == null) {
                r.x("backInvokedCallback");
                onBackInvokedCallback = null;
            }
            onBackInvokedDispatcher.registerOnBackInvokedCallback(0, onBackInvokedCallback);
        }
        if (!this.f21277e && 102 == this.f21276d && (p42 = this.f21274b) != null) {
            P p10 = p42.f21816c;
            if (p10 != null) {
                p10.g();
            }
            InterfaceC1135x interfaceC1135x = p42.f21815b;
            if (interfaceC1135x != null) {
                if (interfaceC1135x instanceof Ya) {
                    z10 = ((Ya) interfaceC1135x).H0;
                }
                if (z10 && !e32.z() && e32.F()) {
                    Object obj = p42.f21814a.get();
                    if (obj instanceof InMobiAdActivity) {
                        inMobiAdActivity = (InMobiAdActivity) obj;
                    }
                    if (inMobiAdActivity != null && (window = inMobiAdActivity.getWindow()) != null) {
                        window.getDecorView().setSystemUiVisibility(5638);
                    }
                }
            }
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        P4 p42;
        P p10;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        InterfaceC0879f5 interfaceC0879f5 = this.f21280h;
        if (interfaceC0879f5 != null) {
            r.f("InMobiAdActivity", "TAG");
            ((C0894g5) interfaceC0879f5).c("InMobiAdActivity", "onStop");
        }
        super.onStop();
        if (E3.f21428a.B() && this.f21282j != null) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            OnBackInvokedCallback onBackInvokedCallback = this.f21282j;
            if (onBackInvokedCallback == null) {
                r.x("backInvokedCallback");
                onBackInvokedCallback = null;
            }
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
        }
        if (!this.f21277e && (p42 = this.f21274b) != null && (p10 = p42.f21816c) != null) {
            p10.d();
        }
    }

    public final void a(RelativeLayout relativeLayout) {
        float f10 = N3.d().f21783c;
        LinearLayout linearLayout = new LinearLayout(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) (48 * f10));
        linearLayout.setOrientation(0);
        linearLayout.setId(65533);
        linearLayout.setWeightSum(100.0f);
        linearLayout.setBackgroundResource(17301658);
        linearLayout.setBackgroundColor(-7829368);
        relativeLayout.setBackgroundColor(-7829368);
        layoutParams.addRule(12);
        if (AbstractC1152y2.a(this)) {
            Pd pd2 = this.f21281i;
            if (pd2 != null) {
                pd2.a();
            }
            this.f21281i = new Pd(this, new T4(layoutParams), this.f21280h);
        }
        relativeLayout.addView(linearLayout, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.weight = 25.0f;
        C1083t3 c1083t3 = new C1083t3(this, (byte) 2, this.f21280h);
        c1083t3.setOnTouchListener(new a(this));
        linearLayout.addView(c1083t3, layoutParams2);
        C1083t3 c1083t32 = new C1083t3(this, (byte) 3, this.f21280h);
        c1083t32.setOnTouchListener(new b(this));
        linearLayout.addView(c1083t32, layoutParams2);
        C1083t3 c1083t33 = new C1083t3(this, (byte) 4, this.f21280h);
        c1083t33.setOnTouchListener(new c(this));
        linearLayout.addView(c1083t33, layoutParams2);
        C1083t3 c1083t34 = new C1083t3(this, (byte) 6, this.f21280h);
        c1083t34.setOnTouchListener(new d(this));
        linearLayout.addView(c1083t34, layoutParams2);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z10, Configuration newConfig) {
        r.g(newConfig, "newConfig");
        super.onMultiWindowModeChanged(z10, newConfig);
        onMultiWindowModeChanged(z10);
    }

    public static final boolean a(InMobiAdActivity this$0, View view, MotionEvent motionEvent) {
        U3 u32;
        r.g(this$0, "this$0");
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            Ya ya2 = this$0.f21275c;
            if (ya2 != null && (u32 = ya2.f22150o0) != null) {
                U3.a(u32, 5, true, null, 12);
            }
            this$0.f21277e = true;
            this$0.finish();
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public final void a() {
        U3 u32;
        P p10;
        InterfaceC0879f5 interfaceC0879f5 = this.f21280h;
        if (interfaceC0879f5 != null) {
            r.f("InMobiAdActivity", "TAG");
            ((C0894g5) interfaceC0879f5).c("InMobiAdActivity", "onBackPressed");
        }
        int i10 = this.f21276d;
        if (i10 == 102) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21280h;
            if (interfaceC0879f52 != null) {
                r.f("InMobiAdActivity", "TAG");
                ((C0894g5) interfaceC0879f52).c("InMobiAdActivity", "back pressed on ad");
            }
            P4 p42 = this.f21274b;
            if (p42 == null || (p10 = p42.f21816c) == null) {
                return;
            }
            p10.a();
        } else if (i10 == 100) {
            InterfaceC0879f5 interfaceC0879f53 = this.f21280h;
            if (interfaceC0879f53 != null) {
                r.f("InMobiAdActivity", "TAG");
                ((C0894g5) interfaceC0879f53).c("InMobiAdActivity", "back pressed in browser");
            }
            Ya ya2 = this.f21275c;
            if (ya2 != null && (u32 = ya2.f22150o0) != null) {
                U3.a(u32, 7, true, null, 12);
            }
            this.f21277e = true;
            finish();
        }
    }
}
