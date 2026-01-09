package com.inmobi.media;

import android.content.Context;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.Cd;
import com.ironsource.b9;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import okhttp3.internal.ws.RealWebSocket;
/* loaded from: classes4.dex */
public final class Cd {

    /* renamed from: a  reason: collision with root package name */
    public L3 f21372a;

    /* renamed from: b  reason: collision with root package name */
    public final Bd f21373b;

    public Cd(final Context context, final AdConfig.WebAssetCacheConfig webAssetCacheConfig) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(webAssetCacheConfig, "webAssetCacheConfig");
        this.f21373b = new Bd();
        Kb.a(new Runnable() { // from class: af.l
            @Override // java.lang.Runnable
            public final void run() {
                Cd.a(AdConfig.WebAssetCacheConfig.this, this, context);
            }
        });
    }

    public final InputStream a(String url, InterfaceC0879f5 interfaceC0879f5) {
        K3 b10;
        kotlin.jvm.internal.r.g(url, "url");
        L3 l32 = this.f21372a;
        if (l32 == null) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).a("WebAssetLRUCacheHelper", "Disk Cache Failed to Initialize. Failed readFromCache: ".concat(url));
            }
            return null;
        }
        try {
            b10 = l32.b(String.valueOf(url.hashCode()));
        } catch (Exception e10) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).a("WebAssetLRUCacheHelper", "Failed to read from cache with: " + e10.getMessage() + " for " + url);
            }
        }
        if (b10 == null || !kotlin.jvm.internal.r.b(url, Wc.a(new InputStreamReader(b10.f21610a[0], Wc.f22061b)))) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).a("WebAssetLRUCacheHelper", "did not find any valid cache entry for ".concat(url));
            }
            return null;
        }
        return b10.f21610a[1];
    }

    public static final void a(AdConfig.WebAssetCacheConfig webAssetCacheConfig, Cd this$0, Context context) {
        kotlin.jvm.internal.r.g(webAssetCacheConfig, "$webAssetCacheConfig");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(context, "$context");
        try {
            long e10 = E3.f21428a.e();
            if (e10 < webAssetCacheConfig.getMinAvailableDiskSpace()) {
                this$0.getClass();
                a(context, e10);
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(context, "web_asset_file_key"), "cache_enabled", false, false, 4, (Object) null);
            } else {
                this$0.a(context, webAssetCacheConfig, e10);
                ConcurrentHashMap concurrentHashMap2 = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(context, "web_asset_file_key"), "cache_enabled", true, false, 4, (Object) null);
            }
        } catch (Exception e11) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e11, BoxEvent.TYPE));
        }
    }

    public final void a(Context context, AdConfig.WebAssetCacheConfig webAssetCacheConfig, long j10) {
        File file = new File(context.getFilesDir(), "inmobiwebassetcache");
        kotlin.jvm.internal.r.g(webAssetCacheConfig, "webAssetCacheConfig");
        long min = (j10 == -1 ? 0 : Math.min(webAssetCacheConfig.getCacheSize(), (int) ((j10 * webAssetCacheConfig.getCacheSizeToDiskSpaceMaxPercent()) / 100))) * RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE * 1024;
        Bd bd2 = this.f21373b;
        Pattern pattern = L3.f21641p;
        if (min > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else if (!file2.renameTo(file3)) {
                    throw new IOException();
                }
            }
            L3 l32 = new L3(file, min, bd2);
            if (l32.f21644b.exists()) {
                try {
                    l32.c();
                    l32.b();
                    l32.f21652j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(l32.f21644b, true), Wc.f22060a));
                } catch (IOException e10) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                    l32.close();
                    Wc.a(l32.f21643a);
                }
                kotlin.jvm.internal.r.f(l32, "open(...)");
                this.f21372a = l32;
                return;
            }
            file.mkdirs();
            l32 = new L3(file, min, bd2);
            l32.d();
            kotlin.jvm.internal.r.f(l32, "open(...)");
            this.f21372a = l32;
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public static void a(Context context, long j10) {
        Map k10;
        xj.o a10 = xj.u.a("size", Long.valueOf(j10));
        ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
        C0865e6 a11 = AbstractC0850d6.a(context, "web_asset_file_key");
        kotlin.jvm.internal.r.g("cache_enabled", b9.h.W);
        k10 = yj.m0.k(a10, xj.u.a("state", Boolean.valueOf(a11.f22432a.getBoolean("cache_enabled", false))));
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b("LowAvailableSpaceForCache", k10, EnumC0991mc.f22736a);
    }
}
