package zendesk.support;

import dagger.internal.b;
import dagger.internal.d;
import vj.a;
import zendesk.core.RestServiceProvider;
/* loaded from: classes5.dex */
public final class ServiceModule_ProvidesUploadServiceFactory implements b<UploadService> {
    private final a<RestServiceProvider> restServiceProvider;

    public ServiceModule_ProvidesUploadServiceFactory(a<RestServiceProvider> aVar) {
        this.restServiceProvider = aVar;
    }

    public static ServiceModule_ProvidesUploadServiceFactory create(a<RestServiceProvider> aVar) {
        return new ServiceModule_ProvidesUploadServiceFactory(aVar);
    }

    public static UploadService providesUploadService(RestServiceProvider restServiceProvider) {
        return (UploadService) d.e(ServiceModule.providesUploadService(restServiceProvider));
    }

    @Override // vj.a
    public UploadService get() {
        return providesUploadService(this.restServiceProvider.get());
    }
}
