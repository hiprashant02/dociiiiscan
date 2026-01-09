package com.vungle.ads.internal.load;

import com.vungle.ads.MraidJsError;
import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.downloader.a;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.util.p;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.r;
/* compiled from: MraidJsLoader.kt */
/* loaded from: classes5.dex */
public final class k {
    public static final int MRAID_AVAILABLE = 13;
    public static final int MRAID_DOWNLOADED = 10;
    public static final int MRAID_DOWNLOAD_FAILED = 12;
    public static final int MRAID_INVALID_ENDPOINT = 11;
    private static final String TAG = "MraidJsLoader";
    public static final k INSTANCE = new k();
    private static final AtomicBoolean isDownloading = new AtomicBoolean(false);
    private static final CopyOnWriteArrayList<a> listeners = new CopyOnWriteArrayList<>();

    /* compiled from: MraidJsLoader.kt */
    /* loaded from: classes5.dex */
    public interface a {
        void onDownloadResult(int i10);
    }

    /* compiled from: MraidJsLoader.kt */
    /* loaded from: classes5.dex */
    public static final class b implements com.vungle.ads.internal.downloader.a {
        final /* synthetic */ com.vungle.ads.internal.model.a $advertisement;
        final /* synthetic */ com.vungle.ads.internal.executor.i $executor;
        final /* synthetic */ File $jsPath;
        final /* synthetic */ File $mraidJsFile;

        b(com.vungle.ads.internal.executor.i iVar, com.vungle.ads.internal.model.a aVar, File file, File file2) {
            this.$executor = iVar;
            this.$advertisement = aVar;
            this.$jsPath = file;
            this.$mraidJsFile = file2;
        }

        /* renamed from: onError$lambda-0 */
        public static final void m47onError$lambda0(a.C0462a c0462a, DownloadRequest downloadRequest, com.vungle.ads.internal.model.a aVar, File jsPath) {
            Integer num;
            String str;
            Throwable cause;
            r.g(downloadRequest, "$downloadRequest");
            r.g(jsPath, "$jsPath");
            try {
                try {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("download mraid js error: ");
                    com.vungle.ads.internal.util.n nVar = null;
                    if (c0462a != null) {
                        num = Integer.valueOf(c0462a.getServerCode());
                    } else {
                        num = null;
                    }
                    sb2.append(num);
                    sb2.append(". Failed to load ");
                    sb2.append(downloadRequest.getAsset().getServerPath());
                    sb2.append(", reason: ");
                    if (c0462a != null && (cause = c0462a.getCause()) != null) {
                        str = cause.getMessage();
                    } else {
                        str = null;
                    }
                    sb2.append(str);
                    String sb3 = sb2.toString();
                    com.vungle.ads.internal.util.o.Companion.d(k.TAG, sb3);
                    MraidJsError mraidJsError = new MraidJsError(Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR, sb3);
                    if (aVar != null) {
                        nVar = aVar.getLogEntry$vungle_ads_release();
                    }
                    mraidJsError.setLogEntry$vungle_ads_release(nVar).logErrorNoReturnValue$vungle_ads_release();
                    com.vungle.ads.internal.util.g.deleteContents(jsPath);
                } catch (Exception e10) {
                    com.vungle.ads.internal.util.o.Companion.e(k.TAG, "Failed to delete js assets", e10);
                }
            } finally {
                k.INSTANCE.notifyListeners(12);
            }
        }

        /* renamed from: onSuccess$lambda-1 */
        public static final void m48onSuccess$lambda1(File file, File mraidJsFile, com.vungle.ads.internal.model.a aVar, File jsPath) {
            com.vungle.ads.internal.util.n nVar;
            r.g(file, "$file");
            r.g(mraidJsFile, "$mraidJsFile");
            r.g(jsPath, "$jsPath");
            try {
                if (file.exists() && file.length() > 0) {
                    k.INSTANCE.notifyListeners(10);
                    return;
                }
                Sdk$SDKError.Reason reason = Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED;
                MraidJsError mraidJsError = new MraidJsError(reason, "Mraid js downloaded but write failure: " + mraidJsFile.getAbsolutePath());
                if (aVar != null) {
                    nVar = aVar.getLogEntry$vungle_ads_release();
                } else {
                    nVar = null;
                }
                mraidJsError.setLogEntry$vungle_ads_release(nVar).logErrorNoReturnValue$vungle_ads_release();
                com.vungle.ads.internal.util.g.deleteContents(jsPath);
                k.INSTANCE.notifyListeners(12);
            } catch (Exception e10) {
                com.vungle.ads.internal.util.o.Companion.e(k.TAG, "Failed to delete js assets", e10);
                k.INSTANCE.notifyListeners(12);
            }
        }

        @Override // com.vungle.ads.internal.downloader.a
        public void onError(a.C0462a c0462a, DownloadRequest downloadRequest) {
            r.g(downloadRequest, "downloadRequest");
            this.$executor.execute(new l(c0462a, downloadRequest, this.$advertisement, this.$jsPath));
        }

        @Override // com.vungle.ads.internal.downloader.a
        public void onSuccess(File file, DownloadRequest downloadRequest) {
            r.g(file, "file");
            r.g(downloadRequest, "downloadRequest");
            this.$executor.execute(new m(file, this.$mraidJsFile, this.$advertisement, this.$jsPath));
        }
    }

    private k() {
    }

    public static /* synthetic */ void downloadJs$default(k kVar, p pVar, Downloader downloader, com.vungle.ads.internal.executor.i iVar, a aVar, com.vungle.ads.internal.model.a aVar2, int i10, Object obj) {
        a aVar3;
        com.vungle.ads.internal.model.a aVar4;
        if ((i10 & 8) != 0) {
            aVar3 = null;
        } else {
            aVar3 = aVar;
        }
        if ((i10 & 16) != 0) {
            aVar4 = null;
        } else {
            aVar4 = aVar2;
        }
        kVar.downloadJs(pVar, downloader, iVar, aVar3, aVar4);
    }

    /* renamed from: downloadJs$lambda-1 */
    public static final void m46downloadJs$lambda1(a aVar, com.vungle.ads.internal.model.a aVar2, p pathProvider, Downloader downloader, com.vungle.ads.internal.executor.i executor) {
        r.g(pathProvider, "$pathProvider");
        r.g(downloader, "$downloader");
        r.g(executor, "$executor");
        if (aVar != null) {
            try {
                listeners.add(aVar);
            } catch (Exception e10) {
                com.vungle.ads.internal.util.o.Companion.e(TAG, "Failed to download mraid js", e10);
                return;
            }
        }
        boolean z10 = true;
        if (isDownloading.getAndSet(true)) {
            com.vungle.ads.internal.util.o.Companion.w(TAG, "mraid js is downloading, waiting for the previous request.");
            return;
        }
        com.vungle.ads.internal.d dVar = com.vungle.ads.internal.d.INSTANCE;
        String mraidEndpoint = dVar.getMraidEndpoint();
        if (mraidEndpoint != null && mraidEndpoint.length() != 0) {
            z10 = false;
        }
        com.vungle.ads.internal.util.n nVar = null;
        if (z10) {
            MraidJsError mraidJsError = new MraidJsError(Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR, "Mraid endpoint is empty");
            if (aVar2 != null) {
                nVar = aVar2.getLogEntry$vungle_ads_release();
            }
            mraidJsError.setLogEntry$vungle_ads_release(nVar).logErrorNoReturnValue$vungle_ads_release();
            INSTANCE.notifyListeners(11);
            return;
        }
        File file = new File(pathProvider.getJsAssetDir(dVar.getMraidJsVersion()), com.vungle.ads.internal.e.MRAID_JS_FILE_NAME);
        if (file.exists()) {
            com.vungle.ads.internal.util.o.Companion.w(TAG, "mraid js already downloaded");
            INSTANCE.notifyListeners(13);
            return;
        }
        File jsDir = pathProvider.getJsDir();
        com.vungle.ads.internal.util.g.deleteContents(jsDir);
        String absolutePath = file.getAbsolutePath();
        r.f(absolutePath, "mraidJsFile.absolutePath");
        AdAsset adAsset = new AdAsset(com.vungle.ads.internal.e.MRAID_JS_FILE_NAME, mraidEndpoint + "/mraid.min.js", absolutePath, AdAsset.FileType.ASSET, true);
        DownloadRequest.Priority priority = DownloadRequest.Priority.HIGH;
        if (aVar2 != null) {
            nVar = aVar2.getLogEntry$vungle_ads_release();
        }
        downloader.download(new DownloadRequest(priority, adAsset, nVar), new b(executor, aVar2, jsDir, file));
    }

    public final void notifyListeners(int i10) {
        for (a aVar : listeners) {
            aVar.onDownloadResult(i10);
        }
        listeners.clear();
        isDownloading.set(false);
    }

    public final void downloadJs(p pathProvider, Downloader downloader, com.vungle.ads.internal.executor.i executor, a aVar, com.vungle.ads.internal.model.a aVar2) {
        r.g(pathProvider, "pathProvider");
        r.g(downloader, "downloader");
        r.g(executor, "executor");
        executor.execute(new j(aVar, aVar2, pathProvider, downloader, executor));
    }
}
