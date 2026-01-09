package com.vungle.ads.internal.network;

import com.vungle.ads.TpatError;
import com.vungle.ads.internal.network.f;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.r;
import kotlinx.serialization.json.a;
import pk.l;
import xj.e0;
import xj.p;
import xj.q;
/* compiled from: TpatSender.kt */
/* loaded from: classes5.dex */
public final class h {
    public static final a Companion = new a(null);
    private static final String FAILED_TPATS = "FAILED_TPATS";
    private static final String TAG = "TpatSender";
    private final Executor jobExecutor;
    private final com.vungle.ads.internal.signals.b signalManager;
    private final com.vungle.ads.internal.persistence.b tpatFilePreferences;
    private final Object tpatLock;
    private final j vungleApiClient;

    /* compiled from: TpatSender.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public h(j vungleApiClient, Executor ioExecutor, Executor jobExecutor, p pathProvider, com.vungle.ads.internal.signals.b bVar) {
        r.g(vungleApiClient, "vungleApiClient");
        r.g(ioExecutor, "ioExecutor");
        r.g(jobExecutor, "jobExecutor");
        r.g(pathProvider, "pathProvider");
        this.vungleApiClient = vungleApiClient;
        this.jobExecutor = jobExecutor;
        this.signalManager = bVar;
        this.tpatFilePreferences = com.vungle.ads.internal.persistence.b.Companion.get(ioExecutor, pathProvider, com.vungle.ads.internal.persistence.b.TPAT_FAILED_FILENAME);
        this.tpatLock = new Object();
    }

    private final Map<String, c> getStoredTpats() {
        Object b10;
        String string = this.tpatFilePreferences.getString(FAILED_TPATS);
        if (string != null) {
            try {
                p.a aVar = xj.p.f54856b;
                a.C0615a c0615a = kotlinx.serialization.json.a.f48137d;
                il.c a10 = c0615a.a();
                l.a aVar2 = pk.l.f50342c;
                cl.c<Object> b11 = cl.k.b(a10, g0.d(g0.l(Map.class, aVar2.a(g0.j(String.class)), aVar2.a(g0.j(c.class)))));
                r.e(b11, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                b10 = xj.p.b((Map) c0615a.b(b11, string));
            } catch (Throwable th2) {
                p.a aVar3 = xj.p.f54856b;
                b10 = xj.p.b(q.a(th2));
            }
            Throwable e10 = xj.p.e(b10);
            if (e10 != null) {
                o.a aVar4 = o.Companion;
                aVar4.e(TAG, "Failed to decode stored tpats: " + e10);
            }
            if (xj.p.e(b10) != null) {
                b10 = new LinkedHashMap();
            }
            Map<String, c> map = (Map) b10;
            if (map != null) {
                return map;
            }
        }
        return new LinkedHashMap();
    }

    private final boolean isPriorityTpat(String str) {
        if (!r.b(str, com.vungle.ads.internal.e.CHECKPOINT_0) && !r.b(str, com.vungle.ads.internal.e.CLICK_URL) && !r.b(str, "impression") && !r.b(str, com.vungle.ads.internal.e.LOAD_AD)) {
            return false;
        }
        return true;
    }

    private final void logTpatError(f fVar, String str, com.vungle.ads.internal.model.g gVar, Sdk$SDKError.Reason reason) {
        String str2 = "tpat key: " + fVar.getTpatKey() + ", error: " + gVar.getDescription() + ", errorIsTerminal: " + gVar.getErrorIsTerminal() + " url: " + str;
        o.Companion.e(TAG, str2);
        new TpatError(reason, str2).setLogEntry$vungle_ads_release(fVar.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
    }

    private final com.vungle.ads.internal.model.g performPriorityRetry(f fVar, String str) {
        boolean isPriorityTpat;
        boolean z10;
        com.vungle.ads.internal.model.g pingTPAT;
        Sdk$SDKError.Reason reason;
        boolean z11;
        Boolean priorityRetry = fVar.getPriorityRetry();
        if (priorityRetry != null) {
            isPriorityTpat = priorityRetry.booleanValue();
        } else {
            isPriorityTpat = isPriorityTpat(fVar.getTpatKey());
        }
        if (com.vungle.ads.internal.d.INSTANCE.retryPriorityTPATs() && isPriorityTpat) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = 0;
        do {
            pingTPAT = this.vungleApiClient.pingTPAT(str, fVar.getHeaders(), fVar.getBody(), fVar.getMethod(), fVar.getLogEntry());
            if (!z10) {
                break;
            }
            if (pingTPAT != null && pingTPAT.isRetryCode()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                break;
            }
            i10++;
        } while (i10 < fVar.getPriorityRetryCount());
        if (pingTPAT != null) {
            if (i10 >= fVar.getPriorityRetryCount()) {
                reason = Sdk$SDKError.Reason.TPAT_RETRY_FAILED;
            } else {
                reason = Sdk$SDKError.Reason.TPAT_ERROR;
            }
            logTpatError(fVar, str, pingTPAT, reason);
        }
        return pingTPAT;
    }

    private final void saveStoredTpats(Map<String, c> map) {
        Object b10;
        try {
            p.a aVar = xj.p.f54856b;
            com.vungle.ads.internal.persistence.b bVar = this.tpatFilePreferences;
            a.C0615a c0615a = kotlinx.serialization.json.a.f48137d;
            il.c a10 = c0615a.a();
            l.a aVar2 = pk.l.f50342c;
            cl.c<Object> b11 = cl.k.b(a10, g0.d(g0.l(Map.class, aVar2.a(g0.j(String.class)), aVar2.a(g0.j(c.class)))));
            r.e(b11, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            bVar.put(FAILED_TPATS, c0615a.c(b11, map)).apply();
            b10 = xj.p.b(e0.f54843a);
        } catch (Throwable th2) {
            p.a aVar3 = xj.p.f54856b;
            b10 = xj.p.b(q.a(th2));
        }
        if (xj.p.e(b10) != null) {
            o.a aVar4 = o.Companion;
            aVar4.e(TAG, "Failed to encode the about to storing tpats: " + map);
        }
    }

    public static /* synthetic */ void sendTpat$default(h hVar, f fVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        hVar.sendTpat(fVar, z10);
    }

    /* renamed from: sendTpat$lambda-1 */
    public static final void m60sendTpat$lambda1(h this$0, f request, String urlWithSessionId, boolean z10) {
        boolean z11;
        c cVar;
        r.g(this$0, "this$0");
        r.g(request, "$request");
        r.g(urlWithSessionId, "$urlWithSessionId");
        com.vungle.ads.internal.model.g performPriorityRetry = this$0.performPriorityRetry(request, urlWithSessionId);
        if (!request.getRegularRetry()) {
            return;
        }
        int i10 = 0;
        if (performPriorityRetry != null && performPriorityRetry.getErrorIsTerminal()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            return;
        }
        if (performPriorityRetry == null && !z10) {
            return;
        }
        synchronized (this$0.tpatLock) {
            Map<String, c> storedTpats = this$0.getStoredTpats();
            c cVar2 = storedTpats.get(request.getUrl());
            if (cVar2 != null) {
                i10 = cVar2.getRetryAttempt();
            }
            if (performPriorityRetry == null && i10 > 0) {
                storedTpats.remove(request.getUrl());
                this$0.saveStoredTpats(storedTpats);
            } else if (performPriorityRetry != null && i10 >= request.getRegularRetryCount()) {
                storedTpats.remove(request.getUrl());
                this$0.saveStoredTpats(storedTpats);
                this$0.logTpatError(request, urlWithSessionId, performPriorityRetry, Sdk$SDKError.Reason.TPAT_RETRY_FAILED);
            } else if (performPriorityRetry != null) {
                c cVar3 = storedTpats.get(request.getUrl());
                if (cVar3 == null || (cVar = c.copy$default(cVar3, null, null, null, i10 + 1, 0, null, 55, null)) == null) {
                    cVar = new c(request.getMethod(), request.getHeaders(), request.getBody(), 1, request.getRegularRetryCount(), request.getTpatKey());
                }
                storedTpats.put(request.getUrl(), cVar);
                this$0.saveStoredTpats(storedTpats);
            }
            e0 e0Var = e0.f54843a;
        }
    }

    public final Executor getJobExecutor() {
        return this.jobExecutor;
    }

    public final com.vungle.ads.internal.signals.b getSignalManager() {
        return this.signalManager;
    }

    public final j getVungleApiClient() {
        return this.vungleApiClient;
    }

    public final String injectSessionIdToUrl(String url) {
        String str;
        boolean z10;
        r.g(url, "url");
        com.vungle.ads.internal.signals.b bVar = this.signalManager;
        if (bVar != null) {
            str = bVar.getUuid();
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            String quote = Pattern.quote(com.vungle.ads.internal.e.SESSION_ID);
            r.f(quote, "quote(Constants.SESSION_ID)");
            return new kotlin.text.h(quote).c(url, str);
        }
        return url;
    }

    public final void resendStoredTpats$vungle_ads_release() {
        for (Map.Entry<String, c> entry : getStoredTpats().entrySet()) {
            c value = entry.getValue();
            sendTpat(new f.a(entry.getKey()).regularRetry(true).priorityRetry(false).headers(value.getHeaders()).body(value.getBody()).regularRetryCount(value.getRetryCount()).method(value.getMethod()).tpatKey(value.getTpatKey()).build(), true);
        }
    }

    public final void sendTpat(f request, boolean z10) {
        r.g(request, "request");
        this.jobExecutor.execute(new g(this, request, injectSessionIdToUrl(request.getUrl()), z10));
    }

    public /* synthetic */ h(j jVar, Executor executor, Executor executor2, com.vungle.ads.internal.util.p pVar, com.vungle.ads.internal.signals.b bVar, int i10, kotlin.jvm.internal.j jVar2) {
        this(jVar, executor, executor2, pVar, (i10 & 16) != 0 ? null : bVar);
    }
}
