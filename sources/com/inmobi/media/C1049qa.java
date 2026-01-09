package com.inmobi.media;

import com.inmobi.media.C1049qa;
import java.util.Objects;
/* renamed from: com.inmobi.media.qa  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1049qa implements s2.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1132wa f22849a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1076sa f22850b;

    public C1049qa(C1132wa c1132wa, C1076sa c1076sa) {
        this.f22849a = c1132wa;
        this.f22850b = c1076sa;
    }

    public static final void a(jk.l onComplete, AbstractC1034pa result) {
        kotlin.jvm.internal.r.g(onComplete, "$onComplete");
        kotlin.jvm.internal.r.g(result, "$result");
        onComplete.invoke(result);
    }

    @Override // s2.c
    public final void onBillingServiceDisconnected() {
        this.f22849a.getClass();
        final C1076sa c1076sa = this.f22850b;
        final C1132wa c1132wa = this.f22849a;
        Kb.a(new Runnable() { // from class: af.j6
            @Override // java.lang.Runnable
            public final void run() {
                C1049qa.a(jk.l.this, c1132wa);
            }
        });
    }

    @Override // s2.c
    public final void onBillingSetupFinished(com.android.billingclient.api.d billingResult) {
        final AbstractC1034pa c1004na;
        kotlin.jvm.internal.r.g(billingResult, "billingResult");
        this.f22849a.getClass();
        Objects.toString(billingResult);
        if (billingResult.b() == 0) {
            c1004na = C1019oa.f22805a;
        } else {
            int b10 = billingResult.b();
            String a10 = billingResult.a();
            kotlin.jvm.internal.r.f(a10, "getDebugMessage(...)");
            c1004na = new C1004na(a10, b10);
        }
        final C1076sa c1076sa = this.f22850b;
        Kb.a(new Runnable() { // from class: af.k6
            @Override // java.lang.Runnable
            public final void run() {
                C1049qa.a(jk.l.this, c1004na);
            }
        });
    }

    public static final void a(jk.l onComplete, C1132wa this$0) {
        kotlin.jvm.internal.r.g(onComplete, "$onComplete");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.getClass();
        onComplete.invoke(new C1004na("Billing Service Disconnected", -1));
    }
}
