package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.I0;
import com.inmobi.media.P7;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class I0 extends E1 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Q0 f21560d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I0(Q0 q02) {
        super(q02);
        this.f21560d = q02;
    }

    @Override // com.inmobi.media.E1
    public final void a() {
        HashMap a10;
        Q0 q02 = (Q0) this.f21422b.get();
        if (q02 != null) {
            try {
                byte J = q02.J();
                JSONObject pubContent = new JSONObject(q02.L());
                AdConfig adConfig = q02.j();
                kotlin.jvm.internal.r.d(adConfig);
                if (q02.y() == null) {
                    a10 = null;
                } else {
                    boolean z10 = C1033p9.f22826a;
                    C1136x0 y10 = q02.y();
                    a10 = C1033p9.a(y10 != null ? y10.h() : null);
                }
                InterfaceC0879f5 interfaceC0879f5 = this.f21560d.f21876j;
                kotlin.jvm.internal.r.g(pubContent, "pubContent");
                kotlin.jvm.internal.r.g(adConfig, "adConfig");
                final P7 p72 = new P7(J, pubContent, null, false, adConfig, a10, null, interfaceC0879f5);
                Handler D = this.f21560d.D();
                if (D != null) {
                    final Q0 q03 = this.f21560d;
                    D.post(new Runnable() { // from class: af.k0
                        @Override // java.lang.Runnable
                        public final void run() {
                            I0.a(P7.this, q03);
                        }
                    });
                }
            } catch (Exception e10) {
                InterfaceC0879f5 interfaceC0879f52 = this.f21560d.f21876j;
                if (interfaceC0879f52 != null) {
                    String e11 = Q0.e();
                    kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
                    ((C0894g5) interfaceC0879f52).a(e11, "Exception for handleInterActive ", e10);
                }
                q02.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 76);
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            }
        }
    }

    @Override // com.inmobi.media.E1
    public final void c() {
        super.c();
        Q0 q02 = (Q0) this.f21422b.get();
        if (q02 != null) {
            q02.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), true, (short) 40);
        }
    }

    public static final void a(P7 dataModel, Q0 this$0) {
        Set d10;
        boolean b10;
        AbstractC0810ab abstractC0810ab;
        kotlin.jvm.internal.r.g(dataModel, "$dataModel");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            C0883f9 c0883f9 = dataModel.f21844r;
            C0903h m10 = this$0.m();
            if (c0883f9 == null || this$0.t() == null || m10 == null) {
                return;
            }
            Context t10 = this$0.t();
            kotlin.jvm.internal.r.d(t10);
            byte J = this$0.J();
            d10 = this$0.d(0);
            this$0.f21880n = new Ya(t10, J, d10, this$0.n(), false, null, 0L, null, null, 240);
            Ya x10 = this$0.x();
            if (x10 != null) {
                x10.setAdType(this$0.I().b());
            }
            Ya x11 = this$0.x();
            if (x11 != null) {
                abstractC0810ab = this$0.K;
                AdConfig j10 = this$0.j();
                kotlin.jvm.internal.r.d(j10);
                x11.a(abstractC0810ab, j10);
            }
            Ya x12 = this$0.x();
            if (x12 != null) {
                InterfaceC0879f5 interfaceC0879f5 = x12.f22137i;
                if (interfaceC0879f5 != null) {
                    String TAG = Ya.P0;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f5).a(TAG, "disableUrlsToOpenInExternalApp " + x12);
                }
                x12.f22157s = true;
            }
            Ya x13 = this$0.x();
            if (x13 != null) {
                x13.setBlobProvider(this$0);
            }
            Ya x14 = this$0.x();
            if (x14 != null) {
                x14.setPreloadView(true);
            }
            Ya x15 = this$0.x();
            if (x15 != null) {
                x15.setPlacementId(this$0.I().l());
            }
            Ya x16 = this$0.x();
            if (x16 != null) {
                x16.setCreativeId(m10.o());
            }
            Ya x17 = this$0.x();
            if (x17 != null) {
                b10 = this$0.b(0);
                x17.setAllowAutoRedirection(b10);
            }
            Q0.a(this$0, m10, this$0.x());
            if (this$0.T() == 0) {
                this$0.a(true, this$0.x());
            }
            if (kotlin.jvm.internal.r.b("URL", c0883f9.f22456y)) {
                Ya x18 = this$0.x();
                if (x18 != null) {
                    Object obj = c0883f9.f21389e;
                    kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlin.String");
                    x18.d((String) obj);
                    return;
                }
                return;
            }
            Ya x19 = this$0.x();
            if (x19 != null) {
                Object obj2 = c0883f9.f21389e;
                kotlin.jvm.internal.r.e(obj2, "null cannot be cast to non-null type kotlin.String");
                x19.c((String) obj2);
            }
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f52 = this$0.f21876j;
            if (interfaceC0879f52 != null) {
                String e11 = Q0.e();
                kotlin.jvm.internal.r.f(e11, "<get-TAG>(...)");
                ((C0894g5) interfaceC0879f52).a(e11, "Exception for handleInterActive ", e10);
            }
            this$0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 76);
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }
}
