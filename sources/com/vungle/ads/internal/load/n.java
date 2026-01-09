package com.vungle.ads.internal.load;

import kotlin.jvm.internal.r;
/* compiled from: RTADebugger.kt */
/* loaded from: classes5.dex */
public final class n {
    public static final a Companion = new a(null);
    public static final String RTA_DEBUG_ENDPOINT = "https://events.ads.vungle.com/rtadebugging";
    private final com.vungle.ads.internal.network.j apiClient;

    /* compiled from: RTADebugger.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public n(com.vungle.ads.internal.network.j apiClient) {
        r.g(apiClient, "apiClient");
        this.apiClient = apiClient;
    }

    public final void reportAdMarkup(String adm) {
        r.g(adm, "adm");
        this.apiClient.sendAdMarkup(adm, RTA_DEBUG_ENDPOINT);
    }
}
