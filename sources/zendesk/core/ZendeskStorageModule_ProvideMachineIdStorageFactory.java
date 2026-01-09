package zendesk.core;

import android.content.Context;
import dagger.internal.b;
import dagger.internal.d;
import vj.a;
/* loaded from: classes5.dex */
public final class ZendeskStorageModule_ProvideMachineIdStorageFactory implements b<MachineIdStorage> {
    private final a<Context> contextProvider;

    public ZendeskStorageModule_ProvideMachineIdStorageFactory(a<Context> aVar) {
        this.contextProvider = aVar;
    }

    public static ZendeskStorageModule_ProvideMachineIdStorageFactory create(a<Context> aVar) {
        return new ZendeskStorageModule_ProvideMachineIdStorageFactory(aVar);
    }

    public static MachineIdStorage provideMachineIdStorage(Context context) {
        return (MachineIdStorage) d.e(ZendeskStorageModule.provideMachineIdStorage(context));
    }

    @Override // vj.a
    public MachineIdStorage get() {
        return provideMachineIdStorage(this.contextProvider.get());
    }
}
