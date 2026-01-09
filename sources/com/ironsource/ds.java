package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.q9;
import com.ironsource.yh;
/* loaded from: classes4.dex */
public final class ds implements yh, yh.a {

    /* renamed from: a  reason: collision with root package name */
    private final es f24017a;

    /* renamed from: b  reason: collision with root package name */
    private final vr f24018b;

    /* renamed from: c  reason: collision with root package name */
    private final q9 f24019c;

    /* renamed from: d  reason: collision with root package name */
    private int f24020d;

    /* renamed from: e  reason: collision with root package name */
    private long f24021e;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f24022a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final int f24023b = -1;

        /* renamed from: c  reason: collision with root package name */
        public static final int f24024c = 0;

        /* renamed from: d  reason: collision with root package name */
        public static final long f24025d = -1;

        private a() {
        }
    }

    public ds(es storage, vr initResponseStorage, q9 currentTimeProvider) {
        kotlin.jvm.internal.r.g(storage, "storage");
        kotlin.jvm.internal.r.g(initResponseStorage, "initResponseStorage");
        kotlin.jvm.internal.r.g(currentTimeProvider, "currentTimeProvider");
        this.f24017a = storage;
        this.f24018b = initResponseStorage;
        this.f24019c = currentTimeProvider;
        this.f24020d = -1;
        this.f24021e = -1L;
    }

    private final int b(Context context, es esVar) {
        int b10 = esVar.b(context, 0) + 1;
        esVar.a(context, b10);
        return b10;
    }

    @Override // com.ironsource.yh
    public long a() {
        return this.f24021e;
    }

    @Override // com.ironsource.yh
    public int c() {
        return this.f24020d;
    }

    public /* synthetic */ ds(es esVar, vr vrVar, q9 q9Var, int i10, kotlin.jvm.internal.j jVar) {
        this(esVar, (i10 & 2) != 0 ? new wr() : vrVar, (i10 & 4) != 0 ? new q9.a() : q9Var);
    }

    private final long a(Context context, es esVar) {
        long a10 = esVar.a(context, -1L);
        if (this.f24018b.a(context) || a10 != -1) {
            return a10;
        }
        long a11 = this.f24019c.a();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("set first session timestamp = " + a11);
        esVar.b(context, a11);
        return a11;
    }

    @Override // com.ironsource.yh
    public String b() {
        String sessionId = IronSourceUtils.getSessionId();
        kotlin.jvm.internal.r.f(sessionId, "getSessionId()");
        return sessionId;
    }

    @Override // com.ironsource.yh.a
    public void a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        this.f24020d = b(context, this.f24017a);
        this.f24021e = a(context, this.f24017a);
    }
}
