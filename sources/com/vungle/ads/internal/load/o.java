package com.vungle.ads.internal.load;

import android.content.Context;
import com.vungle.ads.AdMarkupInvalidError;
import com.vungle.ads.InvalidBidPayloadError;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.a0;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.util.p;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
/* compiled from: RealtimeAdLoader.kt */
/* loaded from: classes5.dex */
public final class o extends d {

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class a extends s implements jk.a<com.vungle.ads.internal.network.j> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.network.j, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.network.j invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.network.j.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class b extends s implements jk.a<com.vungle.ads.internal.network.h> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.network.h, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.network.h invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.network.h.class);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, com.vungle.ads.internal.network.j vungleApiClient, com.vungle.ads.internal.executor.a sdkExecutors, com.vungle.ads.internal.omsdk.c omInjector, Downloader downloader, p pathProvider, com.vungle.ads.internal.load.b adRequest) {
        super(context, vungleApiClient, sdkExecutors, omInjector, downloader, pathProvider, adRequest);
        r.g(context, "context");
        r.g(vungleApiClient, "vungleApiClient");
        r.g(sdkExecutors, "sdkExecutors");
        r.g(omInjector, "omInjector");
        r.g(downloader, "downloader");
        r.g(pathProvider, "pathProvider");
        r.g(adRequest, "adRequest");
    }

    /* renamed from: requestAd$lambda-0  reason: not valid java name */
    private static final com.vungle.ads.internal.network.j m49requestAd$lambda0(xj.j<com.vungle.ads.internal.network.j> jVar) {
        return jVar.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0008, code lost:
        if (r7.isEmpty() == true) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void sendWinNotification(java.util.List<java.lang.String> r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto Lb
            boolean r1 = r7.isEmpty()
            r2 = 1
            if (r1 != r2) goto Lb
            goto Lc
        Lb:
            r2 = r0
        Lc:
            if (r2 == 0) goto Lf
            return
        Lf:
            com.vungle.ads.ServiceLocator$Companion r1 = com.vungle.ads.ServiceLocator.Companion
            android.content.Context r1 = r6.getContext()
            kotlin.LazyThreadSafetyMode r2 = kotlin.LazyThreadSafetyMode.SYNCHRONIZED
            com.vungle.ads.internal.load.o$b r3 = new com.vungle.ads.internal.load.o$b
            r3.<init>(r1)
            xj.j r1 = xj.k.b(r2, r3)
            if (r7 == 0) goto L55
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L28:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L55
            java.lang.Object r2 = r7.next()
            java.lang.String r2 = (java.lang.String) r2
            com.vungle.ads.internal.network.f$a r3 = new com.vungle.ads.internal.network.f$a
            r3.<init>(r2)
            java.lang.String r2 = "win-notification"
            com.vungle.ads.internal.network.f$a r2 = r3.tpatKey(r2)
            com.vungle.ads.internal.util.n r3 = r6.getLogEntry$vungle_ads_release()
            com.vungle.ads.internal.network.f$a r2 = r2.withLogEntry(r3)
            com.vungle.ads.internal.network.f r2 = r2.build()
            com.vungle.ads.internal.network.h r3 = m50sendWinNotification$lambda2(r1)
            r4 = 2
            r5 = 0
            com.vungle.ads.internal.network.h.sendTpat$default(r3, r2, r0, r4, r5)
            goto L28
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.load.o.sendWinNotification(java.util.List):void");
    }

    /* renamed from: sendWinNotification$lambda-2  reason: not valid java name */
    private static final com.vungle.ads.internal.network.h m50sendWinNotification$lambda2(xj.j<com.vungle.ads.internal.network.h> jVar) {
        return jVar.getValue();
    }

    @Override // com.vungle.ads.internal.load.d
    public void onAdLoadReady() {
        List<String> list;
        com.vungle.ads.internal.model.a advertisement$vungle_ads_release = getAdvertisement$vungle_ads_release();
        if (advertisement$vungle_ads_release != null) {
            list = advertisement$vungle_ads_release.getWinNotifications();
        } else {
            list = null;
        }
        sendWinNotification(list);
    }

    @Override // com.vungle.ads.internal.load.d
    protected void requestAd() {
        xj.j b10;
        com.vungle.ads.internal.model.d adMarkup = getAdRequest().getAdMarkup();
        if (adMarkup == null) {
            onAdLoadFailed(new InvalidBidPayloadError().setLogEntry$vungle_ads_release(getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
            return;
        }
        if (com.vungle.ads.internal.d.INSTANCE.rtaDebuggingEnabled()) {
            try {
                String decodedAdsResponse = adMarkup.getDecodedAdsResponse();
                com.vungle.ads.internal.util.o.Companion.d("RTA_DEBUGGER", String.valueOf(decodedAdsResponse));
                ServiceLocator.Companion companion = ServiceLocator.Companion;
                b10 = xj.l.b(LazyThreadSafetyMode.SYNCHRONIZED, new a(getContext()));
                if (decodedAdsResponse != null) {
                    new n(m49requestAd$lambda0(b10)).reportAdMarkup(decodedAdsResponse);
                }
            } catch (Throwable unused) {
            }
        }
        com.vungle.ads.internal.model.a adPayload = adMarkup.getAdPayload();
        Integer version = adMarkup.getVersion();
        if (version != null && version.intValue() == 2 && adPayload != null) {
            handleAdMetaData$vungle_ads_release(adPayload, new a0(Sdk$SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_ADM_LOAD));
        } else {
            onAdLoadFailed(new AdMarkupInvalidError("The ad response did not contain valid ad markup").setLogEntry$vungle_ads_release(getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
        }
    }
}
