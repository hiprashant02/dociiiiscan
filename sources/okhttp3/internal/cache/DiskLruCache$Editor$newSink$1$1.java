package okhttp3.internal.cache;

import java.io.IOException;
import jk.l;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import okhttp3.internal.cache.DiskLruCache;
import xj.e0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DiskLruCache.kt */
/* loaded from: classes5.dex */
public final class DiskLruCache$Editor$newSink$1$1 extends s implements l<IOException, e0> {
    final /* synthetic */ DiskLruCache this$0;
    final /* synthetic */ DiskLruCache.Editor this$1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskLruCache$Editor$newSink$1$1(DiskLruCache diskLruCache, DiskLruCache.Editor editor) {
        super(1);
        this.this$0 = diskLruCache;
        this.this$1 = editor;
    }

    @Override // jk.l
    public /* bridge */ /* synthetic */ e0 invoke(IOException iOException) {
        invoke2(iOException);
        return e0.f54843a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(IOException it2) {
        r.g(it2, "it");
        DiskLruCache diskLruCache = this.this$0;
        DiskLruCache.Editor editor = this.this$1;
        synchronized (diskLruCache) {
            editor.detach$okhttp();
            e0 e0Var = e0.f54843a;
        }
    }
}
