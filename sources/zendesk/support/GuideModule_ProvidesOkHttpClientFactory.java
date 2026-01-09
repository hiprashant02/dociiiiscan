package zendesk.support;

import dagger.internal.b;
import dagger.internal.d;
import okhttp3.OkHttpClient;
/* loaded from: classes5.dex */
public final class GuideModule_ProvidesOkHttpClientFactory implements b<OkHttpClient> {
    private final GuideModule module;

    public GuideModule_ProvidesOkHttpClientFactory(GuideModule guideModule) {
        this.module = guideModule;
    }

    public static GuideModule_ProvidesOkHttpClientFactory create(GuideModule guideModule) {
        return new GuideModule_ProvidesOkHttpClientFactory(guideModule);
    }

    public static OkHttpClient providesOkHttpClient(GuideModule guideModule) {
        return (OkHttpClient) d.e(guideModule.providesOkHttpClient());
    }

    @Override // vj.a
    public OkHttpClient get() {
        return providesOkHttpClient(this.module);
    }
}
