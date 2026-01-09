package zendesk.support;

import com.squareup.picasso.OkHttp3Downloader;
import dagger.internal.b;
import dagger.internal.d;
import okhttp3.OkHttpClient;
import vj.a;
/* loaded from: classes5.dex */
public final class SupportSdkModule_OkHttp3DownloaderFactory implements b<OkHttp3Downloader> {
    private final SupportSdkModule module;
    private final a<OkHttpClient> okHttpClientProvider;

    public SupportSdkModule_OkHttp3DownloaderFactory(SupportSdkModule supportSdkModule, a<OkHttpClient> aVar) {
        this.module = supportSdkModule;
        this.okHttpClientProvider = aVar;
    }

    public static SupportSdkModule_OkHttp3DownloaderFactory create(SupportSdkModule supportSdkModule, a<OkHttpClient> aVar) {
        return new SupportSdkModule_OkHttp3DownloaderFactory(supportSdkModule, aVar);
    }

    public static OkHttp3Downloader okHttp3Downloader(SupportSdkModule supportSdkModule, OkHttpClient okHttpClient) {
        return (OkHttp3Downloader) d.e(supportSdkModule.okHttp3Downloader(okHttpClient));
    }

    @Override // vj.a
    public OkHttp3Downloader get() {
        return okHttp3Downloader(this.module, this.okHttpClientProvider.get());
    }
}
