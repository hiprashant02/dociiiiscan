package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.J0;
import com.inmobi.media.Q0;
/* loaded from: classes4.dex */
public final class J0 extends AbstractC0810ab {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Q0 f21586a;

    public J0(Q0 q02) {
        this.f21586a = q02;
    }

    public static final void a(Q0 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 43);
    }

    public static final void b(Q0 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f21883q = true;
        this$0.f();
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public final void f(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        if (2 == this.f21586a.Q()) {
            this.f21586a.q0();
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public final void g(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        Handler handler = new Handler(Looper.getMainLooper());
        final Q0 q02 = this.f21586a;
        handler.post(new Runnable() { // from class: af.o0
            @Override // java.lang.Runnable
            public final void run() {
                J0.a(Q0.this);
            }
        });
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public final void h(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        if (2 == this.f21586a.Q()) {
            Handler handler = new Handler(Looper.getMainLooper());
            final Q0 q02 = this.f21586a;
            handler.post(new Runnable() { // from class: af.n0
                @Override // java.lang.Runnable
                public final void run() {
                    J0.b(Q0.this);
                }
            });
        }
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public final void a(C1064rc telemetryOnAdImpression) {
        kotlin.jvm.internal.r.g(telemetryOnAdImpression, "telemetryOnAdImpression");
        this.f21586a.a(telemetryOnAdImpression);
    }
}
