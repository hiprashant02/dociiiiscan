package zendesk.core;

import android.util.LruCache;
/* loaded from: classes5.dex */
class ZendeskLruMemoryCache implements MemoryCache {
    public final LruCache<String, Object> cache;

    public ZendeskLruMemoryCache() {
        this(new LruCache(50));
    }

    @Override // zendesk.core.MemoryCache
    public void clear() {
        this.cache.evictAll();
    }

    @Override // zendesk.core.MemoryCache
    public boolean contains(String str) {
        boolean z10;
        synchronized (this) {
            if (this.cache.get(str) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // zendesk.core.MemoryCache
    public <T> T get(String str) {
        T t10;
        synchronized (this) {
            t10 = (T) this.cache.get(str);
        }
        return t10;
    }

    @Override // zendesk.core.MemoryCache
    public <T> T getOrDefault(String str, T t10) {
        T t11 = (T) get(str);
        if (t11 != null) {
            return t11;
        }
        return t10;
    }

    @Override // zendesk.core.MemoryCache
    public void put(String str, Object obj) {
        synchronized (this) {
            this.cache.put(str, obj);
        }
    }

    @Override // zendesk.core.MemoryCache
    public void remove(String str) {
        synchronized (this) {
            this.cache.remove(str);
        }
    }

    ZendeskLruMemoryCache(LruCache<String, Object> lruCache) {
        this.cache = lruCache;
    }
}
