package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.K1;
import com.ironsource.b9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public class K1 extends Q0 implements Application.ActivityLifecycleCallbacks {
    public final String M;
    public final String N;
    public boolean O;
    public int P;
    public final L1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K1(Context context, Y placement, E0 e02) {
        super(context, placement, e02);
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(placement, "placement");
        String TAG = K1.class.getSimpleName();
        this.M = TAG;
        this.N = "InMobi";
        this.Q = new L1();
        kotlin.jvm.internal.r.f(TAG, "TAG");
        placement.l();
        a(context, placement, e02);
    }

    public static final void c(K1 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21876j;
        if (interfaceC0879f5 != null) {
            String TAG = this$0.M;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "start loading html ad");
        }
        this$0.s0();
    }

    public static final void e(K1 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            if (this$0.Q() == 6) {
                this$0.P++;
                this$0.d((byte) 7);
                InterfaceC0879f5 interfaceC0879f5 = this$0.f21876j;
                if (interfaceC0879f5 != null) {
                    String TAG = this$0.M;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f5).d(TAG, "AdUnit " + this$0 + " state - ACTIVE");
                }
                InterfaceC0879f5 interfaceC0879f52 = this$0.f21876j;
                if (interfaceC0879f52 != null) {
                    ((C0894g5) interfaceC0879f52).c(this$0.N, "Successfully displayed banner ad for placement Id : " + this$0.I());
                }
                E0 r10 = this$0.r();
                if (r10 != null) {
                    this$0.d(r10);
                }
            } else if (this$0.Q() == 7) {
                this$0.P++;
            }
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f53 = this$0.f21876j;
            if (interfaceC0879f53 != null) {
                String str = this$0.M;
                ((C0894g5) interfaceC0879f53).b(str, Ed.a(e10, AbstractC0940j6.a(str, "TAG", "BannerAdUnit.onAdScreenDisplayed threw unexpected error: ")));
            }
        }
    }

    public static final void f(K1 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            if (this$0.Q() == 4) {
                this$0.d((byte) 6);
                InterfaceC0879f5 interfaceC0879f5 = this$0.f21876j;
                if (interfaceC0879f5 != null) {
                    String TAG = this$0.M;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f5).d(TAG, "AdUnit " + this$0 + " state - RENDERED");
                }
            }
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f52 = this$0.f21876j;
            if (interfaceC0879f52 != null) {
                String str = this$0.M;
                ((C0894g5) interfaceC0879f52).b(str, Ed.a(e10, AbstractC0940j6.a(str, "TAG", "BannerAdUnit.onRenderViewVisible threw unexpected error: ")));
            }
        }
    }

    public static final void g(K1 this$0) {
        LinkedList<C0903h> f10;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (this$0.b0()) {
            this$0.a(System.currentTimeMillis());
            C1136x0 y10 = this$0.y();
            if (y10 != null && (f10 = y10.f()) != null) {
                int i10 = 0;
                for (Object obj : f10) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        yj.r.s();
                    }
                    C0903h c0903h = (C0903h) obj;
                    this$0.B().add(Integer.valueOf(i10));
                    i10 = i11;
                }
            }
        }
        this$0.s0();
    }

    public boolean D0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).c(str, H1.a(str, "TAG", "canProceedToLoad ", this));
        }
        if (f0()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                String TAG = this.M;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f52).b(TAG, "Some of the dependency libraries for Banner not found");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (short) 2007);
            return false;
        } else if (1 != Q() && 2 != Q()) {
            if (7 == Q()) {
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, (short) 2010);
                InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
                if (interfaceC0879f53 != null) {
                    String str2 = this.M;
                    StringBuilder a10 = AbstractC0940j6.a(str2, "TAG", Mc.f21721j);
                    a10.append(I().l());
                    ((C0894g5) interfaceC0879f53).b(str2, a10.toString());
                }
                return false;
            }
            InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
            if (interfaceC0879f54 != null) {
                String str3 = this.N;
                ((C0894g5) interfaceC0879f54).c(str3, "Fetching a Banner ad for placement id: " + I());
            }
            e0();
            return true;
        } else {
            I6.a((byte) 1, this.N, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            InterfaceC0879f5 interfaceC0879f55 = this.f21876j;
            if (interfaceC0879f55 != null) {
                String TAG2 = this.M;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f55).b(TAG2, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            }
            if (1 == Q()) {
                a((short) 2008);
            } else {
                a((short) 2011);
            }
            return false;
        }
    }

    public final boolean E0() {
        if (Q() == 7) {
            return true;
        }
        return false;
    }

    public final void F0() {
        AbstractC0992md viewableAd;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).a(str, H1.a(str, "TAG", "onPause ", this));
        }
        byte Q = Q();
        if (Q == 4 || Q == 6 || Q == 7) {
            InterfaceC1135x k10 = k();
            Context t10 = t();
            if (k10 != null && t10 != null && (viewableAd = k10.getViewableAd()) != null) {
                viewableAd.a(t10, (byte) 1);
            }
        }
    }

    public final void G0() {
        AbstractC0992md viewableAd;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).a(str, H1.a(str, "TAG", "onResume ", this));
        }
        byte Q = Q();
        if (Q == 4 || Q == 6 || Q == 7) {
            InterfaceC1135x k10 = k();
            Context t10 = t();
            if (k10 != null && t10 != null && (viewableAd = k10.getViewableAd()) != null) {
                viewableAd.a(t10, (byte) 0);
            }
        }
    }

    public final void H0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).c(str, H1.a(str, "TAG", "registerLifeCycleCallbacks ", this));
        }
        Context t10 = t();
        if (t10 != null) {
            Kb.a(t10, this);
        }
    }

    public final void I0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String TAG = this.M;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "renderAdPostInternetCheck");
        }
        try {
            if (o0()) {
                return;
            }
            S0 s10 = s();
            s10.getClass();
            s10.f21949g = SystemClock.elapsedRealtime();
            d0();
            Handler D = D();
            if (D != null) {
                D.post(new Runnable() { // from class: af.t0
                    @Override // java.lang.Runnable
                    public final void run() {
                        K1.g(K1.this);
                    }
                });
            }
        } catch (IllegalStateException e10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                String TAG2 = this.M;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).a(TAG2, "Exception while loading ad.", e10);
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2134);
        }
    }

    @Override // com.inmobi.media.Q0
    public final byte J() {
        return (byte) 0;
    }

    public final void J0() {
        Activity activity;
        Application application;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).c(str, H1.a(str, "TAG", "unregisterLifeCycleCallbacks ", this));
        }
        Context t10 = t();
        if (t10 instanceof Activity) {
            activity = (Activity) t10;
        } else {
            activity = null;
        }
        if (activity != null && (application = activity.getApplication()) != null) {
            application.unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override // com.inmobi.media.Q0
    public void c0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).a(str, H1.a(str, "TAG", "load ", this));
        }
        if (D0()) {
            super.c0();
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public synchronized void d(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).a(str, H1.a(str, "TAG", "onAdScreenDismissed ", this));
        }
        super.d(renderView);
        Handler D = D();
        if (D != null) {
            D.post(new Runnable() { // from class: af.q0
                @Override // java.lang.Runnable
                public final void run() {
                    K1.d(K1.this);
                }
            });
        }
    }

    @Override // com.inmobi.media.Q0
    public boolean f0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).c(str, H1.a(str, "TAG", "missingPrerequisitesForAd ", this));
            return false;
        }
        return false;
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.AbstractC0810ab
    public void i(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).c(str, H1.a(str, "TAG", "onRenderViewVisible ", this));
        }
        super.i(renderView);
        Handler D = D();
        if (D != null) {
            D.post(new Runnable() { // from class: af.r0
                @Override // java.lang.Runnable
                public final void run() {
                    K1.f(K1.this);
                }
            });
        }
    }

    @Override // com.inmobi.media.Q0
    public void j0() {
        if (p0()) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
            if (interfaceC0879f5 != null) {
                String TAG = this.M;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).a(TAG, "renderAd without internet check");
            }
            I0();
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            String TAG2 = this.M;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) interfaceC0879f52).a(TAG2, "renderAd");
        }
        a(new I1(this), new J1(this));
    }

    @Override // com.inmobi.media.Q0
    public final void m(Ya ya2) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).a(str, H1.a(str, "TAG", "handleRenderViewSignaledAdReady ", this));
        }
        super.m(ya2);
        if (b0() && this.f21873g.indexOf(ya2) > 0 && Q() == 6) {
            b((byte) 1);
            Ya ya3 = (Ya) this.f21873g.get(A());
            if (ya3 != null) {
                ya3.a(true);
            }
        } else if (Q() == 2) {
            b((byte) 1);
            d((byte) 4);
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                String TAG = this.M;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f52).d(TAG, "AdUnit " + this + " state - READY");
            }
            S0 s10 = s();
            s10.getClass();
            s10.f21951i = SystemClock.elapsedRealtime();
            u0();
            z0();
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                String str2 = this.N;
                ((C0894g5) interfaceC0879f53).c(str2, "Successfully loaded Banner ad markup in the WebView for placement id: " + I());
            }
            E0 r10 = r();
            if (r10 != null) {
                f(r10);
            } else {
                InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
                if (interfaceC0879f54 != null) {
                    String TAG2 = this.M;
                    kotlin.jvm.internal.r.f(TAG2, "TAG");
                    ((C0894g5) interfaceC0879f54).b(TAG2, "AdUnit listener is null");
                }
            }
            i();
        } else {
            InterfaceC0879f5 interfaceC0879f55 = this.f21876j;
            if (interfaceC0879f55 != null) {
                String str3 = this.M;
                StringBuilder a10 = AbstractC0940j6.a(str3, "TAG", "AdUnit is not in available state, ignoring the ad ready signal - ");
                a10.append((int) Q());
                ((C0894g5) interfaceC0879f55).a(str3, a10.toString());
            }
        }
    }

    @Override // com.inmobi.media.Q0
    public void o(Ya renderView) {
        int indexOf;
        kotlin.jvm.internal.r.g(renderView, "renderView");
        if (b0() && (indexOf = this.f21873g.indexOf(renderView)) > A() && renderView.f22171z != qd.f22859c) {
            B().remove(Integer.valueOf(indexOf));
            return;
        }
        C0();
        super.o(renderView);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.r.g(activity, "activity");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).c(str, H1.a(str, "TAG", "onActivityCreated ", this));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).c(str, H1.a(str, "TAG", "onActivityDestroyed ", this));
        }
        Context t10 = t();
        if (kotlin.jvm.internal.r.b(t10, activity)) {
            kotlin.jvm.internal.r.e(t10, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) t10).getApplication().unregisterActivityLifecycleCallbacks(this);
            g();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).c(str, H1.a(str, "TAG", "onActivityPaused ", this));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).c(str, H1.a(str, "TAG", "onActivityResumed ", this));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(outState, "outState");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).c(str, H1.a(str, "TAG", "onActivitySaveInstanceState ", this));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).c(str, H1.a(str, "TAG", "onActivityStarted ", this));
        }
        if (kotlin.jvm.internal.r.b(t(), activity)) {
            G0();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).c(str, H1.a(str, "TAG", "onActivityStopped ", this));
        }
        if (kotlin.jvm.internal.r.b(t(), activity)) {
            F0();
        }
    }

    @Override // com.inmobi.media.Q0
    public String q() {
        return "banner";
    }

    @Override // com.inmobi.media.Q0
    public Ya w() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).c(str, H1.a(str, "TAG", "htmlAdContainer getter ", this));
        }
        Ya w10 = super.w();
        if (I().p() && w10 != null) {
            w10.e();
        }
        return w10;
    }

    @Override // com.inmobi.media.Q0
    public void a(boolean z10, InMobiAdRequestStatus status) {
        E0 r10;
        kotlin.jvm.internal.r.g(status, "status");
        super.a(z10, status);
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).c(str, H1.a(str, "TAG", "onDidParseAfterFetch ", this));
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            String str2 = this.N;
            ((C0894g5) interfaceC0879f52).c(str2, "Banner ad fetch successful for placement id: " + I());
        }
        if (Q() != 2 || (r10 = r()) == null) {
            return;
        }
        e(r10);
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.Z
    public void b() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).a(str, H1.a(str, "TAG", "closeAll ", this));
        }
    }

    public static final void d(K1 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            if (this$0.Q() == 7) {
                int i10 = this$0.P - 1;
                this$0.P = i10;
                if (i10 == 0) {
                    this$0.d((byte) 6);
                    E0 r10 = this$0.r();
                    if (r10 != null) {
                        r10.b();
                    }
                }
            }
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f5 = this$0.f21876j;
            if (interfaceC0879f5 != null) {
                String str = this$0.M;
                ((C0894g5) interfaceC0879f5).b(str, Ed.a(e10, AbstractC0940j6.a(str, "TAG", "BannerAdUnit.onAdScreenDismissed threw unexpected error: ")));
            }
        }
    }

    @Override // com.inmobi.media.Q0
    public void g() {
        this.Q.f21639a = false;
        super.g();
    }

    @Override // com.inmobi.media.Q0
    public final HashMap o() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).c(str, H1.a(str, "TAG", "adSpecificRequestParams getter ", this));
        }
        HashMap hashMap = new HashMap();
        hashMap.put("u-rt", this.O ? "1" : "0");
        hashMap.put("mk-ad-slot", I().a());
        return hashMap;
    }

    public static final void a(K1 this$0, Ya renderView, int i10) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(renderView, "$renderView");
        int indexOf = this$0.f21873g.indexOf(renderView);
        try {
            E0 r10 = this$0.r();
            InterfaceC0879f5 interfaceC0879f5 = this$0.f21876j;
            if (interfaceC0879f5 != null) {
                String TAG = this$0.M;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).c(TAG, "callback onShowNextPodAd");
            }
            if (r10 != null) {
                r10.a(i10, indexOf, renderView);
            }
        } catch (Exception unused) {
            this$0.b(indexOf, false);
            this$0.f(indexOf);
        }
    }

    public final void e(boolean z10) {
        InterfaceC0879f5 interfaceC0879f5;
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f52).a(str, H1.a(str, "TAG", "load ", this));
        }
        if (z10 && (interfaceC0879f5 = this.f21876j) != null) {
            String str2 = this.N;
            ((C0894g5) interfaceC0879f5).c(str2, "Initiating Banner refresh for placement id: " + I());
        }
        this.O = z10;
        c0();
    }

    @Override // com.inmobi.media.Q0
    public final void a(Ya ya2, short s10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).a(str, H1.a(str, "TAG", "handleRenderViewSignaledAdFailed ", this));
        }
        super.a(ya2, s10);
        if (b0()) {
            int indexOf = this.f21873g.indexOf(ya2);
            Q0.a(this, indexOf, false, 2, null);
            if (indexOf > 0 && Q() == 6) {
                b((byte) 1);
                Ya ya3 = (Ya) this.f21873g.get(A());
                if (ya3 != null) {
                    ya3.a(false);
                }
            }
        }
        if (Q() == 2) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                String str2 = this.N;
                ((C0894g5) interfaceC0879f52).c(str2, "Failed to load the Banner markup in the WebView for placement id: " + I());
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s10);
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public synchronized void e(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).a(str, H1.a(str, "TAG", "onAdScreenDisplayed ", this));
        }
        super.e(renderView);
        Handler D = D();
        if (D != null) {
            D.post(new Runnable() { // from class: af.s0
                @Override // java.lang.Runnable
                public final void run() {
                    K1.e(K1.this);
                }
            });
        }
    }

    public final void e(String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str2 = this.M;
            ((C0894g5) interfaceC0879f5).c(str2, H1.a(str2, "TAG", "setAdSize ", this));
        }
        Y I = I();
        kotlin.jvm.internal.r.d(str);
        I.a(str);
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.Z
    public void a(int i10, Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String str = this.M;
            ((C0894g5) interfaceC0879f5).a(str, H1.a(str, "TAG", "loadPodAd ", this));
        }
        if (B().contains(Integer.valueOf(i10)) && i10 > this.f21873g.indexOf(renderView)) {
            g(i10);
            Handler D = D();
            if (D != null) {
                D.post(new Runnable() { // from class: af.v0
                    @Override // java.lang.Runnable
                    public final void run() {
                        K1.c(K1.this);
                    }
                });
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            String TAG = this.M;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f52).a(TAG, "No more ads present in pod adSet or current adSet is not pod adSet");
        }
        ArrayList arrayList = this.f21873g;
        Ya ya2 = (Ya) arrayList.get(arrayList.indexOf(renderView));
        if (ya2 != null) {
            ya2.a(false);
        }
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.Z
    public void a(final int i10, final Ya renderView, Context context) {
        Ya ya2;
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String TAG = this.M;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "showPodAdAtIndex " + this + " index - " + i10);
        }
        if (!b0()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                String TAG2 = this.M;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).b(TAG2, "Cannot show an pod ad as isPod is not set.");
            }
            ArrayList arrayList = this.f21873g;
            Ya ya3 = (Ya) arrayList.get(arrayList.indexOf(renderView));
            if (ya3 != null) {
                ya3.b(false);
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
        if (interfaceC0879f53 != null) {
            String TAG3 = this.M;
            kotlin.jvm.internal.r.f(TAG3, "TAG");
            ((C0894g5) interfaceC0879f53).c(TAG3, "isInValidShowPodIndex " + i10 + ' ' + B() + ' ' + this.f21873g.indexOf(renderView) + ' ' + this + ' ');
        }
        if (B().contains(Integer.valueOf(i10)) && i10 > this.f21873g.indexOf(renderView) && this.f21873g.get(i10) != null && ((ya2 = (Ya) this.f21873g.get(i10)) == null || ya2.f22146m0)) {
            super.a(i10, renderView, context);
            Handler D = D();
            if (D != null) {
                D.post(new Runnable() { // from class: af.u0
                    @Override // java.lang.Runnable
                    public final void run() {
                        K1.a(K1.this, renderView, i10);
                    }
                });
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
        if (interfaceC0879f54 != null) {
            String TAG4 = this.M;
            kotlin.jvm.internal.r.f(TAG4, "TAG");
            ((C0894g5) interfaceC0879f54).b(TAG4, "Cannot show an pod ad with invalid index passed");
        }
        ArrayList arrayList2 = this.f21873g;
        Ya ya4 = (Ya) arrayList2.get(arrayList2.indexOf(renderView));
        if (ya4 != null) {
            ya4.b(false);
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void a(B1 audioStatusInternal) {
        kotlin.jvm.internal.r.g(audioStatusInternal, "audioStatusInternal");
        E0 r10 = r();
        if (r10 != null) {
            r10.a(audioStatusInternal);
        }
        L1 l12 = this.Q;
        l12.getClass();
        kotlin.jvm.internal.r.g(audioStatusInternal, "audioStatusInternal");
        if (!l12.f21639a && audioStatusInternal == B1.f21318e) {
            l12.f21639a = true;
            C0819b5 c0819b5 = C0819b5.f22263c;
            c0819b5.f21893a = System.currentTimeMillis();
            c0819b5.f21894b++;
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public void a(boolean z10) {
        C0819b5 c0819b5 = C0819b5.f22263c;
        Context d10 = Kb.d();
        if (d10 == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
        C0865e6 a10 = AbstractC0850d6.a(d10, "banner_audio_pref_file");
        kotlin.jvm.internal.r.g("user_mute_count", b9.h.W);
        int i10 = a10.f22432a.getInt("user_mute_count", 0);
        C0865e6.a(a10, "user_mute_count", z10 ? Math.max(0, i10 - 1) : i10 + 1, false, 4, (Object) null);
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.AbstractC0810ab
    public void a(Ya renderView, boolean z10) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        super.a(renderView, z10);
        byte Q = Q();
        if (Q != 4 && Q != 6) {
            if (Q == 7) {
                renderView.a(z10, Q() == 7 ? z10 ? (short) 2224 : (short) 2223 : (short) 2227);
                return;
            }
            return;
        }
        byte Q2 = Q();
        if (Q2 == 4) {
            r1 = z10 ? (short) 2220 : (short) 2219;
        } else if (Q2 == 6) {
            r1 = z10 ? (short) 2222 : (short) 2221;
        }
        m0();
        renderView.a(z10, r1);
    }
}
