package com.microsoft.identity.common.internal.net.cache;

import android.content.Context;
import android.net.http.HttpResponseCache;
import com.microsoft.identity.common.java.cache.HttpCache;
import com.microsoft.identity.common.logging.Logger;
import java.io.File;
import java.io.IOException;
/* loaded from: classes4.dex */
public class HttpCache {
    public static final long DEFAULT_HTTP_CACHE_CAPACITY_BYTES = 10485760;
    public static final String DEFAULT_HTTP_CACHE_NAME = "com.microsoft.identity.http-cache";
    private static final String TAG = "HttpCache";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.net.cache.HttpCache$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements HttpCache.IHttpCacheCallback {
        AnonymousClass1() {
        }

        @Override // com.microsoft.identity.common.java.cache.HttpCache.IHttpCacheCallback
        public void flush() {
            HttpCache.flush();
        }
    }

    public static void flush() {
        String str = TAG + ":flush";
        HttpResponseCache installed = getInstalled();
        if (installed != null) {
            installed.flush();
        } else {
            Logger.warn(str, "Unable to flush cache because none is installed.");
        }
    }

    public static HttpResponseCache getInstalled() {
        return HttpResponseCache.getInstalled();
    }

    public static synchronized boolean initialize(File file, String str, long j10) {
        synchronized (HttpCache.class) {
            String str2 = TAG + ":initialize";
            boolean z10 = true;
            if (HttpResponseCache.getInstalled() != null) {
                Logger.verbose(str2, "Cache is already initialized");
                return true;
            }
            try {
                HttpResponseCache.install(new File(file, str), j10);
            } catch (IOException e10) {
                Logger.error(str2, "HTTP Response cache installation failed.", e10);
                z10 = false;
            }
            com.microsoft.identity.common.java.cache.HttpCache.setHttpCache(new AnonymousClass1());
            return z10;
        }
    }

    public static synchronized boolean initialize(Context context) {
        synchronized (HttpCache.class) {
            String str = TAG + ":initialize";
            File cacheDir = context.getCacheDir();
            if (cacheDir != null) {
                return initialize(cacheDir);
            }
            Logger.warn(str, "Http caching is not enabled because the cache dir is null");
            return false;
        }
    }

    public static synchronized boolean initialize(File file) {
        boolean initialize;
        synchronized (HttpCache.class) {
            initialize = initialize(file, DEFAULT_HTTP_CACHE_NAME, DEFAULT_HTTP_CACHE_CAPACITY_BYTES);
        }
        return initialize;
    }
}
