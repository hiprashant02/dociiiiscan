package com.inmobi.media;

import android.content.Context;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.ironsource.b9;
import java.util.concurrent.ConcurrentHashMap;
/* renamed from: com.inmobi.media.x1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1137x1 extends K1 {
    public final C1165z1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1137x1(Context context, Y placement, E0 e02) {
        super(context, placement, e02);
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(placement, "placement");
        this.R = new C1165z1();
    }

    @Override // com.inmobi.media.K1
    public final boolean D0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f5).c(e10, "canProceedToLoad");
        }
        if (f0()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                String e11 = Q0.e();
                kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f52).b(e11, "Some of the dependency libraries for Banner not found");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (short) 2007);
            return false;
        } else if (1 != Q() && 2 != Q()) {
            if (7 == Q()) {
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, (short) 15);
                I6.a((byte) 1, "InMobi", Mc.f21721j + I().l());
                InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
                if (interfaceC0879f53 != null) {
                    String e12 = Q0.e();
                    kotlin.jvm.internal.r.f(e12, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f53).b(e12, "Ad is active. ignore load");
                }
                return false;
            }
            if (Q() == 4) {
                if (W()) {
                    InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
                    if (interfaceC0879f54 != null) {
                        String e13 = Q0.e();
                        kotlin.jvm.internal.r.f(e13, "<get-TAG>(...)");
                        ((C0894g5) interfaceC0879f54).b(e13, "ad is expired, clearing");
                    }
                    g();
                } else {
                    InterfaceC0879f5 interfaceC0879f55 = this.f21876j;
                    if (interfaceC0879f55 != null) {
                        String e14 = Q0.e();
                        kotlin.jvm.internal.r.f(e14, "<get-TAG>(...)");
                        ((C0894g5) interfaceC0879f55).c(e14, "signalCanShowForStateReady");
                    }
                    InterfaceC0879f5 interfaceC0879f56 = this.f21876j;
                    if (interfaceC0879f56 != null) {
                        String e15 = Q0.e();
                        kotlin.jvm.internal.r.f(e15, "<get-TAG>(...)");
                        ((C0894g5) interfaceC0879f56).a(e15, "An ad is ready with the ad unit. Signaling ad load success ...");
                    }
                    E0 r10 = r();
                    if (r10 == null) {
                        I6.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
                        InterfaceC0879f5 interfaceC0879f57 = this.f21876j;
                        if (interfaceC0879f57 != null) {
                            String e16 = Q0.e();
                            kotlin.jvm.internal.r.f(e16, "<get-TAG>(...)");
                            ((C0894g5) interfaceC0879f57).b(e16, "listener is null. load show callback missed");
                        }
                    } else {
                        InterfaceC0879f5 interfaceC0879f58 = this.f21876j;
                        if (interfaceC0879f58 != null) {
                            String e17 = Q0.e();
                            kotlin.jvm.internal.r.f(e17, "<get-TAG>(...)");
                            ((C0894g5) interfaceC0879f58).a(e17, "callback - onLoadSuccess");
                        }
                        f(r10);
                    }
                    return false;
                }
            }
            e0();
            return true;
        } else {
            String e18 = Q0.e();
            kotlin.jvm.internal.r.f(e18, "<get-TAG>(...)");
            I6.a((byte) 1, e18, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            InterfaceC0879f5 interfaceC0879f59 = this.f21876j;
            if (interfaceC0879f59 != null) {
                String e19 = Q0.e();
                kotlin.jvm.internal.r.f(e19, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f59).b(e19, "ad load in progress. ignore load");
            }
            a((short) 53);
            return false;
        }
    }

    @Override // com.inmobi.media.K1, com.inmobi.media.AbstractC0810ab
    public final void a(B1 audioStatusInternal) {
        kotlin.jvm.internal.r.g(audioStatusInternal, "audioStatusInternal");
        E0 r10 = r();
        if (r10 != null) {
            r10.a(audioStatusInternal);
        }
        C1165z1 c1165z1 = this.R;
        c1165z1.getClass();
        kotlin.jvm.internal.r.g(audioStatusInternal, "audioStatusInternal");
        if (!c1165z1.f23152a && audioStatusInternal == B1.f21318e) {
            c1165z1.f23152a = true;
            X4 x42 = X4.f22068c;
            x42.f21893a = System.currentTimeMillis();
            x42.f21894b++;
        }
    }

    public final void d(short s10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f5).c(e10, "onShowFailure");
        }
        E0 r10 = r();
        if (r10 == null) {
            I6.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                String e11 = Q0.e();
                kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f52).b(e11, "listener is null. show fail callback missed. ");
            }
        } else {
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                String e12 = Q0.e();
                kotlin.jvm.internal.r.f(e12, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f53).b(e12, "callback - onAdShowFailed");
            }
            r10.d();
        }
        if (s10 != 0) {
            InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
            if (interfaceC0879f54 != null) {
                String e13 = Q0.e();
                ((C0894g5) interfaceC0879f54).b(e13, AbstractC1144x8.a(e13, "<get-TAG>(...)", "show failed - ", s10));
            }
            c(s10);
        }
    }

    @Override // com.inmobi.media.K1, com.inmobi.media.Q0, com.inmobi.media.AbstractC0810ab
    public final void i(Ya renderView) {
        E0 r10;
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f5).c(e10, "onRenderViewVisible");
        }
        if (Q() == 4 && (r10 = r()) != null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                String e11 = Q0.e();
                kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f52).a(e11, "callback - onAdDisplayed");
            }
            d(r10);
        }
        super.i(renderView);
    }

    @Override // com.inmobi.media.K1, com.inmobi.media.Q0
    public final String q() {
        return "audio";
    }

    @Override // com.inmobi.media.K1, com.inmobi.media.AbstractC0810ab
    public final void a(boolean z10) {
        Context d10 = Kb.d();
        if (d10 == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
        C0865e6 a10 = AbstractC0850d6.a(d10, "audio_pref_file");
        kotlin.jvm.internal.r.g("user_mute_count", b9.h.W);
        int i10 = a10.f22432a.getInt("user_mute_count", 0);
        C0865e6.a(a10, "user_mute_count", z10 ? Math.max(0, i10 - 1) : i10 + 1, false, 4, (Object) null);
    }
}
