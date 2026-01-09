package com.inmobi.media;

import android.net.ConnectivityManager;
import android.net.Network;
import java.util.concurrent.ConcurrentHashMap;
/* renamed from: com.inmobi.media.bc  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0826bc extends ConnectivityManager.NetworkCallback {
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        kotlin.jvm.internal.r.g(network, "network");
        ConcurrentHashMap concurrentHashMap = C0841cc.f22353a;
        kotlin.jvm.internal.r.f("cc", "access$getTAG$p(...)");
        super.onAvailable(network);
        kotlin.jvm.internal.r.f("cc", "access$getTAG$p(...)");
        Kb.f().b(new C0816b2(10, 4, "available"));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        kotlin.jvm.internal.r.g(network, "network");
        ConcurrentHashMap concurrentHashMap = C0841cc.f22353a;
        kotlin.jvm.internal.r.f("cc", "access$getTAG$p(...)");
        super.onLost(network);
        Kb.f().b(new C0816b2(10, 4, "lost"));
    }
}
