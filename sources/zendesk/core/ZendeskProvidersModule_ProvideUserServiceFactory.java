package zendesk.core;

import dagger.internal.b;
import dagger.internal.d;
import dp.y;
import vj.a;
/* loaded from: classes5.dex */
public final class ZendeskProvidersModule_ProvideUserServiceFactory implements b<UserService> {
    private final a<y> retrofitProvider;

    public ZendeskProvidersModule_ProvideUserServiceFactory(a<y> aVar) {
        this.retrofitProvider = aVar;
    }

    public static ZendeskProvidersModule_ProvideUserServiceFactory create(a<y> aVar) {
        return new ZendeskProvidersModule_ProvideUserServiceFactory(aVar);
    }

    public static UserService provideUserService(y yVar) {
        return (UserService) d.e(ZendeskProvidersModule.provideUserService(yVar));
    }

    @Override // vj.a
    public UserService get() {
        return provideUserService(this.retrofitProvider.get());
    }
}
