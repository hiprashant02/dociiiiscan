package com.inmobi.media;

import android.webkit.WebResourceResponse;
import java.net.URLDecoder;
/* loaded from: classes4.dex */
public abstract class Dd {
    public static WebResourceResponse a(String urlRaw, InterfaceC0879f5 interfaceC0879f5) {
        String url;
        boolean Q;
        CharSequence U0;
        kotlin.jvm.internal.r.g(urlRaw, "urlRaw");
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("IMResourceCacheManager", AbstractC0889g0.a("shouldInterceptRequest ", urlRaw));
        }
        try {
            U0 = kotlin.text.x.U0(urlRaw);
            url = URLDecoder.decode(U0.toString(), "UTF-8");
        } catch (Exception unused) {
            url = null;
        }
        if (url == null) {
            return null;
        }
        kotlin.jvm.internal.r.g(url, "url");
        Q = kotlin.text.x.Q(url, "inmobicache=true", false, 2, null);
        if (!Q) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).a("IMResourceCacheManager", "Cache is not enabled for URL: ".concat(url));
            }
            return null;
        }
        return Fd.f21505a.a(url, interfaceC0879f5);
    }
}
