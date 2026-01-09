package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.ms;
/* loaded from: classes4.dex */
public final class cs {

    /* renamed from: a  reason: collision with root package name */
    private final bk f23886a = new bk();

    /* renamed from: b  reason: collision with root package name */
    private final yi f23887b = new yi(IronSourceThreadManager.INSTANCE.getInitHandler());

    /* renamed from: c  reason: collision with root package name */
    private final of f23888c = nm.f26352r.d().f();

    /* loaded from: classes4.dex */
    public static final class a extends ir {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f23889a;

        a(Runnable runnable) {
            this.f23889a = runnable;
        }

        @Override // com.ironsource.ir
        public void a() {
            this.f23889a.run();
        }
    }

    public final ms a(Context context, String appKey) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(appKey, "appKey");
        return com.ironsource.mediationsdk.p.m().a(context, appKey);
    }

    public final of b() {
        return this.f23888c;
    }

    public final bk c() {
        return this.f23886a;
    }

    public final IronSourceSegment d() {
        return com.ironsource.mediationsdk.p.m().t();
    }

    public final void e(Runnable callback) {
        kotlin.jvm.internal.r.g(callback, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new a(callback), 0L, 2, null);
    }

    public final void f() {
        com.ironsource.mediationsdk.p.m().U();
    }

    public final void g() {
        br.i().a(new zb(IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, IronSourceUtils.getMediationAdditionalData(false)));
    }

    public final String a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        String b10 = com.ironsource.mediationsdk.p.m().b(context);
        kotlin.jvm.internal.r.f(b10, "getInstance().getAdvertiserId(context)");
        return b10;
    }

    public final String b(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        String M = this.f23888c.M(context);
        kotlin.jvm.internal.r.f(M, "deviceInfoService.getOrG…UniqueIdentifier(context)");
        return M;
    }

    public final void c(Runnable runnable) {
        kotlin.jvm.internal.r.g(runnable, "runnable");
        this.f23887b.b(runnable);
    }

    public final void d(Runnable callback) {
        kotlin.jvm.internal.r.g(callback, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, callback, 0L, 2, null);
    }

    public final boolean e() {
        return IronSourceUtils.isEncryptedResponse();
    }

    public final void a() {
        dq.c().a();
    }

    public final void b(ir safeRunnable) {
        kotlin.jvm.internal.r.g(safeRunnable, "safeRunnable");
        this.f23887b.a(safeRunnable);
    }

    public final boolean c(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        return IronSourceUtils.isNetworkConnected(context);
    }

    public final void a(long j10, ms.a responseOrigin) {
        kotlin.jvm.internal.r.g(responseOrigin, "responseOrigin");
        com.ironsource.mediationsdk.p.m().a(j10, responseOrigin);
    }

    public final void b(Runnable runnable) {
        kotlin.jvm.internal.r.g(runnable, "runnable");
        IronSourceThreadManager.postMediationBackgroundTask$default(IronSourceThreadManager.INSTANCE, runnable, 0L, 2, null);
    }

    public final void a(as initStatus) {
        kotlin.jvm.internal.r.g(initStatus, "initStatus");
        bs.f23761a.a(initStatus);
    }

    public static /* synthetic */ void a(cs csVar, ir irVar, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        csVar.a(irVar, j10);
    }

    public static /* synthetic */ void a(cs csVar, Runnable runnable, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        csVar.a(runnable, j10);
    }

    public final void a(d4 reporterSettings) {
        kotlin.jvm.internal.r.g(reporterSettings, "reporterSettings");
        o9.d().a(reporterSettings.b(), reporterSettings.d(), reporterSettings.c(), reporterSettings.e(), IronSourceUtils.getSessionId(), reporterSettings.a(), reporterSettings.g());
    }

    public final void a(ir safeRunnable) {
        kotlin.jvm.internal.r.g(safeRunnable, "safeRunnable");
        a(this, safeRunnable, 0L, 2, (Object) null);
    }

    public final void a(ir safeRunnable, long j10) {
        kotlin.jvm.internal.r.g(safeRunnable, "safeRunnable");
        this.f23887b.a(safeRunnable, j10);
    }

    public final void a(Runnable callback) {
        kotlin.jvm.internal.r.g(callback, "callback");
        this.f23887b.a(callback);
    }

    public final void a(Runnable runnable, long j10) {
        kotlin.jvm.internal.r.g(runnable, "runnable");
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(runnable, j10);
    }

    public final void a(String key, String value) {
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(value, "value");
        if (TextUtils.isEmpty(value)) {
            return;
        }
        de.a().a(key, value);
    }
}
