package zendesk.core;

import android.content.Context;
import dagger.internal.b;
import dagger.internal.d;
/* loaded from: classes5.dex */
public final class CoreModule_GetApplicationContextFactory implements b<Context> {
    private final CoreModule module;

    public CoreModule_GetApplicationContextFactory(CoreModule coreModule) {
        this.module = coreModule;
    }

    public static CoreModule_GetApplicationContextFactory create(CoreModule coreModule) {
        return new CoreModule_GetApplicationContextFactory(coreModule);
    }

    public static Context getApplicationContext(CoreModule coreModule) {
        return (Context) d.e(coreModule.getApplicationContext());
    }

    @Override // vj.a
    public Context get() {
        return getApplicationContext(this.module);
    }
}
