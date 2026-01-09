package com.bykv.vk.openvk.preload.falconx.loader;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.e.b;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: GeckoResLoader.java */
/* loaded from: classes.dex */
public final class a implements ILoader {

    /* renamed from: a  reason: collision with root package name */
    private b f10369a;

    /* renamed from: b  reason: collision with root package name */
    private AtomicBoolean f10370b = new AtomicBoolean(false);

    public a(Context context, String str, File file) {
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (file != null) {
                    this.f10369a = new b(context, str, file);
                    return;
                }
                throw new RuntimeException("resRootDir == null");
            }
            throw new RuntimeException("access key empty");
        }
        throw new RuntimeException("context == null");
    }

    public final int a(String str) {
        if (!this.f10370b.get()) {
            return this.f10369a.b(str);
        }
        throw new RuntimeException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public final boolean exist(String str) {
        if (!this.f10370b.get()) {
            return this.f10369a.c(str);
        }
        throw new RuntimeException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public final Map<String, Long> getChannelVersion() {
        return this.f10369a.b();
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public final InputStream getInputStream(String str) {
        if (!this.f10370b.get()) {
            GeckoLogger.d("WebOffline-falcon", "GeckoResLoader ready to load, file:", str);
            return this.f10369a.a(str);
        }
        throw new RuntimeException("released!");
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public final String getResRootDir() {
        return this.f10369a.a();
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public final void release() {
        if (this.f10370b.getAndSet(true)) {
            return;
        }
        this.f10369a.c();
    }
}
