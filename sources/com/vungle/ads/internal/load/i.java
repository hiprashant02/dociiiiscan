package com.vungle.ads.internal.load;

import android.content.Context;
import com.vungle.ads.APIFailedStatusCodeError;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.AdRetryActiveError;
import com.vungle.ads.AdRetryError;
import com.vungle.ads.NetworkTimeoutError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.VungleError;
import com.vungle.ads.a0;
import com.vungle.ads.c0;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.model.a;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.util.p;
import java.net.SocketTimeoutException;
import kotlin.jvm.internal.r;
/* compiled from: DefaultAdLoader.kt */
/* loaded from: classes5.dex */
public final class i extends d {

    /* compiled from: DefaultAdLoader.kt */
    /* loaded from: classes5.dex */
    public static final class a implements com.vungle.ads.internal.network.b<com.vungle.ads.internal.model.a> {
        final /* synthetic */ com.vungle.ads.internal.model.i $placement;

        a(com.vungle.ads.internal.model.i iVar) {
            i.this = r1;
            this.$placement = iVar;
        }

        /* renamed from: onFailure$lambda-1 */
        public static final void m44onFailure$lambda1(i this$0, Throwable th2) {
            r.g(this$0, "this$0");
            this$0.onAdLoadFailed(this$0.retrofitToVungleError(th2).setLogEntry$vungle_ads_release(this$0.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
        }

        /* renamed from: onResponse$lambda-0 */
        public static final void m45onResponse$lambda0(i this$0, com.vungle.ads.internal.model.i placement, com.vungle.ads.internal.network.e eVar) {
            com.vungle.ads.internal.model.a aVar;
            r.g(this$0, "this$0");
            r.g(placement, "$placement");
            if (this$0.getVungleApiClient().getRetryAfterHeaderValue(placement.getReferenceId()) > 0) {
                this$0.onAdLoadFailed(new AdRetryError().setLogEntry$vungle_ads_release(this$0.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                return;
            }
            boolean z10 = false;
            if (eVar != null && !eVar.isSuccessful()) {
                z10 = true;
            }
            if (z10) {
                this$0.onAdLoadFailed(new APIFailedStatusCodeError("ads API: " + eVar.code()).setLogEntry$vungle_ads_release(this$0.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                return;
            }
            a.c cVar = null;
            if (eVar != null) {
                aVar = (com.vungle.ads.internal.model.a) eVar.body();
            } else {
                aVar = null;
            }
            if (aVar != null) {
                cVar = aVar.adUnit();
            }
            if (cVar == null) {
                this$0.onAdLoadFailed(new AdResponseEmptyError("Ad response is empty").setLogEntry$vungle_ads_release(this$0.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
            } else {
                this$0.handleAdMetaData$vungle_ads_release(aVar, new a0(Sdk$SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_AD_LOAD));
            }
        }

        @Override // com.vungle.ads.internal.network.b
        public void onFailure(com.vungle.ads.internal.network.a<com.vungle.ads.internal.model.a> aVar, Throwable th2) {
            i.this.getSdkExecutors().getBackgroundExecutor().execute(new h(i.this, th2));
        }

        @Override // com.vungle.ads.internal.network.b
        public void onResponse(com.vungle.ads.internal.network.a<com.vungle.ads.internal.model.a> aVar, com.vungle.ads.internal.network.e<com.vungle.ads.internal.model.a> eVar) {
            i.this.getSdkExecutors().getBackgroundExecutor().execute(new g(i.this, this.$placement, eVar));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, com.vungle.ads.internal.network.j vungleApiClient, com.vungle.ads.internal.executor.a sdkExecutors, com.vungle.ads.internal.omsdk.c omInjector, Downloader downloader, p pathProvider, b adRequest) {
        super(context, vungleApiClient, sdkExecutors, omInjector, downloader, pathProvider, adRequest);
        r.g(context, "context");
        r.g(vungleApiClient, "vungleApiClient");
        r.g(sdkExecutors, "sdkExecutors");
        r.g(omInjector, "omInjector");
        r.g(downloader, "downloader");
        r.g(pathProvider, "pathProvider");
        r.g(adRequest, "adRequest");
    }

    private final void fetchAdMetadata(c0 c0Var, com.vungle.ads.internal.model.i iVar) {
        if (getVungleApiClient().checkIsRetryAfterActive(iVar.getReferenceId())) {
            onAdLoadFailed(new AdRetryActiveError().setLogEntry$vungle_ads_release(getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
            return;
        }
        com.vungle.ads.internal.network.a<com.vungle.ads.internal.model.a> requestAd = getVungleApiClient().requestAd(iVar.getReferenceId(), c0Var);
        if (requestAd == null) {
            onAdLoadFailed(new NetworkUnreachable("adsCall is null").setLogEntry$vungle_ads_release(getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
        } else {
            requestAd.enqueue(new a(iVar));
        }
    }

    public final VungleError retrofitToVungleError(Throwable th2) {
        String str;
        if (th2 instanceof SocketTimeoutException) {
            return new NetworkTimeoutError();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ads request fail: ");
        if (th2 != null) {
            str = th2.getMessage();
        } else {
            str = null;
        }
        sb2.append(str);
        return new NetworkUnreachable(sb2.toString());
    }

    @Override // com.vungle.ads.internal.load.d
    protected void requestAd() {
        fetchAdMetadata(getAdRequest().getRequestAdSize(), getAdRequest().getPlacement());
    }

    @Override // com.vungle.ads.internal.load.d
    public void onAdLoadReady() {
    }
}
