package zendesk.core;

import dagger.internal.b;
import dagger.internal.d;
/* loaded from: classes5.dex */
public final class CoreModule_GetRestServiceProviderFactory implements b<RestServiceProvider> {
    private final CoreModule module;

    public CoreModule_GetRestServiceProviderFactory(CoreModule coreModule) {
        this.module = coreModule;
    }

    public static CoreModule_GetRestServiceProviderFactory create(CoreModule coreModule) {
        return new CoreModule_GetRestServiceProviderFactory(coreModule);
    }

    public static RestServiceProvider getRestServiceProvider(CoreModule coreModule) {
        return (RestServiceProvider) d.e(coreModule.getRestServiceProvider());
    }

    @Override // vj.a
    public RestServiceProvider get() {
        return getRestServiceProvider(this.module);
    }
}
