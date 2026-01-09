package zendesk.support;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.google.gson.Gson;
import com.squareup.picasso.OkHttp3Downloader;
import com.squareup.picasso.Picasso;
import ff.a;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kp.b;
import okhttp3.OkHttpClient;
import zendesk.core.ActionHandler;
import zendesk.core.ApplicationConfiguration;
import zendesk.core.SessionStorage;
import zendesk.support.requestlist.RequestInfoDataSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class SupportSdkModule {
    private static final int MAX_DISK_CACHE_SIZE = 20971520;

    /* renamed from: zendesk.support.SupportSdkModule$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements Executor {
        Handler handler = new Handler(Looper.getMainLooper());

        AnonymousClass1() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.handler.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b configurationHelper() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Executor mainThreadExecutor() {
        return new AnonymousClass1();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OkHttp3Downloader okHttp3Downloader(OkHttpClient okHttpClient) {
        return new OkHttp3Downloader(okHttpClient);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Gson provides() {
        return new Gson();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<ActionHandler> providesActionHandlers() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeepLinkToRequestActionHandler());
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Picasso providesPicasso(Context context, OkHttp3Downloader okHttp3Downloader, ExecutorService executorService) {
        return new Picasso.Builder(context).downloader(okHttp3Downloader).executor(executorService).defaultBitmapConfig(Bitmap.Config.RGB_565).build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a providesRequestDiskLruCache(SessionStorage sessionStorage) {
        try {
            return a.c0(new File(sessionStorage.getZendeskDataDir(), com.vungle.ads.internal.ui.b.REQUEST_KEY_EXTRA), 1, 1, 20971520L);
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    String providesZendeskUrl(ApplicationConfiguration applicationConfiguration) {
        return applicationConfiguration.getZendeskUrl();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestInfoDataSource.LocalDataSource requestInfoDataSource(SupportUiStorage supportUiStorage, Executor executor, ExecutorService executorService) {
        return new RequestInfoDataSource.LocalDataSource(new RequestInfoDataSource.Disk(executor, executorService, supportUiStorage, RequestInfoDataSource.LOCAL));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SupportUiStorage supportUiStorage(a aVar, Gson gson) {
        return new SupportUiStorage(aVar, gson);
    }
}
