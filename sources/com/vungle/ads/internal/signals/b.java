package com.vungle.ads.internal.signals;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import cl.k;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.util.a;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import java.util.concurrent.ConcurrentHashMap;
import jk.l;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
import xj.j;
/* compiled from: SignalManager.kt */
/* loaded from: classes5.dex */
public final class b {
    public static final a Companion = new a(null);
    public static final String SESSION_COUNT_KEY = "vungle_signal_session_count";
    private static final int SESSION_COUNT_NOT_SET = -1;
    public static final String SESSION_TIME_KEY = "vungle_signal_session_creation_time";
    public static final int SIGNAL_VERSION = 1;
    private static final String TAG = "SignalManager";
    public static final long TWENTY_FOUR_HOURS_MILLIS = 86400000;
    private final Context context;
    private com.vungle.ads.internal.signals.a currentSession;
    private long enterBackgroundTime;
    private long enterForegroundTime;
    private final j filePreferences$delegate;
    private final kotlinx.serialization.json.a json;
    private ConcurrentHashMap<String, Long> mapOfLastLoadTimes;
    private int sessionCount;
    private long sessionDuration;
    private long sessionSeriesCreatedTime;
    private com.vungle.ads.internal.session.d unclosedAdDetector;

    /* compiled from: SignalManager.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: SignalManager.kt */
    /* renamed from: com.vungle.ads.internal.signals.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    static final class C0490b extends s implements l<kotlinx.serialization.json.d, e0> {
        public static final C0490b INSTANCE = new C0490b();

        C0490b() {
            super(1);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(kotlinx.serialization.json.d dVar) {
            invoke2(dVar);
            return e0.f54843a;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(kotlinx.serialization.json.d Json) {
            r.g(Json, "$this$Json");
            Json.f(true);
            Json.d(true);
            Json.e(false);
        }
    }

    /* compiled from: SignalManager.kt */
    /* loaded from: classes5.dex */
    public static final class c extends a.b {
        c() {
        }

        @Override // com.vungle.ads.internal.util.a.b
        public void onBackground() {
            o.Companion.d(b.TAG, "SignalManager#onBackground()");
            b.this.setEnterBackgroundTime(System.currentTimeMillis());
            b bVar = b.this;
            bVar.setSessionDuration(bVar.getSessionDuration() + (b.this.getEnterBackgroundTime() - b.this.getEnterForegroundTime()));
        }

        @Override // com.vungle.ads.internal.util.a.b
        public void onForeground() {
            o.Companion.d(b.TAG, "SignalManager#onForeground()");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - b.this.getEnterBackgroundTime() > com.vungle.ads.internal.d.INSTANCE.getSignalsSessionTimeout()) {
                b.this.createNewSessionData();
            }
            b.this.setEnterForegroundTime(currentTimeMillis);
            b.this.setEnterBackgroundTime(0L);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class d extends s implements jk.a<com.vungle.ads.internal.persistence.b> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.persistence.b, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.persistence.b invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.persistence.b.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class e extends s implements jk.a<com.vungle.ads.internal.executor.a> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.executor.a] */
        @Override // jk.a
        public final com.vungle.ads.internal.executor.a invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.executor.a.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class f extends s implements jk.a<p> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.util.p, java.lang.Object] */
        @Override // jk.a
        public final p invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(p.class);
        }
    }

    public b(Context context) {
        j b10;
        j b11;
        j b12;
        r.g(context, "context");
        this.context = context;
        this.json = kotlinx.serialization.json.o.b(null, C0490b.INSTANCE, 1, null);
        this.enterForegroundTime = System.currentTimeMillis();
        this.sessionCount = -1;
        this.mapOfLastLoadTimes = new ConcurrentHashMap<>();
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        b10 = xj.l.b(lazyThreadSafetyMode, new d(context));
        this.filePreferences$delegate = b10;
        registerNotifications();
        this.sessionSeriesCreatedTime = getFilePreferences().getLong(SESSION_TIME_KEY, -1L);
        updateSessionCount();
        this.currentSession = new com.vungle.ads.internal.signals.a(this.sessionCount);
        b11 = xj.l.b(lazyThreadSafetyMode, new e(context));
        b12 = xj.l.b(lazyThreadSafetyMode, new f(context));
        com.vungle.ads.internal.session.d dVar = new com.vungle.ads.internal.session.d(context, this.currentSession.getSessionId(), m84_init_$lambda0(b11), m85_init_$lambda1(b12));
        this.unclosedAdDetector = dVar;
        this.currentSession.setUnclosedAd(dVar.retrieveUnclosedAd());
    }

    /* renamed from: _init_$lambda-0  reason: not valid java name */
    private static final com.vungle.ads.internal.executor.a m84_init_$lambda0(j<? extends com.vungle.ads.internal.executor.a> jVar) {
        return jVar.getValue();
    }

    /* renamed from: _init_$lambda-1  reason: not valid java name */
    private static final p m85_init_$lambda1(j<p> jVar) {
        return jVar.getValue();
    }

    private final void registerNotifications() {
        com.vungle.ads.internal.util.a.Companion.addLifecycleListener(new c());
    }

    private final void updateSessionCount() {
        if (this.sessionCount == -1) {
            this.sessionCount = getFilePreferences().getInt(SESSION_COUNT_KEY, 0);
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j10 = this.sessionSeriesCreatedTime;
        long j11 = currentTimeMillis - j10;
        if (j10 >= 0 && j11 < TWENTY_FOUR_HOURS_MILLIS) {
            this.sessionCount++;
        } else {
            this.sessionCount = 1;
            getFilePreferences().put(SESSION_TIME_KEY, currentTimeMillis);
            this.sessionSeriesCreatedTime = currentTimeMillis;
        }
        getFilePreferences().put(SESSION_COUNT_KEY, this.sessionCount);
        getFilePreferences().apply();
    }

    private final void updateSessionDuration() {
        this.currentSession.setSessionDuration((this.sessionDuration + System.currentTimeMillis()) - this.enterForegroundTime);
    }

    public final void createNewSessionData() {
        updateSessionCount();
        this.currentSession = new com.vungle.ads.internal.signals.a(this.sessionCount);
    }

    public final String generateSignals() {
        updateSessionDuration();
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("1:");
            kotlinx.serialization.json.a aVar = this.json;
            com.vungle.ads.internal.signals.a aVar2 = this.currentSession;
            cl.c<Object> b10 = k.b(aVar.a(), g0.j(com.vungle.ads.internal.signals.a.class));
            r.e(b10, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            sb2.append(aVar.c(b10, aVar2));
            return sb2.toString();
        } catch (Error | Exception unused) {
            return null;
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final com.vungle.ads.internal.signals.a getCurrentSession$vungle_ads_release() {
        return this.currentSession;
    }

    public final long getEnterBackgroundTime() {
        return this.enterBackgroundTime;
    }

    public final long getEnterForegroundTime() {
        return this.enterForegroundTime;
    }

    public final com.vungle.ads.internal.persistence.b getFilePreferences() {
        return (com.vungle.ads.internal.persistence.b) this.filePreferences$delegate.getValue();
    }

    public final ConcurrentHashMap<String, Long> getMapOfLastLoadTimes() {
        return this.mapOfLastLoadTimes;
    }

    public final int getSessionCount() {
        return this.sessionCount;
    }

    public final long getSessionDuration() {
        return this.sessionDuration;
    }

    public final long getSessionSeriesCreatedTime() {
        return this.sessionSeriesCreatedTime;
    }

    public final synchronized com.vungle.ads.internal.signals.c getSignaledAd(String placementId) {
        long currentTimeMillis;
        Long l10;
        r.g(placementId, "placementId");
        currentTimeMillis = System.currentTimeMillis();
        if (this.mapOfLastLoadTimes.containsKey(placementId)) {
            l10 = this.mapOfLastLoadTimes.get(placementId);
        } else {
            l10 = null;
        }
        this.mapOfLastLoadTimes.put(placementId, Long.valueOf(currentTimeMillis));
        return new com.vungle.ads.internal.signals.c(l10, currentTimeMillis);
    }

    public final String getUuid() {
        return this.currentSession.getSessionId();
    }

    public final synchronized void increaseSessionDepthCounter() {
        com.vungle.ads.internal.signals.a aVar = this.currentSession;
        aVar.setSessionDepthCounter(aVar.getSessionDepthCounter() + 1);
    }

    public final void recordUnclosedAd(com.vungle.ads.internal.model.l unclosedAd) {
        r.g(unclosedAd, "unclosedAd");
        if (com.vungle.ads.internal.d.INSTANCE.signalsDisabled()) {
            return;
        }
        this.unclosedAdDetector.addUnclosedAd(unclosedAd);
    }

    public final void registerSignaledAd(Context context, com.vungle.ads.internal.signals.c signaledAd) {
        r.g(signaledAd, "signaledAd");
        this.currentSession.getSignaledAd().clear();
        this.currentSession.getSignaledAd().add(signaledAd);
        this.currentSession.getSignaledAd().get(0).setScreenOrientation(screenOrientation(context));
    }

    public final void removeUnclosedAd(com.vungle.ads.internal.model.l unclosedAd) {
        r.g(unclosedAd, "unclosedAd");
        if (com.vungle.ads.internal.d.INSTANCE.signalsDisabled()) {
            return;
        }
        this.unclosedAdDetector.removeUnclosedAd(unclosedAd);
    }

    public final int screenOrientation(Context context) {
        Integer num;
        Configuration configuration;
        if (context == null) {
            context = this.context;
        }
        Resources resources = context.getResources();
        if (resources != null && (configuration = resources.getConfiguration()) != null) {
            num = Integer.valueOf(configuration.orientation);
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 2) {
            return 2;
        }
        if (num != null && num.intValue() == 1) {
            return 1;
        }
        if (num != null && num.intValue() == 0) {
            return 0;
        }
        return -1;
    }

    public final void setCurrentSession$vungle_ads_release(com.vungle.ads.internal.signals.a aVar) {
        r.g(aVar, "<set-?>");
        this.currentSession = aVar;
    }

    public final void setEnterBackgroundTime(long j10) {
        this.enterBackgroundTime = j10;
    }

    public final void setEnterForegroundTime(long j10) {
        this.enterForegroundTime = j10;
    }

    public final void setMapOfLastLoadTimes(ConcurrentHashMap<String, Long> concurrentHashMap) {
        r.g(concurrentHashMap, "<set-?>");
        this.mapOfLastLoadTimes = concurrentHashMap;
    }

    public final void setSessionCount(int i10) {
        this.sessionCount = i10;
    }

    public final void setSessionDuration(long j10) {
        this.sessionDuration = j10;
    }

    public final void setSessionSeriesCreatedTime(long j10) {
        this.sessionSeriesCreatedTime = j10;
    }

    public final void updateTemplateSignals(String str) {
        boolean z10;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 && (true ^ this.currentSession.getSignaledAd().isEmpty())) {
            this.currentSession.getSignaledAd().get(0).setTemplateSignals(str);
        }
    }

    public static /* synthetic */ void getCurrentSession$vungle_ads_release$annotations() {
    }
}
