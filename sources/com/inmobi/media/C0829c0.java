package com.inmobi.media;

import android.util.Log;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C0829c0;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: com.inmobi.media.c0  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0829c0 {

    /* renamed from: a  reason: collision with root package name */
    public AdConfig f22289a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicBoolean f22290b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicBoolean f22291c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f22292d;

    public C0829c0(AdConfig adConfig) {
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        this.f22289a = adConfig;
        this.f22290b = new AtomicBoolean(false);
        this.f22291c = new AtomicBoolean(false);
        this.f22292d = new HashMap();
        kotlin.jvm.internal.r.g("AdQualityBeaconExecutor", "tag");
        kotlin.jvm.internal.r.g("adding listener to dao", "message");
        Log.i("AdQualityBeaconExecutor", "adding listener to dao");
        Kb.a(new Runnable() { // from class: af.a5
            @Override // java.lang.Runnable
            public final void run() {
                C0829c0.a(C0829c0.this);
            }
        });
    }

    public static final void a(C0829c0 queueUpdateListener) {
        kotlin.jvm.internal.r.g(queueUpdateListener, "this$0");
        ScheduledExecutorService scheduledExecutorService = C0859e0.f22420a;
        C0874f0 c0874f0 = (C0874f0) Db.f21414a.getValue();
        c0874f0.getClass();
        kotlin.jvm.internal.r.g(queueUpdateListener, "queueUpdateListener");
        c0874f0.f22444b = queueUpdateListener;
    }

    public final void a() {
        if (this.f22290b.get()) {
            kotlin.jvm.internal.r.g("AdQualityBeaconExecutor", "tag");
            kotlin.jvm.internal.r.g("executor already started. ignore.", "message");
            Log.i("AdQualityBeaconExecutor", "executor already started. ignore.");
        } else if (!this.f22289a.getAdQuality().getEnabled()) {
            kotlin.jvm.internal.r.g("AdQualityBeaconExecutor", "tag");
            kotlin.jvm.internal.r.g("kill switch encountered. skip", "message");
            Log.i("AdQualityBeaconExecutor", "kill switch encountered. skip");
        } else {
            kotlin.jvm.internal.r.g("AdQualityBeaconExecutor", "tag");
            kotlin.jvm.internal.r.g("beacon executor starting", "message");
            Log.i("AdQualityBeaconExecutor", "beacon executor starting");
            C0799a0 execute = new C0799a0(this);
            kotlin.jvm.internal.r.g(execute, "execute");
            ScheduledExecutorService scheduledExecutorService = C0859e0.f22420a;
            C0859e0.a(new C0828c(execute));
        }
    }
}
