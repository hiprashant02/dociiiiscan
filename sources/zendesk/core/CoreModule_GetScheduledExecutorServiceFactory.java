package zendesk.core;

import dagger.internal.b;
import dagger.internal.d;
import java.util.concurrent.ScheduledExecutorService;
/* loaded from: classes5.dex */
public final class CoreModule_GetScheduledExecutorServiceFactory implements b<ScheduledExecutorService> {
    private final CoreModule module;

    public CoreModule_GetScheduledExecutorServiceFactory(CoreModule coreModule) {
        this.module = coreModule;
    }

    public static CoreModule_GetScheduledExecutorServiceFactory create(CoreModule coreModule) {
        return new CoreModule_GetScheduledExecutorServiceFactory(coreModule);
    }

    public static ScheduledExecutorService getScheduledExecutorService(CoreModule coreModule) {
        return (ScheduledExecutorService) d.e(coreModule.getScheduledExecutorService());
    }

    @Override // vj.a
    public ScheduledExecutorService get() {
        return getScheduledExecutorService(this.module);
    }
}
