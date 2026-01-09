package com.bykv.vk.openvk.preload.geckox.e;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: VersionedResLoader.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: b  reason: collision with root package name */
    private String f10494b;

    /* renamed from: d  reason: collision with root package name */
    private String f10496d;

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, a> f10493a = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private AtomicBoolean f10495c = new AtomicBoolean(false);

    public b(Context context, String str, File file) {
        if (!TextUtils.isEmpty(str)) {
            this.f10494b = str;
            if (file == null) {
                File filesDir = context.getFilesDir();
                this.f10496d = new File(filesDir, "gecko_offline_res_x" + File.separator + str).getAbsolutePath();
                return;
            }
            this.f10496d = new File(file, str).getAbsolutePath();
            return;
        }
        throw new RuntimeException("access key empty");
    }

    private a d(String str) {
        a aVar;
        int indexOf = str.indexOf("/");
        if (indexOf == -1) {
            new RuntimeException("channel：".concat(str));
        }
        String substring = str.substring(0, indexOf);
        synchronized (this.f10493a) {
            aVar = this.f10493a.get(substring);
            if (aVar == null) {
                aVar = new a(this.f10496d, substring);
                this.f10493a.put(substring, aVar);
            }
        }
        return aVar;
    }

    public final String a() {
        return this.f10496d;
    }

    public final int b(String str) {
        if (!this.f10495c.get()) {
            if (!TextUtils.isEmpty(str)) {
                return d(str.trim()).c(str);
            }
            throw new RuntimeException("relativePath empty");
        }
        throw new RuntimeException("released");
    }

    public final boolean c(String str) {
        if (!this.f10495c.get()) {
            if (!TextUtils.isEmpty(str)) {
                return d(str.trim()).b(str);
            }
            throw new RuntimeException("relativePath empty");
        }
        throw new RuntimeException("released");
    }

    public final InputStream a(String str) {
        if (!this.f10495c.get()) {
            if (!TextUtils.isEmpty(str)) {
                return d(str.trim()).a(str);
            }
            throw new RuntimeException("relativePath empty");
        }
        throw new RuntimeException("released");
    }

    public final Map<String, Long> b() {
        HashMap hashMap = new HashMap();
        synchronized (this.f10493a) {
            Collection<a> values = this.f10493a.values();
            if (values == null) {
                return hashMap;
            }
            for (a aVar : values) {
                hashMap.put(aVar.b(), aVar.a());
            }
            return hashMap;
        }
    }

    public final void c() {
        if (this.f10495c.getAndSet(true)) {
            return;
        }
        GeckoLogger.d("Loader", "release version res loader");
        synchronized (this.f10493a) {
            for (a aVar : this.f10493a.values()) {
                aVar.c();
            }
            this.f10493a.clear();
        }
    }
}
