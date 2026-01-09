package com.vungle.ads.internal.downloader;

import com.vungle.ads.NoSpaceError;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.internal.downloader.a;
import com.vungle.ads.internal.executor.i;
import com.vungle.ads.internal.task.h;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import kotlin.text.u;
import okhttp3.Cache;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.RealResponseBody;
import okio.n;
import okio.q;
import xj.j;
import xj.l;
/* compiled from: AssetDownloader.kt */
/* loaded from: classes5.dex */
public final class c implements Downloader {
    private static final String CONTENT_ENCODING = "Content-Encoding";
    private static final String CONTENT_TYPE = "Content-Type";
    public static final a Companion = new a(null);
    private static final int DOWNLOAD_CHUNK_SIZE = 2048;
    private static final String GZIP = "gzip";
    private static final int MINIMUM_SPACE_REQUIRED_MB = 20971520;
    private static final String TAG = "AssetDownloader";
    private final i downloadExecutor;
    private final j okHttpClient$delegate;
    private final p pathProvider;
    private final List<DownloadRequest> transitioning;

    /* compiled from: AssetDownloader.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: AssetDownloader.kt */
    /* loaded from: classes5.dex */
    public static final class b {
        public static final b INSTANCE = new b();
        private static OkHttpClient client;

        private b() {
        }

        public final OkHttpClient createOkHttpClient(p pathProvider) {
            r.g(pathProvider, "pathProvider");
            OkHttpClient okHttpClient = client;
            if (okHttpClient == null) {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                OkHttpClient.Builder followSslRedirects = builder.readTimeout(60L, timeUnit).connectTimeout(60L, timeUnit).cache(null).followRedirects(true).followSslRedirects(true);
                com.vungle.ads.internal.d dVar = com.vungle.ads.internal.d.INSTANCE;
                if (dVar.isCleverCacheEnabled()) {
                    long cleverCacheDiskSize = dVar.getCleverCacheDiskSize();
                    int cleverCacheDiskPercentage = dVar.getCleverCacheDiskPercentage();
                    String absolutePath = pathProvider.getCleverCacheDir().getAbsolutePath();
                    r.f(absolutePath, "pathProvider.getCleverCacheDir().absolutePath");
                    long min = Long.min(cleverCacheDiskSize, (pathProvider.getAvailableBytes(absolutePath) * cleverCacheDiskPercentage) / 100);
                    if (min > 0) {
                        followSslRedirects.cache(new Cache(pathProvider.getCleverCacheDir(), min));
                    } else {
                        o.Companion.w("OkHttpClientWrapper", "cache disk capacity size <=0, no clever cache active.");
                    }
                }
                OkHttpClient build = followSslRedirects.build();
                client = build;
                return build;
            }
            return okHttpClient;
        }
    }

    /* compiled from: AssetDownloader.kt */
    /* renamed from: com.vungle.ads.internal.downloader.c$c */
    /* loaded from: classes5.dex */
    public static final class C0468c extends h {
        final /* synthetic */ com.vungle.ads.internal.downloader.a $downloadListener;
        final /* synthetic */ DownloadRequest $downloadRequest;

        C0468c(DownloadRequest downloadRequest, com.vungle.ads.internal.downloader.a aVar) {
            c.this = r1;
            this.$downloadRequest = downloadRequest;
            this.$downloadListener = aVar;
        }

        @Override // com.vungle.ads.internal.task.h
        public int getPriority() {
            return this.$downloadRequest.getPriority();
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.launchRequest(this.$downloadRequest, this.$downloadListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AssetDownloader.kt */
    /* loaded from: classes5.dex */
    public static final class d extends s implements jk.a<OkHttpClient> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d() {
            super(0);
            c.this = r1;
        }

        @Override // jk.a
        public final OkHttpClient invoke() {
            return b.INSTANCE.createOkHttpClient(c.this.pathProvider);
        }
    }

    public c(i downloadExecutor, p pathProvider) {
        j a10;
        r.g(downloadExecutor, "downloadExecutor");
        r.g(pathProvider, "pathProvider");
        this.downloadExecutor = downloadExecutor;
        this.pathProvider = pathProvider;
        a10 = l.a(new d());
        this.okHttpClient$delegate = a10;
        this.transitioning = new ArrayList();
    }

    private final boolean checkSpaceAvailable(DownloadRequest downloadRequest) {
        p pVar = this.pathProvider;
        String absolutePath = pVar.getVungleDir().getAbsolutePath();
        r.f(absolutePath, "pathProvider.getVungleDir().absolutePath");
        long availableBytes = pVar.getAvailableBytes(absolutePath);
        if (availableBytes < 20971520) {
            new NoSpaceError("Insufficient space " + availableBytes).setLogEntry$vungle_ads_release(downloadRequest.getLogEntry$vungle_ads_release()).logErrorNoReturnValue$vungle_ads_release();
            return false;
        }
        return true;
    }

    private final ResponseBody decodeGzipIfNeeded(Response response) {
        boolean x10;
        ResponseBody body = response.body();
        x10 = u.x(GZIP, Response.header$default(response, CONTENT_ENCODING, null, 2, null), true);
        if (x10 && body != null) {
            return new RealResponseBody(Response.header$default(response, "Content-Type", null, 2, null), -1L, q.d(new n(body.source())));
        }
        return body;
    }

    private final void deliverError(DownloadRequest downloadRequest, com.vungle.ads.internal.downloader.a aVar, a.C0462a c0462a) {
        if (aVar != null) {
            aVar.onError(c0462a, downloadRequest);
        }
    }

    private final void deliverSuccess(File file, DownloadRequest downloadRequest, com.vungle.ads.internal.downloader.a aVar) {
        o.a aVar2 = o.Companion;
        aVar2.d(TAG, "On success " + downloadRequest);
        if (aVar != null) {
            aVar.onSuccess(file, downloadRequest);
        }
    }

    /* renamed from: download$lambda-0 */
    public static final void m33download$lambda0(DownloadRequest downloadRequest, c this$0, com.vungle.ads.internal.downloader.a aVar) {
        r.g(this$0, "this$0");
        this$0.deliverError(downloadRequest, aVar, new a.C0462a(-1, new OutOfMemory("Failed to execute download request: " + downloadRequest.getAsset().getServerPath()), a.C0462a.b.Companion.getINTERNAL_ERROR()));
    }

    private final OkHttpClient getOkHttpClient() {
        return (OkHttpClient) this.okHttpClient$delegate.getValue();
    }

    private final boolean isValidUrl(String str) {
        boolean z10;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 || HttpUrl.Companion.parse(str) == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:447:0x0267, code lost:
        new com.vungle.ads.AssetWriteError("Asset save error " + r8).setLogEntry$vungle_ads_release(r26.getLogEntry$vungle_ads_release()).logErrorNoReturnValue$vungle_ads_release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x028f, code lost:
        throw new com.vungle.ads.internal.downloader.Downloader.RequestException("File is not existing");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0498 A[Catch: all -> 0x055c, TryCatch #34 {all -> 0x055c, blocks: (B:552:0x046b, B:560:0x04ba, B:555:0x0498, B:557:0x049e, B:559:0x04a2), top: B:647:0x046b }] */
    /* JADX WARN: Removed duplicated region for block: B:562:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:565:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:569:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:645:0x0467 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v94, types: [com.vungle.ads.internal.util.g] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r1v40, types: [okio.f, java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void launchRequest(com.vungle.ads.internal.downloader.DownloadRequest r26, com.vungle.ads.internal.downloader.a r27) {
        /*
            Method dump skipped, instructions count: 1569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.downloader.c.launchRequest(com.vungle.ads.internal.downloader.DownloadRequest, com.vungle.ads.internal.downloader.a):void");
    }

    @Override // com.vungle.ads.internal.downloader.Downloader
    public void cancel(DownloadRequest downloadRequest) {
        if (downloadRequest != null && !downloadRequest.isCancelled()) {
            downloadRequest.cancel();
        }
    }

    @Override // com.vungle.ads.internal.downloader.Downloader
    public void cancelAll() {
        for (DownloadRequest downloadRequest : this.transitioning) {
            cancel(downloadRequest);
        }
        this.transitioning.clear();
    }

    @Override // com.vungle.ads.internal.downloader.Downloader
    public void download(DownloadRequest downloadRequest, com.vungle.ads.internal.downloader.a aVar) {
        if (downloadRequest == null) {
            return;
        }
        this.transitioning.add(downloadRequest);
        this.downloadExecutor.execute(new C0468c(downloadRequest, aVar), new com.vungle.ads.internal.downloader.b(downloadRequest, this, aVar));
    }
}
