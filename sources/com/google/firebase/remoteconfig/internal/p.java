package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: ConfigRealtimeHandler.java */
/* loaded from: classes2.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    private final Set<jd.c> f19796a;

    /* renamed from: b  reason: collision with root package name */
    private final r f19797b;

    /* renamed from: c  reason: collision with root package name */
    private final ConfigFetchHandler f19798c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.firebase.e f19799d;

    /* renamed from: e  reason: collision with root package name */
    private final bd.e f19800e;

    /* renamed from: f  reason: collision with root package name */
    private final f f19801f;

    /* renamed from: g  reason: collision with root package name */
    private final Context f19802g;

    /* renamed from: h  reason: collision with root package name */
    private final String f19803h;

    /* renamed from: i  reason: collision with root package name */
    private final o f19804i;

    /* renamed from: j  reason: collision with root package name */
    private final ScheduledExecutorService f19805j;

    public p(com.google.firebase.e eVar, bd.e eVar2, ConfigFetchHandler configFetchHandler, f fVar, Context context, String str, o oVar, ScheduledExecutorService scheduledExecutorService) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f19796a = linkedHashSet;
        this.f19797b = new r(eVar, eVar2, configFetchHandler, fVar, context, str, linkedHashSet, oVar, scheduledExecutorService);
        this.f19799d = eVar;
        this.f19798c = configFetchHandler;
        this.f19800e = eVar2;
        this.f19801f = fVar;
        this.f19802g = context;
        this.f19803h = str;
        this.f19804i = oVar;
        this.f19805j = scheduledExecutorService;
    }

    private synchronized void a() {
        if (!this.f19796a.isEmpty()) {
            this.f19797b.B();
        }
    }

    public synchronized void b(boolean z10) {
        this.f19797b.y(z10);
        if (!z10) {
            a();
        }
    }
}
