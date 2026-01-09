package zendesk.core;

import android.content.Context;
import dagger.internal.b;
import dagger.internal.d;
import java.io.File;
import vj.a;
/* loaded from: classes5.dex */
public final class ZendeskStorageModule_ProvidesDataDirFactory implements b<File> {
    private final a<Context> contextProvider;

    public ZendeskStorageModule_ProvidesDataDirFactory(a<Context> aVar) {
        this.contextProvider = aVar;
    }

    public static ZendeskStorageModule_ProvidesDataDirFactory create(a<Context> aVar) {
        return new ZendeskStorageModule_ProvidesDataDirFactory(aVar);
    }

    public static File providesDataDir(Context context) {
        return (File) d.e(ZendeskStorageModule.providesDataDir(context));
    }

    @Override // vj.a
    public File get() {
        return providesDataDir(this.contextProvider.get());
    }
}
