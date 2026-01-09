package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.B9;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
/* loaded from: classes4.dex */
public abstract class B9 {
    public static final void a(AdConfig.OmidConfig omidConfig, int i10, C0973l9 mRequest, int i11) {
        byte[] bArr;
        kotlin.jvm.internal.r.g(omidConfig, "$omidConfig");
        kotlin.jvm.internal.r.g(mRequest, "$mNetworkRequest");
        Context d10 = Kb.d();
        if (d10 == null) {
            return;
        }
        if ((System.currentTimeMillis() / 1000) - new U9(d10, "omid_js_store").b() > omidConfig.getExpiry()) {
            int i12 = 0;
            while (i12 <= i10) {
                kotlin.jvm.internal.r.f("B9", "TAG");
                kotlin.jvm.internal.r.g(mRequest, "mRequest");
                C0988m9 b10 = mRequest.b();
                Context d11 = Kb.d();
                if (b10.b()) {
                    kotlin.jvm.internal.r.f("B9", "TAG");
                    i12++;
                    if (i12 > i10) {
                        return;
                    }
                    try {
                        Thread.sleep(i11 * 1000);
                    } catch (InterruptedException unused) {
                    }
                } else if (d11 != null) {
                    U9 u92 = new U9(d11, "omid_js_store");
                    Map map = b10.f22722e;
                    String str = null;
                    List list = map != null ? (List) map.get("Content-Encoding") : null;
                    if (kotlin.jvm.internal.r.b(list != null ? (String) list.get(0) : null, "gzip")) {
                        kotlin.jvm.internal.r.f("B9", "TAG");
                        boolean z10 = C1033p9.f22826a;
                        byte[] bArr2 = b10.f22719b;
                        if (bArr2 == null || bArr2.length == 0) {
                            bArr = new byte[0];
                        } else {
                            kotlin.jvm.internal.r.d(bArr2);
                            bArr = new byte[bArr2.length];
                            byte[] bArr3 = b10.f22719b;
                            kotlin.jvm.internal.r.d(bArr3);
                            System.arraycopy(bArr3, 0, bArr, 0, bArr3.length);
                        }
                        byte[] a10 = C1033p9.a(bArr);
                        if (a10 != null) {
                            try {
                                String str2 = new String(a10, kotlin.text.e.f48076b);
                                kotlin.jvm.internal.r.f("B9", "TAG");
                                str = str2;
                            } catch (UnsupportedEncodingException unused2) {
                                kotlin.jvm.internal.r.f("B9", "TAG");
                            }
                        }
                    } else {
                        kotlin.jvm.internal.r.f("B9", "TAG");
                        str = b10.a();
                    }
                    if (str != null) {
                        u92.b("omid_js_string", str);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static void a(final AdConfig.OmidConfig omidConfig) {
        kotlin.jvm.internal.r.g(omidConfig, "omidConfig");
        String url = omidConfig.getUrl();
        final int maxRetries = omidConfig.getMaxRetries();
        final int retryInterval = omidConfig.getRetryInterval();
        if (url == null) {
            kotlin.jvm.internal.r.f("B9", "TAG");
            return;
        }
        final C0973l9 c0973l9 = new C0973l9(url, null);
        c0973l9.f22684x = false;
        c0973l9.f22680t = false;
        c0973l9.f22681u = false;
        ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22706b.getValue()).submit(new Runnable() { // from class: af.c
            @Override // java.lang.Runnable
            public final void run() {
                B9.a(AdConfig.OmidConfig.this, maxRetries, c0973l9, retryInterval);
            }
        });
    }
}
