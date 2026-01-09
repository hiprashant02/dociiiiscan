package com.inmobi.media;

import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiAudio;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.C1;
import com.ironsource.ou;
import java.util.HashMap;
/* loaded from: classes4.dex */
public final class C1 extends Mc {

    /* renamed from: o  reason: collision with root package name */
    public C1137x1 f21341o;

    /* renamed from: p  reason: collision with root package name */
    public C1137x1 f21342p;

    /* renamed from: q  reason: collision with root package name */
    public C1137x1 f21343q;

    /* renamed from: r  reason: collision with root package name */
    public C1137x1 f21344r;

    public C1(InMobiAudio.a callbacks) {
        kotlin.jvm.internal.r.g(callbacks, "callbacks");
        b(callbacks);
    }

    @Override // com.inmobi.media.Mc
    public final void a(byte[] bArr, PublisherCallbacks callbacks) {
        kotlin.jvm.internal.r.g(callbacks, "callbacks");
    }

    @Override // com.inmobi.media.Mc, com.inmobi.media.E0
    public final void b(final AdMetaInfo info) {
        kotlin.jvm.internal.r.g(info, "info");
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String str = D1.f21374a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) p10).c(str, "onAdFetchSuccess " + this);
        }
        C1137x1 c1137x1 = this.f21344r;
        if ((c1137x1 != null ? c1137x1.m() : null) == null) {
            InterfaceC0879f5 p11 = p();
            if (p11 != null) {
                String str2 = D1.f21374a;
                kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
                ((C0894g5) p11).b(str2, "adObject is null, fetch failed");
            }
            a((Q0) null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
        InterfaceC0879f5 p12 = p();
        if (p12 != null) {
            String str3 = D1.f21374a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) p12).a(str3, "Ad fetch successful, calling loadIntoView()");
        }
        super.b(info);
        s().post(new Runnable() { // from class: af.g
            @Override // java.lang.Runnable
            public final void run() {
                C1.a(C1.this, info);
            }
        });
    }

    @Override // com.inmobi.media.Mc, com.inmobi.media.E0
    public final void c(final AdMetaInfo info) {
        kotlin.jvm.internal.r.g(info, "info");
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String str = D1.f21374a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) p10).c(str, "onAdLoadSucceeded " + this);
        }
        super.c(info);
        a((byte) 0);
        InterfaceC0879f5 p11 = p();
        if (p11 != null) {
            String str2 = D1.f21374a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) p11).d(str2, "AdManager state - CREATED");
        }
        InterfaceC0879f5 p12 = p();
        if (p12 != null) {
            String str3 = D1.f21374a;
            kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
            ((C0894g5) p12).a(str3, "Ad load successful, providing callback");
        }
        s().post(new Runnable() { // from class: af.f
            @Override // java.lang.Runnable
            public final void run() {
                C1.b(C1.this, info);
            }
        });
    }

    @Override // com.inmobi.media.E0
    public final void d() {
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String str = D1.f21374a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) p10).a(str, "onAdShowFailed " + this);
        }
        s().post(new Runnable() { // from class: af.e
            @Override // java.lang.Runnable
            public final void run() {
                C1.a(C1.this);
            }
        });
    }

    @Override // com.inmobi.media.Mc
    public final Q0 j() {
        Byte b10;
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String str = D1.f21374a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) p10).c(str, "shouldUseForegroundUnit " + this);
        }
        C1137x1 c1137x1 = this.f21343q;
        if (c1137x1 != null) {
            b10 = Byte.valueOf(c1137x1.Q());
        } else {
            b10 = null;
        }
        InterfaceC0879f5 p11 = p();
        if (p11 != null) {
            String str2 = D1.f21374a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) p11).d(str2, "State - " + b10);
        }
        if ((b10 != null && b10.byteValue() == 4) || ((b10 != null && b10.byteValue() == 7) || (b10 != null && b10.byteValue() == 6))) {
            return this.f21343q;
        }
        return this.f21344r;
    }

    @Override // com.inmobi.media.Mc
    public final void w() {
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String str = D1.f21374a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) p10).a(str, "submitAdLoadCalled " + this);
        }
        C1137x1 c1137x1 = this.f21344r;
        if (c1137x1 != null) {
            c1137x1.t0();
        }
    }

    public final void x() {
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String str = D1.f21374a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) p10).c(str, "registerLifeCycleCallbacks " + this);
        }
        C1137x1 c1137x1 = this.f21341o;
        if (c1137x1 != null) {
            c1137x1.H0();
        }
        C1137x1 c1137x12 = this.f21342p;
        if (c1137x12 != null) {
            c1137x12.H0();
        }
    }

    public final void y() {
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String str = D1.f21374a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) p10).a(str, "loadIntoView " + this);
        }
        C1137x1 c1137x1 = this.f21344r;
        if (c1137x1 != null) {
            if (a("InMobi", c1137x1.I().toString())) {
                a((byte) 8);
                InterfaceC0879f5 p11 = p();
                if (p11 != null) {
                    String str2 = D1.f21374a;
                    kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
                    ((C0894g5) p11).d(str2, "AdManager state - LOADING_INTO_VIEW");
                }
                c1137x1.j0();
                return;
            }
            return;
        }
        throw new IllegalStateException(Mc.f21724m);
    }

    public static final void a(C1 this$0, AdMetaInfo info) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(info, "$info");
        PublisherCallbacks l10 = this$0.l();
        if (l10 != null) {
            l10.onAdFetchSuccessful(info);
        }
    }

    @Override // com.inmobi.media.Mc, com.inmobi.media.E0
    public final void a(Q0 q02, InMobiAdRequestStatus status) {
        kotlin.jvm.internal.r.g(status, "status");
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String str = D1.f21374a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) p10).b(str, ou.f26549b);
        }
        InterfaceC0879f5 p11 = p();
        if (p11 != null) {
            ((C0894g5) p11).a();
        }
    }

    public static final void a(C1 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        InterfaceC0879f5 p10 = this$0.p();
        if (p10 != null) {
            String str = D1.f21374a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) p10).a(str, "callback - onAdDisplayFailed");
        }
        PublisherCallbacks l10 = this$0.l();
        if (l10 != null) {
            l10.onAdDisplayFailed();
        }
        InterfaceC0879f5 p11 = this$0.p();
        if (p11 != null) {
            ((C0894g5) p11).a();
        }
    }

    @Override // com.inmobi.media.Mc, com.inmobi.media.E0
    public final void a(AdMetaInfo info) {
        kotlin.jvm.internal.r.g(info, "info");
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String str = D1.f21374a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) p10).a(str, "onAdDisplayed");
        }
        super.a(info);
        Q0 j10 = j();
        if (j10 != null) {
            j10.x0();
        }
    }

    public static final void b(C1 this$0, AdMetaInfo info) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(info, "$info");
        PublisherCallbacks l10 = this$0.l();
        if (l10 != null) {
            l10.onAdLoadSucceeded(info);
        }
    }

    @Override // com.inmobi.media.Mc, com.inmobi.media.E0
    public final void b() {
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String str = D1.f21374a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) p10).a(str, "onAdDismissed " + this);
        }
        a((byte) 0);
        InterfaceC0879f5 p11 = p();
        if (p11 != null) {
            String str2 = D1.f21374a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            ((C0894g5) p11).d(str2, "AdManager state - CREATED");
        }
        InterfaceC0879f5 p12 = p();
        if (p12 != null) {
            ((C0894g5) p12).a();
        }
        super.b();
    }

    public final void a(final InMobiAudio audio) {
        kotlin.jvm.internal.r.g(audio, "audio");
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String str = D1.f21374a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) p10).a(str, "show called");
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                a((RelativeLayout) audio);
            } else {
                s().post(new Runnable() { // from class: af.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1.a(C1.this, audio);
                    }
                });
            }
        } catch (Exception e10) {
            C1137x1 c1137x1 = this.f21344r;
            if (c1137x1 != null) {
                c1137x1.d((short) 26);
            }
            String str2 = D1.f21374a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            I6.a((byte) 1, str2, "Unable to show ad; SDK encountered an unexpected error");
            InterfaceC0879f5 p11 = p();
            if (p11 != null) {
                ((C0894g5) p11).b(str2, Ed.a(e10, AbstractC0940j6.a(str2, "access$getTAG$p(...)", "Show failed with unexpected error: ")));
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public final void b(String adSize) {
        kotlin.jvm.internal.r.g(adSize, "adSize");
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String str = D1.f21374a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) p10).a(str, "load 1 " + this);
        }
        C1137x1 c1137x1 = this.f21344r;
        if (c1137x1 != null && a("InMobi", c1137x1.I().toString(), l()) && c1137x1.e((byte) 1)) {
            a((byte) 1);
            InterfaceC0879f5 p11 = p();
            if (p11 != null) {
                String str2 = D1.f21374a;
                kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
                ((C0894g5) p11).d(str2, "AdManager state - LOADING");
            }
            d(null);
            c1137x1.e(adSize);
            c1137x1.e(false);
        }
    }

    public static final void a(C1 this$0, RelativeLayout audio) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(audio, "$audio");
        this$0.a(audio);
    }

    public final void a(RelativeLayout relativeLayout) {
        InterfaceC1135x k10;
        Y I;
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String str = D1.f21374a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) p10).a(str, "showAudioAd");
        }
        C1137x1 c1137x1 = this.f21343q;
        if (c1137x1 != null ? c1137x1.E0() : false) {
            String str2 = D1.f21374a;
            kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
            I6.a((byte) 1, str2, "An ad is currently being viewed by the user. Please wait for the user to close the ad before showing another ad.");
            InterfaceC0879f5 p11 = p();
            if (p11 != null) {
                kotlin.jvm.internal.r.f(str2, "access$getTAG$p(...)");
                ((C0894g5) p11).b(str2, "ad is active");
            }
            C1137x1 c1137x12 = this.f21344r;
            if (c1137x12 != null) {
                c1137x12.d((short) 15);
                return;
            }
            return;
        }
        C1137x1 c1137x13 = this.f21344r;
        if (c1137x13 != null) {
            InterfaceC0879f5 interfaceC0879f5 = c1137x13.f21876j;
            if (interfaceC0879f5 != null) {
                String e10 = Q0.e();
                kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f5).c(e10, "canProceedToShow");
            }
            if (c1137x13.W()) {
                String e11 = Q0.e();
                kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
                I6.a((byte) 1, e11, "Ad Show has failed because current ad is expired. Please call load() again.");
                InterfaceC0879f5 interfaceC0879f52 = c1137x13.f21876j;
                if (interfaceC0879f52 != null) {
                    String e12 = Q0.e();
                    kotlin.jvm.internal.r.f(e12, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f52).b(e12, "ad is expired");
                }
                InterfaceC0879f5 interfaceC0879f53 = c1137x13.f21876j;
                if (interfaceC0879f53 != null) {
                    String e13 = Q0.e();
                    kotlin.jvm.internal.r.f(e13, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f53).d(e13, "AdUnit " + c1137x13 + " state - CREATED");
                }
                c1137x13.d((byte) 0);
                c1137x13.d((short) 2153);
                return;
            }
            byte Q = c1137x13.Q();
            if (Q == 1 || Q == 2) {
                I6.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
                InterfaceC0879f5 interfaceC0879f54 = c1137x13.f21876j;
                if (interfaceC0879f54 != null) {
                    String e14 = Q0.e();
                    kotlin.jvm.internal.r.f(e14, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f54).b(e14, "ad is not ready");
                }
                InterfaceC0879f5 interfaceC0879f55 = c1137x13.f21876j;
                if (interfaceC0879f55 != null) {
                    String e15 = Q0.e();
                    kotlin.jvm.internal.r.f(e15, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f55).a(e15, "callback - onShowFailure");
                }
                c1137x13.d((short) 2152);
            } else if (Q == 3) {
                I6.a((byte) 1, "InMobi", "Ad Load has Failed. Please call load() again.");
                c1137x13.d((short) 0);
                InterfaceC0879f5 interfaceC0879f56 = c1137x13.f21876j;
                if (interfaceC0879f56 != null) {
                    String e16 = Q0.e();
                    kotlin.jvm.internal.r.f(e16, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f56).a(e16, "callback - onShowFailure");
                }
                InterfaceC0879f5 interfaceC0879f57 = c1137x13.f21876j;
                if (interfaceC0879f57 != null) {
                    String e17 = Q0.e();
                    kotlin.jvm.internal.r.f(e17, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f57).b(e17, "ad is failed");
                }
            } else if (Q == 8) {
                I6.a((byte) 1, "InMobi", "Ad Load has Failed. Please call load() again.");
                c1137x13.d((short) 0);
                InterfaceC0879f5 interfaceC0879f58 = c1137x13.f21876j;
                if (interfaceC0879f58 != null) {
                    String e18 = Q0.e();
                    kotlin.jvm.internal.r.f(e18, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f58).a(e18, "callback - onShowFailure");
                }
                InterfaceC0879f5 interfaceC0879f59 = c1137x13.f21876j;
                if (interfaceC0879f59 != null) {
                    String e19 = Q0.e();
                    kotlin.jvm.internal.r.f(e19, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f59).b(e19, "ad is unloaded");
                }
            } else if (Q == 0) {
                I6.a((byte) 1, "InMobi", "Ad Show has Failed. Please call load() before calling show().");
                c1137x13.d((short) 0);
                InterfaceC0879f5 interfaceC0879f510 = c1137x13.f21876j;
                if (interfaceC0879f510 != null) {
                    String e20 = Q0.e();
                    kotlin.jvm.internal.r.f(e20, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f510).a(e20, "callback - onShowFailure");
                }
                InterfaceC0879f5 interfaceC0879f511 = c1137x13.f21876j;
                if (interfaceC0879f511 != null) {
                    String e21 = Q0.e();
                    kotlin.jvm.internal.r.f(e21, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f511).b(e21, "show called before load");
                }
            } else {
                InterfaceC0879f5 p12 = p();
                if (p12 != null) {
                    String str3 = D1.f21374a;
                    kotlin.jvm.internal.r.f(str3, "access$getTAG$p(...)");
                    ((C0894g5) p12).a(str3, "swapAdUnits " + this);
                }
                C1137x1 c1137x14 = this.f21343q;
                if (kotlin.jvm.internal.r.b(c1137x14, this.f21341o)) {
                    this.f21343q = this.f21342p;
                    this.f21344r = this.f21341o;
                } else if (kotlin.jvm.internal.r.b(c1137x14, this.f21342p) || c1137x14 == null) {
                    this.f21343q = this.f21341o;
                    this.f21344r = this.f21342p;
                }
                InterfaceC0879f5 p13 = p();
                if (p13 != null) {
                    String str4 = D1.f21374a;
                    kotlin.jvm.internal.r.f(str4, "access$getTAG$p(...)");
                    ((C0894g5) p13).a(str4, "displayAd " + this);
                }
                C1137x1 c1137x15 = this.f21343q;
                if (c1137x15 == null || (k10 = c1137x15.k()) == null) {
                    return;
                }
                Ya ya2 = (Ya) k10;
                AbstractC0992md viewableAd = ya2.getViewableAd();
                C1137x1 c1137x16 = this.f21343q;
                if (c1137x16 != null && (I = c1137x16.I()) != null && I.p()) {
                    ya2.e();
                }
                ViewParent parent = ya2.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                View d10 = viewableAd.d();
                viewableAd.a((HashMap) null);
                C1137x1 c1137x17 = this.f21344r;
                if (c1137x17 != null) {
                    c1137x17.F0();
                }
                if (viewGroup == null) {
                    relativeLayout.addView(d10, layoutParams);
                } else {
                    viewGroup.removeAllViews();
                    viewGroup.addView(d10, layoutParams);
                }
                C1137x1 c1137x18 = this.f21344r;
                if (c1137x18 != null) {
                    c1137x18.g();
                }
            }
        }
    }

    @Override // com.inmobi.media.Mc
    public final void a(short s10) {
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String str = D1.f21374a;
            kotlin.jvm.internal.r.f(str, "access$getTAG$p(...)");
            ((C0894g5) p10).b(str, "submitAdLoadDroppedAtSDK " + this);
        }
        C1137x1 c1137x1 = this.f21344r;
        if (c1137x1 != null) {
            c1137x1.a(s10);
        }
    }
}
