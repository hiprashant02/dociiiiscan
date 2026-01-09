package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.ironsource.a3;
import com.ironsource.b9;
import com.ironsource.cc;
import com.ironsource.ch;
import com.ironsource.fr;
import com.ironsource.hh;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mh;
import com.ironsource.nm;
import com.ironsource.o9;
import com.ironsource.of;
import com.ironsource.ow;
import com.ironsource.rv;
import com.ironsource.sdk.controller.v;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.to;
import com.ironsource.u5;
import com.ironsource.wj;
/* loaded from: classes4.dex */
public class ControllerActivity extends Activity implements to, rv {

    /* renamed from: n  reason: collision with root package name */
    private static final String f27079n = "ControllerActivity";

    /* renamed from: o  reason: collision with root package name */
    private static final int f27080o = 1;

    /* renamed from: p  reason: collision with root package name */
    private static String f27081p = "removeWebViewContainerView | mContainer is null";

    /* renamed from: q  reason: collision with root package name */
    private static String f27082q = "removeWebViewContainerView | view is null";

    /* renamed from: a  reason: collision with root package name */
    private String f27083a;

    /* renamed from: b  reason: collision with root package name */
    private v f27084b;

    /* renamed from: c  reason: collision with root package name */
    private RelativeLayout f27085c;

    /* renamed from: d  reason: collision with root package name */
    private FrameLayout f27086d;

    /* renamed from: e  reason: collision with root package name */
    private of f27087e;

    /* renamed from: g  reason: collision with root package name */
    private String f27089g;

    /* renamed from: k  reason: collision with root package name */
    private a3 f27093k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f27094l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f27095m;
    public int currentRequestedRotation = -1;

    /* renamed from: f  reason: collision with root package name */
    private boolean f27088f = false;

    /* renamed from: h  reason: collision with root package name */
    private Handler f27090h = new Handler();

    /* renamed from: i  reason: collision with root package name */
    private final Runnable f27091i = new a();

    /* renamed from: j  reason: collision with root package name */
    final RelativeLayout.LayoutParams f27092j = new RelativeLayout.LayoutParams(-1, -1);

    /* loaded from: classes4.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags(ControllerActivity.this.f27088f));
        }
    }

    /* loaded from: classes4.dex */
    class b implements View.OnSystemUiVisibilityChangeListener {
        b() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int i10) {
            if ((i10 & 4098) == 0) {
                ControllerActivity.this.f27090h.removeCallbacks(ControllerActivity.this.f27091i);
                ControllerActivity.this.f27090h.postDelayed(ControllerActivity.this.f27091i, 500L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.getWindow().addFlags(128);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ControllerActivity.this.getWindow().clearFlags(128);
        }
    }

    private View a(ViewGroup viewGroup) {
        return d() ? viewGroup.findViewById(1) : ch.a().a(this.f27083a).getPresentingView();
    }

    private boolean d() {
        if (this.f27083a == null) {
            return true;
        }
        return false;
    }

    private void e() {
        runOnUiThread(new c());
    }

    private void f() {
        ViewGroup viewGroup;
        try {
            if (this.f27085c != null) {
                ViewGroup viewGroup2 = (ViewGroup) this.f27086d.getParent();
                View a10 = a(viewGroup2);
                if (a10 != null) {
                    if (isFinishing() && (viewGroup = (ViewGroup) a10.getParent()) != null) {
                        viewGroup.removeView(a10);
                    }
                    viewGroup2.removeView(this.f27086d);
                    return;
                }
                throw new Exception(f27082q);
            }
            throw new Exception(f27081p);
        } catch (Exception e10) {
            o9.d().a(e10);
            mh.a(fr.f24399s, new hh().a(cc.A, e10.getMessage()).a());
            String str = f27079n;
            Logger.i(str, "removeWebViewContainerView fail " + e10.getMessage());
        }
    }

    private void g() {
        String str;
        String str2;
        int L = this.f27087e.L(this);
        String str3 = f27079n;
        Logger.i(str3, "setInitiateLandscapeOrientation");
        if (L == 0) {
            str = "ROTATION_0";
        } else {
            if (L == 2) {
                str2 = "ROTATION_180";
            } else if (L == 3) {
                str2 = "ROTATION_270 Right Landscape";
            } else if (L == 1) {
                str = "ROTATION_90 Left Landscape";
            } else {
                Logger.i(str3, "No Rotation");
                return;
            }
            Logger.i(str3, str2);
            setRequestedOrientation(8);
            return;
        }
        Logger.i(str3, str);
        setRequestedOrientation(0);
    }

    private void h() {
        String str;
        int L = this.f27087e.L(this);
        String str2 = f27079n;
        Logger.i(str2, "setInitiatePortraitOrientation");
        if (L == 0) {
            str = "ROTATION_0";
        } else if (L == 2) {
            Logger.i(str2, "ROTATION_180");
            setRequestedOrientation(9);
            return;
        } else if (L == 1) {
            str = "ROTATION_270 Right Landscape";
        } else if (L == 3) {
            str = "ROTATION_90 Left Landscape";
        } else {
            Logger.i(str2, "No Rotation");
            return;
        }
        Logger.i(str2, str);
        setRequestedOrientation(1);
    }

    @Override // com.ironsource.to
    public boolean onBackButtonPressed() {
        onBackPressed();
        return true;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        Logger.i(f27079n, "onBackPressed");
        if (!u5.a().a(this)) {
            super.onBackPressed();
        }
    }

    @Override // com.ironsource.to
    public void onCloseRequested() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f27087e = nm.S().f();
        try {
            new com.ironsource.m(this).a();
            new com.ironsource.l(this).a();
            v vVar = (v) wj.b((Context) this).a().j();
            this.f27084b = vVar;
            vVar.s().setId(1);
            this.f27084b.a((to) this);
            this.f27084b.a((rv) this);
            Intent intent = getIntent();
            this.f27089g = intent.getStringExtra(b9.h.f23632m);
            this.f27088f = intent.getBooleanExtra(b9.h.f23650v, false);
            this.f27083a = intent.getStringExtra("adViewId");
            this.f27094l = false;
            this.f27095m = intent.getBooleanExtra(b9.h.f23659z0, false);
            if (this.f27088f) {
                getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new b());
                runOnUiThread(this.f27091i);
            }
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.f27085c = relativeLayout;
            setContentView(relativeLayout, this.f27092j);
            this.f27086d = a(this.f27083a);
            if (this.f27085c.findViewById(1) == null && this.f27086d.getParent() != null) {
                finish();
            }
            c();
            this.f27085c.addView(this.f27086d, this.f27092j);
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        String str = f27079n;
        Logger.i(str, "onDestroy");
        f();
        if (!this.f27094l) {
            Logger.i(str, "onDestroy | destroyedFromBackground");
            b();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 == 4 && this.f27084b.y()) {
            this.f27084b.x();
            return true;
        }
        if (this.f27088f && (i10 == 25 || i10 == 24)) {
            this.f27090h.removeCallbacks(this.f27091i);
            this.f27090h.postDelayed(this.f27091i, 500L);
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // com.ironsource.to
    public void onOrientationChanged(String str, int i10) {
        a(str, i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        String str = f27079n;
        Logger.i(str, "onPause, isFinishing=" + isFinishing());
        t.a(this);
        v vVar = this.f27084b;
        if (vVar != null) {
            vVar.a((Context) this);
            if (!this.f27095m) {
                this.f27084b.B();
            }
            this.f27084b.a(false, b9.h.Z);
            this.f27084b.g(this.f27089g, b9.h.f23647t0);
        }
        if (isFinishing()) {
            this.f27094l = true;
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        Logger.i(f27079n, b9.h.f23649u0);
        v vVar = this.f27084b;
        if (vVar != null) {
            vVar.b(this);
            if (!this.f27095m) {
                this.f27084b.F();
            }
            this.f27084b.a(true, b9.h.Z);
            this.f27084b.g(this.f27089g, b9.h.f23649u0);
        }
        t.b(this);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        Logger.i(f27079n, "onStart");
        v vVar = this.f27084b;
        if (vVar != null) {
            vVar.g(this.f27089g, "onStart");
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        Logger.i(f27079n, "onStop");
        v vVar = this.f27084b;
        if (vVar != null) {
            vVar.g(this.f27089g, "onStop");
        }
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        Logger.i(f27079n, "onUserLeaveHint");
        v vVar = this.f27084b;
        if (vVar != null) {
            vVar.g(this.f27089g, "onUserLeaveHint");
        }
    }

    @Override // com.ironsource.rv
    public void onVideoEnded() {
        toggleKeepScreen(false);
    }

    @Override // com.ironsource.rv
    public void onVideoPaused() {
        toggleKeepScreen(false);
    }

    @Override // com.ironsource.rv
    public void onVideoResumed() {
        toggleKeepScreen(true);
    }

    @Override // com.ironsource.rv
    public void onVideoStarted() {
        toggleKeepScreen(true);
    }

    @Override // com.ironsource.rv
    public void onVideoStopped() {
        toggleKeepScreen(false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (this.f27088f && z10) {
            runOnUiThread(this.f27091i);
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i10) {
        if (this.currentRequestedRotation != i10) {
            String str = f27079n;
            Logger.i(str, "Rotation: Req = " + i10 + " Curr = " + this.currentRequestedRotation);
            this.currentRequestedRotation = i10;
            super.setRequestedOrientation(i10);
        }
    }

    public void toggleKeepScreen(boolean z10) {
        if (z10) {
            e();
        } else {
            a();
        }
    }

    private FrameLayout a(String str) {
        return !b(str) ? this.f27084b.s() : ow.a(getApplicationContext(), ch.a().a(str).getPresentingView());
    }

    private void b() {
        String str = f27079n;
        Logger.i(str, "clearWebviewController");
        v vVar = this.f27084b;
        if (vVar == null) {
            Logger.i(str, "clearWebviewController, null");
            return;
        }
        vVar.a(v.u.Gone);
        this.f27084b.C();
        this.f27084b.D();
        this.f27084b.g(this.f27089g, "onDestroy");
    }

    private void c() {
        Intent intent = getIntent();
        a(intent.getStringExtra(b9.h.A), intent.getIntExtra(b9.h.B, 0));
    }

    private void a() {
        runOnUiThread(new d());
    }

    private boolean b(String str) {
        return (TextUtils.isEmpty(str) || str.equals(Integer.toString(1))) ? false : true;
    }

    private void a(String str, int i10) {
        int i11;
        if (str != null) {
            if (b9.h.C.equalsIgnoreCase(str)) {
                g();
            } else if (b9.h.D.equalsIgnoreCase(str)) {
                h();
            } else {
                if (b9.h.G.equalsIgnoreCase(str)) {
                    if (!this.f27087e.E(this)) {
                        return;
                    }
                    i11 = 1;
                } else if (getRequestedOrientation() != -1) {
                    return;
                } else {
                    i11 = 4;
                }
                setRequestedOrientation(i11);
            }
        }
    }
}
