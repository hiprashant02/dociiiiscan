package zendesk.support;

import dagger.internal.b;
import dagger.internal.d;
import vj.a;
import zendesk.core.RestServiceProvider;
/* loaded from: classes5.dex */
public final class ServiceModule_ProvidesRequestServiceFactory implements b<RequestService> {
    private final a<RestServiceProvider> restServiceProvider;

    public ServiceModule_ProvidesRequestServiceFactory(a<RestServiceProvider> aVar) {
        this.restServiceProvider = aVar;
    }

    public static ServiceModule_ProvidesRequestServiceFactory create(a<RestServiceProvider> aVar) {
        return new ServiceModule_ProvidesRequestServiceFactory(aVar);
    }

    public static RequestService providesRequestService(RestServiceProvider restServiceProvider) {
        return (RequestService) d.e(ServiceModule.providesRequestService(restServiceProvider));
    }

    @Override // vj.a
    public RequestService get() {
        return providesRequestService(this.restServiceProvider.get());
    }
}
