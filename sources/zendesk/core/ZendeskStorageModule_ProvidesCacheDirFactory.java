package zendesk.core;

import android.content.Context;
import dagger.internal.b;
import dagger.internal.d;
import java.io.File;
import vj.a;
/* loaded from: classes5.dex */
public final class ZendeskStorageModule_ProvidesCacheDirFactory implements b<File> {
    private final a<Context> contextProvider;

    public ZendeskStorageModule_ProvidesCacheDirFactory(a<Context> aVar) {
        this.contextProvider = aVar;
    }

    public static ZendeskStorageModule_ProvidesCacheDirFactory create(a<Context> aVar) {
        return new ZendeskStorageModule_ProvidesCacheDirFactory(aVar);
    }

    public static File providesCacheDir(Context context) {
        return (File) d.e(ZendeskStorageModule.providesCacheDir(context));
    }

    @Override // vj.a
    public File get() {
        return providesCacheDir(this.contextProvider.get());
    }
}
