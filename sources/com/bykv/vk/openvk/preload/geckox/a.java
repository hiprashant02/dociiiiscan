package com.bykv.vk.openvk.preload.geckox;

import android.text.TextUtils;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONObject;
/* compiled from: GeckoClient.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f10373a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private com.bykv.vk.openvk.preload.falconx.a.a f10374b = new com.bykv.vk.openvk.preload.falconx.a.a();

    /* renamed from: c  reason: collision with root package name */
    private Queue<String> f10375c = new LinkedBlockingQueue();

    /* renamed from: d  reason: collision with root package name */
    private b f10376d;

    /* renamed from: e  reason: collision with root package name */
    private File f10377e;

    private a(b bVar) {
        this.f10376d = bVar;
        File l10 = bVar.l();
        this.f10377e = l10;
        l10.mkdirs();
        com.bykv.vk.openvk.preload.geckox.statistic.b.a(this, this.f10376d);
    }

    static /* synthetic */ void d(a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(aVar.f10376d.e());
        try {
            String a10 = com.bykv.vk.openvk.preload.geckox.c.b.a().b().a(new com.bykv.vk.openvk.preload.geckox.a.c(arrayList));
            if (aVar.f10375c.size() < 10) {
                aVar.f10375c.add(a10);
            }
        } catch (Throwable unused) {
        }
    }

    public static a a(b bVar) {
        List<String> e10 = bVar.e();
        if (e10 != null && !e10.isEmpty()) {
            return new a(bVar);
        }
        throw new IllegalArgumentException("access key empty");
    }

    private boolean b(Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        if (map != null && !map.isEmpty()) {
            List<String> e10 = this.f10376d.e();
            for (Map.Entry<String, List<CheckRequestBodyModel.TargetChannel>> entry : map.entrySet()) {
                boolean z10 = false;
                for (String str : e10) {
                    if (TextUtils.equals(str, entry.getKey())) {
                        z10 = true;
                    }
                }
                if (!z10) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean a() {
        List<String> d10 = this.f10376d.d();
        List<String> e10 = this.f10376d.e();
        if (d10 == null || d10.isEmpty() || e10 == null || e10.isEmpty()) {
            return false;
        }
        for (String str : e10) {
            boolean z10 = false;
            for (String str2 : d10) {
                if (TextUtils.equals(str, str2)) {
                    z10 = true;
                }
            }
            if (!z10) {
                return false;
            }
        }
        return true;
    }

    public final void a(Class<? extends d<?, ?>> cls, com.bykv.vk.openvk.preload.b.b.a aVar) {
        this.f10374b.a(cls, aVar);
    }

    public final void a(final Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        if (!TextUtils.isEmpty("default")) {
            if (a()) {
                if (b(map)) {
                    b.h().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.a.1

                        /* renamed from: b  reason: collision with root package name */
                        private /* synthetic */ com.bykv.vk.openvk.preload.geckox.e.a.a f10379b = null;

                        /* renamed from: c  reason: collision with root package name */
                        private /* synthetic */ Map f10380c = null;

                        @Override // java.lang.Runnable
                        public final void run() {
                            com.bykv.vk.openvk.preload.geckox.a.a.b bVar;
                            GeckoLogger.d("gecko-debug-tag", "start check update...", r2);
                            if (a.this.f10376d.b() != null) {
                                bVar = a.this.f10376d.b().a();
                                bVar.a(a.this.f10376d.b(), a.this.f10376d.l(), a.this.f10376d.e());
                            } else {
                                bVar = null;
                            }
                            try {
                                try {
                                    a.this.f10376d.a(new JSONObject());
                                    GeckoLogger.d("gecko-debug-tag", "update finished", com.bykv.vk.openvk.preload.geckox.g.a.a(a.this.f10377e, a.this.f10376d, a.this.f10374b, map, r2).a((com.bykv.vk.openvk.preload.b.b<Object>) r2));
                                    if (bVar != null) {
                                        bVar.a();
                                    }
                                    a.this.f10376d.n().upload("download_gecko_end", a.this.f10376d.f());
                                    GeckoLogger.d("gecko-debug-tag", "all channel update finished");
                                } catch (Throwable th2) {
                                    if (bVar != null) {
                                        bVar.a();
                                    }
                                    a.this.f10376d.n().upload("download_gecko_end", a.this.f10376d.f());
                                    GeckoLogger.d("gecko-debug-tag", "all channel update finished");
                                    throw th2;
                                }
                            } catch (Exception e10) {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("success", false);
                                    jSONObject.put("msg", e10.toString());
                                    jSONObject.put("code", 2);
                                    a.this.f10376d.a(jSONObject);
                                } catch (Throwable unused) {
                                }
                                GeckoLogger.w("gecko-debug-tag", "Gecko update failed:", e10);
                                if (bVar != null) {
                                    bVar.a();
                                }
                                a.this.f10376d.n().upload("download_gecko_end", a.this.f10376d.f());
                                GeckoLogger.d("gecko-debug-tag", "all channel update finished");
                            }
                            a.d(a.this);
                        }
                    });
                    return;
                }
                throw new IllegalArgumentException("target keys not in deployments keys");
            }
            throw new IllegalArgumentException("deployments keys not in local keys");
        }
        throw new IllegalArgumentException("groupType == null");
    }
}
