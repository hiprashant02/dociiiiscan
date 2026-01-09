package zendesk.core;

import dagger.internal.b;
import dagger.internal.d;
import java.io.File;
import okhttp3.Cache;
import vj.a;
/* loaded from: classes5.dex */
public final class ZendeskStorageModule_ProvideCacheFactory implements b<Cache> {
    private final a<File> fileProvider;

    public ZendeskStorageModule_ProvideCacheFactory(a<File> aVar) {
        this.fileProvider = aVar;
    }

    public static ZendeskStorageModule_ProvideCacheFactory create(a<File> aVar) {
        return new ZendeskStorageModule_ProvideCacheFactory(aVar);
    }

    public static Cache provideCache(File file) {
        return (Cache) d.e(ZendeskStorageModule.provideCache(file));
    }

    @Override // vj.a
    public Cache get() {
        return provideCache(this.fileProvider.get());
    }
}
