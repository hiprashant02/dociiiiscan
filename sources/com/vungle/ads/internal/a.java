package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.VungleError;
import com.vungle.ads.c0;
import com.vungle.ads.internal.util.w;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
/* compiled from: BannerAdImpl.kt */
/* loaded from: classes5.dex */
public final class a extends com.vungle.ads.h {
    private final com.vungle.ads.internal.presenter.c adPlayCallback;
    private final c0 adSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, String placementId, c0 adSize, com.vungle.ads.b adConfig) {
        super(context, placementId, adConfig);
        r.g(context, "context");
        r.g(placementId, "placementId");
        r.g(adSize, "adSize");
        r.g(adConfig, "adConfig");
        this.adSize = adSize;
        AdInternal adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        r.e(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        this.adPlayCallback = ((b) adInternal$vungle_ads_release).wrapCallback$vungle_ads_release(new C0457a());
    }

    public final com.vungle.ads.internal.presenter.c getAdPlayCallback$vungle_ads_release() {
        return this.adPlayCallback;
    }

    public final c0 getAdViewSize() {
        AdInternal adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        r.e(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.BannerAdInternal");
        c0 updatedAdSize$vungle_ads_release = ((b) adInternal$vungle_ads_release).getUpdatedAdSize$vungle_ads_release();
        if (updatedAdSize$vungle_ads_release == null) {
            return this.adSize;
        }
        return updatedAdSize$vungle_ads_release;
    }

    @Override // com.vungle.ads.h
    public b constructAdInternal$vungle_ads_release(Context context) {
        r.g(context, "context");
        return new b(context, this.adSize);
    }

    /* compiled from: BannerAdImpl.kt */
    /* renamed from: com.vungle.ads.internal.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0457a implements com.vungle.ads.internal.presenter.b {

        /* compiled from: BannerAdImpl.kt */
        /* renamed from: com.vungle.ads.internal.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        static final class C0458a extends s implements jk.a<e0> {
            final /* synthetic */ a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0458a(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ e0 invoke() {
                invoke2();
                return e0.f54843a;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                com.vungle.ads.i adListener = this.this$0.getAdListener();
                if (adListener != null) {
                    adListener.onAdClicked(this.this$0);
                }
            }
        }

        /* compiled from: BannerAdImpl.kt */
        /* renamed from: com.vungle.ads.internal.a$a$b */
        /* loaded from: classes5.dex */
        static final class b extends s implements jk.a<e0> {
            final /* synthetic */ a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ e0 invoke() {
                invoke2();
                return e0.f54843a;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                com.vungle.ads.i adListener = this.this$0.getAdListener();
                if (adListener != null) {
                    adListener.onAdEnd(this.this$0);
                }
            }
        }

        /* compiled from: BannerAdImpl.kt */
        /* renamed from: com.vungle.ads.internal.a$a$c */
        /* loaded from: classes5.dex */
        static final class c extends s implements jk.a<e0> {
            final /* synthetic */ a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ e0 invoke() {
                invoke2();
                return e0.f54843a;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                com.vungle.ads.i adListener = this.this$0.getAdListener();
                if (adListener != null) {
                    adListener.onAdImpression(this.this$0);
                }
            }
        }

        /* compiled from: BannerAdImpl.kt */
        /* renamed from: com.vungle.ads.internal.a$a$d */
        /* loaded from: classes5.dex */
        static final class d extends s implements jk.a<e0> {
            final /* synthetic */ a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ e0 invoke() {
                invoke2();
                return e0.f54843a;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                com.vungle.ads.i adListener = this.this$0.getAdListener();
                if (adListener != null) {
                    adListener.onAdLeftApplication(this.this$0);
                }
            }
        }

        /* compiled from: BannerAdImpl.kt */
        /* renamed from: com.vungle.ads.internal.a$a$e */
        /* loaded from: classes5.dex */
        static final class e extends s implements jk.a<e0> {
            final /* synthetic */ a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ e0 invoke() {
                invoke2();
                return e0.f54843a;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                com.vungle.ads.i adListener = this.this$0.getAdListener();
                if (adListener != null) {
                    adListener.onAdStart(this.this$0);
                }
            }
        }

        /* compiled from: BannerAdImpl.kt */
        /* renamed from: com.vungle.ads.internal.a$a$f */
        /* loaded from: classes5.dex */
        static final class f extends s implements jk.a<e0> {
            final /* synthetic */ VungleError $error;
            final /* synthetic */ a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            f(a aVar, VungleError vungleError) {
                super(0);
                this.this$0 = aVar;
                this.$error = vungleError;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ e0 invoke() {
                invoke2();
                return e0.f54843a;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                com.vungle.ads.i adListener = this.this$0.getAdListener();
                if (adListener != null) {
                    adListener.onAdFailedToPlay(this.this$0, this.$error);
                }
            }
        }

        C0457a() {
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdClick(String str) {
            w.INSTANCE.runOnUiThread(new C0458a(a.this));
            a.this.getDisplayToClickMetric$vungle_ads_release().markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, a.this.getDisplayToClickMetric$vungle_ads_release(), a.this.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdEnd(String str) {
            w.INSTANCE.runOnUiThread(new b(a.this));
            a.this.getShowToCloseMetric$vungle_ads_release().markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, a.this.getShowToCloseMetric$vungle_ads_release(), a.this.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdImpression(String str) {
            w.INSTANCE.runOnUiThread(new c(a.this));
            a.this.getPresentToDisplayMetric$vungle_ads_release().markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, a.this.getPresentToDisplayMetric$vungle_ads_release(), a.this.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
            a.this.getDisplayToClickMetric$vungle_ads_release().markStart();
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdLeftApplication(String str) {
            w.INSTANCE.runOnUiThread(new d(a.this));
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, a.this.getLeaveApplicationMetric$vungle_ads_release(), a.this.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdStart(String str) {
            a.this.getSignalManager$vungle_ads_release().increaseSessionDepthCounter();
            a.this.getAdInternal$vungle_ads_release().getValidationToPresentMetric$vungle_ads_release().markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, a.this.getAdInternal$vungle_ads_release().getValidationToPresentMetric$vungle_ads_release(), a.this.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
            a.this.getPresentToDisplayMetric$vungle_ads_release().markStart();
            w.INSTANCE.runOnUiThread(new e(a.this));
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onFailure(VungleError error) {
            r.g(error, "error");
            w.INSTANCE.runOnUiThread(new f(a.this, error));
            a.this.getShowToFailMetric$vungle_ads_release().markEnd();
            AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(a.this.getShowToFailMetric$vungle_ads_release(), a.this.getLogEntry$vungle_ads_release(), String.valueOf(error.getCode()));
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdRewarded(String str) {
        }
    }
}
