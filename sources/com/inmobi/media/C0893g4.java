package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.C0893g4;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: com.inmobi.media.g4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0893g4 {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0863e4 f22475a;

    /* renamed from: b  reason: collision with root package name */
    public final O9 f22476b;

    /* renamed from: c  reason: collision with root package name */
    public final Fa f22477c;

    /* renamed from: d  reason: collision with root package name */
    public final String f22478d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f22479e;

    /* renamed from: f  reason: collision with root package name */
    public final AtomicBoolean f22480f;

    /* renamed from: g  reason: collision with root package name */
    public final LinkedList f22481g;

    /* renamed from: h  reason: collision with root package name */
    public ScheduledExecutorService f22482h;

    /* renamed from: i  reason: collision with root package name */
    public C0848d4 f22483i;

    public C0893g4(AbstractC0863e4 mEventDao, O9 mPayloadProvider, C0848d4 eventConfig, Fa fa2) {
        kotlin.jvm.internal.r.g(mEventDao, "mEventDao");
        kotlin.jvm.internal.r.g(mPayloadProvider, "mPayloadProvider");
        kotlin.jvm.internal.r.g(eventConfig, "eventConfig");
        this.f22475a = mEventDao;
        this.f22476b = mPayloadProvider;
        this.f22477c = fa2;
        this.f22478d = C0893g4.class.getSimpleName();
        this.f22479e = new AtomicBoolean(false);
        this.f22480f = new AtomicBoolean(false);
        this.f22481g = new LinkedList();
        this.f22483i = eventConfig;
    }

    public final void a(long j10, final boolean z10) {
        if (this.f22481g.contains("default")) {
            return;
        }
        this.f22481g.add("default");
        if (this.f22482h == null) {
            String TAG = this.f22478d;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            this.f22482h = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC1029p5(TAG));
        }
        kotlin.jvm.internal.r.f(this.f22478d, "TAG");
        ScheduledExecutorService scheduledExecutorService = this.f22482h;
        if (scheduledExecutorService != null) {
            Runnable runnable = new Runnable() { // from class: af.q5
                @Override // java.lang.Runnable
                public final void run() {
                    C0893g4.a(C0893g4.this, r2, z10);
                }
            };
            C0848d4 c0848d4 = this.f22483i;
            AbstractC0863e4 abstractC0863e4 = this.f22475a;
            abstractC0863e4.getClass();
            Context d10 = Kb.d();
            long j11 = -1;
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6 a10 = AbstractC0850d6.a(d10, "batch_processing_info");
                String key = abstractC0863e4.f21921a.concat("_last_batch_process");
                kotlin.jvm.internal.r.g(key, "key");
                j11 = a10.f22432a.getLong(key, -1L);
            }
            if (((int) j11) == -1) {
                this.f22475a.a(System.currentTimeMillis());
            }
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            scheduledExecutorService.scheduleAtFixedRate(runnable, Math.max(0L, (timeUnit.toSeconds(j11) + (c0848d4 != null ? c0848d4.f22374c : 0L)) - timeUnit.toSeconds(System.currentTimeMillis())), j10, TimeUnit.SECONDS);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e3 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(com.inmobi.media.C0893g4 r16, com.inmobi.media.Kc r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C0893g4.a(com.inmobi.media.g4, com.inmobi.media.Kc, boolean):void");
    }

    public final void a(C0878f4 eventPayload, boolean z10) {
        kotlin.jvm.internal.r.g(eventPayload, "eventPayload");
        String TAG = this.f22478d;
        kotlin.jvm.internal.r.f(TAG, "TAG");
        eventPayload.getClass();
        this.f22475a.a(System.currentTimeMillis());
        if (this.f22477c != null) {
            ArrayList eventIds = eventPayload.f22446a;
            kotlin.jvm.internal.r.g(eventIds, "eventIds");
            Integer num = AbstractC1006nc.f22775c;
            if (num != null && eventIds.contains(Integer.valueOf(num.intValue()))) {
                AbstractC1006nc.f22775c = null;
            }
        }
        this.f22479e.set(false);
    }
}
