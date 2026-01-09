package zendesk.support.request;

import dagger.internal.b;
import dagger.internal.d;
import vj.a;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.Store;
/* loaded from: classes5.dex */
public final class RequestModule_ProvidesDispatcherFactory implements b<Dispatcher> {
    private final a<Store> storeProvider;

    public RequestModule_ProvidesDispatcherFactory(a<Store> aVar) {
        this.storeProvider = aVar;
    }

    public static RequestModule_ProvidesDispatcherFactory create(a<Store> aVar) {
        return new RequestModule_ProvidesDispatcherFactory(aVar);
    }

    public static Dispatcher providesDispatcher(Store store) {
        return (Dispatcher) d.e(RequestModule.providesDispatcher(store));
    }

    @Override // vj.a
    public Dispatcher get() {
        return providesDispatcher(this.storeProvider.get());
    }
}
