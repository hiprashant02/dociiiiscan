package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.C7;
import java.lang.ref.WeakReference;
import java.util.HashMap;
/* loaded from: classes4.dex */
public final class C7 extends Q0 {
    public static final /* synthetic */ int P = 0;
    public WeakReference M;
    public boolean N;
    public int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7(Context context, Y placement, C1116v8 c1116v8) {
        super(context, placement, c1116v8);
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(placement, "placement");
        kotlin.jvm.internal.r.f("C7", "TAG");
        placement.l();
        a(context, placement, c1116v8);
    }

    public final void D0() {
        try {
            super.g();
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("C7", Ed.a(e10, AbstractC0940j6.a("C7", "TAG", "SDK encountered unexpected error in destroying native ad unit; ")));
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public final void E0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("C7", "TAG");
            ((C0894g5) interfaceC0879f5).a("C7", "renderAdPostInternetCheck");
        }
        k0();
        try {
            if (o0()) {
                InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
                if (interfaceC0879f52 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    ((C0894g5) interfaceC0879f52).b("C7", "render ad is blocked");
                    return;
                }
                return;
            }
            S0 s10 = s();
            s10.getClass();
            s10.f21949g = SystemClock.elapsedRealtime();
            d0();
        } catch (IllegalStateException e10) {
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                kotlin.jvm.internal.r.f("C7", "TAG");
                ((C0894g5) interfaceC0879f53).a("C7", "Exception while loading ad.", e10);
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2134);
        }
    }

    @Override // com.inmobi.media.Q0
    public final byte J() {
        return (byte) 0;
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.Z
    public final void a(int i10, Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.Z
    public final void b() {
    }

    @Override // com.inmobi.media.Q0
    public final void c0() {
        if (Z()) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("C7", "TAG");
                ((C0894g5) interfaceC0879f5).b("C7", "Ad unit is already destroyed! Returning ...");
                return;
            }
            return;
        }
        E0 r10 = r();
        if (f0()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("C7", "TAG");
                ((C0894g5) interfaceC0879f52).b("C7", "Some of the dependency libraries for InMobiNative not found");
            }
            if (r10 != null) {
                r10.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES));
            }
        } else if (1 != Q() && 2 != Q()) {
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                StringBuilder a10 = AbstractC0940j6.a("C7", "TAG", "Fetching a Native ad for placement id: ");
                a10.append(I());
                ((C0894g5) interfaceC0879f53).a("C7", a10.toString());
            }
            if (4 == Q()) {
                if (!W()) {
                    InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
                    if (interfaceC0879f54 != null) {
                        kotlin.jvm.internal.r.f("C7", "TAG");
                        ((C0894g5) interfaceC0879f54).a("C7", "An ad is ready with the ad unit. Signaling ad load success ...");
                    }
                    if (r10 != null) {
                        Context t10 = t();
                        InterfaceC0879f5 interfaceC0879f55 = this.f21876j;
                        if (interfaceC0879f55 != null) {
                            kotlin.jvm.internal.r.f("C7", "TAG");
                            ((C0894g5) interfaceC0879f55).c("C7", "setContainerContext");
                        }
                        InterfaceC1135x k10 = k();
                        if (k10 instanceof C1087t7) {
                            ((C1087t7) k10).a(t10);
                        }
                        InterfaceC0879f5 interfaceC0879f56 = this.f21876j;
                        if (interfaceC0879f56 != null) {
                            kotlin.jvm.internal.r.f("C7", "TAG");
                            ((C0894g5) interfaceC0879f56).a("C7", "callback - onFetchSuccess");
                        }
                        InterfaceC0879f5 interfaceC0879f57 = this.f21876j;
                        if (interfaceC0879f57 != null) {
                            kotlin.jvm.internal.r.f("C7", "TAG");
                            ((C0894g5) interfaceC0879f57).a("C7", "callback - onLoadSuccess");
                        }
                        e(r10);
                        f(r10);
                        return;
                    }
                    return;
                }
                InterfaceC0879f5 interfaceC0879f58 = this.f21876j;
                if (interfaceC0879f58 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    ((C0894g5) interfaceC0879f58).b("C7", "ad is expired - destroy");
                }
                D0();
            }
            e0();
            super.c0();
        } else {
            InterfaceC0879f5 interfaceC0879f59 = this.f21876j;
            if (interfaceC0879f59 != null) {
                kotlin.jvm.internal.r.f("C7", "TAG");
                ((C0894g5) interfaceC0879f59).b("C7", "An ad load is already in progress");
            }
        }
    }

    @Override // com.inmobi.media.Q0
    public final void j0() {
        if (p0()) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("C7", "TAG");
                ((C0894g5) interfaceC0879f5).a("C7", "renderAd without internet check");
            }
            E0();
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            kotlin.jvm.internal.r.f("C7", "TAG");
            ((C0894g5) interfaceC0879f52).a("C7", "renderAd");
        }
        a(new A7(this), new B7(this));
    }

    @Override // com.inmobi.media.Q0
    public final HashMap o() {
        HashMap hashMap = new HashMap();
        hashMap.put("a-parentViewWidth", String.valueOf(N3.d().f21781a));
        hashMap.put("a-productVersion", "NS-1.0.0-20160411");
        hashMap.put("trackerType", "url_ping");
        return hashMap;
    }

    @Override // com.inmobi.media.Q0
    public final String q() {
        return "native";
    }

    @Override // com.inmobi.media.Q0
    public final void r0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("C7", "TAG");
            ((C0894g5) interfaceC0879f5).c("C7", "signalSuccess");
        }
        A v10 = v();
        int hashCode = hashCode();
        C0867e8 c0867e8 = new C0867e8(this);
        v10.getClass();
        A.a(hashCode, c0867e8);
    }

    @Override // com.inmobi.media.Q0
    public final void a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        super.a(context);
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("C7", "TAG");
            ((C0894g5) interfaceC0879f5).c("C7", "setContainerContext");
        }
        InterfaceC1135x k10 = k();
        if (k10 instanceof C1087t7) {
            ((C1087t7) k10).a(context);
        }
    }

    @Override // com.inmobi.media.Q0
    public final void b(E0 e02) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("C7", "TAG");
            ((C0894g5) interfaceC0879f5).c("C7", "handleAdScreenDisplayed");
        }
        if (Q() == 4) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("C7", "TAG");
                ((C0894g5) interfaceC0879f52).d("C7", "AdUnit " + this + " state change - RENDERED");
            }
            d((byte) 6);
        } else if (Q() == 6) {
            this.O++;
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
        if (interfaceC0879f53 != null) {
            ((C0894g5) interfaceC0879f53).a("InMobi", "Successfully displayed fullscreen for placement id: " + I());
        }
        if (this.O == 0) {
            if (e02 != null) {
                InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
                if (interfaceC0879f54 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    ((C0894g5) interfaceC0879f54).a("C7", "callback - onAdDisplayed");
                }
                d(e02);
                return;
            }
            InterfaceC0879f5 interfaceC0879f55 = this.f21876j;
            if (interfaceC0879f55 != null) {
                kotlin.jvm.internal.r.f("C7", "TAG");
                ((C0894g5) interfaceC0879f55).b("C7", "listener is null. cannot give AdDisplayed callback");
            }
        }
    }

    public final View a(View view, ViewGroup parent, int i10) {
        View view2;
        kotlin.jvm.internal.r.g(parent, "parent");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("C7", "TAG");
            ((C0894g5) interfaceC0879f5).c("C7", "getAdView");
        }
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            if (!C1084t4.f22928a.a()) {
                D0();
                InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
                if (interfaceC0879f52 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    ((C0894g5) interfaceC0879f52).b("C7", "dropping because of GDPR");
                }
                return null;
            } else if (W()) {
                InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
                if (interfaceC0879f53 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    ((C0894g5) interfaceC0879f53).a("C7", "Ad has expired.");
                }
                D0();
                return null;
            } else if (Q() != 4 && Q() != 6) {
                InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
                if (interfaceC0879f54 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    ((C0894g5) interfaceC0879f54).b("C7", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling getPrimaryView().");
                }
                I6.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling getPrimaryView().");
                InterfaceC0879f5 interfaceC0879f55 = this.f21876j;
                if (interfaceC0879f55 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    ((C0894g5) interfaceC0879f55).b("C7", "Ad Load is not complete");
                }
                WeakReference weakReference = this.M;
                if (weakReference == null || (view2 = (View) weakReference.get()) == null) {
                    return null;
                }
                View view3 = new View(Kb.d());
                view3.setLayoutParams(view2.getLayoutParams());
                return view3;
            } else {
                C1087t7 G = G();
                if (G != null) {
                    boolean z10 = this.N;
                    InterfaceC0879f5 interfaceC0879f56 = G.f22950j;
                    if (interfaceC0879f56 != null) {
                        String TAG = G.f22953m;
                        kotlin.jvm.internal.r.f(TAG, "TAG");
                        ((C0894g5) interfaceC0879f56).c(TAG, "showOnLockScreen - " + z10);
                    }
                    G.D = z10;
                    G.B = i10;
                    final AbstractC0992md viewableAd = G.getViewableAd();
                    r4 = viewableAd != null ? viewableAd.a(view, parent, true) : null;
                    this.M = new WeakReference(r4);
                    Handler D = D();
                    if (D != null) {
                        D.post(new Runnable() { // from class: af.h
                            @Override // java.lang.Runnable
                            public final void run() {
                                C7.a(C7.this, viewableAd);
                            }
                        });
                    }
                }
                return r4;
            }
        }
        InterfaceC0879f5 interfaceC0879f57 = this.f21876j;
        if (interfaceC0879f57 != null) {
            kotlin.jvm.internal.r.f("C7", "TAG");
            ((C0894g5) interfaceC0879f57).b("C7", "getPrimaryView called on background thread");
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CALLED_FROM_WRONG_THREAD), false, (short) 2150);
        return null;
    }

    public static final void a(C7 this$0, AbstractC0992md abstractC0992md) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("C7", "TAG");
            ((C0894g5) interfaceC0879f5).a("C7", "start tracking for impression");
        }
        if (abstractC0992md != null) {
            abstractC0992md.a((HashMap) null);
        }
    }

    @Override // com.inmobi.media.Q0
    public final void a(C1136x0 adSet) {
        kotlin.jvm.internal.r.g(adSet, "adSet");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("C7", "TAG");
            ((C0894g5) interfaceC0879f5).c("C7", "handleAdFetchSuccessful");
        }
        if (Q() == 1) {
            e(adSet);
        }
        if (!kotlin.jvm.internal.r.b("html", E()) && !kotlin.jvm.internal.r.b("htmlUrl", E()) && !kotlin.jvm.internal.r.b("unknown", E())) {
            super.a(adSet);
            return;
        }
        a(I(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 57);
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            kotlin.jvm.internal.r.f("C7", "TAG");
            ((C0894g5) interfaceC0879f52).b("C7", "invalid markup. fetch failed");
        }
    }

    @Override // com.inmobi.media.Q0
    public final void a(E0 e02) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("C7", "TAG");
            ((C0894g5) interfaceC0879f5).c("C7", "handleAdScreenDismissed");
        }
        if (Q() == 6) {
            int i10 = this.O;
            if (i10 > 0) {
                this.O = i10 - 1;
            } else {
                InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
                if (interfaceC0879f52 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    ((C0894g5) interfaceC0879f52).d("C7", "AdUnit " + this + " state - READY");
                }
                d((byte) 4);
            }
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
        if (interfaceC0879f53 != null) {
            ((C0894g5) interfaceC0879f53).a("InMobi", "Successfully dismissed fullscreen for placement id: " + I());
        }
        if (this.O == 0 && Q() == 4) {
            if (e02 != null) {
                InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
                if (interfaceC0879f54 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    ((C0894g5) interfaceC0879f54).a("C7", "callback - onAdDismissed");
                }
                e02.b();
            } else {
                InterfaceC0879f5 interfaceC0879f55 = this.f21876j;
                if (interfaceC0879f55 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    ((C0894g5) interfaceC0879f55).b("C7", "Listener was garbage collected. Unable to give callback");
                }
            }
            InterfaceC0879f5 interfaceC0879f56 = this.f21876j;
            if (interfaceC0879f56 != null) {
                ((C0894g5) interfaceC0879f56).a();
            }
        }
    }

    @Override // com.inmobi.media.Q0
    public final void a(Y placement, boolean z10) {
        kotlin.jvm.internal.r.g(placement, "placement");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("C7", "TAG");
            ((C0894g5) interfaceC0879f5).c("C7", "handleAssetAvailabilityChanged");
        }
        super.a(placement, z10);
        if (!z10) {
            if (kotlin.jvm.internal.r.b(I(), placement)) {
                if (2 == Q() || 4 == Q()) {
                    d((byte) 0);
                    InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
                    if (interfaceC0879f52 != null) {
                        kotlin.jvm.internal.r.f("C7", "TAG");
                        ((C0894g5) interfaceC0879f52).d("C7", "AdUnit " + this + " state - CREATED");
                    }
                    E0 r10 = r();
                    if (r10 != null) {
                        r10.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE));
                    }
                }
            }
        } else if (!kotlin.jvm.internal.r.b(I(), placement) || 2 != Q() || r() == null || t() == null) {
        } else {
            if (a0()) {
                c(true);
                f();
                return;
            }
            r0();
        }
    }

    @Override // com.inmobi.media.Q0
    public final void a(boolean z10, InMobiAdRequestStatus status) {
        kotlin.jvm.internal.r.g(status, "status");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("C7", "TAG");
            ((C0894g5) interfaceC0879f5).c("C7", "onDidParseAfterFetch");
        }
        super.a(z10, status);
        if (Q() == 2) {
            E0 r10 = r();
            if (r10 != null) {
                InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
                if (interfaceC0879f52 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    ((C0894g5) interfaceC0879f52).a("C7", "callback - onFetchSuccess");
                }
                e(r10);
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
        if (interfaceC0879f53 != null) {
            kotlin.jvm.internal.r.f("C7", "TAG");
            ((C0894g5) interfaceC0879f53).b("C7", "invalid state - ignore parse callback");
        }
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.InterfaceC0932id
    public final void a(C0903h ad2, boolean z10, short s10) {
        kotlin.jvm.internal.r.g(ad2, "ad");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("C7", "TAG");
            ((C0894g5) interfaceC0879f5).c("C7", "onVastProcessCompleted");
        }
        if (!z10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).b("C7", AbstractC1144x8.a("C7", "TAG", "VAST processing failed - ", s10));
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s10);
            return;
        }
        try {
            try {
                super.a(ad2, z10, s10);
            } catch (IllegalStateException e10) {
                InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
                if (interfaceC0879f53 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    ((C0894g5) interfaceC0879f53).b("C7", "Exception while onVastProcessCompleted : " + e10.getMessage());
                }
            }
            C0903h m10 = m();
            if (m10 == null) {
                InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
                if (interfaceC0879f54 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    ((C0894g5) interfaceC0879f54).b("C7", "current ad is null. failing");
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 55);
                return;
            }
            if (T() == 0) {
                if (!m10.G()) {
                    InterfaceC0879f5 interfaceC0879f55 = this.f21876j;
                    if (interfaceC0879f55 != null) {
                        kotlin.jvm.internal.r.f("C7", "TAG");
                        ((C0894g5) interfaceC0879f55).c("C7", "start OMID session for HTML ad");
                    }
                    a(true, (Ya) null);
                }
            } else {
                InterfaceC0879f5 interfaceC0879f56 = this.f21876j;
                if (interfaceC0879f56 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    ((C0894g5) interfaceC0879f56).c("C7", "start OMID session for current AD");
                }
                a(m10);
            }
            if (m10.G()) {
                b(true);
                InterfaceC0879f5 interfaceC0879f57 = this.f21876j;
                if (interfaceC0879f57 != null) {
                    kotlin.jvm.internal.r.f("C7", "TAG");
                    ((C0894g5) interfaceC0879f57).c("C7", "handleInterActive");
                }
                V();
            }
        } catch (Exception e11) {
            InterfaceC0879f5 interfaceC0879f58 = this.f21876j;
            if (interfaceC0879f58 != null) {
                kotlin.jvm.internal.r.f("C7", "TAG");
                ((C0894g5) interfaceC0879f58).a("C7", "Exception while loading ad.", e11);
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 13);
        }
    }
}
