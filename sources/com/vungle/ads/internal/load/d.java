package com.vungle.ads.internal.load;

import android.content.Context;
import com.vungle.ads.AdExpiredError;
import com.vungle.ads.AdPayloadError;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.AssetDownloadError;
import com.vungle.ads.AssetRequestError;
import com.vungle.ads.AssetResponseDataError;
import com.vungle.ads.IndexHtmlError;
import com.vungle.ads.InvalidAssetUrlError;
import com.vungle.ads.InvalidEventIdError;
import com.vungle.ads.InvalidTemplateURLError;
import com.vungle.ads.MraidJsError;
import com.vungle.ads.NativeAssetError;
import com.vungle.ads.OmSdkJsError;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.TemplateUnzipError;
import com.vungle.ads.VungleError;
import com.vungle.ads.a0;
import com.vungle.ads.b0;
import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.downloader.a;
import com.vungle.ads.internal.load.k;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.model.ConfigPayload;
import com.vungle.ads.internal.model.a;
import com.vungle.ads.internal.network.f;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.util.UnzipUtility;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import com.vungle.ads.internal.util.x;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import kotlin.text.u;
/* compiled from: BaseAdLoader.kt */
/* loaded from: classes5.dex */
public abstract class d {
    public static final a Companion = new a(null);
    private static final String DOWNLOADED_FILE_NOT_FOUND = "Downloaded file not found!";
    private static final String TAG = "BaseAdLoader";
    private final List<AdAsset> adAssets;
    private com.vungle.ads.internal.load.a adLoaderCallback;
    private b0 adOptionalDownloadDurationMetric;
    private final com.vungle.ads.internal.load.b adRequest;
    private b0 adRequiredDownloadDurationMetric;
    private com.vungle.ads.internal.model.a advertisement;
    private b0 assetDownloadDurationMetric;
    private final Context context;
    private final AtomicLong downloadCount;
    private final AtomicLong downloadRequiredCount;
    private final Downloader downloader;
    private AtomicBoolean fullyDownloaded;
    private com.vungle.ads.internal.util.n logEntry;
    private a0 mainVideoSizeMetric;
    private AtomicBoolean notifyFailed;
    private AtomicBoolean notifySuccess;
    private final com.vungle.ads.internal.omsdk.c omInjector;
    private final p pathProvider;
    private AtomicBoolean requiredAssetDownloaded;
    private final com.vungle.ads.internal.executor.a sdkExecutors;
    private a0 templateHtmlSizeMetric;
    private a0 templateSizeMetric;
    private final com.vungle.ads.internal.network.j vungleApiClient;

    /* compiled from: BaseAdLoader.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: BaseAdLoader.kt */
    /* loaded from: classes5.dex */
    public static final class b implements com.vungle.ads.internal.downloader.a {
        b() {
            d.this = r1;
        }

        /* renamed from: onError$lambda-0 */
        public static final void m42onError$lambda0(d this$0, DownloadRequest downloadRequest, a.C0462a c0462a) {
            Integer num;
            r.g(this$0, "this$0");
            r.g(downloadRequest, "$downloadRequest");
            this$0.fullyDownloaded.set(false);
            if (downloadRequest.getAsset().isRequired()) {
                this$0.requiredAssetDownloaded.set(false);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Failed to download assets. required=");
            sb2.append(downloadRequest.getAsset().isRequired());
            sb2.append(" reason=");
            Throwable th2 = null;
            if (c0462a != null) {
                num = Integer.valueOf(c0462a.getReason());
            } else {
                num = null;
            }
            sb2.append(num);
            sb2.append(" cause=");
            if (c0462a != null) {
                th2 = c0462a.getCause();
            }
            sb2.append(th2);
            String sb3 = sb2.toString();
            if (downloadRequest.getAsset().isRequired() && this$0.downloadRequiredCount.decrementAndGet() <= 0) {
                this$0.onAdLoadFailed(new AssetDownloadError(Sdk$SDKError.Reason.ASSET_RESPONSE_DATA_ERROR, sb3).setLogEntry$vungle_ads_release(this$0.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                this$0.cancel();
            } else if (this$0.downloadCount.decrementAndGet() <= 0) {
                this$0.onAdLoadFailed(new AssetDownloadError(Sdk$SDKError.Reason.ASSET_RESPONSE_DATA_ERROR, sb3).setLogEntry$vungle_ads_release(this$0.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
            }
        }

        /* renamed from: onSuccess$lambda-1 */
        public static final void m43onSuccess$lambda1(File file, b this$0, DownloadRequest downloadRequest, d this$1) {
            r.g(file, "$file");
            r.g(this$0, "this$0");
            r.g(downloadRequest, "$downloadRequest");
            r.g(this$1, "this$1");
            if (!file.exists()) {
                this$0.onError(new a.C0462a(-1, new IOException(d.DOWNLOADED_FILE_NOT_FOUND), a.C0462a.b.Companion.getFILE_NOT_FOUND_ERROR()), downloadRequest);
                return;
            }
            AdAsset asset = downloadRequest.getAsset();
            asset.setFileSize(file.length());
            asset.setStatus(AdAsset.Status.DOWNLOAD_SUCCESS);
            if (downloadRequest.isTemplate()) {
                downloadRequest.stopRecord();
                a0 a0Var = downloadRequest.isHtmlTemplate() ? this$1.templateHtmlSizeMetric : this$1.templateSizeMetric;
                a0Var.setValue(Long.valueOf(file.length()));
                AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(a0Var, this$1.getLogEntry$vungle_ads_release(), asset.getServerPath());
            } else if (downloadRequest.isMainVideo()) {
                this$1.mainVideoSizeMetric.setValue(Long.valueOf(file.length()));
                AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(this$1.mainVideoSizeMetric, this$1.getLogEntry$vungle_ads_release(), asset.getServerPath());
            }
            com.vungle.ads.internal.model.a advertisement$vungle_ads_release = this$1.getAdvertisement$vungle_ads_release();
            if (advertisement$vungle_ads_release != null) {
                advertisement$vungle_ads_release.updateAdAssetPath(asset);
            }
            if (downloadRequest.isTemplate() && !this$1.processVmTemplate(asset, this$1.getAdvertisement$vungle_ads_release())) {
                this$1.fullyDownloaded.set(false);
                if (asset.isRequired()) {
                    this$1.requiredAssetDownloaded.set(false);
                }
            }
            if (asset.isRequired() && this$1.downloadRequiredCount.decrementAndGet() <= 0) {
                if (this$1.requiredAssetDownloaded.get()) {
                    this$1.onRequiredDownloadCompleted();
                } else {
                    this$1.onAdLoadFailed(new AssetDownloadError(Sdk$SDKError.Reason.ASSET_RESPONSE_DATA_ERROR, "Failed to download required assets.").setLogEntry$vungle_ads_release(this$1.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                    this$1.cancel();
                    return;
                }
            }
            if (this$1.downloadCount.decrementAndGet() <= 0) {
                if (this$1.fullyDownloaded.get()) {
                    this$1.onDownloadCompleted(this$1.getAdRequest());
                } else {
                    this$1.onAdLoadFailed(new AssetDownloadError(Sdk$SDKError.Reason.ASSET_RESPONSE_DATA_ERROR, "Failed to download assets.").setLogEntry$vungle_ads_release(this$1.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                }
            }
        }

        @Override // com.vungle.ads.internal.downloader.a
        public void onError(a.C0462a c0462a, DownloadRequest downloadRequest) {
            Integer num;
            r.g(downloadRequest, "downloadRequest");
            o.a aVar = com.vungle.ads.internal.util.o.Companion;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onError called: reason ");
            Throwable th2 = null;
            if (c0462a != null) {
                num = Integer.valueOf(c0462a.getReason());
            } else {
                num = null;
            }
            sb2.append(num);
            sb2.append("; cause ");
            if (c0462a != null) {
                th2 = c0462a.getCause();
            }
            sb2.append(th2);
            aVar.e(d.TAG, sb2.toString());
            d.this.getSdkExecutors().getBackgroundExecutor().execute(new com.vungle.ads.internal.load.e(d.this, downloadRequest, c0462a));
        }

        @Override // com.vungle.ads.internal.downloader.a
        public void onSuccess(File file, DownloadRequest downloadRequest) {
            r.g(file, "file");
            r.g(downloadRequest, "downloadRequest");
            d.this.getSdkExecutors().getBackgroundExecutor().execute(new com.vungle.ads.internal.load.f(file, this, downloadRequest, d.this));
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class c extends s implements jk.a<com.vungle.ads.internal.network.h> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.network.h, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.network.h invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.network.h.class);
        }
    }

    /* compiled from: BaseAdLoader.kt */
    /* renamed from: com.vungle.ads.internal.load.d$d */
    /* loaded from: classes5.dex */
    public static final class C0470d implements k.a {
        C0470d() {
            d.this = r1;
        }

        @Override // com.vungle.ads.internal.load.k.a
        public void onDownloadResult(int i10) {
            if (i10 != 10 && i10 != 13) {
                com.vungle.ads.internal.load.a aVar = d.this.adLoaderCallback;
                if (aVar != null) {
                    aVar.onFailure(new MraidJsError(Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR, "Failed to download mraid.js."));
                    return;
                }
                return;
            }
            if (i10 == 10) {
                AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, Sdk$SDKMetric.SDKMetricType.MRAID_DOWNLOAD_JS_RETRY_SUCCESS, 0L, d.this.getLogEntry$vungle_ads_release(), null, 10, null);
            }
            d.this.downloadAssets();
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class e extends s implements jk.a<com.vungle.ads.internal.task.f> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.task.f, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.task.f invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.task.f.class);
        }
    }

    /* compiled from: BaseAdLoader.kt */
    /* loaded from: classes5.dex */
    public static final class f implements UnzipUtility.a {
        final /* synthetic */ List<String> $existingPaths;

        f(List<String> list) {
            this.$existingPaths = list;
        }

        @Override // com.vungle.ads.internal.util.UnzipUtility.a
        public boolean matches(String str) {
            boolean z10;
            File file;
            boolean K;
            if (str != null && str.length() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return true;
            }
            File file2 = new File(str);
            for (String str2 : this.$existingPaths) {
                if (r.b(new File(str2), file2)) {
                    return false;
                }
                String path = file2.getPath();
                r.f(path, "toExtract.path");
                K = u.K(path, file.getPath() + File.separator, false, 2, null);
                if (K) {
                    return false;
                }
            }
            return true;
        }
    }

    public d(Context context, com.vungle.ads.internal.network.j vungleApiClient, com.vungle.ads.internal.executor.a sdkExecutors, com.vungle.ads.internal.omsdk.c omInjector, Downloader downloader, p pathProvider, com.vungle.ads.internal.load.b adRequest) {
        r.g(context, "context");
        r.g(vungleApiClient, "vungleApiClient");
        r.g(sdkExecutors, "sdkExecutors");
        r.g(omInjector, "omInjector");
        r.g(downloader, "downloader");
        r.g(pathProvider, "pathProvider");
        r.g(adRequest, "adRequest");
        this.context = context;
        this.vungleApiClient = vungleApiClient;
        this.sdkExecutors = sdkExecutors;
        this.omInjector = omInjector;
        this.downloader = downloader;
        this.pathProvider = pathProvider;
        this.adRequest = adRequest;
        this.downloadCount = new AtomicLong(0L);
        this.downloadRequiredCount = new AtomicLong(0L);
        this.notifySuccess = new AtomicBoolean(false);
        this.notifyFailed = new AtomicBoolean(false);
        this.adAssets = new ArrayList();
        this.fullyDownloaded = new AtomicBoolean(true);
        this.requiredAssetDownloaded = new AtomicBoolean(true);
        this.mainVideoSizeMetric = new a0(Sdk$SDKMetric.SDKMetricType.ASSET_FILE_SIZE);
        this.templateSizeMetric = new a0(Sdk$SDKMetric.SDKMetricType.TEMPLATE_ZIP_SIZE);
        this.templateHtmlSizeMetric = new a0(Sdk$SDKMetric.SDKMetricType.TEMPLATE_HTML_SIZE);
        this.assetDownloadDurationMetric = new b0(Sdk$SDKMetric.SDKMetricType.ASSET_DOWNLOAD_DURATION_MS);
        this.adRequiredDownloadDurationMetric = new b0(Sdk$SDKMetric.SDKMetricType.AD_REQUIRED_DOWNLOAD_DURATION_MS);
        this.adOptionalDownloadDurationMetric = new b0(Sdk$SDKMetric.SDKMetricType.AD_OPTIONAL_DOWNLOAD_DURATION_MS);
    }

    public final void downloadAssets() {
        this.assetDownloadDurationMetric.markStart();
        this.adRequiredDownloadDurationMetric.markStart();
        this.adOptionalDownloadDurationMetric.markStart();
        this.downloadCount.set(this.adAssets.size());
        AtomicLong atomicLong = this.downloadRequiredCount;
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.adAssets) {
            if (((AdAsset) obj).isRequired()) {
                arrayList.add(obj);
            }
        }
        atomicLong.set(arrayList.size());
        for (AdAsset adAsset : this.adAssets) {
            DownloadRequest downloadRequest = new DownloadRequest(getAssetPriority(adAsset), adAsset, this.logEntry);
            if (downloadRequest.isTemplate()) {
                downloadRequest.startRecord();
            }
            this.downloader.download(downloadRequest, getAssetDownloadListener());
        }
    }

    private final boolean fileIsValid(File file, AdAsset adAsset) {
        if (file.exists() && file.length() == adAsset.getFileSize()) {
            return true;
        }
        return false;
    }

    private final com.vungle.ads.internal.downloader.a getAssetDownloadListener() {
        return new b();
    }

    private final DownloadRequest.Priority getAssetPriority(AdAsset adAsset) {
        if (adAsset.isRequired()) {
            return DownloadRequest.Priority.CRITICAL;
        }
        return DownloadRequest.Priority.HIGHEST;
    }

    private final File getDestinationDir(com.vungle.ads.internal.model.a aVar) {
        return this.pathProvider.getDownloadsDirForAd(aVar.eventId());
    }

    private final VungleError getErrorInfo(com.vungle.ads.internal.model.a aVar) {
        Integer num;
        Integer num2;
        boolean z10;
        boolean z11;
        boolean z12;
        a.c adUnit = aVar.adUnit();
        String str = null;
        if (adUnit != null) {
            num = adUnit.getErrorCode();
        } else {
            num = null;
        }
        a.c adUnit2 = aVar.adUnit();
        if (adUnit2 != null) {
            num2 = adUnit2.getSleep();
        } else {
            num2 = null;
        }
        a.c adUnit3 = aVar.adUnit();
        if (adUnit3 != null) {
            str = adUnit3.getInfo();
        }
        String str2 = "Response error: " + num2 + ", Request failed with error: " + num + ", " + str;
        boolean z13 = false;
        if ((num != null && num.intValue() == 10001) || (num != null && num.intValue() == 10002)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || (num != null && num.intValue() == 20001)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 || (num != null && num.intValue() == 30001)) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12 || (num != null && num.intValue() == 30002)) {
            z13 = true;
        }
        if (z13) {
            Sdk$SDKError.Reason forNumber = Sdk$SDKError.Reason.forNumber(num.intValue());
            r.f(forNumber, "forNumber(errorCode)");
            return new AdPayloadError(forNumber, str2);
        }
        return new AdPayloadError(Sdk$SDKError.Reason.PLACEMENT_SLEEP, str2);
    }

    private final VungleError getTemplateError(com.vungle.ads.internal.model.a aVar) {
        a.g gVar;
        String str;
        String str2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        String str3;
        String str4;
        a.c adUnit = aVar.adUnit();
        if (adUnit != null) {
            gVar = adUnit.getTemplateSettings();
        } else {
            gVar = null;
        }
        if (gVar == null) {
            return new AssetResponseDataError("Missing template settings");
        }
        Map<String, a.d> cacheableReplacements = gVar.getCacheableReplacements();
        if (aVar.isNativeTemplateType()) {
            if (cacheableReplacements != null) {
                a.d dVar = cacheableReplacements.get(com.vungle.ads.internal.j.TOKEN_MAIN_IMAGE);
                if (dVar != null) {
                    str3 = dVar.getUrl();
                } else {
                    str3 = null;
                }
                if (str3 == null) {
                    return new NativeAssetError("Unable to load null main image.");
                }
                a.d dVar2 = cacheableReplacements.get(com.vungle.ads.internal.j.TOKEN_VUNGLE_PRIVACY_ICON_URL);
                if (dVar2 != null) {
                    str4 = dVar2.getUrl();
                } else {
                    str4 = null;
                }
                if (str4 == null) {
                    return new NativeAssetError("Unable to load null privacy image.");
                }
            }
        } else {
            a.c adUnit2 = aVar.adUnit();
            if (adUnit2 != null) {
                str = adUnit2.getTemplateURL();
            } else {
                str = null;
            }
            a.c adUnit3 = aVar.adUnit();
            if (adUnit3 != null) {
                str2 = adUnit3.getVmURL();
            } else {
                str2 = null;
            }
            if (str != null && str.length() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                if (str2 != null && str2.length() != 0) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                if (z13) {
                    return new InvalidTemplateURLError("Failed to prepare null vmURL or templateURL for downloading.");
                }
            }
            if (str != null && str.length() != 0) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (!z11 && !x.INSTANCE.isUrlValid(str)) {
                return new AssetRequestError("Failed to load template: " + str);
            }
            if (str2 != null && str2.length() != 0) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (!z12 && !x.INSTANCE.isUrlValid(str2)) {
                return new AssetRequestError("Failed to load vm url: " + str2);
            }
        }
        if (cacheableReplacements != null) {
            for (Map.Entry<String, a.d> entry : cacheableReplacements.entrySet()) {
                String url = entry.getValue().getUrl();
                if (url != null && url.length() != 0) {
                    z14 = false;
                } else {
                    z14 = true;
                }
                if (z14) {
                    return new InvalidAssetUrlError("Invalid asset URL " + url);
                } else if (!x.INSTANCE.isUrlValid(url)) {
                    return new AssetRequestError("Invalid asset URL " + url);
                }
            }
        }
        return null;
    }

    /* renamed from: handleAdMetaData$lambda-6 */
    private static final com.vungle.ads.internal.network.h m39handleAdMetaData$lambda6(xj.j<com.vungle.ads.internal.network.h> jVar) {
        return jVar.getValue();
    }

    public static /* synthetic */ void handleAdMetaData$vungle_ads_release$default(d dVar, com.vungle.ads.internal.model.a aVar, a0 a0Var, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                a0Var = null;
            }
            dVar.handleAdMetaData$vungle_ads_release(aVar, a0Var);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleAdMetaData");
    }

    private final boolean injectMraidJS(File file) {
        try {
            File file2 = new File(file.getPath(), com.vungle.ads.internal.e.AD_MRAID_JS_FILE_NAME);
            File file3 = new File(this.pathProvider.getJsAssetDir(com.vungle.ads.internal.d.INSTANCE.getMraidJsVersion()), com.vungle.ads.internal.e.MRAID_JS_FILE_NAME);
            if (file3.exists()) {
                hk.h.h(file3, file2, true, 0, 4, null);
                return true;
            }
            new MraidJsError(Sdk$SDKError.Reason.MRAID_JS_DOES_NOT_EXIST, "mraid js source file not exist.").setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
            return false;
        } catch (Exception e10) {
            o.a aVar = com.vungle.ads.internal.util.o.Companion;
            aVar.e(TAG, "Failed to inject mraid.js: " + e10.getMessage());
            Sdk$SDKError.Reason reason = Sdk$SDKError.Reason.MRAID_JS_COPY_FAILED;
            new MraidJsError(reason, "Failed to copy mraid js to ad folder: " + e10.getMessage()).setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
            return false;
        }
    }

    /* renamed from: loadAd$lambda-0 */
    public static final void m40loadAd$lambda0(d this$0) {
        r.g(this$0, "this$0");
        this$0.requestAd();
    }

    private final void onAdReady() {
        xj.j b10;
        com.vungle.ads.internal.model.a aVar = this.advertisement;
        if (aVar != null && !this.notifyFailed.get() && this.notifySuccess.compareAndSet(false, true)) {
            onAdLoadReady();
            com.vungle.ads.internal.load.a aVar2 = this.adLoaderCallback;
            if (aVar2 != null) {
                aVar2.onSuccess(aVar);
            }
            ServiceLocator.Companion companion = ServiceLocator.Companion;
            b10 = xj.l.b(LazyThreadSafetyMode.SYNCHRONIZED, new e(this.context));
            m41onAdReady$lambda3$lambda2(b10).execute(com.vungle.ads.internal.task.i.Companion.makeJobInfo());
        }
    }

    /* renamed from: onAdReady$lambda-3$lambda-2 */
    private static final com.vungle.ads.internal.task.f m41onAdReady$lambda3$lambda2(xj.j<? extends com.vungle.ads.internal.task.f> jVar) {
        return jVar.getValue();
    }

    public final void onDownloadCompleted(com.vungle.ads.internal.load.b bVar) {
        o.a aVar = com.vungle.ads.internal.util.o.Companion;
        aVar.d(TAG, "All download completed " + bVar);
        com.vungle.ads.internal.model.a aVar2 = this.advertisement;
        if (aVar2 != null) {
            aVar2.setAssetFullyDownloaded();
        }
        onAdReady();
        this.assetDownloadDurationMetric.markEnd();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.logMetric$vungle_ads_release$default(analyticsClient, this.assetDownloadDurationMetric, this.logEntry, (String) null, 4, (Object) null);
        this.adOptionalDownloadDurationMetric.markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(analyticsClient, this.adOptionalDownloadDurationMetric, this.logEntry, (String) null, 4, (Object) null);
    }

    public final void onRequiredDownloadCompleted() {
        this.adRequiredDownloadDurationMetric.markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.adRequiredDownloadDurationMetric, this.logEntry, (String) null, 4, (Object) null);
        onAdReady();
    }

    public final boolean processVmTemplate(AdAsset adAsset, com.vungle.ads.internal.model.a aVar) {
        boolean z10;
        if (aVar == null || adAsset.getStatus() != AdAsset.Status.DOWNLOAD_SUCCESS) {
            return false;
        }
        if (adAsset.getLocalPath().length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return false;
        }
        File file = new File(adAsset.getLocalPath());
        if (!fileIsValid(file, adAsset)) {
            return false;
        }
        File destinationDir = getDestinationDir(aVar);
        if (destinationDir != null && destinationDir.isDirectory()) {
            if (adAsset.getFileType() == AdAsset.FileType.ZIP && !unzipFile(file, destinationDir)) {
                return false;
            }
            if (aVar.omEnabled()) {
                try {
                    this.omInjector.init();
                    this.omInjector.injectJsFiles$vungle_ads_release(destinationDir);
                } catch (Exception e10) {
                    com.vungle.ads.internal.util.o.Companion.e(TAG, "Failed to inject OMSDK: " + e10.getMessage());
                    new OmSdkJsError(Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED, "Failed to inject OMSDK: " + e10.getMessage()).setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
                }
            }
            boolean injectMraidJS = injectMraidJS(destinationDir);
            com.vungle.ads.internal.util.g.printDirectoryTree(destinationDir);
            return injectMraidJS;
        }
        com.vungle.ads.internal.util.o.Companion.e(TAG, "Unable to access Destination Directory");
        return false;
    }

    private final boolean unzipFile(File file, File file2) {
        ArrayList arrayList = new ArrayList();
        for (AdAsset adAsset : this.adAssets) {
            if (adAsset.getFileType() == AdAsset.FileType.ASSET) {
                arrayList.add(adAsset.getLocalPath());
            }
        }
        try {
            UnzipUtility unzipUtility = UnzipUtility.INSTANCE;
            String path = file.getPath();
            String path2 = file2.getPath();
            r.f(path2, "destinationDir.path");
            unzipUtility.unzip(path, path2, new f(arrayList));
            if (!new File(file2.getPath(), com.vungle.ads.internal.e.AD_INDEX_FILE_NAME).exists()) {
                new IndexHtmlError(Sdk$SDKError.Reason.INVALID_INDEX_URL, "Failed to retrieve indexFileUrl from the Ad").setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
                return false;
            }
            com.vungle.ads.internal.util.g.delete(file);
            return true;
        } catch (Exception e10) {
            new TemplateUnzipError("Unzip failed: " + e10.getMessage()).setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
            return false;
        }
    }

    private final VungleError validateAdMetadata(com.vungle.ads.internal.model.a aVar) {
        String str;
        boolean z10;
        Integer sleep;
        a.c adUnit = aVar.adUnit();
        if (adUnit != null && (sleep = adUnit.getSleep()) != null) {
            sleep.intValue();
            return getErrorInfo(aVar);
        }
        String referenceId = this.adRequest.getPlacement().getReferenceId();
        com.vungle.ads.internal.model.a aVar2 = this.advertisement;
        String str2 = null;
        if (aVar2 != null) {
            str = aVar2.placementId();
        } else {
            str = null;
        }
        if (!r.b(referenceId, str)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Requests and responses don't match ");
            com.vungle.ads.internal.model.a aVar3 = this.advertisement;
            if (aVar3 != null) {
                str2 = aVar3.placementId();
            }
            sb2.append(str2);
            sb2.append('.');
            return new AdResponseEmptyError(sb2.toString());
        }
        VungleError templateError = getTemplateError(aVar);
        if (templateError != null) {
            return templateError;
        }
        if (aVar.hasExpired()) {
            return new AdExpiredError("The ad markup has expired for playback.");
        }
        String eventId = aVar.eventId();
        if (eventId != null && eventId.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            return null;
        }
        return new InvalidEventIdError("Event id is invalid.");
    }

    public final void cancel() {
        this.downloader.cancelAll();
    }

    public final com.vungle.ads.internal.load.b getAdRequest() {
        return this.adRequest;
    }

    public final com.vungle.ads.internal.model.a getAdvertisement$vungle_ads_release() {
        return this.advertisement;
    }

    public final Context getContext() {
        return this.context;
    }

    public final com.vungle.ads.internal.util.n getLogEntry$vungle_ads_release() {
        return this.logEntry;
    }

    public final p getPathProvider() {
        return this.pathProvider;
    }

    public final com.vungle.ads.internal.executor.a getSdkExecutors() {
        return this.sdkExecutors;
    }

    public final com.vungle.ads.internal.network.j getVungleApiClient() {
        return this.vungleApiClient;
    }

    public final void handleAdMetaData$vungle_ads_release(com.vungle.ads.internal.model.a advertisement, a0 a0Var) {
        xj.j b10;
        List<String> loadAdUrls;
        r.g(advertisement, "advertisement");
        this.advertisement = advertisement;
        advertisement.setLogEntry$vungle_ads_release(this.logEntry);
        com.vungle.ads.internal.util.n nVar = this.logEntry;
        if (nVar != null) {
            nVar.setEventId$vungle_ads_release(advertisement.eventId());
        }
        com.vungle.ads.internal.util.n nVar2 = this.logEntry;
        if (nVar2 != null) {
            nVar2.setCreativeId$vungle_ads_release(advertisement.getCreativeId());
        }
        com.vungle.ads.internal.util.n nVar3 = this.logEntry;
        if (nVar3 != null) {
            nVar3.setAdSource$vungle_ads_release(advertisement.getAdSource());
        }
        com.vungle.ads.internal.util.n nVar4 = this.logEntry;
        if (nVar4 != null) {
            nVar4.setMediationName$vungle_ads_release(advertisement.getMediationName());
        }
        com.vungle.ads.internal.util.n nVar5 = this.logEntry;
        if (nVar5 != null) {
            nVar5.setVmVersion$vungle_ads_release(advertisement.getViewMasterVersion());
        }
        ConfigPayload config = advertisement.config();
        if (config != null) {
            com.vungle.ads.internal.d.INSTANCE.initWithConfig$vungle_ads_release(this.context, config, false, a0Var);
        }
        VungleError validateAdMetadata = validateAdMetadata(advertisement);
        if (validateAdMetadata != null) {
            onAdLoadFailed(validateAdMetadata.setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
            return;
        }
        File destinationDir = getDestinationDir(advertisement);
        if (destinationDir != null && destinationDir.isDirectory() && destinationDir.exists()) {
            ServiceLocator.Companion companion = ServiceLocator.Companion;
            b10 = xj.l.b(LazyThreadSafetyMode.SYNCHRONIZED, new c(this.context));
            a.c adUnit = advertisement.adUnit();
            if (adUnit != null && (loadAdUrls = adUnit.getLoadAdUrls()) != null) {
                for (String str : loadAdUrls) {
                    com.vungle.ads.internal.network.h.sendTpat$default(m39handleAdMetaData$lambda6(b10), new f.a(str).tpatKey(com.vungle.ads.internal.e.LOAD_AD).withLogEntry(this.logEntry).build(), false, 2, null);
                }
            }
            if (!this.adAssets.isEmpty()) {
                this.adAssets.clear();
            }
            this.adAssets.addAll(advertisement.getDownloadableAssets(destinationDir));
            if (this.adAssets.isEmpty()) {
                onAdLoadFailed(new AssetDownloadError(Sdk$SDKError.Reason.INVALID_ASSET_URL, "No assets to download.").setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
                return;
            } else {
                k.INSTANCE.downloadJs(this.pathProvider, this.downloader, this.sdkExecutors.getBackgroundExecutor(), new C0470d(), advertisement);
                return;
            }
        }
        Sdk$SDKError.Reason reason = Sdk$SDKError.Reason.ASSET_WRITE_ERROR;
        onAdLoadFailed(new AssetDownloadError(reason, "Invalid directory. " + destinationDir).setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
    }

    public final void loadAd(com.vungle.ads.internal.load.a adLoaderCallback) {
        r.g(adLoaderCallback, "adLoaderCallback");
        this.adLoaderCallback = adLoaderCallback;
        this.sdkExecutors.getBackgroundExecutor().execute(new com.vungle.ads.internal.load.c(this));
    }

    public final void onAdLoadFailed(VungleError error) {
        com.vungle.ads.internal.load.a aVar;
        r.g(error, "error");
        if (!this.notifySuccess.get() && this.notifyFailed.compareAndSet(false, true) && (aVar = this.adLoaderCallback) != null) {
            aVar.onFailure(error);
        }
    }

    public abstract void onAdLoadReady();

    protected abstract void requestAd();

    public final void setAdvertisement$vungle_ads_release(com.vungle.ads.internal.model.a aVar) {
        this.advertisement = aVar;
    }

    public final void setLogEntry$vungle_ads_release(com.vungle.ads.internal.util.n nVar) {
        this.logEntry = nVar;
    }
}
