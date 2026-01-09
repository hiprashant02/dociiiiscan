package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public final class Fd {

    /* renamed from: a  reason: collision with root package name */
    public static final Fd f21505a = new Fd();

    /* renamed from: b  reason: collision with root package name */
    public static final ConcurrentHashMap f21506b = new ConcurrentHashMap();

    /* renamed from: c  reason: collision with root package name */
    public static final AdConfig.WebAssetCacheConfig f21507c;

    /* renamed from: d  reason: collision with root package name */
    public static final Cd f21508d;

    static {
        LinkedHashMap linkedHashMap = K2.f21604a;
        Cd cd2 = null;
        AdConfig.WebAssetCacheConfig webAssetCache = ((AdConfig) V4.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null)).getWebAssetCache();
        f21507c = webAssetCache;
        Context d10 = Kb.d();
        if (d10 != null) {
            cd2 = new Cd(d10, webAssetCache);
        }
        f21508d = cd2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:25|(4:27|28|29|(1:31)(8:114|38|(1:(1:41))(2:100|(3:(1:103)|104|105)(2:(1:107)|108))|42|(1:44)(2:95|(1:98))|45|46|(10:66|67|68|69|70|(2:78|79)(1:72)|73|74|75|76)(7:48|(1:50)(1:65)|51|52|53|54|55)))(1:120)|32|33|34|35|(1:37)(1:109)|38|(0)(0)|42|(0)(0)|45|46|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0207, code lost:
        r4 = r17;
        r7 = r18;
        r6 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x017b, code lost:
        if (r5.length == 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01fd, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01ff, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0200, code lost:
        r4 = r17;
        r7 = r18;
        r6 = r19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0180 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0103 A[Catch: Exception -> 0x01ff, TimeoutException -> 0x0207, TryCatch #11 {TimeoutException -> 0x0207, Exception -> 0x01ff, blocks: (B:38:0x00c9, B:40:0x00d7, B:42:0x00e4, B:45:0x00f8, B:55:0x0147, B:58:0x0170, B:61:0x017a, B:46:0x0103, B:49:0x010b, B:50:0x0115, B:53:0x012e, B:54:0x0138, B:41:0x00de), top: B:137:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0170 A[Catch: Exception -> 0x01ff, TimeoutException -> 0x0207, TryCatch #11 {TimeoutException -> 0x0207, Exception -> 0x01ff, blocks: (B:38:0x00c9, B:40:0x00d7, B:42:0x00e4, B:45:0x00f8, B:55:0x0147, B:58:0x0170, B:61:0x017a, B:46:0x0103, B:49:0x010b, B:50:0x0115, B:53:0x012e, B:54:0x0138, B:41:0x00de), top: B:137:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01dd A[Catch: TimeoutException -> 0x01d9, Exception -> 0x01fd, TryCatch #18 {TimeoutException -> 0x01d9, Exception -> 0x01fd, blocks: (B:77:0x01b7, B:87:0x01dd, B:89:0x01e5, B:90:0x01ee), top: B:124:0x017e }] */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.webkit.WebResourceResponse a(final java.lang.String r21, final com.inmobi.media.InterfaceC0879f5 r22) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Fd.a(java.lang.String, com.inmobi.media.f5):android.webkit.WebResourceResponse");
    }

    public static final C1050qb a(Fd this_run, String url, InterfaceC0879f5 interfaceC0879f5) {
        L3 l32;
        C1050qb response;
        C0928i9 c0928i9;
        kotlin.jvm.internal.r.g(this_run, "$this_run");
        kotlin.jvm.internal.r.g(url, "$url");
        this_run.getClass();
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).c("WebResourceHandler", AbstractC0889g0.a("downloadResourceFile(): ", url));
        }
        EnumC0945jb method = EnumC0945jb.f22615a;
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(method, "method");
        C0930ib c0930ib = new C0930ib(url, method);
        AdConfig.WebAssetCacheConfig webAssetCacheConfig = f21507c;
        c0930ib.f22577h = Integer.valueOf(webAssetCacheConfig.getTimeout());
        c0930ib.f22578i = Integer.valueOf(webAssetCacheConfig.getTimeout());
        C0975lb retryPolicy = new C0975lb(webAssetCacheConfig.getMaxRetries(), 500);
        kotlin.jvm.internal.r.g(retryPolicy, "retryPolicy");
        c0930ib.f22576g = retryPolicy;
        C0990mb request = new C0990mb(c0930ib);
        kotlin.jvm.internal.r.g(request, "request");
        do {
            l32 = null;
            response = AbstractC0913h9.a(request, (jk.p) null);
            c0928i9 = response.f22851a;
        } while ((c0928i9 != null ? c0928i9.f22567a : null) == EnumC0833c4.f22317m);
        kotlin.jvm.internal.r.g(response, "response");
        byte[] bArr = response.f22853c;
        Integer num = response.f22854d;
        if (num != null && num.intValue() == 200 && bArr != null && bArr.length != 0) {
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).c("WebResourceHandler", "onSuccessfulResponse: ".concat(url));
            }
            Cd cd2 = f21508d;
            if (cd2 != null) {
                String data = AbstractC0943j9.a(response.f22853c);
                kotlin.jvm.internal.r.g(url, "url");
                kotlin.jvm.internal.r.g(data, "data");
                if (cd2.f21372a != null) {
                    try {
                        String valueOf = String.valueOf(url.hashCode());
                        L3 l33 = cd2.f21372a;
                        if (l33 == null) {
                            kotlin.jvm.internal.r.x("diskLruCache");
                        } else {
                            l32 = l33;
                        }
                        I3 a10 = l32.a(valueOf);
                        if (a10 != null) {
                            a10.a(url, 0);
                            a10.a(data, 1);
                            if (a10.f21564c) {
                                L3.a(a10.f21565d, a10, false);
                                a10.f21565d.d(a10.f21562a.f21588a);
                            } else {
                                L3.a(a10.f21565d, a10, true);
                            }
                        } else if (interfaceC0879f5 != null) {
                            ((C0894g5) interfaceC0879f5).a("WebAssetLRUCacheHelper", "Failed to write to cache diskLruCache with: diskLruCache.editor is null for ".concat(url));
                        }
                    } catch (Exception e10) {
                        if (interfaceC0879f5 != null) {
                            ((C0894g5) interfaceC0879f5).a("WebAssetLRUCacheHelper", "Failed to write to cache diskLruCache with: " + e10.getMessage() + " for " + url);
                        }
                    }
                } else if (interfaceC0879f5 != null) {
                    ((C0894g5) interfaceC0879f5).a("WebAssetLRUCacheHelper", "Disk Cache Failed to Initialize. Failed writeToCache: ".concat(url));
                }
            }
        }
        return response;
    }
}
