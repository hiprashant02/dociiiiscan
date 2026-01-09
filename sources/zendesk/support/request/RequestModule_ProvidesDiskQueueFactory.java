package zendesk.support.request;

import dagger.internal.b;
import dagger.internal.d;
import java.util.concurrent.ExecutorService;
import vj.a;
import zendesk.support.request.ComponentPersistence;
/* loaded from: classes5.dex */
public final class RequestModule_ProvidesDiskQueueFactory implements b<ComponentPersistence.PersistenceQueue> {
    private final a<ExecutorService> executorServiceProvider;

    public RequestModule_ProvidesDiskQueueFactory(a<ExecutorService> aVar) {
        this.executorServiceProvider = aVar;
    }

    public static RequestModule_ProvidesDiskQueueFactory create(a<ExecutorService> aVar) {
        return new RequestModule_ProvidesDiskQueueFactory(aVar);
    }

    public static ComponentPersistence.PersistenceQueue providesDiskQueue(ExecutorService executorService) {
        return (ComponentPersistence.PersistenceQueue) d.e(RequestModule.providesDiskQueue(executorService));
    }

    @Override // vj.a
    public ComponentPersistence.PersistenceQueue get() {
        return providesDiskQueue(this.executorServiceProvider.get());
    }
}
