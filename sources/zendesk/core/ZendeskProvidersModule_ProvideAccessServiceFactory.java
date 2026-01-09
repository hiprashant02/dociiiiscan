package zendesk.core;

import dagger.internal.b;
import dagger.internal.d;
import dp.y;
import vj.a;
/* loaded from: classes5.dex */
public final class ZendeskProvidersModule_ProvideAccessServiceFactory implements b<AccessService> {
    private final a<y> retrofitProvider;

    public ZendeskProvidersModule_ProvideAccessServiceFactory(a<y> aVar) {
        this.retrofitProvider = aVar;
    }

    public static ZendeskProvidersModule_ProvideAccessServiceFactory create(a<y> aVar) {
        return new ZendeskProvidersModule_ProvideAccessServiceFactory(aVar);
    }

    public static AccessService provideAccessService(y yVar) {
        return (AccessService) d.e(ZendeskProvidersModule.provideAccessService(yVar));
    }

    @Override // vj.a
    public AccessService get() {
        return provideAccessService(this.retrofitProvider.get());
    }
}
