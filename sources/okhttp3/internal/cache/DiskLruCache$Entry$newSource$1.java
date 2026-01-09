package okhttp3.internal.cache;

import okhttp3.internal.cache.DiskLruCache;
import okio.d0;
import okio.k;
import xj.e0;
/* compiled from: DiskLruCache.kt */
/* loaded from: classes5.dex */
public final class DiskLruCache$Entry$newSource$1 extends k {
    private boolean closed;
    final /* synthetic */ DiskLruCache this$0;
    final /* synthetic */ DiskLruCache.Entry this$1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskLruCache$Entry$newSource$1(d0 d0Var, DiskLruCache diskLruCache, DiskLruCache.Entry entry) {
        super(d0Var);
        this.this$0 = diskLruCache;
        this.this$1 = entry;
    }

    @Override // okio.k, okio.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        if (!this.closed) {
            this.closed = true;
            DiskLruCache diskLruCache = this.this$0;
            DiskLruCache.Entry entry = this.this$1;
            synchronized (diskLruCache) {
                entry.setLockingSourceCount$okhttp(entry.getLockingSourceCount$okhttp() - 1);
                if (entry.getLockingSourceCount$okhttp() == 0 && entry.getZombie$okhttp()) {
                    diskLruCache.removeEntry$okhttp(entry);
                }
                e0 e0Var = e0.f54843a;
            }
        }
    }
}
